package org.sftpapkuploader;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPSClient;

import java.io.File;
import java.io.FileInputStream;

public class FtpsUploader {

    public void upload(Server server, String localFilePath, String remotePath) throws Exception {

        // true = explicit FTPS (AUTH TLS)
        FTPSClient ftps = new FTPSClient(true);
        File localFile = new File(localFilePath);
        String fileName = localFile.getName();

        try {
            // ⏱️ Timeouts (important for FTPS)
            ftps.setConnectTimeout(20_000);
            ftps.setDataTimeout(20_000);
            ftps.setDefaultTimeout(20_000);

            ftps.connect(server.getHostName(), server.getPort());

            if (!ftps.login(server.getUserName(), server.getPassword())) {
                throw new RuntimeException("FTPS login failed");
            }

            // 🔐 FTPS mandatory commands
            ftps.execPBSZ(0);          // Protection Buffer Size
            ftps.execPROT("P");        // Private data channel (encrypted)

            ftps.enterLocalPassiveMode();
            ftps.setFileType(FTP.BINARY_FILE_TYPE);

            // Ensure directory exists and CD into it
            ensureFtpsDirectory(ftps, remotePath);

            // 🔥 Delete file if already exists
            FTPFile[] files = ftps.listFiles(fileName);
            if (files != null && files.length > 0) {
                ftps.deleteFile(fileName);
                System.out.println("Existing file deleted → " + fileName);
            }

            // ⬆ Upload APK
            try (FileInputStream fis = new FileInputStream(localFile)) {
                if (!ftps.storeFile(fileName, fis)) {
                    throw new RuntimeException("FTPS upload failed: " + ftps.getReplyString());
                }
            }

            System.out.println("FTPS uploaded → " + server.getHostName());

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            if (ftps.isConnected()) {
                try { ftps.logout(); } catch (Exception ignored) {}
                try { ftps.disconnect(); } catch (Exception ignored) {}
            }
        }
    }

    private void ensureFtpsDirectory(FTPSClient ftps, String path) throws Exception {
        String[] dirs = path.split("/");
        String current = "";

        for (String dir : dirs) {
            if (dir.isEmpty()) continue;
            current += "/" + dir;

            if (!ftps.changeWorkingDirectory(current)) {
                ftps.makeDirectory(current);
                ftps.changeWorkingDirectory(current);
            }
        }
    }
}
