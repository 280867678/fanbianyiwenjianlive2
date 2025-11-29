package e.j.a.a.r0.i0;

import e.j.a.a.m0.f;
import e.j.a.a.m0.q;
import e.j.a.a.r0.c0;
import e.j.a.a.r0.i0.e;
import e.j.a.a.w0.o;

/* compiled from: BaseMediaChunkOutput.java */
/* loaded from: classes.dex */
public final class c implements e.b {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f9920a;

    /* renamed from: b  reason: collision with root package name */
    public final c0[] f9921b;

    public c(int[] iArr, c0[] c0VarArr) {
        this.f9920a = iArr;
        this.f9921b = c0VarArr;
    }

    @Override // e.j.a.a.r0.i0.e.b
    public q a(int i2, int i3) {
        int i4 = 0;
        while (true) {
            int[] iArr = this.f9920a;
            if (i4 >= iArr.length) {
                o.b("BaseMediaChunkOutput", "Unmatched track of type: " + i3);
                return new f();
            } else if (i3 == iArr[i4]) {
                return this.f9921b[i4];
            } else {
                i4++;
            }
        }
    }

    public int[] a() {
        int[] iArr = new int[this.f9921b.length];
        int i2 = 0;
        while (true) {
            c0[] c0VarArr = this.f9921b;
            if (i2 >= c0VarArr.length) {
                return iArr;
            }
            if (c0VarArr[i2] != null) {
                iArr[i2] = c0VarArr[i2].i();
            }
            i2++;
        }
    }

    public void a(long j) {
        c0[] c0VarArr;
        for (c0 c0Var : this.f9921b) {
            if (c0Var != null) {
                c0Var.c(j);
            }
        }
    }
}
