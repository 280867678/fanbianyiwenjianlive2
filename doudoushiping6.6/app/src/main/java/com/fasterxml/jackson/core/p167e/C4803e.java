package com.fasterxml.jackson.core.p167e;

/* renamed from: com.fasterxml.jackson.core.e.e */
/* loaded from: classes4.dex */
public final class C4803e extends AbstractC4801c {

    /* renamed from: c */
    private final int f14315c;

    /* renamed from: d */
    private final int f14316d;

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54153a(int i) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54151a(int i, int i2, int i3) {
        return false;
    }

    C4803e(String str, int i, int i2, int i3) {
        super(str, i);
        this.f14315c = i2;
        this.f14316d = i3;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54152a(int i, int i2) {
        return i == this.f14315c && i2 == this.f14316d;
    }

    @Override // com.fasterxml.jackson.core.p167e.AbstractC4801c
    /* renamed from: a */
    public boolean mo54148a(int[] iArr, int i) {
        return i == 2 && iArr[0] == this.f14315c && iArr[1] == this.f14316d;
    }
}
