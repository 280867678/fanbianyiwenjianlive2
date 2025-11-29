package com.google.p277a.p280b.p281a;

/* renamed from: com.google.a.b.a.a */
/* loaded from: classes.dex */
public enum ErrorCorrectionLevel {
    L(1),
    M(0),
    Q(3),
    H(2);
    

    /* renamed from: e */
    private static final ErrorCorrectionLevel[] f15028e;

    /* renamed from: f */
    private final int f15030f;

    static {
        ErrorCorrectionLevel aVar = L;
        ErrorCorrectionLevel aVar2 = M;
        ErrorCorrectionLevel aVar3 = Q;
        f15028e = new ErrorCorrectionLevel[]{aVar2, aVar, H, aVar3};
    }

    ErrorCorrectionLevel(int i) {
        this.f15030f = i;
    }

    /* renamed from: a */
    public int m9792a() {
        return this.f15030f;
    }
}
