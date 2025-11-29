package com.fasterxml.jackson.core.p167e;

/* renamed from: com.fasterxml.jackson.core.e.d */
/* loaded from: classes4.dex */
public final class C4802d extends AbstractC4801c {

    /* renamed from: c */
    private static final C4802d f14313c = new C4802d("", 0, 0);

    /* renamed from: d */
    private final int f14314d;

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54151a(int i, int i2, int i3) {
        return false;
    }

    C4802d(String str, int i, int i2) {
        super(str, i);
        this.f14314d = i2;
    }

    /* renamed from: b */
    public static C4802d m54154b() {
        return f14313c;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54153a(int i) {
        return i == this.f14314d;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54152a(int i, int i2) {
        return i == this.f14314d && i2 == 0;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54148a(int[] iArr, int i) {
        return i == 1 && iArr[0] == this.f14314d;
    }
}
