package com.google.zxing.pdf417.p239a;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.pdf417.a.c */
/* loaded from: classes.dex */
final class BoundingBox {

    /* renamed from: a */
    private final BitMatrix f24278a;

    /* renamed from: b */
    private final ResultPoint f24279b;

    /* renamed from: c */
    private final ResultPoint f24280c;

    /* renamed from: d */
    private final ResultPoint f24281d;

    /* renamed from: e */
    private final ResultPoint f24282e;

    /* renamed from: f */
    private final int f24283f;

    /* renamed from: g */
    private final int f24284g;

    /* renamed from: h */
    private final int f24285h;

    /* renamed from: i */
    private final int f24286i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BoundingBox(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = lVar == null || lVar2 == null;
        z = (lVar3 == null || lVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                lVar = new ResultPoint(0.0f, lVar3.m12664b());
                lVar2 = new ResultPoint(0.0f, lVar4.m12664b());
            } else if (z) {
                lVar3 = new ResultPoint(bVar.m13087f() - 1, lVar.m12664b());
                lVar4 = new ResultPoint(bVar.m13087f() - 1, lVar2.m12664b());
            }
            this.f24278a = bVar;
            this.f24279b = lVar;
            this.f24280c = lVar2;
            this.f24281d = lVar3;
            this.f24282e = lVar4;
            this.f24283f = (int) Math.min(lVar.m12668a(), lVar2.m12668a());
            this.f24284g = (int) Math.max(lVar3.m12668a(), lVar4.m12668a());
            this.f24285h = (int) Math.min(lVar.m12664b(), lVar3.m12664b());
            this.f24286i = (int) Math.max(lVar2.m12664b(), lVar4.m12664b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BoundingBox(BoundingBox cVar) {
        this.f24278a = cVar.f24278a;
        this.f24279b = cVar.m12620e();
        this.f24280c = cVar.m12618g();
        this.f24281d = cVar.m12619f();
        this.f24282e = cVar.m12617h();
        this.f24283f = cVar.m12626a();
        this.f24284g = cVar.m12623b();
        this.f24285h = cVar.m12622c();
        this.f24286i = cVar.m12621d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BoundingBox m12624a(BoundingBox cVar, BoundingBox cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new BoundingBox(cVar.f24278a, cVar.f24279b, cVar.f24280c, cVar2.f24281d, cVar2.f24282e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BoundingBox m12625a(int i, int i2, boolean z) throws NotFoundException {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        ResultPoint lVar4;
        ResultPoint lVar5 = this.f24279b;
        ResultPoint lVar6 = this.f24280c;
        ResultPoint lVar7 = this.f24281d;
        ResultPoint lVar8 = this.f24282e;
        if (i > 0) {
            ResultPoint lVar9 = z ? lVar5 : lVar7;
            int b = ((int) lVar9.m12664b()) - i;
            if (b < 0) {
                b = 0;
            }
            ResultPoint lVar10 = new ResultPoint(lVar9.m12668a(), b);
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
            ResultPoint lVar11 = z ? this.f24280c : this.f24282e;
            int b2 = ((int) lVar11.m12664b()) + i2;
            if (b2 >= this.f24278a.m13086g()) {
                b2 = this.f24278a.m13086g() - 1;
            }
            ResultPoint lVar12 = new ResultPoint(lVar11.m12668a(), b2);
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
        return new BoundingBox(this.f24278a, lVar2, lVar4, lVar, lVar3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12626a() {
        return this.f24283f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12623b() {
        return this.f24284g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12622c() {
        return this.f24285h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m12621d() {
        return this.f24286i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ResultPoint m12620e() {
        return this.f24279b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ResultPoint m12619f() {
        return this.f24281d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public ResultPoint m12618g() {
        return this.f24280c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public ResultPoint m12617h() {
        return this.f24282e;
    }
}
