package p067e.p170j.p222b.p239t.p240e;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.t.e.c */
/* loaded from: classes.dex */
public final class BoundingBox {

    /* renamed from: a */
    public final BitMatrix f16911a;

    /* renamed from: b */
    public final ResultPoint f16912b;

    /* renamed from: c */
    public final ResultPoint f16913c;

    /* renamed from: d */
    public final ResultPoint f16914d;

    /* renamed from: e */
    public final ResultPoint f16915e;

    /* renamed from: f */
    public final int f16916f;

    /* renamed from: g */
    public final int f16917g;

    /* renamed from: h */
    public final int f16918h;

    /* renamed from: i */
    public final int f16919i;

    public BoundingBox(BitMatrix bVar, ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = kVar == null || kVar2 == null;
        z = (kVar3 == null || kVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                kVar = new ResultPoint(0.0f, kVar3.m5904b());
                kVar2 = new ResultPoint(0.0f, kVar4.m5904b());
            } else if (z) {
                kVar3 = new ResultPoint(bVar.m5810f() - 1, kVar.m5904b());
                kVar4 = new ResultPoint(bVar.m5810f() - 1, kVar2.m5904b());
            }
            this.f16911a = bVar;
            this.f16912b = kVar;
            this.f16913c = kVar2;
            this.f16914d = kVar3;
            this.f16915e = kVar4;
            this.f16916f = (int) Math.min(kVar.m5908a(), kVar2.m5908a());
            this.f16917g = (int) Math.max(kVar3.m5908a(), kVar4.m5908a());
            this.f16918h = (int) Math.min(kVar.m5904b(), kVar3.m5904b());
            this.f16919i = (int) Math.max(kVar2.m5904b(), kVar4.m5904b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static BoundingBox m5421a(BoundingBox cVar, BoundingBox cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new BoundingBox(cVar.f16911a, cVar.f16912b, cVar.f16913c, cVar2.f16914d, cVar2.f16915e);
    }

    /* renamed from: b */
    public ResultPoint m5420b() {
        return this.f16915e;
    }

    /* renamed from: c */
    public int m5419c() {
        return this.f16917g;
    }

    /* renamed from: d */
    public int m5418d() {
        return this.f16919i;
    }

    /* renamed from: e */
    public int m5417e() {
        return this.f16916f;
    }

    /* renamed from: f */
    public int m5416f() {
        return this.f16918h;
    }

    /* renamed from: g */
    public ResultPoint m5415g() {
        return this.f16912b;
    }

    /* renamed from: h */
    public ResultPoint m5414h() {
        return this.f16914d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BoundingBox m5422a(int i, int i2, boolean z) throws NotFoundException {
        ResultPoint kVar;
        ResultPoint kVar2;
        ResultPoint kVar3;
        ResultPoint kVar4;
        ResultPoint kVar5 = this.f16912b;
        ResultPoint kVar6 = this.f16913c;
        ResultPoint kVar7 = this.f16914d;
        ResultPoint kVar8 = this.f16915e;
        if (i > 0) {
            ResultPoint kVar9 = z ? kVar5 : kVar7;
            int b = ((int) kVar9.m5904b()) - i;
            if (b < 0) {
                b = 0;
            }
            ResultPoint kVar10 = new ResultPoint(kVar9.m5908a(), b);
            if (z) {
                kVar2 = kVar10;
            } else {
                kVar = kVar10;
                kVar2 = kVar5;
                if (i2 <= 0) {
                    ResultPoint kVar11 = z ? this.f16913c : this.f16915e;
                    int b2 = ((int) kVar11.m5904b()) + i2;
                    if (b2 >= this.f16911a.m5812d()) {
                        b2 = this.f16911a.m5812d() - 1;
                    }
                    ResultPoint kVar12 = new ResultPoint(kVar11.m5908a(), b2);
                    if (z) {
                        kVar4 = kVar12;
                    } else {
                        kVar3 = kVar12;
                        kVar4 = kVar6;
                        return new BoundingBox(this.f16911a, kVar2, kVar4, kVar, kVar3);
                    }
                } else {
                    kVar4 = kVar6;
                }
                kVar3 = kVar8;
                return new BoundingBox(this.f16911a, kVar2, kVar4, kVar, kVar3);
            }
        } else {
            kVar2 = kVar5;
        }
        kVar = kVar7;
        if (i2 <= 0) {
        }
        kVar3 = kVar8;
        return new BoundingBox(this.f16911a, kVar2, kVar4, kVar, kVar3);
    }

    /* renamed from: a */
    public ResultPoint m5423a() {
        return this.f16913c;
    }

    public BoundingBox(BoundingBox cVar) {
        this.f16911a = cVar.f16911a;
        this.f16912b = cVar.m5415g();
        this.f16913c = cVar.m5423a();
        this.f16914d = cVar.m5414h();
        this.f16915e = cVar.m5420b();
        this.f16916f = cVar.m5417e();
        this.f16917g = cVar.m5419c();
        this.f16918h = cVar.m5416f();
        this.f16919i = cVar.m5418d();
    }
}
