package p067e.slzhibo.library.ui.view.sticker.core.util;

import android.graphics.Matrix;
import android.graphics.RectF;
import p067e.slzhibo.library.ui.view.sticker.core.homing.IMGHoming;

/* renamed from: e.t.a.h.f.i.b.i.a */
/* loaded from: classes2.dex */
public class IMGUtils {

    /* renamed from: a */
    public static final Matrix f19056a = new Matrix();

    /* renamed from: a */
    public static void m2856a(RectF rectF, RectF rectF2) {
        rectF2.offset(rectF.centerX() - rectF2.centerX(), rectF.centerY() - rectF2.centerY());
    }

    /* renamed from: b */
    public static IMGHoming m2850b(RectF rectF, RectF rectF2, float f, float f2) {
        IMGHoming aVar = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return aVar;
        }
        if (rectF2.width() < rectF.width() && rectF2.height() < rectF.height()) {
            aVar.f19041c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f19056a;
        float f3 = aVar.f19041c;
        matrix.setScale(f3, f3, f, f2);
        f19056a.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            aVar.f19039a += rectF.centerX() - rectF3.centerX();
        } else {
            float f4 = rectF3.left;
            float f5 = rectF.left;
            if (f4 > f5) {
                aVar.f19039a += f5 - f4;
            } else {
                float f6 = rectF3.right;
                float f7 = rectF.right;
                if (f6 < f7) {
                    aVar.f19039a += f7 - f6;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            aVar.f19040b += rectF.centerY() - rectF3.centerY();
        } else {
            float f8 = rectF3.top;
            float f9 = rectF.top;
            if (f8 > f9) {
                aVar.f19040b += f9 - f8;
            } else {
                float f10 = rectF3.bottom;
                float f11 = rectF.bottom;
                if (f10 < f11) {
                    aVar.f19040b += f11 - f10;
                }
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public static void m2855a(RectF rectF, RectF rectF2, float f) {
        m2853a(rectF, rectF2, f, f, f, f);
    }

    /* renamed from: a */
    public static void m2853a(RectF rectF, RectF rectF2, float f, float f2, float f3, float f4) {
        if (!rectF.isEmpty() && !rectF2.isEmpty()) {
            if (rectF.width() < f + f3) {
                f = 0.0f;
                f3 = 0.0f;
            }
            if (rectF.height() < f2 + f4) {
                f2 = 0.0f;
                f4 = 0.0f;
            }
            float min = Math.min(((rectF.width() - f) - f3) / rectF2.width(), ((rectF.height() - f2) - f4) / rectF2.height());
            rectF2.set(0.0f, 0.0f, rectF2.width() * min, rectF2.height() * min);
            rectF2.offset((rectF.centerX() + ((f - f3) / 2.0f)) - rectF2.centerX(), (rectF.centerY() + ((f2 - f4) / 2.0f)) - rectF2.centerY());
        }
    }

    /* renamed from: a */
    public static IMGHoming m2852a(RectF rectF, RectF rectF2, boolean z) {
        IMGHoming aVar = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF) && !z) {
            return aVar;
        }
        if (z || (rectF2.width() < rectF.width() && rectF2.height() < rectF.height())) {
            aVar.f19041c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f19056a;
        float f = aVar.f19041c;
        matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
        f19056a.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            aVar.f19039a += rectF.centerX() - rectF3.centerX();
        } else {
            float f2 = rectF3.left;
            float f3 = rectF.left;
            if (f2 > f3) {
                aVar.f19039a += f3 - f2;
            } else {
                float f4 = rectF3.right;
                float f5 = rectF.right;
                if (f4 < f5) {
                    aVar.f19039a += f5 - f4;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            aVar.f19040b += rectF.centerY() - rectF3.centerY();
        } else {
            float f6 = rectF3.top;
            float f7 = rectF.top;
            if (f6 > f7) {
                aVar.f19040b += f7 - f6;
            } else {
                float f8 = rectF3.bottom;
                float f9 = rectF.bottom;
                if (f8 < f9) {
                    aVar.f19040b += f9 - f8;
                }
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public static IMGHoming m2851b(RectF rectF, RectF rectF2) {
        IMGHoming aVar = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF.equals(rectF2)) {
            return aVar;
        }
        aVar.f19041c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        RectF rectF3 = new RectF();
        Matrix matrix = f19056a;
        float f = aVar.f19041c;
        matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
        f19056a.mapRect(rectF3, rectF2);
        aVar.f19039a += rectF.centerX() - rectF3.centerX();
        aVar.f19040b += rectF.centerY() - rectF3.centerY();
        return aVar;
    }

    /* renamed from: a */
    public static IMGHoming m2854a(RectF rectF, RectF rectF2, float f, float f2) {
        IMGHoming aVar = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return aVar;
        }
        if (rectF2.width() < rectF.width() || rectF2.height() < rectF.height()) {
            aVar.f19041c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f19056a;
        float f3 = aVar.f19041c;
        matrix.setScale(f3, f3, f, f2);
        f19056a.mapRect(rectF3, rectF2);
        float f4 = rectF3.left;
        float f5 = rectF.left;
        if (f4 > f5) {
            aVar.f19039a += f5 - f4;
        } else {
            float f6 = rectF3.right;
            float f7 = rectF.right;
            if (f6 < f7) {
                aVar.f19039a += f7 - f6;
            }
        }
        float f8 = rectF3.top;
        float f9 = rectF.top;
        if (f8 > f9) {
            aVar.f19040b += f9 - f8;
        } else {
            float f10 = rectF3.bottom;
            float f11 = rectF.bottom;
            if (f10 < f11) {
                aVar.f19040b += f11 - f10;
            }
        }
        return aVar;
    }
}
