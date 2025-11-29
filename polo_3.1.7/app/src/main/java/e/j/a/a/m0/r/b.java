package e.j.a.a.m0.r;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.c;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.i0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: AmrExtractor.java */
/* loaded from: classes.dex */
public final class b implements g {
    public static final int[] p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] q = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] r = i0.c("#!AMR\n");
    public static final byte[] s = i0.c("#!AMR-WB\n");
    public static final int t = q[8];

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9252a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9253b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9254c;

    /* renamed from: d  reason: collision with root package name */
    public long f9255d;

    /* renamed from: e  reason: collision with root package name */
    public int f9256e;

    /* renamed from: f  reason: collision with root package name */
    public int f9257f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f9258g;

    /* renamed from: h  reason: collision with root package name */
    public long f9259h;

    /* renamed from: i  reason: collision with root package name */
    public int f9260i;
    public int j;
    public long k;
    public i l;
    public q m;
    @Nullable
    public o n;
    public boolean o;

    static {
        a aVar = a.f9251a;
    }

    public b() {
        this(0);
    }

    public static /* synthetic */ g[] b() {
        return new g[]{new b()};
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return c(hVar);
    }

    public final boolean c(h hVar) throws IOException, InterruptedException {
        if (a(hVar, r)) {
            this.f9254c = false;
            hVar.c(r.length);
            return true;
        } else if (!a(hVar, s)) {
            return false;
        } else {
            this.f9254c = true;
            hVar.c(s.length);
            return true;
        }
    }

    public final int d(h hVar) throws IOException, InterruptedException {
        if (this.f9257f == 0) {
            try {
                this.f9256e = b(hVar);
                this.f9257f = this.f9256e;
                if (this.f9260i == -1) {
                    this.f9259h = hVar.getPosition();
                    this.f9260i = this.f9256e;
                }
                if (this.f9260i == this.f9256e) {
                    this.j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a2 = this.m.a(hVar, this.f9257f, true);
        if (a2 == -1) {
            return -1;
        }
        this.f9257f -= a2;
        if (this.f9257f > 0) {
            return 0;
        }
        this.m.a(this.k + this.f9255d, 1, this.f9256e, 0, null);
        this.f9255d += 20000;
        return 0;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public b(int i2) {
        this.f9253b = i2;
        this.f9252a = new byte[1];
        this.f9260i = -1;
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.l = iVar;
        this.m = iVar.a(0, 1);
        iVar.a();
    }

    public final int b(h hVar) throws IOException, InterruptedException {
        hVar.c();
        hVar.a(this.f9252a, 0, 1);
        byte b2 = this.f9252a[0];
        if ((b2 & 131) <= 0) {
            return a((b2 >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b2));
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        if (hVar.getPosition() != 0 || c(hVar)) {
            a();
            int d2 = d(hVar);
            a(hVar.a(), d2);
            return d2;
        }
        throw new ParserException("Could not find AMR header.");
    }

    public final boolean b(int i2) {
        return !this.f9254c && (i2 < 12 || i2 > 14);
    }

    public final boolean c(int i2) {
        return i2 >= 0 && i2 <= 15 && (d(i2) || b(i2));
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9255d = 0L;
        this.f9256e = 0;
        this.f9257f = 0;
        if (j != 0) {
            o oVar = this.n;
            if (oVar instanceof c) {
                this.k = ((c) oVar).d(j);
                return;
            }
        }
        this.k = 0L;
    }

    public final boolean d(int i2) {
        return this.f9254c && (i2 < 10 || i2 > 13);
    }

    public final boolean a(h hVar, byte[] bArr) throws IOException, InterruptedException {
        hVar.c();
        byte[] bArr2 = new byte[bArr.length];
        hVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    public final void a() {
        if (!this.o) {
            this.o = true;
            this.m.a(Format.a((String) null, this.f9254c ? "audio/amr-wb" : "audio/3gpp", (String) null, -1, t, 1, this.f9254c ? 16000 : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    public final int a(int i2) throws ParserException {
        if (c(i2)) {
            return this.f9254c ? q[i2] : p[i2];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f9254c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i2);
        throw new ParserException(sb.toString());
    }

    public final void a(long j, int i2) {
        int i3;
        if (!this.f9258g) {
            if ((this.f9253b & 1) == 0 || j == -1 || !((i3 = this.f9260i) == -1 || i3 == this.f9256e)) {
                this.n = new o.b(-9223372036854775807L);
                this.l.a(this.n);
                this.f9258g = true;
            } else if (this.j >= 20 || i2 == -1) {
                this.n = a(j);
                this.l.a(this.n);
                this.f9258g = true;
            }
        }
    }

    public final o a(long j) {
        return new c(j, this.f9259h, a(this.f9260i, 20000L), this.f9260i);
    }

    public static int a(int i2, long j) {
        return (int) (((i2 * 8) * 1000000) / j);
    }
}
