package e.j.a.a.r0;

import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.e0;
import e.j.a.a.j0.e;
import e.j.a.a.r0.y;
import e.j.a.a.t0.f;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.io.IOException;

/* compiled from: ClippingMediaPeriod.java */
/* loaded from: classes.dex */
public final class o implements y, y.a {

    /* renamed from: b  reason: collision with root package name */
    public final y f10302b;

    /* renamed from: c  reason: collision with root package name */
    public y.a f10303c;

    /* renamed from: d  reason: collision with root package name */
    public a[] f10304d = new a[0];

    /* renamed from: e  reason: collision with root package name */
    public long f10305e;

    /* renamed from: f  reason: collision with root package name */
    public long f10306f;

    /* renamed from: g  reason: collision with root package name */
    public long f10307g;

    /* compiled from: ClippingMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class a implements d0 {

        /* renamed from: b  reason: collision with root package name */
        public final d0 f10308b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f10309c;

        public a(d0 d0Var) {
            this.f10308b = d0Var;
        }

        @Override // e.j.a.a.r0.d0
        public void a() throws IOException {
            this.f10308b.a();
        }

        public void b() {
            this.f10309c = false;
        }

        @Override // e.j.a.a.r0.d0
        public int d(long j) {
            if (o.this.a()) {
                return -3;
            }
            return this.f10308b.d(j);
        }

        @Override // e.j.a.a.r0.d0
        public boolean isReady() {
            return !o.this.a() && this.f10308b.isReady();
        }

