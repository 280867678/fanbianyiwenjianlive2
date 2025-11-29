package tencent.p308j5;

import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p774y6.C6958m0;
import tencent.p774y6.LongArray;

/* renamed from: tencent.j5.d */
/* loaded from: classes.dex */
public final class IndexSeeker implements Seeker {

    /* renamed from: a */
    public final long f11499a;

    /* renamed from: b */
    public final LongArray f11500b;

    /* renamed from: c */
    public final LongArray f11501c;

    /* renamed from: d */
    public long f11502d;

    public IndexSeeker(long j, long j2, long j3) {
        this.f11502d = j;
        this.f11499a = j3;
        LongArray vVar = new LongArray();
        this.f11500b = vVar;
        LongArray vVar2 = new LongArray();
        this.f11501c = vVar2;
        vVar.m582a(0L);
        vVar2.m582a(j2);
    }

    /* renamed from: a */
    public boolean m7831a(long j) {
        LongArray vVar = this.f11500b;
        return j - vVar.m581b(vVar.f26391a - 1) < 100000;
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: b */
    public long mo7823b(long j) {
        return this.f11500b.m581b(C6958m0.m626c(this.f11501c, j, true, true));
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: d */
    public long mo7822d() {
        return this.f11499a;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        int c = C6958m0.m626c(this.f11500b, j, true, true);
        long b = this.f11500b.m581b(c);
        SeekPoint sVar = new SeekPoint(b, this.f11501c.m581b(c));
        if (b != j) {
            LongArray vVar = this.f11500b;
            if (c != vVar.f26391a - 1) {
                int i = c + 1;
                return new SeekMap.C1490a(sVar, new SeekPoint(vVar.m581b(i), this.f11501c.m581b(i)));
            }
        }
        return new SeekMap.C1490a(sVar);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f11502d;
    }
}
