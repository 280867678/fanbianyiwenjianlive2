package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;

public final class UdpDataSource implements DataSource {
    public static final int DEAFULT_SOCKET_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
    private InetAddress address;
    private final TransferListener<? super UdpDataSource> listener;
    private MulticastSocket multicastSocket;
    private boolean opened;
    private final DatagramPacket packet;
    private final byte[] packetBuffer;
    private int packetRemaining;
    private DatagramSocket socket;
    private InetSocketAddress socketAddress;
    private final int socketTimeoutMillis;
    private Uri uri;

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener) {
        this(transferListener, 2000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener, int i) {
        this(transferListener, i, 8000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener, int i, int i2) {
        this.listener = transferListener;
        this.socketTimeoutMillis = i2;
        this.packetBuffer = new byte[i];
        this.packet = new DatagramPacket(this.packetBuffer, 0, i);
    }

    public long open(DataSpec dataSpec) throws UdpDataSource$UdpDataSourceException {
        this.uri = dataSpec.uri;
        String host = this.uri.getHost();
        int port = this.uri.getPort();
        try {
            this.address = InetAddress.getByName(host);
            this.socketAddress = new InetSocketAddress(this.address, port);
            if (this.address.isMulticastAddress()) {
                this.multicastSocket = new MulticastSocket(this.socketAddress);
                this.multicastSocket.joinGroup(this.address);
                this.socket = this.multicastSocket;
            } else {
                this.socket = new DatagramSocket(this.socketAddress);
            }
            try {
                this.socket.setSoTimeout(this.socketTimeoutMillis);
                this.opened = true;
                TransferListener transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferStart(this, dataSpec);
                }
                return -1;
            } catch (DataSpec dataSpec2) {
                throw new UdpDataSource$UdpDataSourceException(dataSpec2);
            }
        } catch (DataSpec dataSpec22) {
            throw new UdpDataSource$UdpDataSourceException(dataSpec22);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws UdpDataSource$UdpDataSourceException {
        if (i2 == 0) {
            return null;
        }
        if (this.packetRemaining == 0) {
            try {
                this.socket.receive(this.packet);
                this.packetRemaining = this.packet.getLength();
                TransferListener transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onBytesTransferred(this, this.packetRemaining);
                }
            } catch (byte[] bArr2) {
                throw new UdpDataSource$UdpDataSourceException(bArr2);
            }
        }
        int length = this.packet.getLength();
        int i3 = this.packetRemaining;
        length -= i3;
        i2 = Math.min(i3, i2);
        System.arraycopy(this.packetBuffer, length, bArr2, i, i2);
        this.packetRemaining -= i2;
        return i2;
    }

    public Uri getUri() {
        return this.uri;
    }

    public void close() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r3.uri = r0;
        r1 = r3.multicastSocket;
        if (r1 == 0) goto L_0x000e;
    L_0x0007:
        r2 = r3.address;	 Catch:{ IOException -> 0x000c }
        r1.leaveGroup(r2);	 Catch:{ IOException -> 0x000c }
    L_0x000c:
        r3.multicastSocket = r0;
    L_0x000e:
        r1 = r3.socket;
        if (r1 == 0) goto L_0x0017;
    L_0x0012:
        r1.close();
        r3.socket = r0;
    L_0x0017:
        r3.address = r0;
        r3.socketAddress = r0;
        r0 = 0;
        r3.packetRemaining = r0;
        r1 = r3.opened;
        if (r1 == 0) goto L_0x002b;
    L_0x0022:
        r3.opened = r0;
        r0 = r3.listener;
        if (r0 == 0) goto L_0x002b;
    L_0x0028:
        r0.onTransferEnd(r3);
    L_0x002b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.UdpDataSource.close():void");
    }
}
