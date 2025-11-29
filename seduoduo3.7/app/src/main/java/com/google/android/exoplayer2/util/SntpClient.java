package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import de.robv.android.xposed.callbacks.XCallback;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class SntpClient {

    /* renamed from: c */
    public static boolean f19556c;

    /* renamed from: d */
    public static long f19557d;

    /* renamed from: a */
    public static final Object f19554a = new Object();

    /* renamed from: b */
    public static final Object f19555b = new Object();

    /* renamed from: e */
    public static String f19558e = "time.android.com";

    /* loaded from: classes.dex */
    public interface InitializationCallback {
        /* renamed from: a */
        void mo25431a();

        /* renamed from: a */
        void mo25430a(IOException iOException);
    }

    /* loaded from: classes.dex */
    private static final class NtpTimeLoadable implements Loader.Loadable {
        public NtpTimeLoadable() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: a */
        public void mo25426a() throws IOException {
            synchronized (SntpClient.f19554a) {
                synchronized (SntpClient.f19555b) {
                    if (!SntpClient.f19556c) {
                        long h = SntpClient.m25432h();
                        synchronized (SntpClient.f19555b) {
                            long unused = SntpClient.f19557d = h;
                            boolean unused2 = SntpClient.f19556c = true;
                        }
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: b */
        public void mo25425b() {
        }
    }

    /* renamed from: e */
    public static long m25435e() {
        long j;
        synchronized (f19555b) {
            j = f19556c ? f19557d : -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: f */
    public static String m25434f() {
        String str;
        synchronized (f19555b) {
            str = f19558e;
        }
        return str;
    }

    /* renamed from: g */
    public static boolean m25433g() {
        boolean z;
        synchronized (f19555b) {
            z = f19556c;
        }
        return z;
    }

    /* renamed from: h */
    public static long m25432h() throws IOException {
        DatagramSocket datagramSocket;
        Throwable th;
        InetAddress byName = InetAddress.getByName(m25434f());
        DatagramSocket datagramSocket2 = new DatagramSocket();
        try {
            datagramSocket2.setSoTimeout(XCallback.PRIORITY_HIGHEST);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            m25440a(bArr, 40, currentTimeMillis);
            datagramSocket2.send(datagramPacket);
            datagramSocket2.receive(new DatagramPacket(bArr, bArr.length));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = currentTimeMillis + (elapsedRealtime2 - elapsedRealtime);
            byte b = (byte) ((bArr[0] >> 6) & 3);
            byte b2 = (byte) (bArr[0] & 7);
            int i = bArr[1] & 255;
            long b3 = m25438b(bArr, 24);
            long b4 = m25438b(bArr, 32);
            datagramSocket = datagramSocket2;
            try {
                long b5 = m25438b(bArr, 40);
                m25445a(b, b2, i, b5);
                long j2 = (j + (((b4 - b3) + (b5 - j)) / 2)) - elapsedRealtime2;
                datagramSocket.close();
                return j2;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    datagramSocket.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            th = th5;
            datagramSocket = datagramSocket2;
        }
    }

    /* renamed from: b */
    public static long m25438b(byte[] bArr, int i) {
        long a = m25441a(bArr, i);
        long a2 = m25441a(bArr, i + 4);
        if (a == 0 && a2 == 0) {
            return 0L;
        }
        return ((a - 2208988800L) * 1000) + ((a2 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT);
    }

    /* loaded from: classes.dex */
    private static final class NtpTimeCallback implements Loader.Callback<Loader.Loadable> {
        @Nullable

        /* renamed from: a */
        public final InitializationCallback f19559a;

        public NtpTimeCallback(@Nullable InitializationCallback initializationCallback) {
            this.f19559a = initializationCallback;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* renamed from: a */
        public void mo25429a(Loader.Loadable loadable, long j, long j2) {
            if (this.f19559a == null) {
                return;
            }
            if (!SntpClient.m25433g()) {
                this.f19559a.mo25430a(new IOException(new ConcurrentModificationException()));
            } else {
                this.f19559a.mo25431a();
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* renamed from: a */
        public void mo25427a(Loader.Loadable loadable, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* renamed from: a */
        public Loader.LoadErrorAction mo25428a(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            InitializationCallback initializationCallback = this.f19559a;
            if (initializationCallback != null) {
                initializationCallback.mo25430a(iOException);
            }
            return Loader.f19231c;
        }
    }

    /* renamed from: a */
    public static void m25443a(@Nullable Loader loader, @Nullable InitializationCallback initializationCallback) {
        if (!m25433g()) {
            if (loader == null) {
                loader = new Loader("SntpClient");
            }
            loader.m25939a(new NtpTimeLoadable(), new NtpTimeCallback(initializationCallback), 1);
        } else if (initializationCallback != null) {
            initializationCallback.mo25431a();
        }
    }

    /* renamed from: a */
    public static void m25440a(byte[] bArr, int i, long j) {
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

    /* renamed from: a */
    public static long m25441a(byte[] bArr, int i) {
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

    /* renamed from: a */
    public static void m25445a(byte b, byte b2, int i, long j) throws IOException {
        if (b == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        } else if (b2 != 4 && b2 != 5) {
            StringBuilder sb = new StringBuilder(26);
            sb.append("SNTP: Untrusted mode: ");
            sb.append((int) b2);
            throw new IOException(sb.toString());
        } else if (i == 0 || i > 15) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("SNTP: Untrusted stratum: ");
            sb2.append(i);
            throw new IOException(sb2.toString());
        } else if (j == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }
}
