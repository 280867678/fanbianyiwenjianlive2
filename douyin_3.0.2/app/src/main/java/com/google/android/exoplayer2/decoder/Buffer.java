package com.google.android.exoplayer2.decoder;

/* renamed from: com.google.android.exoplayer2.decoder.a */
/* loaded from: classes.dex */
public abstract class Buffer {

    /* renamed from: a */
    private int f13672a;

    /* renamed from: a */
    public void mo21176a() {
        this.f13672a = 0;
    }

    /* renamed from: k_ */
    public final boolean m23405k_() {
        return m23406d(Integer.MIN_VALUE);
    }

    /* renamed from: c */
    public final boolean m23409c() {
        return m23406d(4);
    }

    /* renamed from: d */
    public final boolean m23407d() {
        return m23406d(1);
    }

    /* renamed from: b_ */
    public final void m23410b_(int i) {
        this.f13672a = i;
    }

    /* renamed from: b */
    public final void m23411b(int i) {
        this.f13672a = i | this.f13672a;
    }

    /* renamed from: c */
    public final void m23408c(int i) {
        this.f13672a = (~i) & this.f13672a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final boolean m23406d(int i) {
        return (this.f13672a & i) == i;
    }
}
