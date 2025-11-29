package com.google.zxing.pdf417.p259a;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.pdf417.a.c */
/* loaded from: classes2.dex */
final class BoundingBox {

    /* renamed from: a */
    private final BitMatrix f26304a;

    /* renamed from: b */
    private final ResultPoint f26305b;

    /* renamed from: c */
    private final ResultPoint f26306c;

    /* renamed from: d */
    private final ResultPoint f26307d;

    /* renamed from: e */
    private final ResultPoint f26308e;

    /* renamed from: f */
    private final int f26309f;

    /* renamed from: g */
    private final int f26310g;

    /* renamed from: h */
    private final int f26311h;

    /* renamed from: i */
    private final int f26312i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BoundingBox(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = lVar == null || lVar2 == null;
        z = (lVar3 == null || lVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                lVar = new ResultPoint(0.0f, lVar3.m15249b());
                lVar2 = new ResultPoint(0.0f, lVar4.m15249b());
            } else if (z) {
                lVar3 = new ResultPoint(bVar.m15672f() - 1, lVar.m15249b());
                lVar4 = new ResultPoint(bVar.m15672f() - 1, lVar2.m15249b());
            }
            this.f26304a = bVar;
            this.f26305b = lVar;
            this.f26306c = lVar2;
            this.f26307d = lVar3;
            this.f26308e = lVar4;
            this.f26309f = (int) Math.min(lVar.m15253a(), lVar2.m15253a());
            this.f26310g = (int) Math.max(lVar3.m15253a(), lVar4.m15253a());
            this.f26311h = (int) Math.min(lVar.m15249b(), lVar3.m15249b());
            this.f26312i = (int) Math.max(lVar2.m15249b(), lVar4.m15249b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BoundingBox(BoundingBox cVar) {
        this.f26304a = cVar.f26304a;
        this.f26305b = cVar.m15205e();
        this.f26306c = cVar.m15203g();
        this.f26307d = cVar.m15204f();
        this.f26308e = cVar.m15202h();
        this.f26309f = cVar.m15211a();
        this.f26310g = cVar.m15208b();
        this.f26311h = cVar.m15207c();
        this.f26312i = cVar.m15206d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BoundingBox m15209a(BoundingBox cVar, BoundingBox cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new BoundingBox(cVar.f26304a, cVar.f26305b, cVar.f26306c, cVar2.f26307d, cVar2.f26308e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BoundingBox m15210a(int i, int i2, boolean z) throws NotFoundException {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        ResultPoint lVar4;
        ResultPoint lVar5 = this.f26305b;
        ResultPoint lVar6 = this.f26306c;
        ResultPoint lVar7 = this.f26307d;
        ResultPoint lVar8 = this.f26308e;
        if (i > 0) {
            ResultPoint lVar9 = z ? lVar5 : lVar7;
            int b = ((int) lVar9.m15249b()) - i;
            if (b < 0) {
                b = 0;
            }
            ResultPoint lVar10 = new ResultPoint(lVar9.m15253a(), b);
            if (z) {
                lVar2 = lVar10;
                lVar = lVar7;
            } else {
                lVar = lVar10;
                lVar2 = lVar5;
            }
        } else {
            lVar2 = lVar5;
            lVar = lVar7;
        }
        if (i2 > 0) {
            ResultPoint lVar11 = z ? this.f26306c : this.f26308e;
            int b2 = ((int) lVar11.m15249b()) + i2;
            if (b2 >= this.f26304a.m15671g()) {
                b2 = this.f26304a.m15671g() - 1;
            }
            ResultPoint lVar12 = new ResultPoint(lVar11.m15253a(), b2);
            if (z) {
                lVar4 = lVar12;
                lVar3 = lVar8;
            } else {
                lVar3 = lVar12;
                lVar4 = lVar6;
            }
        } else {
            lVar4 = lVar6;
            lVar3 = lVar8;
        }
        return new BoundingBox(this.f26304a, lVar2, lVar4, lVar, lVar3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15211a() {
        return this.f26309f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15208b() {
        return this.f26310g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15207c() {
        return this.f26311h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15206d() {
        return this.f26312i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ResultPoint m15205e() {
        return this.f26305b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ResultPoint m15204f() {
        return this.f26307d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public ResultPoint m15203g() {
        return this.f26306c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public ResultPoint m15202h() {
        return this.f26308e;
    }
}
