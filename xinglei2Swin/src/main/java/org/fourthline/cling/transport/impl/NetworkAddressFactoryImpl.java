package org.fourthline.cling.transport.impl;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.Constants;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.NetworkAddressFactory;
import org.fourthline.cling.transport.spi.NoNetworkException;
import org.seamless.util.Iterators.Synchronized;

public class NetworkAddressFactoryImpl implements NetworkAddressFactory {
    public static final int DEFAULT_TCP_HTTP_LISTEN_PORT = 0;
    private static Logger log = Logger.getLogger(NetworkAddressFactoryImpl.class.getName());
    protected final List<InetAddress> bindAddresses;
    protected final List<NetworkInterface> networkInterfaces;
    protected int streamListenPort;
    protected final Set<String> useAddresses;
    protected final Set<String> useInterfaces;

    public int getMulticastPort() {
        return 1900;
    }

    protected boolean requiresNetworkInterface() {
        return true;
    }

    public NetworkAddressFactoryImpl() throws InitializationException {
        this(0);
    }

    public NetworkAddressFactoryImpl(int i) throws InitializationException {
        this.useInterfaces = new HashSet();
        this.useAddresses = new HashSet();
        this.networkInterfaces = new ArrayList();
        this.bindAddresses = new ArrayList();
        System.setProperty("java.net.preferIPv4Stack", "true");
        String property = System.getProperty(NetworkAddressFactory.SYSTEM_PROPERTY_NET_IFACES);
        String str = ",";
        if (property != null) {
            this.useInterfaces.addAll(Arrays.asList(property.split(str)));
        }
        property = System.getProperty(NetworkAddressFactory.SYSTEM_PROPERTY_NET_ADDRESSES);
        if (property != null) {
            this.useAddresses.addAll(Arrays.asList(property.split(str)));
        }
        discoverNetworkInterfaces();
        discoverBindAddresses();
        if (this.networkInterfaces.size() == 0 || this.bindAddresses.size() == 0) {
            log.warning("No usable network interface or addresses found");
            if (requiresNetworkInterface()) {
                throw new NoNetworkException("Could not discover any usable network interfaces and/or addresses");
            }
        }
        this.streamListenPort = i;
    }

    public void logInterfaceInformation() {
        synchronized (this.networkInterfaces) {
            if (this.networkInterfaces.isEmpty()) {
                log.info("No network interface to display!");
                return;
            }
            for (NetworkInterface logInterfaceInformation : this.networkInterfaces) {
                try {
                    logInterfaceInformation(logInterfaceInformation);
                } catch (Throwable e) {
                    log.log(Level.WARNING, "Exception while logging network interface information", e);
                }
            }
        }
    }

