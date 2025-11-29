package tencent.p774y6;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import tencent.p583s1.outline;
import tencent.p712w6.Loader;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.y6.g0 */
/* loaded from: classes.dex */
public final class SntpClient {

    /* renamed from: a */
    public static final Object f26311a = new Object();

    /* renamed from: b */
    public static final Object f26312b = new Object();

    /* renamed from: c */
    public static boolean f26313c;

    /* renamed from: d */
    public static long f26314d;

    /* compiled from: SntpClient.java */
    /* renamed from: tencent.y6.g0$b */
    /* loaded from: classes.dex */
    public interface AbstractC6950b {
    }

    /* compiled from: SntpClient.java */
    /* renamed from: tencent.y6.g0$c */
    /* loaded from: classes.dex */
    public static final class C6951c implements Loader.AbstractC6143b<Loader.AbstractC6146e> {

        /* renamed from: a */
        public final AbstractC6950b f26315a;

        public C6951c(AbstractC6950b bVar) {
            this.f26315a = bVar;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(Loader.AbstractC6146e eVar, long j, long j2, boolean z) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(Loader.AbstractC6146e eVar, long j, long j2, IOException iOException, int i) {
            AbstractC6950b bVar = this.f26315a;
            if (bVar != null) {
                DashMediaSource.this.m12023C(iOException);
            }
            return Loader.f23552e;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        public void mo327r(Loader.AbstractC6146e eVar, long j, long j2) {
            boolean z;
            if (this.f26315a != null) {
                synchronized (SntpClient.f26312b) {
                    z = SntpClient.f26313c;
                }
                if (!z) {
                    AbstractC6950b bVar = this.f26315a;
                    DashMediaSource.this.m12023C(new IOException(new ConcurrentModificationException()));
                    return;
                }
                ((DashMediaSource.C0292a) this.f26315a).m12015a();
            }
        }
    }

    /* compiled from: SntpClient.java */
    /* renamed from: tencent.y6.g0$d */
    /* loaded from: classes.dex */
    public static final class C6952d implements Loader.AbstractC6146e {
        public C6952d(C6949a aVar) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: a */
        public void mo321a() {
            Object obj = SntpClient.f26311a;
            synchronized (SntpClient.f26311a) {
                Object obj2 = SntpClient.f26312b;
                synchronized (obj2) {
                    if (!SntpClient.f26313c) {
                        long a = SntpClient.m687a();
                        synchronized (obj2) {
                            SntpClient.f26314d = a;
                            SntpClient.f26313c = true;
                        }
                    }
                }
            }
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: b */
        public void mo320b() {
        }
    }

    /* renamed from: a */
    public static long m687a() {
        synchronized (f26312b) {
        }
        InetAddress byName = InetAddress.getByName("time.android.com");
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (currentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
            } else {
                long j = currentTimeMillis / 1000;
                long j2 = j + 2208988800L;
                bArr[40] = (byte) (j2 >> 24);
                bArr[41] = (byte) (j2 >> 16);
                bArr[42] = (byte) (j2 >> 8);
                bArr[43] = (byte) (j2 >> 0);
                long j3 = ((currentTimeMillis - (j * 1000)) * IjkMediaMeta.AV_CH_WIDE_RIGHT) / 1000;
                bArr[44] = (byte) (j3 >> 24);
                bArr[45] = (byte) (j3 >> 16);
                bArr[46] = (byte) (j3 >> 8);
                bArr[47] = (byte) (Math.random() * 255.0d);
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j4 = (elapsedRealtime2 - elapsedRealtime) + currentTimeMillis;
            long d = m684d(bArr, 24);
            long d2 = m684d(bArr, 32);
            long d3 = m684d(bArr, 40);
            m686b((byte) ((bArr[0] >> 6) & 3), (byte) (bArr[0] & 7), bArr[1] & 255, d3);
            long j5 = (j4 + (((d3 - j4) + (d2 - d)) / 2)) - elapsedRealtime2;
            datagramSocket.close();
            return j5;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static void m686b(byte b, byte b2, int i, long j) {
        if (b == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        } else if (b2 != 4 && b2 != 5) {
            throw new IOException(outline.m3609p(26, "SNTP: Untrusted mode: ", b2));
        } else if (i == 0 || i > 15) {
            throw new IOException(outline.m3609p(36, "SNTP: Untrusted stratum: ", i));
        } else if (j == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    /* renamed from: c */
    public static long m685c(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
            i2 = (i2 & 127) + RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        }
        if ((i3 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
            i3 = (i3 & 127) + RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        }
        if ((i4 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
            i4 = (i4 & 127) + RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        }
        if ((i5 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128) {
            i5 = (i5 & 127) + RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    /* renamed from: d */
    public static long m684d(byte[] bArr, int i) {
        long c = m685c(bArr, i);
        long c2 = m685c(bArr, i + 4);
        if (c == 0 && c2 == 0) {
            return 0L;
        }
        return ((c2 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT) + ((c - 2208988800L) * 1000);
    }
}
