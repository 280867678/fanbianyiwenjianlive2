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
public final class UdpDataSource implements h {
    public static final int m = 2000;
    public static final int n = 8000;

    /* renamed from: b  reason: collision with root package name */
    private final w<? super UdpDataSource> f5518b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5519c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f5520d;
    private final DatagramPacket e;
    private Uri f;
    private DatagramSocket g;
    private MulticastSocket h;
    private InetAddress i;
    private InetSocketAddress j;
    private boolean k;
    private int l;

    /* loaded from: classes.dex */
    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public UdpDataSource(w<? super UdpDataSource> wVar) {
        this(wVar, 2000);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws UdpDataSourceException {
        this.f = dataSpec.f5500a;
        String host = this.f.getHost();
        int port = this.f.getPort();
        try {
            this.i = InetAddress.getByName(host);
            this.j = new InetSocketAddress(this.i, port);
            if (this.i.isMulticastAddress()) {
                this.h = new MulticastSocket(this.j);
                this.h.joinGroup(this.i);
                this.g = this.h;
            } else {
                this.g = new DatagramSocket(this.j);
            }
            try {
                this.g.setSoTimeout(this.f5519c);
                this.k = true;
                w<? super UdpDataSource> wVar = this.f5518b;
                if (wVar == null) {
                    return -1L;
                }
                wVar.a((w<? super UdpDataSource>) this, dataSpec);
                return -1L;
            } catch (SocketException e) {
                throw new UdpDataSourceException(e);
            }
        } catch (IOException e2) {
            throw new UdpDataSourceException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() {
        this.f = null;
        MulticastSocket multicastSocket = this.h;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.i);
            } catch (IOException unused) {
            }
            this.h = null;
        }
        DatagramSocket datagramSocket = this.g;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.g = null;
        }
        this.i = null;
        this.j = null;
        this.l = 0;
        if (this.k) {
            this.k = false;
            w<? super UdpDataSource> wVar = this.f5518b;
            if (wVar != null) {
                wVar.a(this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.l == 0) {
            try {
                this.g.receive(this.e);
                this.l = this.e.getLength();
                w<? super UdpDataSource> wVar = this.f5518b;
                if (wVar != null) {
                    wVar.a((w<? super UdpDataSource>) this, this.l);
                }
            } catch (IOException e) {
                throw new UdpDataSourceException(e);
            }
        }
        int length = this.e.getLength();
        int i3 = this.l;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f5520d, length - i3, bArr, i, min);
        this.l -= min;
        return min;
    }

    public UdpDataSource(w<? super UdpDataSource> wVar, int i) {
        this(wVar, i, 8000);
    }

    public UdpDataSource(w<? super UdpDataSource> wVar, int i, int i2) {
        this.f5518b = wVar;
        this.f5519c = i2;
        this.f5520d = new byte[i];
        this.e = new DatagramPacket(this.f5520d, 0, i);
    }
}
