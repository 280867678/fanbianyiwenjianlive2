package org.apache.mina.filter.firewall;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* loaded from: classes2.dex */
public class Subnet {
    private static final int BYTE_MASK = 255;
    private static final int IP_MASK_V4 = Integer.MIN_VALUE;
    private static final long IP_MASK_V6 = Long.MIN_VALUE;
    private InetAddress subnet;
    private int subnetInt;
    private long subnetLong;
    private long subnetMask;
    private int suffix;

    public Subnet(InetAddress inetAddress, int i) {
        if (inetAddress != null) {
            boolean z = inetAddress instanceof Inet4Address;
            if (!z && !(inetAddress instanceof Inet6Address)) {
                throw new IllegalArgumentException("Only IPv4 and IPV6 supported");
            } else if (z) {
                if (i < 0 || i > 32) {
                    throw new IllegalArgumentException("Mask has to be an integer between 0 and 32 for an IPV4 address");
                }
                this.subnet = inetAddress;
                this.subnetInt = toInt(inetAddress);
                this.suffix = i;
                this.subnetMask = Integer.MIN_VALUE >> (i - 1);
            } else if (i < 0 || i > 128) {
                throw new IllegalArgumentException("Mask has to be an integer between 0 and 128 for an IPV6 address");
            } else {
                this.subnet = inetAddress;
                this.subnetLong = toLong(inetAddress);
                this.suffix = i;
                this.subnetMask = IP_MASK_V6 >> (i - 1);
            }
        } else {
            throw new IllegalArgumentException("Subnet address can not be null");
        }
    }

    private int toInt(InetAddress inetAddress) {
        int i = 0;
        for (byte b : inetAddress.getAddress()) {
            i = (i << 8) | (b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        }
        return i;
    }

    private long toLong(InetAddress inetAddress) {
        long j = 0;
        for (byte b : inetAddress.getAddress()) {
            j = (j << 8) | (b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        }
        return j;
    }

    private long toSubnet(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return toInt(inetAddress) & ((int) this.subnetMask);
        }
        return toLong(inetAddress) & this.subnetMask;
    }

    public boolean inSubnet(InetAddress inetAddress) {
        if (inetAddress.isAnyLocalAddress()) {
            return true;
        }
        return inetAddress instanceof Inet4Address ? ((int) toSubnet(inetAddress)) == this.subnetInt : toSubnet(inetAddress) == this.subnetLong;
    }

    public String toString() {
        return this.subnet.getHostAddress() + "/" + this.suffix;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subnet)) {
            return false;
        }
        Subnet subnet = (Subnet) obj;
        return subnet.subnetInt == this.subnetInt && subnet.suffix == this.suffix;
    }
}
