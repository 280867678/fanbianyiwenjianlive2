package org.fourthline.cling.transport.impl;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.OutgoingDatagramMessage;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.spi.DatagramIO;
import org.fourthline.cling.transport.spi.DatagramProcessor;
import org.fourthline.cling.transport.spi.InitializationException;

public class DatagramIOImpl implements DatagramIO<DatagramIOConfigurationImpl> {
    private static Logger log = Logger.getLogger(DatagramIO.class.getName());
    protected final DatagramIOConfigurationImpl configuration;
    protected DatagramProcessor datagramProcessor;
    protected InetSocketAddress localAddress;
    protected Router router;
    protected MulticastSocket socket;

    public DatagramIOImpl(DatagramIOConfigurationImpl datagramIOConfigurationImpl) {
        this.configuration = datagramIOConfigurationImpl;
    }

    public DatagramIOConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    public synchronized void init(InetAddress inetAddress, Router router, DatagramProcessor datagramProcessor) throws InitializationException {
        this.router = router;
        this.datagramProcessor = datagramProcessor;
        try {
            router = log;
            datagramProcessor = new StringBuilder();
            datagramProcessor.append("Creating bound socket (for datagram input/output) on: ");
            datagramProcessor.append(inetAddress);
            router.info(datagramProcessor.toString());
            this.localAddress = new InetSocketAddress(inetAddress, null);
            this.socket = new MulticastSocket(this.localAddress);
            this.socket.setTimeToLive(this.configuration.getTimeToLive());
            this.socket.setReceiveBufferSize(262144);
        } catch (InetAddress inetAddress2) {
            datagramProcessor = new StringBuilder();
            datagramProcessor.append("Could not initialize ");
            datagramProcessor.append(getClass().getSimpleName());
            datagramProcessor.append(": ");
            datagramProcessor.append(inetAddress2);
            throw new InitializationException(datagramProcessor.toString());
        }
    }

    public synchronized void stop() {
        if (!(this.socket == null || this.socket.isClosed())) {
            this.socket.close();
        }
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Entering blocking receiving loop, listening for UDP datagrams on: ";
        r1.append(r2);
        r2 = r4.socket;
        r2 = r2.getLocalAddress();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
    L_0x001c:
        r0 = r4.getConfiguration();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0 = r0.getMaxDatagramBytes();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0 = new byte[r0];	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r1 = new java.net.DatagramPacket;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2 = r0.length;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r1.<init>(r0, r2);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0 = r4.socket;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0.receive(r1);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0 = log;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2 = new java.lang.StringBuilder;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.<init>();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = "UDP datagram received from: ";	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r1.getAddress();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r3.getHostAddress();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = ":";	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r1.getPort();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = " on: ";	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r4.localAddress;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2.append(r3);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2 = r2.toString();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0.fine(r2);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0 = r4.router;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r2 = r4.datagramProcessor;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r4.localAddress;	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r3 = r3.getAddress();	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r1 = r2.read(r3, r1);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        r0.received(r1);	 Catch:{ SocketException -> 0x009a, UnsupportedDataException -> 0x007e, Exception -> 0x0077 }
        goto L_0x001c;
    L_0x0077:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        throw r1;
    L_0x007e:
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
    L_0x009a:
        r0 = log;
        r1 = "Socket closed";
        r0.fine(r1);
        r0 = r4.socket;	 Catch:{ Exception -> 0x00b6 }
        r0 = r0.isClosed();	 Catch:{ Exception -> 0x00b6 }
        if (r0 != 0) goto L_0x00b5;	 Catch:{ Exception -> 0x00b6 }
    L_0x00a9:
        r0 = log;	 Catch:{ Exception -> 0x00b6 }
        r1 = "Closing unicast socket";	 Catch:{ Exception -> 0x00b6 }
        r0.fine(r1);	 Catch:{ Exception -> 0x00b6 }
        r0 = r4.socket;	 Catch:{ Exception -> 0x00b6 }
        r0.close();	 Catch:{ Exception -> 0x00b6 }
    L_0x00b5:
        return;
    L_0x00b6:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        goto L_0x00be;
    L_0x00bd:
        throw r1;
    L_0x00be:
        goto L_0x00bd;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.DatagramIOImpl.run():void");
    }

