package org.fourthline.cling.model;

import java.net.InetAddress;
import java.net.URL;

public class Location {
    protected final NetworkAddress networkAddress;
    protected final String path;
    protected final URL url;

    public Location(NetworkAddress networkAddress, String str) {
        this.networkAddress = networkAddress;
        this.path = str;
        this.url = createAbsoluteURL(networkAddress.getAddress(), networkAddress.getPort(), str);
    }

    public NetworkAddress getNetworkAddress() {
        return this.networkAddress;
    }

    public String getPath() {
        return this.path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (Location.class == obj.getClass()) {
                Location location = (Location) obj;
                return this.networkAddress.equals(location.networkAddress) && this.path.equals(location.path) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.networkAddress.hashCode() * 31) + this.path.hashCode();
    }

    public URL getURL() {
        return this.url;
    }

    private static URL createAbsoluteURL(InetAddress inetAddress, int i, String str) {
        try {
            return new URL("http", inetAddress.getHostAddress(), i, str);
        } catch (InetAddress inetAddress2) {
            throw new IllegalArgumentException("Address, port, and URI can not be converted to URL", inetAddress2);
        }
    }
}
