package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* loaded from: classes.dex */
public final class UdpDataSource extends BaseDataSource {

    /* renamed from: e */
    public final int f19280e;

    /* renamed from: f */
    public final byte[] f19281f;

    /* renamed from: g */
    public final DatagramPacket f19282g;
    @Nullable

    /* renamed from: h */
    public Uri f19283h;
    @Nullable

    /* renamed from: i */
    public DatagramSocket f19284i;
    @Nullable

    /* renamed from: j */
    public MulticastSocket f19285j;
    @Nullable

    /* renamed from: k */
    public InetAddress f19286k;
    @Nullable

    /* renamed from: l */
    public InetSocketAddress f19287l;

    /* renamed from: m */
    public boolean f19288m;

    /* renamed from: n */
    public int f19289n;

    /* loaded from: classes.dex */
    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public UdpDataSource() {
        this(GSYVideoView.CHANGE_DELAY_TIME);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws UdpDataSourceException {
        this.f19283h = dataSpec.f19106a;
        String host = this.f19283h.getHost();
        int port = this.f19283h.getPort();
        m26017b(dataSpec);
        try {
            this.f19286k = InetAddress.getByName(host);
            this.f19287l = new InetSocketAddress(this.f19286k, port);
            if (this.f19286k.isMulticastAddress()) {
                this.f19285j = new MulticastSocket(this.f19287l);
                this.f19285j.joinGroup(this.f19286k);
                this.f19284i = this.f19285j;
            } else {
                this.f19284i = new DatagramSocket(this.f19287l);
            }
            try {
                this.f19284i.setSoTimeout(this.f19280e);
                this.f19288m = true;
                m26016c(dataSpec);
                return -1L;
            } catch (SocketException e) {
                throw new UdpDataSourceException(e);
            }
        } catch (IOException e2) {
            throw new UdpDataSourceException(e2);
        }
    }

    /* renamed from: c */
    public int m25901c() {
        DatagramSocket datagramSocket = this.f19284i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f19283h = null;
        MulticastSocket multicastSocket = this.f19285j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f19286k);
            } catch (IOException unused) {
            }
            this.f19285j = null;
        }
        DatagramSocket datagramSocket = this.f19284i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f19284i = null;
        }
        this.f19286k = null;
        this.f19287l = null;
        this.f19289n = 0;
        if (this.f19288m) {
            this.f19288m = false;
            m26015e();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19283h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f19289n == 0) {
            try {
                this.f19284i.receive(this.f19282g);
                this.f19289n = this.f19282g.getLength();
                m26018a(this.f19289n);
            } catch (IOException e) {
                throw new UdpDataSourceException(e);
            }
        }
        int length = this.f19282g.getLength();
        int i3 = this.f19289n;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f19281f, length - i3, bArr, i, min);
        this.f19289n -= min;
        return min;
    }

    public UdpDataSource(int i) {
        this(i, 8000);
    }

    public UdpDataSource(int i, int i2) {
        super(true);
        this.f19280e = i2;
        this.f19281f = new byte[i];
        this.f19282g = new DatagramPacket(this.f19281f, 0, i);
    }
}
