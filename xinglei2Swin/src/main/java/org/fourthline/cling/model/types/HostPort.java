package org.fourthline.cling.model.types;

public class HostPort {
    private String host;
    private int port;

    public HostPort(String str, int i) {
        this.host = str;
        this.port = i;
    }

    public String getHost() {
        return this.host;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public int getPort() {
        return this.port;
    }

    public void setPort(int i) {
        this.port = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (HostPort.class == obj.getClass()) {
                HostPort hostPort = (HostPort) obj;
                return this.port == hostPort.port && this.host.equals(hostPort.host) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.host.hashCode() * 31) + this.port;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.host);
        stringBuilder.append(":");
        stringBuilder.append(this.port);
        return stringBuilder.toString();
    }
}
