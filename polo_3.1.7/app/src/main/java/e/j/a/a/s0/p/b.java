package e.j.a.a.s0.p;

import e.j.a.a.s0.e;
import e.j.a.a.w0.i0;
import java.util.Collections;
import java.util.List;

/* compiled from: SubripSubtitle.java */
/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: b  reason: collision with root package name */
    public final e.j.a.a.s0.b[] f10497b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f10498c;

    public b(e.j.a.a.s0.b[] bVarArr, long[] jArr) {
        this.f10497b = bVarArr;
        this.f10498c = jArr;
    }

    @Override // e.j.a.a.s0.e
    public int a(long j) {
        int a2 = i0.a(this.f10498c, j, false, false);
        if (a2 < this.f10498c.length) {
            return a2;
        }
        return -1;
    }

    @Override // e.j.a.a.s0.e
    public List<e.j.a.a.s0.b> b(long j) {
        int b2 = i0.b(this.f10498c, j, true, false);
        if (b2 != -1) {
            e.j.a.a.s0.b[] bVarArr = this.f10497b;
            if (bVarArr[b2] != null) {
                return Collections.singletonList(bVarArr[b2]);
            }
        }
        return Collections.emptyList();
    }

    @Override // e.j.a.a.s0.e
    public int a() {
        return this.f10498c.length;
    }

    @Override // e.j.a.a.s0.e
    public long a(int i2) {
        boolean z = true;
        e.j.a.a.w0.e.a(i2 >= 0);
        if (i2 >= this.f10498c.length) {
            z = false;
        }
        e.j.a.a.w0.e.a(z);
        return this.f10498c[i2];
    }
}
