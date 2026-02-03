package org.sftpapkuploader;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class SftpUploader {

    public void upload(Server server, String localFilePath, String remotePath) throws Exception {

        JSch jsch = new JSch();
        Session session = null;
        ChannelSftp sftp = null;

        File localFile = new File(localFilePath);
        String fileName = localFile.getName();

        try {
            session = jsch.getSession(
                    server.getUserName(),
                    server.getHostName(),
                    server.getPort()
            );

            session.setPassword(server.getPassword());

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);

            session.connect();

            sftp = (ChannelSftp) session.openChannel("sftp");
            sftp.connect();

            // Ensure directory exists
            ensureSftpDirectory(sftp, remotePath);
            sftp.cd(remotePath);

            // 🔥 Delete file if already exists (safe)
            try {
                sftp.stat(fileName);
                sftp.rm(fileName);
                System.out.println("Existing file deleted → " + fileName);
            } catch (Exception ignored) {
                // File does not exist
            }

            // Upload new file
            try (FileInputStream fis = new FileInputStream(localFile)) {
                sftp.put(fis, fileName);
            }

            System.out.println("Apk uploaded → " + server.getHostName());

        } finally {
            if (sftp != null && sftp.isConnected()) {
                sftp.disconnect();
            }
            if (session != null && session.isConnected()) {
                session.disconnect();
            }
        }
    }

    private void ensureSftpDirectory(ChannelSftp sftp, String path) throws Exception {
        String[] folders = path.split("/");
        String current = "";

        for (String folder : folders) {
            if (folder.isEmpty()) continue;
            current += "/" + folder;
            try {
                sftp.cd(current);
            } catch (Exception e) {
                sftp.mkdir(current);
                sftp.cd(current);
            }
        }
    }
}
