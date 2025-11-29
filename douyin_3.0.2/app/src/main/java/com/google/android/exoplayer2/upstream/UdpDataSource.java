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
    public static final int f18050a = 2000;

    /* renamed from: b */
    public static final int f18051b = 8000;

    /* renamed from: c */
    private final TransferListener<? super UdpDataSource> f18052c;

    /* renamed from: d */
    private final int f18053d;

    /* renamed from: e */
    private final byte[] f18054e;

    /* renamed from: f */
    private final DatagramPacket f18055f;

    /* renamed from: g */
    private Uri f18056g;

    /* renamed from: h */
    private DatagramSocket f18057h;

    /* renamed from: i */
    private MulticastSocket f18058i;

    /* renamed from: j */
    private InetAddress f18059j;

    /* renamed from: k */
    private InetSocketAddress f18060k;

    /* renamed from: l */
    private boolean f18061l;

    /* renamed from: m */
    private int f18062m;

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
        this.f18052c = wVar;
        this.f18053d = i2;
        this.f18054e = new byte[i];
        this.f18055f = new DatagramPacket(this.f18054e, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws UdpDataSourceException {
        this.f18056g = dataSpec.f18002c;
        String host = this.f18056g.getHost();
        int port = this.f18056g.getPort();
        try {
            this.f18059j = InetAddress.getByName(host);
            this.f18060k = new InetSocketAddress(this.f18059j, port);
            if (this.f18059j.isMulticastAddress()) {
                this.f18058i = new MulticastSocket(this.f18060k);
                this.f18058i.joinGroup(this.f18059j);
                this.f18057h = this.f18058i;
            } else {
                this.f18057h = new DatagramSocket(this.f18060k);
            }
            try {
                this.f18057h.setSoTimeout(this.f18053d);
                this.f18061l = true;
                TransferListener<? super UdpDataSource> wVar = this.f18052c;
                if (wVar == null) {
                    return -1L;
                }
                wVar.mo20426a((TransferListener<? super UdpDataSource>) this, dataSpec);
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
    public int mo9034a(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f18062m == 0) {
            try {
                this.f18057h.receive(this.f18055f);
                this.f18062m = this.f18055f.getLength();
                TransferListener<? super UdpDataSource> wVar = this.f18052c;
                if (wVar != null) {
                    wVar.mo20427a((TransferListener<? super UdpDataSource>) this, this.f18062m);
                }
            } catch (IOException e) {
                throw new UdpDataSourceException(e);
            }
        }
        int length = this.f18055f.getLength();
        int i3 = this.f18062m;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f18054e, length - i3, bArr, i, min);
        this.f18062m -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18056g;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() {
        this.f18056g = null;
        MulticastSocket multicastSocket = this.f18058i;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f18059j);
            } catch (IOException unused) {
            }
            this.f18058i = null;
        }
        DatagramSocket datagramSocket = this.f18057h;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f18057h = null;
        }
        this.f18059j = null;
        this.f18060k = null;
        this.f18062m = 0;
        if (this.f18061l) {
            this.f18061l = false;
            TransferListener<? super UdpDataSource> wVar = this.f18052c;
            if (wVar != null) {
                wVar.mo20428a(this);
            }
        }
    }
}
