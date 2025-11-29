package e.j.a.a.m0.y;

import com.flurry.android.Constants;
import e.j.a.a.m0.h;
import e.j.a.a.m0.n;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: PsDurationReader.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: c  reason: collision with root package name */
    public boolean f9739c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f9740d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9741e;

    /* renamed from: a  reason: collision with root package name */
    public final f0 f9737a = new f0(0);

    /* renamed from: f  reason: collision with root package name */
    public long f9742f = -9223372036854775807L;

    /* renamed from: g  reason: collision with root package name */
    public long f9743g = -9223372036854775807L;

    /* renamed from: h  reason: collision with root package name */
    public long f9744h = -9223372036854775807L;

    /* renamed from: b  reason: collision with root package name */
    public final e.j.a.a.w0.v f9738b = new e.j.a.a.w0.v();

    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        if (!this.f9741e) {
            return c(hVar, nVar);
        }
        if (this.f9743g == -9223372036854775807L) {
            return a(hVar);
        }
        if (!this.f9740d) {
            return b(hVar, nVar);
        }
        long j = this.f9742f;
        if (j == -9223372036854775807L) {
            return a(hVar);
        }
        this.f9744h = this.f9737a.b(this.f9743g) - this.f9737a.b(j);
        return a(hVar);
    }

    public f0 b() {
        return this.f9737a;
    }

    public boolean c() {
        return this.f9739c;
    }

    public static long c(e.j.a.a.w0.v vVar) {
        int c2 = vVar.c();
        if (vVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        vVar.a(bArr, 0, bArr.length);
        vVar.e(c2);
        if (!a(bArr)) {
            return -9223372036854775807L;
        }
        return b(bArr);
    }

    public final int b(h hVar, n nVar) throws IOException, InterruptedException {
        int min = (int) Math.min(20000L, hVar.a());
        long j = 0;
        if (hVar.getPosition() != j) {
            nVar.f9239a = j;
            return 1;
        }
        this.f9738b.c(min);
        hVar.c();
        hVar.a(this.f9738b.f10906a, 0, min);
        this.f9742f = a(this.f9738b);
        this.f9740d = true;
        return 0;
    }

    public final int c(h hVar, n nVar) throws IOException, InterruptedException {
        long a2 = hVar.a();
        int min = (int) Math.min(20000L, a2);
        long j = a2 - min;
        if (hVar.getPosition() != j) {
            nVar.f9239a = j;
            return 1;
        }
        this.f9738b.c(min);
        hVar.c();
        hVar.a(this.f9738b.f10906a, 0, min);
        this.f9743g = b(this.f9738b);
        this.f9741e = true;
        return 0;
    }

    public final long b(e.j.a.a.w0.v vVar) {
        int c2 = vVar.c();
        for (int d2 = vVar.d() - 4; d2 >= c2; d2--) {
            if (a(vVar.f10906a, d2) == 442) {
                vVar.e(d2 + 4);
                long c3 = c(vVar);
                if (c3 != -9223372036854775807L) {
                    return c3;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long a() {
        return this.f9744h;
    }

    public final int a(h hVar) {
        this.f9738b.a(i0.f10865f);
        this.f9739c = true;
        hVar.c();
        return 0;
    }

    public static long b(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    public final long a(e.j.a.a.w0.v vVar) {
        int d2 = vVar.d();
        for (int c2 = vVar.c(); c2 < d2 - 3; c2++) {
            if (a(vVar.f10906a, c2) == 442) {
                vVar.e(c2 + 4);
                long c3 = c(vVar);
                if (c3 != -9223372036854775807L) {
                    return c3;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final int a(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 24) | ((bArr[i2 + 1] & Constants.UNKNOWN) << 16) | ((bArr[i2 + 2] & Constants.UNKNOWN) << 8);
    }

    public static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }
}
