package e.j.a.a.m0.u;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.k;
import e.j.a.a.m0.l;
import e.j.a.a.m0.m;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.o0.g.b;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;

/* compiled from: Mp3Extractor.java */
/* loaded from: classes.dex */
public final class e implements g {
    public static final b.a o = b.f9323a;
    public static final int p = i0.b("Xing");
    public static final int q = i0.b("Info");
    public static final int r = i0.b("VBRI");

    /* renamed from: a  reason: collision with root package name */
    public final int f9327a;

    /* renamed from: b  reason: collision with root package name */
    public final long f9328b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9329c;

    /* renamed from: d  reason: collision with root package name */
    public final m f9330d;

    /* renamed from: e  reason: collision with root package name */
    public final k f9331e;

    /* renamed from: f  reason: collision with root package name */
    public final l f9332f;

    /* renamed from: g  reason: collision with root package name */
    public i f9333g;

    /* renamed from: h  reason: collision with root package name */
    public q f9334h;

    /* renamed from: i  reason: collision with root package name */
    public int f9335i;
    public Metadata j;
    public a k;
    public long l;
    public long m;
    public int n;

    /* compiled from: Mp3Extractor.java */
    /* loaded from: classes.dex */
    public interface a extends o {
        long a();

        long a(long j);
    }

    static {
        e.j.a.a.m0.u.a aVar = e.j.a.a.m0.u.a.f9322a;
    }

    public e() {
        this(0);
    }

    public static /* synthetic */ boolean a(int i2, int i3, int i4, int i5, int i6) {
        return (i3 == 67 && i4 == 79 && i5 == 77 && (i6 == 77 || i2 == 2)) || (i3 == 77 && i4 == 76 && i5 == 76 && (i6 == 84 || i2 == 2));
    }

    public static boolean a(int i2, long j) {
        return ((long) (i2 & (-128000))) == (j & (-128000));
    }

    public static /* synthetic */ g[] a() {
        return new g[]{new e()};
    }

    public final a b(h hVar) throws IOException, InterruptedException {
        hVar.a(this.f9329c.f10906a, 0, 4);
        this.f9329c.e(0);
        m.a(this.f9329c.i(), this.f9330d);
        return new c(hVar.a(), hVar.getPosition(), this.f9330d);
    }

    public final a c(h hVar) throws IOException, InterruptedException {
        int i2;
        v vVar = new v(this.f9330d.f9234c);
        hVar.a(vVar.f10906a, 0, this.f9330d.f9234c);
        m mVar = this.f9330d;
        int i3 = mVar.f9232a & 1;
        int i4 = mVar.f9236e;
        if (i3 != 0) {
            if (i4 != 1) {
                i2 = 36;
            }
            i2 = 21;
        } else {
            if (i4 == 1) {
                i2 = 13;
            }
            i2 = 21;
        }
        int a2 = a(vVar, i2);
        if (a2 == p || a2 == q) {
            g a3 = g.a(hVar.a(), hVar.getPosition(), this.f9330d, vVar);
            if (a3 != null && !this.f9331e.a()) {
                hVar.c();
                hVar.a(i2 + TbsListener.ErrorCode.NEEDDOWNLOAD_2);
                hVar.a(this.f9329c.f10906a, 0, 3);
                this.f9329c.e(0);
                this.f9331e.a(this.f9329c.x());
            }
            hVar.c(this.f9330d.f9234c);
            return (a3 == null || a3.b() || a2 != q) ? a3 : b(hVar);
        } else if (a2 == r) {
            f a4 = f.a(hVar.a(), hVar.getPosition(), this.f9330d, vVar);
            hVar.c(this.f9330d.f9234c);
            return a4;
        } else {
            hVar.c();
            return null;
        }
    }

    public final boolean d(h hVar) throws IOException, InterruptedException {
        return (this.k != null && hVar.b() == this.k.a()) || !hVar.b(this.f9329c.f10906a, 0, 4, true);
    }

