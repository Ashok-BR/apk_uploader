package org.sftpapkuploader;

public class Server {
    String hostName;
    String userName;
    String password;
    int port;
    String serverType;

    public Server(String hostName, String userName, String password, int port, String serverType) {
        this.hostName = hostName;
        this.userName = userName;
        this.password = password;
        this.port = port;
        this.serverType = serverType;
    }

    public String getHostName() {
        return hostName;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public int getPort() {
        return port;
    }

    public String getServerType() {
        return serverType;
    }
}
