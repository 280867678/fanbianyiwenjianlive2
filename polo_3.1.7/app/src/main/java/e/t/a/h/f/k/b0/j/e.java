package e.t.a.h.f.k.b0.j;

import android.widget.ImageView;
import g.i.b.d;

/* compiled from: SVGAScaleInfo.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public float f13214a;

    /* renamed from: b  reason: collision with root package name */
    public float f13215b;

    /* renamed from: c  reason: collision with root package name */
    public float f13216c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f13217d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13218e;

    public final boolean a() {
        return this.f13218e;
    }

    public final float b() {
        return this.f13216c;
    }

    public final float c() {
        return this.f13217d;
    }

    public final float d() {
        return this.f13214a;
    }

    public final float e() {
        return this.f13215b;
    }

    public final void f() {
        this.f13214a = 0.0f;
        this.f13215b = 0.0f;
        this.f13216c = 1.0f;
        this.f13217d = 1.0f;
        this.f13218e = false;
    }

    public final void a(float f2, float f3, float f4, float f5, ImageView.ScaleType scaleType) {
        d.b(scaleType, "scaleType");
        if (f2 != 0.0f && f3 != 0.0f && f4 != 0.0f && f5 != 0.0f) {
            f();
            float f6 = (f2 - f4) / 2.0f;
            float f7 = (f3 - f5) / 2.0f;
            float f8 = f4 / f5;
            float f9 = f2 / f3;
            float f10 = f3 / f5;
            float f11 = f2 / f4;
            boolean z = false;
            switch (d.f13213a[scaleType.ordinal()]) {
                case 1:
                    this.f13214a = f6;
                    this.f13215b = f7;
                    return;
                case 2:
                    if (f8 > f9) {
                        this.f13218e = false;
                        this.f13216c = f10;
                        this.f13217d = f10;
                        this.f13214a = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    }
                    this.f13218e = true;
                    this.f13216c = f11;
                    this.f13217d = f11;
                    this.f13215b = (f3 - (f5 * f11)) / 2.0f;
                    return;
                case 3:
                    if (f4 < f2 && f5 < f3) {
                        this.f13214a = f6;
                        this.f13215b = f7;
                        return;
                    } else if (f8 > f9) {
                        this.f13218e = true;
                        this.f13216c = f11;
                        this.f13217d = f11;
                        this.f13215b = (f3 - (f5 * f11)) / 2.0f;
                        return;
                    } else {
                        this.f13218e = false;
                        this.f13216c = f10;
                        this.f13217d = f10;
                        this.f13214a = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    }
                case 4:
                    if (f8 > f9) {
                        this.f13218e = true;
                        this.f13216c = f11;
                        this.f13217d = f11;
                        this.f13215b = (f3 - (f5 * f11)) / 2.0f;
                        return;
                    }
                    this.f13218e = false;
                    this.f13216c = f10;
                    this.f13217d = f10;
                    this.f13214a = (f2 - (f4 * f10)) / 2.0f;
                    return;
                case 5:
                    if (f8 > f9) {
                        this.f13218e = true;
                        this.f13216c = f11;
                        this.f13217d = f11;
                        return;
                    }
                    this.f13218e = false;
                    this.f13216c = f10;
                    this.f13217d = f10;
                    return;
                case 6:
                    if (f8 > f9) {
                        this.f13218e = true;
                        this.f13216c = f11;
                        this.f13217d = f11;
                        this.f13215b = f3 - (f5 * f11);
                        return;
                    }
                    this.f13218e = false;
                    this.f13216c = f10;
                    this.f13217d = f10;
                    this.f13214a = f2 - (f4 * f10);
                    return;
                case 7:
                    Math.max(f11, f10);
                    if (f11 > f10) {
                        z = true;
                    }
                    this.f13218e = z;
                    this.f13216c = f11;
                    this.f13217d = f10;
                    return;
                default:
                    this.f13218e = true;
                    this.f13216c = f11;
                    this.f13217d = f11;
                    return;
            }
        }
    }
}