    public InetAddress getMulticastGroup() {
        try {
            return InetAddress.getByName(Constants.IPV4_UPNP_MULTICAST_GROUP);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public int getStreamListenPort() {
        return this.streamListenPort;
    }

    public Iterator<NetworkInterface> getNetworkInterfaces() {
        return new Synchronized<NetworkInterface>(this.networkInterfaces) {
            protected void synchronizedRemove(int i) {
                synchronized (NetworkAddressFactoryImpl.this.networkInterfaces) {
                    NetworkAddressFactoryImpl.this.networkInterfaces.remove(i);
                }
            }
        };
    }

    public Iterator<InetAddress> getBindAddresses() {
        return new Synchronized<InetAddress>(this.bindAddresses) {
            protected void synchronizedRemove(int i) {
                synchronized (NetworkAddressFactoryImpl.this.bindAddresses) {
                    NetworkAddressFactoryImpl.this.bindAddresses.remove(i);
                }
            }
        };
    }

    public boolean hasUsableNetwork() {
        return this.networkInterfaces.size() > 0 && this.bindAddresses.size() > 0;
    }

    public byte[] getHardwareAddress(InetAddress inetAddress) {
        byte[] bArr = null;
        try {
            NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(inetAddress);
            if (byInetAddress != null) {
                bArr = byInetAddress.getHardwareAddress();
            }
            return bArr;
        } catch (Throwable th) {
            Logger logger = log;
            Level level = Level.WARNING;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot get hardware address for: ");
            stringBuilder.append(inetAddress);
            logger.log(level, stringBuilder.toString(), th);
            return null;
        }
    }

    public InetAddress getBroadcastAddress(InetAddress inetAddress) {
        synchronized (this.networkInterfaces) {
            for (NetworkInterface interfaceAddresses : this.networkInterfaces) {
                for (InterfaceAddress interfaceAddress : getInterfaceAddresses(interfaceAddresses)) {
                    if (interfaceAddress != null && interfaceAddress.getAddress().equals(inetAddress)) {
                        inetAddress = interfaceAddress.getBroadcast();
                        return inetAddress;
                    }
                }
            }
            return null;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Short getAddressNetworkPrefixLength(java.net.InetAddress r7) {
        /*
        r6 = this;
        r0 = r6.networkInterfaces;
        monitor-enter(r0);
        r1 = r6.networkInterfaces;	 Catch:{ all -> 0x004a }
        r1 = r1.iterator();	 Catch:{ all -> 0x004a }
    L_0x0009:
        r2 = r1.hasNext();	 Catch:{ all -> 0x004a }
        r3 = 0;
        if (r2 == 0) goto L_0x0048;
    L_0x0010:
        r2 = r1.next();	 Catch:{ all -> 0x004a }
        r2 = (java.net.NetworkInterface) r2;	 Catch:{ all -> 0x004a }
        r2 = r6.getInterfaceAddresses(r2);	 Catch:{ all -> 0x004a }
        r2 = r2.iterator();	 Catch:{ all -> 0x004a }
    L_0x001e:
        r4 = r2.hasNext();	 Catch:{ all -> 0x004a }
        if (r4 == 0) goto L_0x0009;
    L_0x0024:
        r4 = r2.next();	 Catch:{ all -> 0x004a }
        r4 = (java.net.InterfaceAddress) r4;	 Catch:{ all -> 0x004a }
        if (r4 == 0) goto L_0x001e;
    L_0x002c:
        r5 = r4.getAddress();	 Catch:{ all -> 0x004a }
        r5 = r5.equals(r7);	 Catch:{ all -> 0x004a }
        if (r5 == 0) goto L_0x001e;
    L_0x0036:
        r7 = r4.getNetworkPrefixLength();	 Catch:{ all -> 0x004a }
        if (r7 <= 0) goto L_0x0046;
    L_0x003c:
        r1 = 32;
        if (r7 >= r1) goto L_0x0046;
    L_0x0040:
        r7 = java.lang.Short.valueOf(r7);	 Catch:{ all -> 0x004a }
        monitor-exit(r0);	 Catch:{ all -> 0x004a }
        return r7;
    L_0x0046:
        monitor-exit(r0);	 Catch:{ all -> 0x004a }
        return r3;
    L_0x0048:
        monitor-exit(r0);	 Catch:{ all -> 0x004a }
        return r3;
    L_0x004a:
        r7 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x004a }
        goto L_0x004e;
    L_0x004d:
        throw r7;
    L_0x004e:
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.NetworkAddressFactoryImpl.getAddressNetworkPrefixLength(java.net.InetAddress):java.lang.Short");
    }

    public InetAddress getLocalAddress(NetworkInterface networkInterface, boolean z, InetAddress inetAddress) {
        InetAddress bindAddressInSubnetOf = getBindAddressInSubnetOf(inetAddress);
        if (bindAddressInSubnetOf != null) {
            return bindAddressInSubnetOf;
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Could not find local bind address in same subnet as: ");
        stringBuilder.append(inetAddress.getHostAddress());
        logger.finer(stringBuilder.toString());
        for (InetAddress bindAddressInSubnetOf2 : getInetAddresses(networkInterface)) {
            if (z && (bindAddressInSubnetOf2 instanceof Inet6Address)) {
                return bindAddressInSubnetOf2;
            }
            if (!z && (bindAddressInSubnetOf2 instanceof Inet4Address)) {
                return bindAddressInSubnetOf2;
            }
        }
        inetAddress = new StringBuilder();
        inetAddress.append("Can't find any IPv4 or IPv6 address on interface: ");
        inetAddress.append(networkInterface.getDisplayName());
        throw new IllegalStateException(inetAddress.toString());
    }

    protected List<InterfaceAddress> getInterfaceAddresses(NetworkInterface networkInterface) {
        return networkInterface.getInterfaceAddresses();
    }

    protected List<InetAddress> getInetAddresses(NetworkInterface networkInterface) {
        return Collections.list(networkInterface.getInetAddresses());
    }

    protected InetAddress getBindAddressInSubnetOf(InetAddress inetAddress) {
        synchronized (this.networkInterfaces) {
            for (NetworkInterface interfaceAddresses : this.networkInterfaces) {
                for (InterfaceAddress interfaceAddress : getInterfaceAddresses(interfaceAddresses)) {
                    synchronized (this.bindAddresses) {
                        if (interfaceAddress != null) {
                            if (this.bindAddresses.contains(interfaceAddress.getAddress())) {
                                if (isInSubnet(inetAddress.getAddress(), interfaceAddress.getAddress().getAddress(), interfaceAddress.getNetworkPrefixLength())) {
                                    inetAddress = interfaceAddress.getAddress();
                                    return inetAddress;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    protected boolean isInSubnet(byte[] bArr, byte[] bArr2, short s) {
        boolean z = false;
        if (bArr.length != bArr2.length || s / 8 > bArr.length) {
            return false;
        }
        int i = 0;
        while (s >= (short) 8 && i < bArr.length) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
            s = (short) (s - 8);
        }
        if (i == bArr.length) {
            return true;
        }
        s = (byte) ((((short) 1 << (8 - s)) - (short) 1) ^ -1);
        if ((bArr[i] & s) == (bArr2[i] & s)) {
            z = true;
        }
        return z;
    }

    protected void discoverNetworkInterfaces() throws InitializationException {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Analyzing network interface: ");
                stringBuilder.append(networkInterface.getDisplayName());
                logger.finer(stringBuilder.toString());
                if (isUsableNetworkInterface(networkInterface)) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Discovered usable network interface: ");
                    stringBuilder.append(networkInterface.getDisplayName());
                    logger.fine(stringBuilder.toString());
                    synchronized (this.networkInterfaces) {
                        this.networkInterfaces.add(networkInterface);
                    }
                } else {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring non-usable network interface: ");
                    stringBuilder.append(networkInterface.getDisplayName());
                    logger.finer(stringBuilder.toString());
                }
            }
        } catch (Throwable e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not not analyze local network interfaces: ");
            stringBuilder2.append(e);
            throw new InitializationException(stringBuilder2.toString(), e);
        }
    }

    protected boolean isUsableNetworkInterface(NetworkInterface networkInterface) throws Exception {
        Logger logger;
        StringBuilder stringBuilder;
        if (!networkInterface.isUp()) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping network interface (down): ");
            stringBuilder.append(networkInterface.getDisplayName());
            logger.finer(stringBuilder.toString());
            return false;
        } else if (getInetAddresses(networkInterface).size() == 0) {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping network interface without bound IP addresses: ");
            stringBuilder.append(networkInterface.getDisplayName());
            logger.finer(stringBuilder.toString());
            return false;
        } else {
            CharSequence charSequence = "vmnet";
            if (!networkInterface.getName().toLowerCase(Locale.ROOT).startsWith(charSequence)) {
                if (networkInterface.getDisplayName() == null || !networkInterface.getDisplayName().toLowerCase(Locale.ROOT).contains(charSequence)) {
                    if (networkInterface.getName().toLowerCase(Locale.ROOT).startsWith("vnic")) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping network interface (Parallels): ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    } else if (networkInterface.getName().toLowerCase(Locale.ROOT).startsWith("vboxnet")) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping network interface (Virtual Box): ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    } else if (networkInterface.getName().toLowerCase(Locale.ROOT).contains("virtual")) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping network interface (named '*virtual*'): ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    } else if (networkInterface.getName().toLowerCase(Locale.ROOT).startsWith("ppp")) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping network interface (PPP): ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    } else if (networkInterface.isLoopback()) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping network interface (ignoring loopback): ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    } else if (this.useInterfaces.size() <= 0 || this.useInterfaces.contains(networkInterface.getName())) {
                        if (!networkInterface.supportsMulticast()) {
                            logger = log;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Network interface may not be multicast capable: ");
                            stringBuilder2.append(networkInterface.getDisplayName());
                            logger.warning(stringBuilder2.toString());
                        }
                        return true;
                    } else {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Skipping unwanted network interface (-Dorg.fourthline.cling.network.useInterfaces): ");
                        stringBuilder.append(networkInterface.getName());
                        logger.finer(stringBuilder.toString());
                        return false;
                    }
                }
            }
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping network interface (VMWare): ");
            stringBuilder.append(networkInterface.getDisplayName());
            logger.finer(stringBuilder.toString());
            return false;
        }
    }

    protected void discoverBindAddresses() throws InitializationException {
        try {
            synchronized (this.networkInterfaces) {
                Iterator it = this.networkInterfaces.iterator();
                while (it.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    Logger logger = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Discovering addresses of interface: ");
                    stringBuilder.append(networkInterface.getDisplayName());
                    logger.finer(stringBuilder.toString());
                    int i = 0;
                    for (InetAddress inetAddress : getInetAddresses(networkInterface)) {
                        if (inetAddress == null) {
                            Logger logger2 = log;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Network has a null address: ");
                            stringBuilder2.append(networkInterface.getDisplayName());
                            logger2.warning(stringBuilder2.toString());
                        } else if (isUsableAddress(networkInterface, inetAddress)) {
                            r6 = log;
                            r7 = new StringBuilder();
                            r7.append("Discovered usable network interface address: ");
                            r7.append(inetAddress.getHostAddress());
                            r6.fine(r7.toString());
                            i++;
                            synchronized (this.bindAddresses) {
                                this.bindAddresses.add(inetAddress);
                            }
                        } else {
                            r6 = log;
                            r7 = new StringBuilder();
                            r7.append("Ignoring non-usable network interface address: ");
                            r7.append(inetAddress.getHostAddress());
                            r6.finer(r7.toString());
                        }
                    }
                    if (i == 0) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Network interface has no usable addresses, removing: ");
                        stringBuilder.append(networkInterface.getDisplayName());
                        logger.finer(stringBuilder.toString());
                        it.remove();
                    }
                }
            }
        } catch (Throwable e) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Could not not analyze local network interfaces: ");
            stringBuilder3.append(e);
            throw new InitializationException(stringBuilder3.toString(), e);
        }
    }

    protected boolean isUsableAddress(NetworkInterface networkInterface, InetAddress inetAddress) {
        StringBuilder stringBuilder;
        if ((inetAddress instanceof Inet4Address) == null) {
            networkInterface = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping unsupported non-IPv4 address: ");
            stringBuilder.append(inetAddress);
            networkInterface.finer(stringBuilder.toString());
            return false;
        } else if (inetAddress.isLoopbackAddress() != null) {
            networkInterface = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping loopback address: ");
            stringBuilder.append(inetAddress);
            networkInterface.finer(stringBuilder.toString());
            return false;
        } else if (this.useAddresses.size() <= null || this.useAddresses.contains(inetAddress.getHostAddress()) != null) {
            return true;
        } else {
            networkInterface = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping unwanted address: ");
            stringBuilder.append(inetAddress);
            networkInterface.finer(stringBuilder.toString());
            return false;
        }
    }

    protected void logInterfaceInformation(NetworkInterface networkInterface) throws SocketException {
        log.info("---------------------------------------------------------------------------------");
        log.info(String.format("Interface display name: %s", new Object[]{networkInterface.getDisplayName()}));
        if (networkInterface.getParent() != null) {
            log.info(String.format("Parent Info: %s", new Object[]{networkInterface.getParent()}));
        }
        log.info(String.format("Name: %s", new Object[]{networkInterface.getName()}));
        Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
        while (it.hasNext()) {
            InetAddress inetAddress = (InetAddress) it.next();
            log.info(String.format("InetAddress: %s", new Object[]{inetAddress}));
        }
        for (InterfaceAddress interfaceAddress : networkInterface.getInterfaceAddresses()) {
            if (interfaceAddress == null) {
                log.warning("Skipping null InterfaceAddress!");
            } else {
                log.info(" Interface Address");
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("  Address: ");
                stringBuilder.append(interfaceAddress.getAddress());
                logger.info(stringBuilder.toString());
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("  Broadcast: ");
                stringBuilder.append(interfaceAddress.getBroadcast());
                logger.info(stringBuilder.toString());
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("  Prefix length: ");
                stringBuilder.append(interfaceAddress.getNetworkPrefixLength());
                logger.info(stringBuilder.toString());
            }
        }
        it = Collections.list(networkInterface.getSubInterfaces()).iterator();
        while (it.hasNext()) {
            if (((NetworkInterface) it.next()) == null) {
                log.warning("Skipping null NetworkInterface sub-interface");
            } else {
                log.info(String.format("\tSub Interface Display name: %s", new Object[]{r2.getDisplayName()}));
                log.info(String.format("\tSub Interface Name: %s", new Object[]{r2.getName()}));
            }
        }
        log.info(String.format("Up? %s", new Object[]{Boolean.valueOf(networkInterface.isUp())}));
        log.info(String.format("Loopback? %s", new Object[]{Boolean.valueOf(networkInterface.isLoopback())}));
        log.info(String.format("PointToPoint? %s", new Object[]{Boolean.valueOf(networkInterface.isPointToPoint())}));
        log.info(String.format("Supports multicast? %s", new Object[]{Boolean.valueOf(networkInterface.supportsMulticast())}));
        log.info(String.format("Virtual? %s", new Object[]{Boolean.valueOf(networkInterface.isVirtual())}));
        log.info(String.format("Hardware address: %s", new Object[]{Arrays.toString(networkInterface.getHardwareAddress())}));
        log.info(String.format("MTU: %s", new Object[]{Integer.valueOf(networkInterface.getMTU())}));
    }
}
