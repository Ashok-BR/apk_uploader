package org.sftpapkuploader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ApkUpload {
    List<Server> bescomTrm = new ArrayList<>();
    List<Server> bescomSbd = new ArrayList<>();
    List<Server> cescomTrm = new ArrayList<>();
    List<Server> cescomSbd = new ArrayList<>();
    List<Server> bescSit = new ArrayList<>();
    List<Server> mepdcl = new ArrayList<>();

    public static void uploadApk(ApkUpload apkUpload) {
        apkUpload.initializeServers();
        String localPath = "D:\\SFTP\\ieasybillcesc130.apk";
        String remotePath = "/OCRIMAGES/13.3";
        SftpUploader sftpUploader = new SftpUploader();
        FtpsUploader ftpUploader = new FtpsUploader();

        for (Server server: apkUpload.bescSit) {
            try {
                if (server.getServerType().equalsIgnoreCase("SFTP")) {
                    sftpUploader.upload(server,localPath,remotePath);
                } else {
                    ftpUploader.upload(server,localPath,remotePath);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public void initializeServers() {
        bescomTrm.addAll(Arrays.asList(new Server("49.204.95.17", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("106.51.74.162", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("182.79.65.206", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("117.254.90.100", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("159.117.145.186", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("159.117.150.148", "SFTP_USER", "Besc@12##", 22, "SFTP")));

        bescomSbd.addAll(Arrays.asList(new Server("49.204.95.17", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("106.51.74.162", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("182.79.65.206", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("117.254.90.100", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("159.117.145.186", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTP_USER", "Idea@2017", 1087, "SFTP"),
                new Server("49.204.94.150", "FTP_USER", "Idea@2017", 1087, "SFTP"),
                new Server("182.76.73.66", "FTP_USER", "Idea@2017", 1087, "SFTP")));

        cescomTrm.addAll(Arrays.asList(new Server("49.204.95.17", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("106.51.74.162", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("182.79.65.206", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("117.254.90.100", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("159.117.145.186", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("182.79.65.202", "FTP_USER", "Idea@2017", 22, "SFTP"),
                new Server("49.204.64.205", "FTP_USER", "Idea@2017", 22, "SFTP"),
                new Server("123.201.255.165", "FTP_USER", "Idea@2017", 22, "SFTP")));

        cescomSbd.addAll(Arrays.asList(new Server("49.204.95.17", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("106.51.74.162", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("182.79.65.206", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("117.254.90.100", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("159.117.145.186", "FTPS", "Ftps@2025##@@", 990, "FTPS"),
                new Server("123.201.255.164", "FTP_USER", "Idea@2017", 1087, "SFTP"),
                new Server("49.204.94.150", "FTP_USER", "Idea@2017", 1087, "SFTP"),
                new Server("182.76.73.66", "FTP_USER", "Idea@2017", 1087, "SFTP")));


        mepdcl.addAll(Arrays.asList(new Server("123.201.255.126", "FTP_USER", "Sftp@2024#", 22, "SFTP"),
                new Server("mepdcl.ubs.ieasybill.com", "FTP_USER", "Idea@2024+", 22, "SFTP")));


        bescSit.addAll(Arrays.asList(new Server("123.201.255.126", "FTP_USER", "Sftp@2024#", 22, "SFTP"),
                new Server("uat.tsecl.ierpsuite.com", "tsecl_client", "Idea@12345+", 22, "SFTP")));

    }

    public static void main(String[] args) {
        uploadApk(new ApkUpload());

        /*Server server = new Server("49.204.95.17", "FTPS", "Ftps@2025##@@", 990, "FTPS");
//        SftpUploader uploader = new SftpUploader();
        try {
            ftpUploader.upload(server, "D:\\SFTP\\ieasybillcesc130.apk","/OCRIMAGES/13.3");
        } catch (Exception e) {
            e.printStackTrace();
        }*/
    }
}