    public synchronized void send(OutgoingDatagramMessage outgoingDatagramMessage) {
        if (log.isLoggable(Level.FINE)) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Sending message from address: ");
            stringBuilder.append(this.localAddress);
            logger.fine(stringBuilder.toString());
        }
        DatagramPacket write = this.datagramProcessor.write(outgoingDatagramMessage);
        if (log.isLoggable(Level.FINE)) {
            Logger logger2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Sending UDP datagram packet to: ");
            stringBuilder2.append(outgoingDatagramMessage.getDestinationAddress());
            stringBuilder2.append(":");
            stringBuilder2.append(outgoingDatagramMessage.getDestinationPort());
            logger2.fine(stringBuilder2.toString());
        }
        send(write);
    }

    public synchronized void send(java.net.DatagramPacket r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = log;	 Catch:{ all -> 0x006d }
        r1 = java.util.logging.Level.FINE;	 Catch:{ all -> 0x006d }
        r0 = r0.isLoggable(r1);	 Catch:{ all -> 0x006d }
        if (r0 == 0) goto L_0x0023;	 Catch:{ all -> 0x006d }
    L_0x000b:
        r0 = log;	 Catch:{ all -> 0x006d }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006d }
        r1.<init>();	 Catch:{ all -> 0x006d }
        r2 = "Sending message from address: ";	 Catch:{ all -> 0x006d }
        r1.append(r2);	 Catch:{ all -> 0x006d }
        r2 = r5.localAddress;	 Catch:{ all -> 0x006d }
        r1.append(r2);	 Catch:{ all -> 0x006d }
        r1 = r1.toString();	 Catch:{ all -> 0x006d }
        r0.fine(r1);	 Catch:{ all -> 0x006d }
    L_0x0023:
        r0 = r5.socket;	 Catch:{ SocketException -> 0x0051, RuntimeException -> 0x004f, Exception -> 0x0029 }
        r0.send(r6);	 Catch:{ SocketException -> 0x0051, RuntimeException -> 0x004f, Exception -> 0x0029 }
        goto L_0x006b;
    L_0x0029:
        r0 = move-exception;
        r1 = log;	 Catch:{ all -> 0x006d }
        r2 = java.util.logging.Level.SEVERE;	 Catch:{ all -> 0x006d }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006d }
        r3.<init>();	 Catch:{ all -> 0x006d }
        r4 = "Exception sending datagram to: ";	 Catch:{ all -> 0x006d }
        r3.append(r4);	 Catch:{ all -> 0x006d }
        r6 = r6.getAddress();	 Catch:{ all -> 0x006d }
        r3.append(r6);	 Catch:{ all -> 0x006d }
        r6 = ": ";	 Catch:{ all -> 0x006d }
        r3.append(r6);	 Catch:{ all -> 0x006d }
        r3.append(r0);	 Catch:{ all -> 0x006d }
        r6 = r3.toString();	 Catch:{ all -> 0x006d }
        r1.log(r2, r6, r0);	 Catch:{ all -> 0x006d }
        goto L_0x006b;	 Catch:{ all -> 0x006d }
    L_0x004f:
        r6 = move-exception;	 Catch:{ all -> 0x006d }
        throw r6;	 Catch:{ all -> 0x006d }
    L_0x0051:
        r0 = log;	 Catch:{ all -> 0x006d }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006d }
        r1.<init>();	 Catch:{ all -> 0x006d }
        r2 = "Socket closed, aborting datagram send to: ";	 Catch:{ all -> 0x006d }
        r1.append(r2);	 Catch:{ all -> 0x006d }
        r6 = r6.getAddress();	 Catch:{ all -> 0x006d }
        r1.append(r6);	 Catch:{ all -> 0x006d }
        r6 = r1.toString();	 Catch:{ all -> 0x006d }
        r0.fine(r6);	 Catch:{ all -> 0x006d }
    L_0x006b:
        monitor-exit(r5);
        return;
    L_0x006d:
        r6 = move-exception;
        monitor-exit(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.DatagramIOImpl.send(java.net.DatagramPacket):void");
    }
}
