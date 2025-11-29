package com.google.android.exoplayer2.decoder;

/* renamed from: com.google.android.exoplayer2.decoder.a */
/* loaded from: classes.dex */
public abstract class Buffer {

    /* renamed from: a */
    private int f15698a;

    /* renamed from: a */
    public void mo23761a() {
        this.f15698a = 0;
    }

    /* renamed from: j_ */
    public final boolean m25990j_() {
        return m25992d(Integer.MIN_VALUE);
    }

    /* renamed from: c */
    public final boolean m25995c() {
        return m25992d(4);
    }

    /* renamed from: d */
    public final boolean m25993d() {
        return m25992d(1);
    }

    /* renamed from: d_ */
    public final void m25991d_(int i) {
        this.f15698a = i;
    }

    /* renamed from: b */
    public final void m25996b(int i) {
        this.f15698a = i | this.f15698a;
    }

    /* renamed from: c */
    public final void m25994c(int i) {
        this.f15698a = (~i) & this.f15698a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final boolean m25992d(int i) {
        return (this.f15698a & i) == i;
    }
}
