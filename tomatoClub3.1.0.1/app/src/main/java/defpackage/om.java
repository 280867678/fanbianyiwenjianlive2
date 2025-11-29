package defpackage;

import android.widget.ImageView;
import kotlin.jvm.internal.h;

/* compiled from: SVGAScaleInfo.kt */
/* renamed from: om  reason: default package */
/* loaded from: classes2.dex */
public final class om {
    private float a;
    private float b;
    private float c = 1.0f;
    private float d = 1.0f;
    private boolean e;

    private final void f() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = false;
    }

    public final boolean a() {
        return this.e;
    }

    public final float b() {
        return this.c;
    }

    public final float c() {
        return this.d;
    }

    public final float d() {
        return this.a;
    }

    public final float e() {
        return this.b;
    }

    public final void a(float f, float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        h.b(scaleType, "scaleType");
        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f && f4 != 0.0f) {
            f();
            float f5 = (f - f3) / 2.0f;
            float f6 = (f2 - f4) / 2.0f;
            float f7 = f3 / f4;
            float f8 = f / f2;
            float f9 = f2 / f4;
            float f10 = f / f3;
            boolean z = false;
            switch (nm.a[scaleType.ordinal()]) {
                case 1:
                    this.a = f5;
                    this.b = f6;
                    return;
                case 2:
                    if (f7 > f8) {
                        this.e = false;
                        this.c = f9;
                        this.d = f9;
                        this.a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                    this.e = true;
                    this.c = f10;
                    this.d = f10;
                    this.b = (f2 - (f4 * f10)) / 2.0f;
                    return;
                case 3:
                    if (f3 < f && f4 < f2) {
                        this.a = f5;
                        this.b = f6;
                        return;
                    } else if (f7 > f8) {
                        this.e = true;
                        this.c = f10;
                        this.d = f10;
                        this.b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    } else {
                        this.e = false;
                        this.c = f9;
                        this.d = f9;
                        this.a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                case 4:
                    if (f7 > f8) {
                        this.e = true;
                        this.c = f10;
                        this.d = f10;
                        this.b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    }
                    this.e = false;
                    this.c = f9;
                    this.d = f9;
                    this.a = (f - (f3 * f9)) / 2.0f;
                    return;
                case 5:
                    if (f7 > f8) {
                        this.e = true;
                        this.c = f10;
                        this.d = f10;
                        return;
                    }
                    this.e = false;
                    this.c = f9;
                    this.d = f9;
                    return;
                case 6:
                    if (f7 > f8) {
                        this.e = true;
                        this.c = f10;
                        this.d = f10;
                        this.b = f2 - (f4 * f10);
                        return;
                    }
                    this.e = false;
                    this.c = f9;
                    this.d = f9;
                    this.a = f - (f3 * f9);
                    return;
                case 7:
                    Math.max(f10, f9);
                    if (f10 > f9) {
                        z = true;
                    }
                    this.e = z;
                    this.c = f10;
                    this.d = f9;
                    return;
                default:
                    this.e = true;
                    this.c = f10;
                    this.d = f10;
                    return;
            }
        }
    }
}
