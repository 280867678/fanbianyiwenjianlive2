package e.t.a.h.f.i.b.i;

import android.graphics.Matrix;
import android.graphics.RectF;

/* compiled from: IMGUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Matrix f13133a = new Matrix();

    public static void a(RectF rectF, RectF rectF2) {
        rectF2.offset(rectF.centerX() - rectF2.centerX(), rectF.centerY() - rectF2.centerY());
    }

    public static e.t.a.h.f.i.b.g.a b(RectF rectF, RectF rectF2, float f2, float f3) {
        e.t.a.h.f.i.b.g.a aVar = new e.t.a.h.f.i.b.g.a(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return aVar;
        }
        if (rectF2.width() < rectF.width() && rectF2.height() < rectF.height()) {
            aVar.f13118c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f13133a;
        float f4 = aVar.f13118c;
        matrix.setScale(f4, f4, f2, f3);
        f13133a.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            aVar.f13116a += rectF.centerX() - rectF3.centerX();
        } else {
            float f5 = rectF3.left;
            float f6 = rectF.left;
            if (f5 > f6) {
                aVar.f13116a += f6 - f5;
            } else {
                float f7 = rectF3.right;
                float f8 = rectF.right;
                if (f7 < f8) {
                    aVar.f13116a += f8 - f7;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            aVar.f13117b += rectF.centerY() - rectF3.centerY();
        } else {
            float f9 = rectF3.top;
            float f10 = rectF.top;
            if (f9 > f10) {
                aVar.f13117b += f10 - f9;
            } else {
                float f11 = rectF3.bottom;
                float f12 = rectF.bottom;
                if (f11 < f12) {
                    aVar.f13117b += f12 - f11;
                }
            }
        }
        return aVar;
    }

    public static void a(RectF rectF, RectF rectF2, float f2) {
        a(rectF, rectF2, f2, f2, f2, f2);
    }

    public static void a(RectF rectF, RectF rectF2, float f2, float f3, float f4, float f5) {
        if (!rectF.isEmpty() && !rectF2.isEmpty()) {
            if (rectF.width() < f2 + f4) {
                f2 = 0.0f;
                f4 = 0.0f;
            }
            if (rectF.height() < f3 + f5) {
                f3 = 0.0f;
                f5 = 0.0f;
            }
            float min = Math.min(((rectF.width() - f2) - f4) / rectF2.width(), ((rectF.height() - f3) - f5) / rectF2.height());
            rectF2.set(0.0f, 0.0f, rectF2.width() * min, rectF2.height() * min);
            rectF2.offset((rectF.centerX() + ((f2 - f4) / 2.0f)) - rectF2.centerX(), (rectF.centerY() + ((f3 - f5) / 2.0f)) - rectF2.centerY());
        }
    }

    public static e.t.a.h.f.i.b.g.a a(RectF rectF, RectF rectF2, boolean z) {
        e.t.a.h.f.i.b.g.a aVar = new e.t.a.h.f.i.b.g.a(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF) && !z) {
            return aVar;
        }
        if (z || (rectF2.width() < rectF.width() && rectF2.height() < rectF.height())) {
            aVar.f13118c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f13133a;
        float f2 = aVar.f13118c;
        matrix.setScale(f2, f2, rectF2.centerX(), rectF2.centerY());
        f13133a.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            aVar.f13116a += rectF.centerX() - rectF3.centerX();
        } else {
            float f3 = rectF3.left;
            float f4 = rectF.left;
            if (f3 > f4) {
                aVar.f13116a += f4 - f3;
            } else {
                float f5 = rectF3.right;
                float f6 = rectF.right;
                if (f5 < f6) {
                    aVar.f13116a += f6 - f5;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            aVar.f13117b += rectF.centerY() - rectF3.centerY();
        } else {
            float f7 = rectF3.top;
            float f8 = rectF.top;
            if (f7 > f8) {
                aVar.f13117b += f8 - f7;
            } else {
                float f9 = rectF3.bottom;
                float f10 = rectF.bottom;
                if (f9 < f10) {
                    aVar.f13117b += f10 - f9;
                }
            }
        }
        return aVar;
    }

    public static e.t.a.h.f.i.b.g.a b(RectF rectF, RectF rectF2) {
        e.t.a.h.f.i.b.g.a aVar = new e.t.a.h.f.i.b.g.a(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF.equals(rectF2)) {
            return aVar;
        }
        aVar.f13118c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        RectF rectF3 = new RectF();
        Matrix matrix = f13133a;
        float f2 = aVar.f13118c;
        matrix.setScale(f2, f2, rectF2.centerX(), rectF2.centerY());
        f13133a.mapRect(rectF3, rectF2);
        aVar.f13116a += rectF.centerX() - rectF3.centerX();
        aVar.f13117b += rectF.centerY() - rectF3.centerY();
        return aVar;
    }

    public static e.t.a.h.f.i.b.g.a a(RectF rectF, RectF rectF2, float f2, float f3) {
        e.t.a.h.f.i.b.g.a aVar = new e.t.a.h.f.i.b.g.a(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return aVar;
        }
        if (rectF2.width() < rectF.width() || rectF2.height() < rectF.height()) {
            aVar.f13118c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = f13133a;
        float f4 = aVar.f13118c;
        matrix.setScale(f4, f4, f2, f3);
        f13133a.mapRect(rectF3, rectF2);
        float f5 = rectF3.left;
        float f6 = rectF.left;
        if (f5 > f6) {
            aVar.f13116a += f6 - f5;
        } else {
            float f7 = rectF3.right;
            float f8 = rectF.right;
            if (f7 < f8) {
                aVar.f13116a += f8 - f7;
            }
        }
        float f9 = rectF3.top;
        float f10 = rectF.top;
        if (f9 > f10) {
            aVar.f13117b += f10 - f9;
        } else {
            float f11 = rectF3.bottom;
            float f12 = rectF.bottom;
            if (f11 < f12) {
                aVar.f13117b += f12 - f11;
            }
        }
        return aVar;
    }
}
