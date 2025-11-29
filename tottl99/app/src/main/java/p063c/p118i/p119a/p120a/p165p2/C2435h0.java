package p063c.p118i.p119a.p120a.p165p2;

import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.C4490f0;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.p2.h0 */
/* loaded from: classes.dex */
public final class C2435h0 {

    /* renamed from: a */
    private static final Object f10427a = new Object();

    /* renamed from: b */
    private static final Object f10428b = new Object();

    /* renamed from: c */
    private static boolean f10429c = false;

    /* renamed from: d */
    private static long f10430d = 0;

    /* renamed from: e */
    private static String f10431e = "time.android.com";

    /* renamed from: c.i.a.a.p2.h0$b */
    /* loaded from: classes.dex */
    public interface AbstractC2437b {
        /* renamed from: a */
        void mo8926a(IOException iOException);

        /* renamed from: b */
        void mo8927b();
    }

    /* renamed from: c.i.a.a.p2.h0$c */
    /* loaded from: classes.dex */
    private static final class C2438c implements C4490f0.AbstractC4492b<C4490f0.AbstractC4495e> {

        /* renamed from: a */
        private final AbstractC2437b f10432a;

        public C2438c(AbstractC2437b abstractC2437b) {
            this.f10432a = abstractC2437b;
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: k */
        public void mo8364k(C4490f0.AbstractC4495e abstractC4495e, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: l */
        public void mo8365l(C4490f0.AbstractC4495e abstractC4495e, long j, long j2) {
            if (this.f10432a != null) {
                if (!C2435h0.m11798k()) {
                    this.f10432a.mo8926a(new IOException(new ConcurrentModificationException()));
                } else {
                    this.f10432a.mo8927b();
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: t */
        public C4490f0.C4493c mo8366t(C4490f0.AbstractC4495e abstractC4495e, long j, long j2, IOException iOException, int i) {
            AbstractC2437b abstractC2437b = this.f10432a;
            if (abstractC2437b != null) {
                abstractC2437b.mo8926a(iOException);
            }
            return C4490f0.f17349c;
        }
    }

    /* renamed from: c.i.a.a.p2.h0$d */
    /* loaded from: classes.dex */
    private static final class C2439d implements C4490f0.AbstractC4495e {
        private C2439d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
        /* renamed from: a */
        public void mo8367a() {
            synchronized (C2435h0.f10427a) {
                synchronized (C2435h0.f10428b) {
                    if (C2435h0.f10429c) {
                        return;
                    }
                    long m11799l = C2435h0.m11799l();
                    synchronized (C2435h0.f10428b) {
                        long unused = C2435h0.f10430d = m11799l;
                        boolean unused2 = C2435h0.f10429c = true;
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
        /* renamed from: c */
        public void mo8369c() {
        }
    }

    /* renamed from: g */
    private static void m11794g(byte b, byte b2, int i, long j) {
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
    public static long m11795h() {
        long j;
        synchronized (f10428b) {
            j = f10429c ? f10430d : -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: i */
    public static String m11796i() {
        String str;
        synchronized (f10428b) {
            str = f10431e;
        }
        return str;
    }

    /* renamed from: j */
    public static void m11797j(C4490f0 c4490f0, AbstractC2437b abstractC2437b) {
        if (m11798k()) {
            if (abstractC2437b == null) {
                return;
            }
            abstractC2437b.mo8927b();
            return;
        }
        if (c4490f0 == null) {
            c4490f0 = new C4490f0("SntpClient");
        }
        c4490f0.mo15733n(new C2439d(), new C2438c(abstractC2437b), 1);
    }

    /* renamed from: k */
    public static boolean m11798k() {
        boolean z;
        synchronized (f10428b) {
            z = f10429c;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static long m11799l() {
        InetAddress byName = InetAddress.getByName(m11796i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            m11802o(bArr, 40, currentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = currentTimeMillis + (elapsedRealtime2 - elapsedRealtime);
            long m11801n = m11801n(bArr, 24);
            long m11801n2 = m11801n(bArr, 32);
            long m11801n3 = m11801n(bArr, 40);
            m11794g((byte) ((bArr[0] >> 6) & 3), (byte) (bArr[0] & 7), bArr[1] & 255, m11801n3);
            long j2 = (j + (((m11801n2 - m11801n) + (m11801n3 - j)) / 2)) - elapsedRealtime2;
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
    private static long m11800m(byte[] bArr, int i) {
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
    private static long m11801n(byte[] bArr, int i) {
        long m11800m = m11800m(bArr, i);
        long m11800m2 = m11800m(bArr, i + 4);
        if (m11800m == 0 && m11800m2 == 0) {
            return 0L;
        }
        return ((m11800m - 2208988800L) * 1000) + ((m11800m2 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT);
    }

    /* renamed from: o */
    private static void m11802o(byte[] bArr, int i, long j) {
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
