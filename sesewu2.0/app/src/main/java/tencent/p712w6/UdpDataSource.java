package tencent.p712w6;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* renamed from: tencent.w6.e0 */
/* loaded from: classes.dex */
public final class UdpDataSource extends BaseDataSource {

    /* renamed from: e */
    public final int f23450e;

    /* renamed from: f */
    public final byte[] f23451f;

    /* renamed from: g */
    public final DatagramPacket f23452g;

    /* renamed from: h */
    public Uri f23453h;

    /* renamed from: i */
    public DatagramSocket f23454i;

    /* renamed from: j */
    public MulticastSocket f23455j;

    /* renamed from: k */
    public InetAddress f23456k;

    /* renamed from: l */
    public InetSocketAddress f23457l;

    /* renamed from: m */
    public boolean f23458m;

    /* renamed from: n */
    public int f23459n;

    /* compiled from: UdpDataSource.java */
    /* renamed from: tencent.w6.e0$a */
    /* loaded from: classes.dex */
    public static final class C6125a extends IOException {
        public C6125a(IOException iOException) {
            super(iOException);
        }
    }

    public UdpDataSource() {
        super(true);
        this.f23450e = 8000;
        byte[] bArr = new byte[2000];
        this.f23451f = bArr;
        this.f23452g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        Uri uri = mVar.f23474a;
        this.f23453h = uri;
        String host = uri.getHost();
        int port = this.f23453h.getPort();
        m1886w(mVar);
        try {
            this.f23456k = InetAddress.getByName(host);
            this.f23457l = new InetSocketAddress(this.f23456k, port);
            if (this.f23456k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f23457l);
                this.f23455j = multicastSocket;
                multicastSocket.joinGroup(this.f23456k);
                this.f23454i = this.f23455j;
            } else {
                this.f23454i = new DatagramSocket(this.f23457l);
            }
            try {
                this.f23454i.setSoTimeout(this.f23450e);
                this.f23458m = true;
                m1885x(mVar);
                return -1L;
            } catch (SocketException e) {
                throw new C6125a(e);
            }
        } catch (IOException e2) {
            throw new C6125a(e2);
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f23459n == 0) {
            try {
                this.f23454i.receive(this.f23452g);
                int length = this.f23452g.getLength();
                this.f23459n = length;
                m1888u(length);
            } catch (IOException e) {
                throw new C6125a(e);
            }
        }
        int length2 = this.f23452g.getLength();
        int i3 = this.f23459n;
        int min = Math.min(i3, i2);
        System.arraycopy(this.f23451f, length2 - i3, bArr, i, min);
        this.f23459n -= min;
        return min;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23453h = null;
        MulticastSocket multicastSocket = this.f23455j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f23456k);
            } catch (IOException unused) {
            }
            this.f23455j = null;
        }
        DatagramSocket datagramSocket = this.f23454i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f23454i = null;
        }
        this.f23456k = null;
        this.f23457l = null;
        this.f23459n = 0;
        if (this.f23458m) {
            this.f23458m = false;
            m1887v();
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23453h;
    }

    public UdpDataSource(int i, int i2) {
        super(true);
        this.f23450e = i2;
        byte[] bArr = new byte[i];
        this.f23451f = bArr;
        this.f23452g = new DatagramPacket(bArr, 0, i);
    }
}
