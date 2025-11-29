package e.t.a.h.f.c.a;

import android.support.annotation.ColorInt;

/* compiled from: Y_DividerBuilder.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public d f13005a;

    /* renamed from: b  reason: collision with root package name */
    public d f13006b;

    /* renamed from: c  reason: collision with root package name */
    public d f13007c;

    /* renamed from: d  reason: collision with root package name */
    public d f13008d;

    public c a(boolean z, @ColorInt int i2, float f2, float f3, float f4) {
        this.f13008d = new d(z, i2, f2, f3, f4);
        return this;
    }

    public c b(boolean z, @ColorInt int i2, float f2, float f3, float f4) {
        this.f13005a = new d(z, i2, f2, f3, f4);
        return this;
    }

    public c c(boolean z, @ColorInt int i2, float f2, float f3, float f4) {
        this.f13007c = new d(z, i2, f2, f3, f4);
        return this;
    }

    public c d(boolean z, @ColorInt int i2, float f2, float f3, float f4) {
        this.f13006b = new d(z, i2, f2, f3, f4);
        return this;
    }

    public b a() {
        d dVar = new d(false, -10066330, 0.0f, 0.0f, 0.0f);
        d dVar2 = this.f13005a;
        if (dVar2 == null) {
            dVar2 = dVar;
        }
        this.f13005a = dVar2;
        d dVar3 = this.f13006b;
        if (dVar3 == null) {
            dVar3 = dVar;
        }
        this.f13006b = dVar3;
        d dVar4 = this.f13007c;
        if (dVar4 == null) {
            dVar4 = dVar;
        }
        this.f13007c = dVar4;
        d dVar5 = this.f13008d;
        if (dVar5 == null) {
            dVar5 = dVar;
        }
        this.f13008d = dVar5;
        return new b(this.f13005a, this.f13006b, this.f13007c, this.f13008d);
    }
}
