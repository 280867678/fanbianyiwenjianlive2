package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* loaded from: classes.dex */
public final class UdpDataSource implements DataSource {

    /* renamed from: a */
    public static final int f20076a = 2000;

    /* renamed from: b */
    public static final int f20077b = 8000;

    /* renamed from: c */
    private final TransferListener<? super UdpDataSource> f20078c;

    /* renamed from: d */
    private final int f20079d;

    /* renamed from: e */
    private final byte[] f20080e;

    /* renamed from: f */
    private final DatagramPacket f20081f;

    /* renamed from: g */
    private Uri f20082g;

    /* renamed from: h */
    private DatagramSocket f20083h;

    /* renamed from: i */
    private MulticastSocket f20084i;

    /* renamed from: j */
    private InetAddress f20085j;

    /* renamed from: k */
    private InetSocketAddress f20086k;

    /* renamed from: l */
    private boolean f20087l;

    /* renamed from: m */
    private int f20088m;

    /* loaded from: classes.dex */
    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> wVar) {
        this(wVar, 2000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> wVar, int i) {
        this(wVar, i, 8000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> wVar, int i, int i2) {
        this.f20078c = wVar;
        this.f20079d = i2;
        this.f20080e = new byte[i];
        this.f20081f = new DatagramPacket(this.f20080e, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws UdpDataSourceException {
        this.f20082g = dataSpec.f20028c;
        String host = this.f20082g.getHost();
        int port = this.f20082g.getPort();
        try {
            this.f20085j = InetAddress.getByName(host);
            this.f20086k = new InetSocketAddress(this.f20085j, port);
            if (this.f20085j.isMulticastAddress()) {
                this.f20084i = new MulticastSocket(this.f20086k);
                this.f20084i.joinGroup(this.f20085j);
                this.f20083h = this.f20084i;
            } else {
                this.f20083h = new DatagramSocket(this.f20086k);
            }
            try {
                this.f20083h.setSoTimeout(this.f20079d);
                this.f20087l = true;
                TransferListener<? super UdpDataSource> wVar = this.f20078c;
                if (wVar == null) {
                    return -1L;
                }
                wVar.mo23011a((TransferListener<? super UdpDataSource>) this, dataSpec);
                return -1L;
            } catch (SocketException e) {
                throw new UdpDataSourceException(e);
            }
        } catch (IOException e2) {
            throw new UdpDataSourceException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f20088m == 0) {
            try {
                this.f20083h.receive(this.f20081f);
                this.f20088m = this.f20081f.getLength();
                TransferListener<? super UdpDataSource> wVar = this.f20078c;
                if (wVar != null) {
                    wVar.mo23012a((TransferListener<? super UdpDataSource>) this, this.f20088m);
                }
            } catch (IOException e) {
                throw new UdpDataSourceException(e);
            }
        }
        int length = this.f20081f.getLength();
        int i3 = this.f20088m;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f20080e, length - i3, bArr, i, min);
        this.f20088m -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20082g;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() {
        this.f20082g = null;
        MulticastSocket multicastSocket = this.f20084i;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f20085j);
            } catch (IOException unused) {
            }
            this.f20084i = null;
        }
        DatagramSocket datagramSocket = this.f20083h;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f20083h = null;
        }
        this.f20085j = null;
        this.f20086k = null;
        this.f20088m = 0;
        if (this.f20087l) {
            this.f20087l = false;
            TransferListener<? super UdpDataSource> wVar = this.f20078c;
            if (wVar != null) {
                wVar.mo23013a(this);
            }
        }
    }
}
