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
public final class C4542m0 extends AbstractC4531i {

    /* renamed from: f */
    private final int f17420f;

    /* renamed from: g */
    private final byte[] f17421g;

    /* renamed from: h */
    private final DatagramPacket f17422h;

    /* renamed from: i */
    private Uri f17423i;

    /* renamed from: j */
    private DatagramSocket f17424j;

    /* renamed from: k */
    private MulticastSocket f17425k;

    /* renamed from: l */
    private InetAddress f17426l;

    /* renamed from: m */
    private InetSocketAddress f17427m;

    /* renamed from: n */
    private boolean f17428n;

    /* renamed from: o */
    private int f17429o;

    /* renamed from: com.google.android.exoplayer2.upstream.m0$a */
    /* loaded from: classes.dex */
    public static final class C4543a extends IOException {
        public C4543a(IOException iOException) {
            super(iOException);
        }
    }

    public C4542m0() {
        this(GSYVideoView.CHANGE_DELAY_TIME);
    }

    public C4542m0(int i) {
        this(i, WebIndicator.MAX_UNIFORM_SPEED_DURATION);
    }

    public C4542m0(int i, int i2) {
        super(true);
        this.f17420f = i2;
        byte[] bArr = new byte[i];
        this.f17421g = bArr;
        this.f17422h = new DatagramPacket(bArr, 0, i);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        DatagramSocket datagramSocket;
        Uri uri = c4580r.f17541a;
        this.f17423i = uri;
        String host = uri.getHost();
        int port = this.f17423i.getPort();
        m11190r(c4580r);
        try {
            this.f17426l = InetAddress.getByName(host);
            this.f17427m = new InetSocketAddress(this.f17426l, port);
            if (this.f17426l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f17427m);
                this.f17425k = multicastSocket;
                multicastSocket.joinGroup(this.f17426l);
                datagramSocket = this.f17425k;
            } else {
                datagramSocket = new DatagramSocket(this.f17427m);
            }
            this.f17424j = datagramSocket;
            try {
                this.f17424j.setSoTimeout(this.f17420f);
                this.f17428n = true;
                m11189s(c4580r);
                return -1L;
            } catch (SocketException e) {
                throw new C4543a(e);
            }
        } catch (IOException e2) {
            throw new C4543a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17423i = null;
        MulticastSocket multicastSocket = this.f17425k;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f17426l);
            } catch (IOException unused) {
            }
            this.f17425k = null;
        }
        DatagramSocket datagramSocket = this.f17424j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f17424j = null;
        }
        this.f17426l = null;
        this.f17427m = null;
        this.f17429o = 0;
        if (this.f17428n) {
            this.f17428n = false;
            m11191q();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17423i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f17429o == 0) {
            try {
                this.f17424j.receive(this.f17422h);
                int length = this.f17422h.getLength();
                this.f17429o = length;
                m11192p(length);
            } catch (IOException e) {
                throw new C4543a(e);
            }
        }
        int length2 = this.f17422h.getLength();
        int i3 = this.f17429o;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f17421g, length2 - i3, bArr, i, min);
        this.f17429o -= min;
        return min;
    }
}
