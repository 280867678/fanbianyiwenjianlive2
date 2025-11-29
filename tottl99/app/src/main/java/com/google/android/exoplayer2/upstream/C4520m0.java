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
public final class C4520m0 extends AbstractC4509i {

    /* renamed from: f */
    private final int f17407f;

    /* renamed from: g */
    private final byte[] f17408g;

    /* renamed from: h */
    private final DatagramPacket f17409h;

    /* renamed from: i */
    private Uri f17410i;

    /* renamed from: j */
    private DatagramSocket f17411j;

    /* renamed from: k */
    private MulticastSocket f17412k;

    /* renamed from: l */
    private InetAddress f17413l;

    /* renamed from: m */
    private InetSocketAddress f17414m;

    /* renamed from: n */
    private boolean f17415n;

    /* renamed from: o */
    private int f17416o;

    /* renamed from: com.google.android.exoplayer2.upstream.m0$a */
    /* loaded from: classes.dex */
    public static final class C4521a extends IOException {
        public C4521a(IOException iOException) {
            super(iOException);
        }
    }

    public C4520m0() {
        this(GSYVideoView.CHANGE_DELAY_TIME);
    }

    public C4520m0(int i) {
        this(i, WebIndicator.MAX_UNIFORM_SPEED_DURATION);
    }

    public C4520m0(int i, int i2) {
        super(true);
        this.f17407f = i2;
        byte[] bArr = new byte[i];
        this.f17408g = bArr;
        this.f17409h = new DatagramPacket(bArr, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        DatagramSocket datagramSocket;
        Uri uri = c4558r.f17528a;
        this.f17410i = uri;
        String host = uri.getHost();
        int port = this.f17410i.getPort();
        mo15755r(c4558r);
        try {
            this.f17413l = InetAddress.getByName(host);
            this.f17414m = new InetSocketAddress(this.f17413l, port);
            if (this.f17413l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f17414m);
                this.f17412k = multicastSocket;
                multicastSocket.joinGroup(this.f17413l);
                datagramSocket = this.f17412k;
            } else {
                datagramSocket = new DatagramSocket(this.f17414m);
            }
            this.f17411j = datagramSocket;
            try {
                this.f17411j.setSoTimeout(this.f17407f);
                this.f17415n = true;
                mo15756s(c4558r);
                return -1L;
            } catch (SocketException e) {
                throw new C4521a(e);
            }
        } catch (IOException e2) {
            throw new C4521a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17410i = null;
        MulticastSocket multicastSocket = this.f17412k;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f17413l);
            } catch (IOException unused) {
            }
            this.f17412k = null;
        }
        DatagramSocket datagramSocket = this.f17411j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f17411j = null;
        }
        this.f17413l = null;
        this.f17414m = null;
        this.f17416o = 0;
        if (this.f17415n) {
            this.f17415n = false;
            mo15754q();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17410i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17416o == 0) {
            try {
                this.f17411j.receive(this.f17409h);
                int length = this.f17409h.getLength();
                this.f17416o = length;
                mo15753p(length);
            } catch (IOException e) {
                throw new C4521a(e);
            }
        }
        int length2 = this.f17409h.getLength();
        int i3 = this.f17416o;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f17408g, length2 - i3, bArr, i, min);
        this.f17416o -= min;
        return min;
    }
}
