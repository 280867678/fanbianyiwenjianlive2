package p067e.slzhibo.library.ui.view.divider.decoration;

import android.support.annotation.ColorInt;

/* renamed from: e.t.a.h.f.c.a.c */
/* loaded from: classes2.dex */
public class Y_DividerBuilder {

    /* renamed from: a */
    public Y_SideLine f18877a;

    /* renamed from: b */
    public Y_SideLine f18878b;

    /* renamed from: c */
    public Y_SideLine f18879c;

    /* renamed from: d */
    public Y_SideLine f18880d;

    /* renamed from: a */
    public Y_DividerBuilder m3323a(boolean z, @ColorInt int i, float f, float f2, float f3) {
        this.f18880d = new Y_SideLine(z, i, f, f2, f3);
        return this;
    }

    /* renamed from: b */
    public Y_DividerBuilder m3322b(boolean z, @ColorInt int i, float f, float f2, float f3) {
        this.f18877a = new Y_SideLine(z, i, f, f2, f3);
        return this;
    }

    /* renamed from: c */
    public Y_DividerBuilder m3321c(boolean z, @ColorInt int i, float f, float f2, float f3) {
        this.f18879c = new Y_SideLine(z, i, f, f2, f3);
        return this;
    }

    /* renamed from: d */
    public Y_DividerBuilder m3320d(boolean z, @ColorInt int i, float f, float f2, float f3) {
        this.f18878b = new Y_SideLine(z, i, f, f2, f3);
        return this;
    }

    /* renamed from: a */
    public Y_Divider m3324a() {
        Y_SideLine dVar = new Y_SideLine(false, -10066330, 0.0f, 0.0f, 0.0f);
        Y_SideLine dVar2 = this.f18877a;
        if (dVar2 == null) {
            dVar2 = dVar;
        }
        this.f18877a = dVar2;
        Y_SideLine dVar3 = this.f18878b;
        if (dVar3 == null) {
            dVar3 = dVar;
        }
        this.f18878b = dVar3;
        Y_SideLine dVar4 = this.f18879c;
        if (dVar4 == null) {
            dVar4 = dVar;
        }
        this.f18879c = dVar4;
        Y_SideLine dVar5 = this.f18880d;
        if (dVar5 == null) {
            dVar5 = dVar;
        }
        this.f18880d = dVar5;
        return new Y_Divider(this.f18877a, this.f18878b, this.f18879c, this.f18880d);
    }
}
