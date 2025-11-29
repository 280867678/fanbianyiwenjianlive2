package p063c.p118i.p119a.p120a.p165p2;

import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.C4512f0;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.p2.h0 */
/* loaded from: classes.dex */
public final class C2453h0 {

    /* renamed from: a */
    private static final Object f10433a = new Object();

    /* renamed from: b */
    private static final Object f10434b = new Object();

    /* renamed from: c */
    private static boolean f10435c = false;

    /* renamed from: d */
    private static long f10436d = 0;

    /* renamed from: e */
    private static String f10437e = "time.android.com";

    /* renamed from: c.i.a.a.p2.h0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2455b {
        /* renamed from: a */
        void mo12228a(IOException iOException);

        /* renamed from: b */
        void mo12227b();
    }

    /* renamed from: c.i.a.a.p2.h0$c */
    /* loaded from: classes.dex */
    private static final class C2456c implements C4512f0.AbstractC4514b<C4512f0.AbstractC4517e> {

        /* renamed from: a */
        private final AbstractC2455b f10438a;

        public C2456c(AbstractC2455b abstractC2455b) {
            this.f10438a = abstractC2455b;
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: k */
        public void mo11221k(C4512f0.AbstractC4517e abstractC4517e, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: l */
        public void mo11220l(C4512f0.AbstractC4517e abstractC4517e, long j, long j2) {
            if (this.f10438a != null) {
                if (!C2453h0.m17531k()) {
                    this.f10438a.mo12228a(new IOException(new ConcurrentModificationException()));
                } else {
                    this.f10438a.mo12227b();
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: t */
        public C4512f0.C4515c mo11219t(C4512f0.AbstractC4517e abstractC4517e, long j, long j2, IOException iOException, int i) {
            AbstractC2455b abstractC2455b = this.f10438a;
            if (abstractC2455b != null) {
                abstractC2455b.mo12228a(iOException);
            }
            return C4512f0.f17362c;
        }
    }

    /* renamed from: c.i.a.a.p2.h0$d */
    /* loaded from: classes.dex */
    private static final class C2457d implements C4512f0.AbstractC4517e {
        private C2457d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
        /* renamed from: a */
        public void mo11199a() {
            synchronized (C2453h0.f10433a) {
                synchronized (C2453h0.f10434b) {
                    if (C2453h0.f10435c) {
                        return;
                    }
                    long m17530l = C2453h0.m17530l();
                    synchronized (C2453h0.f10434b) {
                        long unused = C2453h0.f10436d = m17530l;
                        boolean unused2 = C2453h0.f10435c = true;
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
        /* renamed from: c */
        public void mo11197c() {
        }
    }

    /* renamed from: g */
    private static void m17535g(byte b, byte b2, int i, long j) {
        if (b != 3) {
            if (b2 != 4 && b2 != 5) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("SNTP: Untrusted mode: ");
                sb.append((int) b2);
                throw new IOException(sb.toString());
            } else if (i != 0 && i <= 15) {
                if (j == 0) {
                    throw new IOException("SNTP: Zero transmitTime");
                }
                return;
            } else {
                StringBuilder sb2 = new StringBuilder(36);
                sb2.append("SNTP: Untrusted stratum: ");
                sb2.append(i);
                throw new IOException(sb2.toString());
            }
        }
        throw new IOException("SNTP: Unsynchronized server");
    }

    /* renamed from: h */
    public static long m17534h() {
        long j;
        synchronized (f10434b) {
            j = f10435c ? f10436d : -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: i */
    public static String m17533i() {
        String str;
        synchronized (f10434b) {
            str = f10437e;
        }
        return str;
    }

    /* renamed from: j */
    public static void m17532j(C4512f0 c4512f0, AbstractC2455b abstractC2455b) {
        if (m17531k()) {
            if (abstractC2455b == null) {
                return;
            }
            abstractC2455b.mo12227b();
            return;
        }
        if (c4512f0 == null) {
            c4512f0 = new C4512f0("SntpClient");
        }
        c4512f0.m11222n(new C2457d(), new C2456c(abstractC2455b), 1);
    }

    /* renamed from: k */
    public static boolean m17531k() {
        boolean z;
        synchronized (f10434b) {
            z = f10435c;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static long m17530l() {
        InetAddress byName = InetAddress.getByName(m17533i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            m17527o(bArr, 40, currentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = currentTimeMillis + (elapsedRealtime2 - elapsedRealtime);
            long m17528n = m17528n(bArr, 24);
            long m17528n2 = m17528n(bArr, 32);
            long m17528n3 = m17528n(bArr, 40);
            m17535g((byte) ((bArr[0] >> 6) & 3), (byte) (bArr[0] & 7), bArr[1] & 255, m17528n3);
            long j2 = (j + (((m17528n2 - m17528n) + (m17528n3 - j)) / 2)) - elapsedRealtime2;
            datagramSocket.close();
            return j2;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: m */
    private static long m17529m(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    /* renamed from: n */
    private static long m17528n(byte[] bArr, int i) {
        long m17529m = m17529m(bArr, i);
        long m17529m2 = m17529m(bArr, i + 4);
        if (m17529m == 0 && m17529m2 == 0) {
            return 0L;
        }
        return ((m17529m - 2208988800L) * 1000) + ((m17529m2 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT);
    }

    /* renamed from: o */
    private static void m17527o(byte[] bArr, int i, long j) {
        if (j == 0) {
            Arrays.fill(bArr, i, i + 8, (byte) 0);
            return;
        }
        long j2 = j / 1000;
        long j3 = j - (j2 * 1000);
        long j4 = j2 + 2208988800L;
        int i2 = i + 1;
        bArr[i] = (byte) (j4 >> 24);
        int i3 = i2 + 1;
        bArr[i2] = (byte) (j4 >> 16);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (j4 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (j4 >> 0);
        long j5 = (j3 * IjkMediaMeta.AV_CH_WIDE_RIGHT) / 1000;
        int i6 = i5 + 1;
        bArr[i5] = (byte) (j5 >> 24);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (j5 >> 16);
        bArr[i7] = (byte) (j5 >> 8);
        bArr[i7 + 1] = (byte) (Math.random() * 255.0d);
    }
}
