package org.fourthline.cling.android;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.logging.Logger;
import org.fourthline.cling.transport.impl.NetworkAddressFactoryImpl;
import org.fourthline.cling.transport.spi.InitializationException;

public class AndroidNetworkAddressFactory extends NetworkAddressFactoryImpl {
    private static final Logger log = Logger.getLogger(AndroidUpnpServiceConfiguration.class.getName());

    protected boolean requiresNetworkInterface() {
        return false;
    }

    public AndroidNetworkAddressFactory(int i) {
        super(i);
    }

    protected boolean isUsableAddress(java.net.NetworkInterface r7, java.net.InetAddress r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "hostName";
        r7 = super.isUsableAddress(r7, r8);
        if (r7 == 0) goto L_0x0056;
    L_0x0008:
        r1 = r8.getHostAddress();
        r2 = 1;
        r3 = 0;
        r4 = java.net.InetAddress.class;	 Catch:{ NoSuchFieldException -> 0x0028 }
        r5 = "holder";	 Catch:{ NoSuchFieldException -> 0x0028 }
        r4 = r4.getDeclaredField(r5);	 Catch:{ NoSuchFieldException -> 0x0028 }
        r4.setAccessible(r2);	 Catch:{ NoSuchFieldException -> 0x0028 }
        r4 = r4.get(r8);	 Catch:{ NoSuchFieldException -> 0x0028 }
        r5 = r4.getClass();	 Catch:{ NoSuchFieldException -> 0x0028 }
        r0 = r5.getDeclaredField(r0);	 Catch:{ NoSuchFieldException -> 0x0028 }
        goto L_0x002f;
    L_0x0026:
        r7 = move-exception;
        goto L_0x003d;
    L_0x0028:
        r4 = java.net.InetAddress.class;	 Catch:{ Exception -> 0x0026 }
        r0 = r4.getDeclaredField(r0);	 Catch:{ Exception -> 0x0026 }
        r4 = r8;	 Catch:{ Exception -> 0x0026 }
    L_0x002f:
        if (r0 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x0026 }
    L_0x0031:
        if (r4 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x0026 }
    L_0x0033:
        if (r1 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x0026 }
    L_0x0035:
        r0.setAccessible(r2);	 Catch:{ Exception -> 0x0026 }
        r0.set(r4, r1);	 Catch:{ Exception -> 0x0026 }
        goto L_0x0056;
    L_0x003c:
        return r3;
    L_0x003d:
        r0 = log;
        r1 = java.util.logging.Level.SEVERE;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "Failed injecting hostName to work around Android InetAddress DNS bug: ";
        r2.append(r4);
        r2.append(r8);
        r8 = r2.toString();
        r0.log(r1, r8, r7);
        return r3;
    L_0x0056:
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.android.AndroidNetworkAddressFactory.isUsableAddress(java.net.NetworkInterface, java.net.InetAddress):boolean");
    }

    public InetAddress getLocalAddress(NetworkInterface networkInterface, boolean z, InetAddress inetAddress) {
        for (InetAddress inetAddress2 : getInetAddresses(networkInterface)) {
            if (z && (inetAddress2 instanceof Inet6Address)) {
                return inetAddress2;
            }
            if (!z && (inetAddress2 instanceof Inet4Address)) {
                return inetAddress2;
            }
        }
        inetAddress = new StringBuilder();
        inetAddress.append("Can't find any IPv4 or IPv6 address on interface: ");
        inetAddress.append(networkInterface.getDisplayName());
        throw new IllegalStateException(inetAddress.toString());
    }

    protected void discoverNetworkInterfaces() throws InitializationException {
        try {
            super.discoverNetworkInterfaces();
        } catch (Exception e) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception while enumerating network interfaces, trying once more: ");
            stringBuilder.append(e);
            logger.warning(stringBuilder.toString());
            super.discoverNetworkInterfaces();
        }
    }
}
