package p063c.p120j.p121a.p122a.p167p2;

import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.C4585f0;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.p2.h0 */
/* loaded from: classes.dex */
public final class C2477h0 {

    /* renamed from: a */
    private static final Object f10461a = new Object();

    /* renamed from: b */
    private static final Object f10462b = new Object();

    /* renamed from: c */
    private static boolean f10463c = false;

    /* renamed from: d */
    private static long f10464d = 0;

    /* renamed from: e */
    private static String f10465e = "time.android.com";

    /* renamed from: c.j.a.a.p2.h0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2479b {
        /* renamed from: a */
        void mo13138a(IOException iOException);

        /* renamed from: b */
        void mo13137b();
    }

    /* renamed from: c.j.a.a.p2.h0$c */
    /* loaded from: classes.dex */
    private static final class C2480c implements C4585f0.AbstractC4587b<C4585f0.AbstractC4590e> {

        /* renamed from: a */
        private final AbstractC2479b f10466a;

        public C2480c(AbstractC2479b abstractC2479b) {
            this.f10466a = abstractC2479b;
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: k */
        public void mo12131k(C4585f0.AbstractC4590e abstractC4590e, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: l */
        public void mo12130l(C4585f0.AbstractC4590e abstractC4590e, long j, long j2) {
            if (this.f10466a != null) {
                if (!C2477h0.m18538k()) {
                    this.f10466a.mo13138a(new IOException(new ConcurrentModificationException()));
                } else {
                    this.f10466a.mo13137b();
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: t */
        public C4585f0.C4588c mo12129t(C4585f0.AbstractC4590e abstractC4590e, long j, long j2, IOException iOException, int i) {
            AbstractC2479b abstractC2479b = this.f10466a;
            if (abstractC2479b != null) {
                abstractC2479b.mo13138a(iOException);
            }
            return C4585f0.f17535c;
        }
    }

    /* renamed from: c.j.a.a.p2.h0$d */
    /* loaded from: classes.dex */
    private static final class C2481d implements C4585f0.AbstractC4590e {
        private C2481d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
        /* renamed from: a */
        public void mo12109a() {
            synchronized (C2477h0.f10461a) {
                synchronized (C2477h0.f10462b) {
                    if (C2477h0.f10463c) {
                        return;
                    }
                    long m18537l = C2477h0.m18537l();
                    synchronized (C2477h0.f10462b) {
                        long unused = C2477h0.f10464d = m18537l;
                        boolean unused2 = C2477h0.f10463c = true;
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
        /* renamed from: c */
        public void mo12107c() {
        }
    }

    /* renamed from: g */
    private static void m18542g(byte b, byte b2, int i, long j) {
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
    public static long m18541h() {
        long j;
        synchronized (f10462b) {
            j = f10463c ? f10464d : -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: i */
    public static String m18540i() {
        String str;
        synchronized (f10462b) {
            str = f10465e;
        }
        return str;
    }

    /* renamed from: j */
    public static void m18539j(C4585f0 c4585f0, AbstractC2479b abstractC2479b) {
        if (m18538k()) {
            if (abstractC2479b == null) {
                return;
            }
            abstractC2479b.mo13137b();
            return;
        }
        if (c4585f0 == null) {
            c4585f0 = new C4585f0("SntpClient");
        }
        c4585f0.m12132n(new C2481d(), new C2480c(abstractC2479b), 1);
    }

    /* renamed from: k */
    public static boolean m18538k() {
        boolean z;
        synchronized (f10462b) {
            z = f10463c;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static long m18537l() {
        InetAddress byName = InetAddress.getByName(m18540i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            m18534o(bArr, 40, currentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = currentTimeMillis + (elapsedRealtime2 - elapsedRealtime);
            long m18535n = m18535n(bArr, 24);
            long m18535n2 = m18535n(bArr, 32);
            long m18535n3 = m18535n(bArr, 40);
            m18542g((byte) ((bArr[0] >> 6) & 3), (byte) (bArr[0] & 7), bArr[1] & 255, m18535n3);
            long j2 = (j + (((m18535n2 - m18535n) + (m18535n3 - j)) / 2)) - elapsedRealtime2;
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
    private static long m18536m(byte[] bArr, int i) {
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
    private static long m18535n(byte[] bArr, int i) {
        long m18536m = m18536m(bArr, i);
        long m18536m2 = m18536m(bArr, i + 4);
        if (m18536m == 0 && m18536m2 == 0) {
            return 0L;
        }
        return ((m18536m - 2208988800L) * 1000) + ((m18536m2 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT);
    }

    /* renamed from: o */
    private static void m18534o(byte[] bArr, int i, long j) {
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
