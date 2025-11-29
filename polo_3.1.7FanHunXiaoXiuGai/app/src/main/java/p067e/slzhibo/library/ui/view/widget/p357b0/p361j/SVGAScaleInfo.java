package p067e.slzhibo.library.ui.view.widget.p357b0.p361j;

import android.widget.ImageView;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.j.e */
/* loaded from: classes2.dex */
public final class SVGAScaleInfo {

    /* renamed from: a */
    public float f19139a;

    /* renamed from: b */
    public float f19140b;

    /* renamed from: c */
    public float f19141c = 1.0f;

    /* renamed from: d */
    public float f19142d = 1.0f;

    /* renamed from: e */
    public boolean f19143e;

    /* renamed from: a */
    public final boolean m2748a() {
        return this.f19143e;
    }

    /* renamed from: b */
    public final float m2746b() {
        return this.f19141c;
    }

    /* renamed from: c */
    public final float m2745c() {
        return this.f19142d;
    }

    /* renamed from: d */
    public final float m2744d() {
        return this.f19139a;
    }

    /* renamed from: e */
    public final float m2743e() {
        return this.f19140b;
    }

    /* renamed from: f */
    public final void m2742f() {
        this.f19139a = 0.0f;
        this.f19140b = 0.0f;
        this.f19141c = 1.0f;
        this.f19142d = 1.0f;
        this.f19143e = false;
    }

    /* renamed from: a */
    public final void m2747a(float f, float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        Intrinsics.m373b(scaleType, "scaleType");
        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f && f4 != 0.0f) {
            m2742f();
            float f5 = (f - f3) / 2.0f;
            float f6 = (f2 - f4) / 2.0f;
            float f7 = f3 / f4;
            float f8 = f / f2;
            float f9 = f2 / f4;
            float f10 = f / f3;
            boolean z = false;
            switch (C5803d.f19138a[scaleType.ordinal()]) {
                case 1:
                    this.f19139a = f5;
                    this.f19140b = f6;
                    return;
                case 2:
                    if (f7 > f8) {
                        this.f19143e = false;
                        this.f19141c = f9;
                        this.f19142d = f9;
                        this.f19139a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                    this.f19143e = true;
                    this.f19141c = f10;
                    this.f19142d = f10;
                    this.f19140b = (f2 - (f4 * f10)) / 2.0f;
                    return;
                case 3:
                    if (f3 < f && f4 < f2) {
                        this.f19139a = f5;
                        this.f19140b = f6;
                        return;
                    } else if (f7 > f8) {
                        this.f19143e = true;
                        this.f19141c = f10;
                        this.f19142d = f10;
                        this.f19140b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    } else {
                        this.f19143e = false;
                        this.f19141c = f9;
                        this.f19142d = f9;
                        this.f19139a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                case 4:
                    if (f7 > f8) {
                        this.f19143e = true;
                        this.f19141c = f10;
                        this.f19142d = f10;
                        this.f19140b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    }
                    this.f19143e = false;
                    this.f19141c = f9;
                    this.f19142d = f9;
                    this.f19139a = (f - (f3 * f9)) / 2.0f;
                    return;
                case 5:
                    if (f7 > f8) {
                        this.f19143e = true;
                        this.f19141c = f10;
                        this.f19142d = f10;
                        return;
                    }
                    this.f19143e = false;
                    this.f19141c = f9;
                    this.f19142d = f9;
                    return;
                case 6:
                    if (f7 > f8) {
                        this.f19143e = true;
                        this.f19141c = f10;
                        this.f19142d = f10;
                        this.f19140b = f2 - (f4 * f10);
                        return;
                    }
                    this.f19143e = false;
                    this.f19141c = f9;
                    this.f19142d = f9;
                    this.f19139a = f - (f3 * f9);
                    return;
                case 7:
                    Math.max(f10, f9);
                    if (f10 > f9) {
                        z = true;
                    }
                    this.f19143e = z;
                    this.f19141c = f10;
                    this.f19142d = f9;
                    return;
                default:
                    this.f19143e = true;
                    this.f19141c = f10;
                    this.f19142d = f10;
                    return;
            }
        }
    }
}