        @Override // e.j.a.a.r0.d0
        public int a(e.j.a.a.o oVar, e eVar, boolean z) {
            if (o.this.a()) {
                return -3;
            }
            if (this.f10309c) {
                eVar.e(4);
                return -4;
            }
            int a2 = this.f10308b.a(oVar, eVar, z);
            if (a2 == -5) {
                Format format = oVar.f9797a;
                if (!(format.x == 0 && format.y == 0)) {
                    int i2 = 0;
                    int i3 = o.this.f10306f != 0 ? 0 : format.x;
                    if (o.this.f10307g == Long.MIN_VALUE) {
                        i2 = format.y;
                    }
                    oVar.f9797a = format.a(i3, i2);
                }
                return -5;
            }
            long j = o.this.f10307g;
            if (j == Long.MIN_VALUE || ((a2 != -4 || eVar.f9097e < j) && (a2 != -3 || o.this.f() != Long.MIN_VALUE))) {
                return a2;
            }
            eVar.b();
            eVar.e(4);
            this.f10309c = true;
            return -4;
        }
    }

    public o(y yVar, boolean z, long j, long j2) {
        this.f10302b = yVar;
        this.f10305e = z ? j : -9223372036854775807L;
        this.f10306f = j;
        this.f10307g = j2;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long b() {
        long b2 = this.f10302b.b();
        if (b2 != Long.MIN_VALUE) {
            long j = this.f10307g;
            if (j == Long.MIN_VALUE || b2 < j) {
                return b2;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // e.j.a.a.r0.y
    public void c() throws IOException {
        this.f10302b.c();
    }

    @Override // e.j.a.a.r0.y
    public long d() {
        if (a()) {
            long j = this.f10305e;
            this.f10305e = -9223372036854775807L;
            long d2 = d();
            return d2 != -9223372036854775807L ? d2 : j;
        }
        long d3 = this.f10302b.d();
        if (d3 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        e.j.a.a.w0.e.b(d3 >= this.f10306f);
        long j2 = this.f10307g;
        if (j2 != Long.MIN_VALUE && d3 > j2) {
            z = false;
        }
        e.j.a.a.w0.e.b(z);
        return d3;
    }

    @Override // e.j.a.a.r0.y
    public TrackGroupArray e() {
        return this.f10302b.e();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long f() {
        long f2 = this.f10302b.f();
        if (f2 != Long.MIN_VALUE) {
            long j = this.f10307g;
            if (j == Long.MIN_VALUE || f2 < j) {
                return f2;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // e.j.a.a.r0.y
    public void a(y.a aVar, long j) {
        this.f10303c = aVar;
        this.f10302b.a(this, j);
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public void c(long j) {
        this.f10302b.c(j);
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public boolean b(long j) {
        return this.f10302b.b(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L_0x0065;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // e.j.a.a.r0.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(e.j.a.a.t0.f[] r13, boolean[] r14, e.j.a.a.r0.d0[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            e.j.a.a.r0.o$a[] r2 = new e.j.a.a.r0.o.a[r2]
            r0.f10304d = r2
            int r2 = r1.length
            e.j.a.a.r0.d0[] r9 = new e.j.a.a.r0.d0[r2]
            r10 = 0
            r2 = 0
        L_0x000c:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L_0x0025
            e.j.a.a.r0.o$a[] r3 = r0.f10304d
            r4 = r1[r2]
            e.j.a.a.r0.o$a r4 = (e.j.a.a.r0.o.a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L_0x0020
            r3 = r3[r2]
            e.j.a.a.r0.d0 r11 = r3.f10308b
        L_0x0020:
            r9[r2] = r11
            int r2 = r2 + 1
            goto L_0x000c
        L_0x0025:
            e.j.a.a.r0.y r2 = r0.f10302b
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.a(r3, r4, r5, r6, r7)
            boolean r4 = r12.a()
            if (r4 == 0) goto L_0x0047
            long r4 = r0.f10306f
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0047
            r6 = r13
            boolean r4 = a(r4, r13)
            if (r4 == 0) goto L_0x0047
            r4 = r2
            goto L_0x004c
        L_0x0047:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x004c:
            r0.f10305e = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L_0x0067
            long r4 = r0.f10306f
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0065
            long r4 = r0.f10307g
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0067
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0065
            goto L_0x0067
        L_0x0065:
            r4 = 0
            goto L_0x0068
        L_0x0067:
            r4 = 1
        L_0x0068:
            e.j.a.a.w0.e.b(r4)
        L_0x006b:
            int r4 = r1.length
            if (r10 >= r4) goto L_0x0099
            r4 = r9[r10]
            if (r4 != 0) goto L_0x0077
            e.j.a.a.r0.o$a[] r4 = r0.f10304d
            r4[r10] = r11
            goto L_0x0090
        L_0x0077:
            r4 = r1[r10]
            if (r4 == 0) goto L_0x0085
            e.j.a.a.r0.o$a[] r4 = r0.f10304d
            r4 = r4[r10]
            e.j.a.a.r0.d0 r4 = r4.f10308b
            r5 = r9[r10]
            if (r4 == r5) goto L_0x0090
        L_0x0085:
            e.j.a.a.r0.o$a[] r4 = r0.f10304d
            e.j.a.a.r0.o$a r5 = new e.j.a.a.r0.o$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L_0x0090:
            e.j.a.a.r0.o$a[] r4 = r0.f10304d
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L_0x006b
        L_0x0099:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.o.a(e.j.a.a.t0.f[], boolean[], e.j.a.a.r0.d0[], boolean[], long):long");
    }

    /* renamed from: b */
    public void a(y yVar) {
        this.f10303c.a((y.a) this);
    }

    public final e0 b(long j, e0 e0Var) {
        long b2 = i0.b(e0Var.f8885a, 0L, j - this.f10306f);
        long j2 = e0Var.f8886b;
        long j3 = this.f10307g;
        long b3 = i0.b(j2, 0L, j3 == Long.MIN_VALUE ? RecyclerView.FOREVER_NS : j3 - j);
        return (b2 == e0Var.f8885a && b3 == e0Var.f8886b) ? e0Var : new e0(b2, b3);
    }

    @Override // e.j.a.a.r0.y
    public void a(long j, boolean z) {
        this.f10302b.a(j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L_0x0035;
     */
    @Override // e.j.a.a.r0.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f10305e = r0
            e.j.a.a.r0.o$a[] r0 = r6.f10304d
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x000c:
            if (r3 >= r1) goto L_0x0018
            r4 = r0[r3]
            if (r4 == 0) goto L_0x0015
            r4.b()
        L_0x0015:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0018:
            e.j.a.a.r0.y r0 = r6.f10302b
            long r0 = r0.a(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0034
            long r7 = r6.f10306f
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x0035
            long r7 = r6.f10307g
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0034
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            e.j.a.a.w0.e.b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.o.a(long):long");
    }

    @Override // e.j.a.a.r0.y
    public long a(long j, e0 e0Var) {
        long j2 = this.f10306f;
        if (j == j2) {
            return j2;
        }
        return this.f10302b.a(j, b(j, e0Var));
    }

    @Override // e.j.a.a.r0.y.a
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void a2(y yVar) {
        this.f10303c.a((y) this);
    }

    public boolean a() {
        return this.f10305e != -9223372036854775807L;
    }

    public static boolean a(long j, f[] fVarArr) {
        if (j != 0) {
            for (f fVar : fVarArr) {
                if (!(fVar == null || r.j(fVar.f().f2379h))) {
                    return true;
                }
            }
        }
        return false;
    }
}
