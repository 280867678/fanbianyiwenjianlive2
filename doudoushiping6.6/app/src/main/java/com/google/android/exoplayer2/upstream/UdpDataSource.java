package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* loaded from: classes4.dex */
public final class UdpDataSource implements AbstractC6782h {

    /* renamed from: a */
    public static final int f22190a = 2000;

    /* renamed from: b */
    public static final int f22191b = 8000;

    /* renamed from: c */
    private final AbstractC6805x<? super UdpDataSource> f22192c;

    /* renamed from: d */
    private final int f22193d;

    /* renamed from: e */
    private final byte[] f22194e;

    /* renamed from: f */
    private final DatagramPacket f22195f;

    /* renamed from: g */
    private Uri f22196g;

    /* renamed from: h */
    private DatagramSocket f22197h;

    /* renamed from: i */
    private MulticastSocket f22198i;

    /* renamed from: j */
    private InetAddress f22199j;

    /* renamed from: k */
    private InetSocketAddress f22200k;

    /* renamed from: l */
    private boolean f22201l;

    /* renamed from: m */
    private int f22202m;

    /* loaded from: classes4.dex */
    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public UdpDataSource(AbstractC6805x<? super UdpDataSource> xVar) {
        this(xVar, 2000);
    }

    public UdpDataSource(AbstractC6805x<? super UdpDataSource> xVar, int i) {
        this(xVar, i, 8000);
    }

    public UdpDataSource(AbstractC6805x<? super UdpDataSource> xVar, int i, int i2) {
        this.f22192c = xVar;
        this.f22193d = i2;
        this.f22194e = new byte[i];
        this.f22195f = new DatagramPacket(this.f22194e, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws UdpDataSourceException {
        this.f22196g = jVar.f22351c;
        String host = this.f22196g.getHost();
        int port = this.f22196g.getPort();
        try {
            this.f22199j = InetAddress.getByName(host);
            this.f22200k = new InetSocketAddress(this.f22199j, port);
            if (this.f22199j.isMulticastAddress()) {
                this.f22198i = new MulticastSocket(this.f22200k);
                this.f22198i.joinGroup(this.f22199j);
                this.f22197h = this.f22198i;
            } else {
                this.f22197h = new DatagramSocket(this.f22200k);
            }
            try {
                this.f22197h.setSoTimeout(this.f22193d);
                this.f22201l = true;
                AbstractC6805x<? super UdpDataSource> xVar = this.f22192c;
                if (xVar == null) {
                    return -1L;
                }
                xVar.mo47844a((AbstractC6805x<? super UdpDataSource>) this, jVar);
                return -1L;
            } catch (SocketException e) {
                throw new UdpDataSourceException(e);
            }
        } catch (IOException e2) {
            throw new UdpDataSourceException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f22202m == 0) {
            try {
                this.f22197h.receive(this.f22195f);
                this.f22202m = this.f22195f.getLength();
                AbstractC6805x<? super UdpDataSource> xVar = this.f22192c;
                if (xVar != null) {
                    xVar.mo47845a((AbstractC6805x<? super UdpDataSource>) this, this.f22202m);
                }
            } catch (IOException e) {
                throw new UdpDataSourceException(e);
            }
        }
        int length = this.f22195f.getLength();
        int i3 = this.f22202m;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f22194e, length - i3, bArr, i, min);
        this.f22202m -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22196g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() {
        this.f22196g = null;
        MulticastSocket multicastSocket = this.f22198i;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f22199j);
            } catch (IOException unused) {
            }
            this.f22198i = null;
        }
        DatagramSocket datagramSocket = this.f22197h;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f22197h = null;
        }
        this.f22199j = null;
        this.f22200k = null;
        this.f22202m = 0;
        if (this.f22201l) {
            this.f22201l = false;
            AbstractC6805x<? super UdpDataSource> xVar = this.f22192c;
            if (xVar != null) {
                xVar.mo47846a(this);
            }
        }
    }
}
