package com.google.android.exoplayer2.p194c;

/* renamed from: com.google.android.exoplayer2.c.a */
/* loaded from: classes4.dex */
public abstract class AbstractC6027a {

    /* renamed from: a */
    private int f17799a;

    /* renamed from: a */
    public void mo48456a() {
        this.f17799a = 0;
    }

    /* renamed from: x_ */
    public final boolean m50774x_() {
        return m50776d(Integer.MIN_VALUE);
    }

    /* renamed from: c */
    public final boolean m50779c() {
        return m50776d(4);
    }

    /* renamed from: d */
    public final boolean m50777d() {
        return m50776d(1);
    }

    /* renamed from: d_ */
    public final void m50775d_(int i) {
        this.f17799a = i;
    }

    /* renamed from: b */
    public final void m50780b(int i) {
        this.f17799a = i | this.f17799a;
    }

    /* renamed from: c */
    public final void m50778c(int i) {
        this.f17799a = (i ^ (-1)) & this.f17799a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final boolean m50776d(int i) {
        return (this.f17799a & i) == i;
    }
}