    public final int e(h hVar) throws IOException, InterruptedException {
        m mVar;
        if (this.n == 0) {
            hVar.c();
            if (d(hVar)) {
                return -1;
            }
            this.f9329c.e(0);
            int i2 = this.f9329c.i();
            if (!a(i2, this.f9335i) || m.a(i2) == -1) {
                hVar.c(1);
                this.f9335i = 0;
                return 0;
            }
            m.a(i2, this.f9330d);
            if (this.l == -9223372036854775807L) {
                this.l = this.k.a(hVar.getPosition());
                if (this.f9328b != -9223372036854775807L) {
                    this.l += this.f9328b - this.k.a(0L);
                }
            }
            this.n = this.f9330d.f9234c;
        }
        int a2 = this.f9334h.a(hVar, this.n, true);
        if (a2 == -1) {
            return -1;
        }
        this.n -= a2;
        if (this.n > 0) {
            return 0;
        }
        this.f9334h.a(this.l + ((this.m * 1000000) / mVar.f9235d), 1, this.f9330d.f9234c, 0, null);
        this.m += this.f9330d.f9238g;
        this.n = 0;
        return 0;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public e(int i2) {
        this(i2, -9223372036854775807L);
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return a(hVar, true);
    }

    public e(int i2, long j) {
        this.f9327a = i2;
        this.f9328b = j;
        this.f9329c = new v(10);
        this.f9330d = new m();
        this.f9331e = new k();
        this.l = -9223372036854775807L;
        this.f9332f = new l();
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9333g = iVar;
        this.f9334h = this.f9333g.a(0, 1);
        this.f9333g.a();
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9335i = 0;
        this.l = -9223372036854775807L;
        this.m = 0L;
        this.n = 0;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        if (this.f9335i == 0) {
            try {
                a(hVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.k == null) {
            a c2 = c(hVar);
            d a2 = a(this.j, hVar.getPosition());
            if (a2 != null) {
                this.k = a2;
            } else if (c2 != null) {
                this.k = c2;
            }
            a aVar = this.k;
            if (aVar == null || (!aVar.b() && (this.f9327a & 1) != 0)) {
                this.k = b(hVar);
            }
            this.f9333g.a(this.k);
            q qVar = this.f9334h;
            m mVar = this.f9330d;
            String str = mVar.f9233b;
            int i2 = mVar.f9236e;
            int i3 = mVar.f9235d;
            k kVar = this.f9331e;
            qVar.a(Format.a((String) null, str, (String) null, -1, 4096, i2, i3, -1, kVar.f9227a, kVar.f9228b, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f9327a & 2) != 0 ? null : this.j));
        }
        return e(hVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
        if (r12 == false) goto L_0x00a9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
        r11.c(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
        r11.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
        r10.f9335i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(e.j.a.a.m0.h r11, boolean r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r10 = this;
            if (r12 == 0) goto L_0x0005
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0007
        L_0x0005:
            r0 = 131072(0x20000, float:1.83671E-40)
        L_0x0007:
            r11.c()
            long r1 = r11.getPosition()
            r3 = 0
            r5 = 1
            r6 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0045
            int r1 = r10.f9327a
            r1 = r1 & 2
            if (r1 != 0) goto L_0x001e
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 == 0) goto L_0x0023
            r1 = 0
            goto L_0x0025
        L_0x0023:
            e.j.a.a.o0.g.b$a r1 = e.j.a.a.m0.u.e.o
        L_0x0025:
            e.j.a.a.m0.l r2 = r10.f9332f
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.a(r11, r1)
            r10.j = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r10.j
            if (r1 == 0) goto L_0x0036
            e.j.a.a.m0.k r2 = r10.f9331e
            r2.a(r1)
        L_0x0036:
            long r1 = r11.b()
            int r2 = (int) r1
            if (r12 != 0) goto L_0x0040
            r11.c(r2)
        L_0x0040:
            r4 = r2
            r1 = 0
            r2 = 0
            r3 = 0
            goto L_0x0049
        L_0x0045:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0049:
            boolean r7 = r10.d(r11)
            if (r7 == 0) goto L_0x0058
            if (r2 <= 0) goto L_0x0052
            goto L_0x00a2
        L_0x0052:
            java.io.EOFException r11 = new java.io.EOFException
            r11.<init>()
            throw r11
        L_0x0058:
            e.j.a.a.w0.v r7 = r10.f9329c
            r7.e(r6)
            e.j.a.a.w0.v r7 = r10.f9329c
            int r7 = r7.i()
            if (r1 == 0) goto L_0x006c
            long r8 = (long) r1
            boolean r8 = a(r7, r8)
            if (r8 == 0) goto L_0x0073
        L_0x006c:
            int r8 = e.j.a.a.m0.m.a(r7)
            r9 = -1
            if (r8 != r9) goto L_0x0094
        L_0x0073:
            int r1 = r3 + 1
            if (r3 != r0) goto L_0x0082
            if (r12 == 0) goto L_0x007a
            return r6
        L_0x007a:
            com.google.android.exoplayer2.ParserException r11 = new com.google.android.exoplayer2.ParserException
            java.lang.String r12 = "Searched too many bytes."
            r11.<init>(r12)
            throw r11
        L_0x0082:
            if (r12 == 0) goto L_0x008d
            r11.c()
            int r2 = r4 + r1
            r11.a(r2)
            goto L_0x0090
        L_0x008d:
            r11.c(r5)
        L_0x0090:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L_0x0049
        L_0x0094:
            int r2 = r2 + 1
            if (r2 != r5) goto L_0x009f
            e.j.a.a.m0.m r1 = r10.f9330d
            e.j.a.a.m0.m.a(r7, r1)
            r1 = r7
            goto L_0x00af
        L_0x009f:
            r7 = 4
            if (r2 != r7) goto L_0x00af
        L_0x00a2:
            if (r12 == 0) goto L_0x00a9
            int r4 = r4 + r3
            r11.c(r4)
            goto L_0x00ac
        L_0x00a9:
            r11.c()
        L_0x00ac:
            r10.f9335i = r1
            return r5
        L_0x00af:
            int r8 = r8 + (-4)
            r11.a(r8)
            goto L_0x0049
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.u.e.a(e.j.a.a.m0.h, boolean):boolean");
    }

    public static int a(v vVar, int i2) {
        if (vVar.d() >= i2 + 4) {
            vVar.e(i2);
            int i3 = vVar.i();
            if (i3 == p || i3 == q) {
                return i3;
            }
        }
        if (vVar.d() < 40) {
            return 0;
        }
        vVar.e(36);
        int i4 = vVar.i();
        int i5 = r;
        if (i4 == i5) {
            return i5;
        }
        return 0;
    }

    @Nullable
    public static d a(Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int n = metadata.n();
        for (int i2 = 0; i2 < n; i2++) {
            Metadata.Entry a2 = metadata.a(i2);
            if (a2 instanceof MlltFrame) {
                return d.a(j, (MlltFrame) a2);
            }
        }
        return null;
    }
}
