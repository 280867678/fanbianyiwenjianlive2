package com.fasterxml.jackson.core.p167e;

/* renamed from: com.fasterxml.jackson.core.e.f */
/* loaded from: classes4.dex */
public final class C4804f extends AbstractC4801c {

    /* renamed from: c */
    private final int f14317c;

    /* renamed from: d */
    private final int f14318d;

    /* renamed from: e */
    private final int f14319e;

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54153a(int i) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54152a(int i, int i2) {
        return false;
    }

    C4804f(String str, int i, int i2, int i3, int i4) {
        super(str, i);
        this.f14317c = i2;
        this.f14318d = i3;
        this.f14319e = i4;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54151a(int i, int i2, int i3) {
        return this.f14317c == i && this.f14318d == i2 && this.f14319e == i3;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54148a(int[] iArr, int i) {
        return i == 3 && iArr[0] == this.f14317c && iArr[1] == this.f14318d && iArr[2] == this.f14319e;
    }
}
