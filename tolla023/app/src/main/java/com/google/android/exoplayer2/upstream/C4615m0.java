package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.just.agentweb.WebIndicator;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* renamed from: com.google.android.exoplayer2.upstream.m0 */
/* loaded from: classes.dex */
public final class C4615m0 extends AbstractC4604i {

    /* renamed from: f */
    private final int f17593f;

    /* renamed from: g */
    private final byte[] f17594g;

    /* renamed from: h */
    private final DatagramPacket f17595h;

    /* renamed from: i */
    private Uri f17596i;

    /* renamed from: j */
    private DatagramSocket f17597j;

    /* renamed from: k */
    private MulticastSocket f17598k;

    /* renamed from: l */
    private InetAddress f17599l;

    /* renamed from: m */
    private InetSocketAddress f17600m;

    /* renamed from: n */
    private boolean f17601n;

    /* renamed from: o */
    private int f17602o;

    /* renamed from: com.google.android.exoplayer2.upstream.m0$a */
    /* loaded from: classes.dex */
    public static final class C4616a extends IOException {
        public C4616a(IOException iOException) {
            super(iOException);
        }
    }

    public C4615m0() {
        this(GSYVideoView.CHANGE_DELAY_TIME);
    }

    public C4615m0(int i) {
        this(i, WebIndicator.MAX_UNIFORM_SPEED_DURATION);
    }

    public C4615m0(int i, int i2) {
        super(true);
        this.f17593f = i2;
        byte[] bArr = new byte[i];
        this.f17594g = bArr;
        this.f17595h = new DatagramPacket(bArr, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        DatagramSocket datagramSocket;
        Uri uri = c4653r.f17714a;
        this.f17596i = uri;
        String host = uri.getHost();
        int port = this.f17596i.getPort();
        m12100r(c4653r);
        try {
            this.f17599l = InetAddress.getByName(host);
            this.f17600m = new InetSocketAddress(this.f17599l, port);
            if (this.f17599l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f17600m);
                this.f17598k = multicastSocket;
                multicastSocket.joinGroup(this.f17599l);
                datagramSocket = this.f17598k;
            } else {
                datagramSocket = new DatagramSocket(this.f17600m);
            }
            this.f17597j = datagramSocket;
            try {
                this.f17597j.setSoTimeout(this.f17593f);
                this.f17601n = true;
                m12099s(c4653r);
                return -1L;
            } catch (SocketException e) {
                throw new C4616a(e);
            }
        } catch (IOException e2) {
            throw new C4616a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17596i = null;
        MulticastSocket multicastSocket = this.f17598k;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f17599l);
            } catch (IOException unused) {
            }
            this.f17598k = null;
        }
        DatagramSocket datagramSocket = this.f17597j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f17597j = null;
        }
        this.f17599l = null;
        this.f17600m = null;
        this.f17602o = 0;
        if (this.f17601n) {
            this.f17601n = false;
            m12101q();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17596i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17602o == 0) {
            try {
                this.f17597j.receive(this.f17595h);
                int length = this.f17595h.getLength();
                this.f17602o = length;
                m12102p(length);
            } catch (IOException e) {
                throw new C4616a(e);
            }
        }
        int length2 = this.f17595h.getLength();
        int i3 = this.f17602o;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f17594g, length2 - i3, bArr, i, min);
        this.f17602o -= min;
        return min;
    }
}
