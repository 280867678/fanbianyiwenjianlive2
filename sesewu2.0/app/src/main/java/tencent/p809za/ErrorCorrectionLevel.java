package tencent.p809za;

/* renamed from: tencent.za.a */
/* loaded from: classes.dex */
public enum ErrorCorrectionLevel {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    private final int bits;

    ErrorCorrectionLevel(int i) {
        this.bits = i;
    }

    /* renamed from: a */
    public int m111a() {
        return this.bits;
    }
}
