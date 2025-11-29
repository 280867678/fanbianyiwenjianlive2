package org.fourthline.cling.transport.impl;

import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.logging.Logger;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.spi.DatagramProcessor;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.MulticastReceiver;
import org.fourthline.cling.transport.spi.NetworkAddressFactory;

public class MulticastReceiverImpl implements MulticastReceiver<MulticastReceiverConfigurationImpl> {
    private static Logger log = Logger.getLogger(MulticastReceiver.class.getName());
    protected final MulticastReceiverConfigurationImpl configuration;
    protected DatagramProcessor datagramProcessor;
    protected InetSocketAddress multicastAddress;
    protected NetworkInterface multicastInterface;
    protected NetworkAddressFactory networkAddressFactory;
    protected Router router;
    protected MulticastSocket socket;

    public MulticastReceiverImpl(MulticastReceiverConfigurationImpl multicastReceiverConfigurationImpl) {
        this.configuration = multicastReceiverConfigurationImpl;
    }

    public MulticastReceiverConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    public synchronized void init(NetworkInterface networkInterface, Router router, NetworkAddressFactory networkAddressFactory, DatagramProcessor datagramProcessor) throws InitializationException {
        this.router = router;
        this.networkAddressFactory = networkAddressFactory;
        this.datagramProcessor = datagramProcessor;
        this.multicastInterface = networkInterface;
        try {
            networkInterface = log;
            router = new StringBuilder();
            router.append("Creating wildcard socket (for receiving multicast datagrams) on port: ");
            router.append(this.configuration.getPort());
            networkInterface.info(router.toString());
            this.multicastAddress = new InetSocketAddress(this.configuration.getGroup(), this.configuration.getPort());
            this.socket = new MulticastSocket(this.configuration.getPort());
            this.socket.setReuseAddress(true);
            this.socket.setReceiveBufferSize(32768);
            networkInterface = log;
            router = new StringBuilder();
            router.append("Joining multicast group: ");
            router.append(this.multicastAddress);
            router.append(" on network interface: ");
            router.append(this.multicastInterface.getDisplayName());
            networkInterface.info(router.toString());
            this.socket.joinGroup(this.multicastAddress, this.multicastInterface);
        } catch (NetworkInterface networkInterface2) {
            networkAddressFactory = new StringBuilder();
            networkAddressFactory.append("Could not initialize ");
            networkAddressFactory.append(getClass().getSimpleName());
            networkAddressFactory.append(": ");
            networkAddressFactory.append(networkInterface2);
            throw new InitializationException(networkAddressFactory.toString());
        }
    }

    public synchronized void stop() {
        if (!(this.socket == null || this.socket.isClosed())) {
            try {
                log.fine("Leaving multicast group");
                this.socket.leaveGroup(this.multicastAddress, this.multicastInterface);
            } catch (Exception e) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Could not leave multicast group: ");
                stringBuilder.append(e);
                logger.fine(stringBuilder.toString());
            }
            this.socket.close();
        }
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Entering blocking receiving loop, listening for UDP datagrams on: ";
        r1.append(r2);
        r2 = r5.socket;
        r2 = r2.getLocalAddress();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
    L_0x001c:
        r0 = r5.getConfiguration();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = r0.getMaxDatagramBytes();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = new byte[r0];	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r1 = new java.net.DatagramPacket;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2 = r0.length;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r1.<init>(r0, r2);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = r5.socket;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0.receive(r1);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = r5.networkAddressFactory;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2 = r5.multicastInterface;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = r5.multicastAddress;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = r3.getAddress();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = r3 instanceof java.net.Inet6Address;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r1.getAddress();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = r0.getLocalAddress(r2, r3, r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2 = log;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = new java.lang.StringBuilder;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.<init>();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = "UDP datagram received from: ";	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r1.getAddress();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r4.getHostAddress();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = ":";	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r1.getPort();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = " on local interface: ";	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r5.multicastInterface;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r4.getDisplayName();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = " and address: ";	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r4 = r0.getHostAddress();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3.append(r4);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = r3.toString();	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2.fine(r3);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2 = r5.router;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r3 = r5.datagramProcessor;	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r0 = r3.read(r0, r1);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        r2.received(r0);	 Catch:{ SocketException -> 0x00b9, UnsupportedDataException -> 0x009c, Exception -> 0x0095 }
        goto L_0x001c;
    L_0x0095:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        throw r1;
    L_0x009c:
        r0 = move-exception;
        r1 = log;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Could not read datagram: ";
        r2.append(r3);
        r0 = r0.getMessage();
        r2.append(r0);
        r0 = r2.toString();
        r1.info(r0);
        goto L_0x001c;
    L_0x00b9:
        r0 = log;
        r1 = "Socket closed";
        r0.fine(r1);
        r0 = r5.socket;	 Catch:{ Exception -> 0x00d5 }
        r0 = r0.isClosed();	 Catch:{ Exception -> 0x00d5 }
        if (r0 != 0) goto L_0x00d4;	 Catch:{ Exception -> 0x00d5 }
    L_0x00c8:
        r0 = log;	 Catch:{ Exception -> 0x00d5 }
        r1 = "Closing multicast socket";	 Catch:{ Exception -> 0x00d5 }
        r0.fine(r1);	 Catch:{ Exception -> 0x00d5 }
        r0 = r5.socket;	 Catch:{ Exception -> 0x00d5 }
        r0.close();	 Catch:{ Exception -> 0x00d5 }
    L_0x00d4:
        return;
    L_0x00d5:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        goto L_0x00dd;
    L_0x00dc:
        throw r1;
    L_0x00dd:
        goto L_0x00dc;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.MulticastReceiverImpl.run():void");
    }
}
