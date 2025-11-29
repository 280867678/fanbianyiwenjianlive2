package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: PaintCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f906a = "\udfffd";

    /* renamed from: b  reason: collision with root package name */
    private static final String f907b = "m";

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadLocal<androidx.core.i.f<Rect, Rect>> f908c = new ThreadLocal<>();

    private f() {
    }

    public static boolean a(@NonNull Paint paint, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return paint.hasGlyph(str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText(f906a);
        float measureText2 = paint.measureText(f907b);
        float measureText3 = paint.measureText(str);
        float f = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i = 0;
            while (i < length) {
                int charCount = Character.charCount(str.codePointAt(i)) + i;
                f += paint.measureText(str, i, charCount);
                i = charCount;
            }
            if (measureText3 >= f) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        androidx.core.i.f<Rect, Rect> a2 = a();
        paint.getTextBounds(f906a, 0, 2, a2.f972a);
        paint.getTextBounds(str, 0, length, a2.f973b);
        return !a2.f972a.equals(a2.f973b);
    }

    public static boolean a(@NonNull Paint paint, @Nullable BlendModeCompat blendModeCompat) {
        PorterDuffXfermode porterDuffXfermode = null;
        BlendMode blendMode = null;
        if (Build.VERSION.SDK_INT >= 29) {
            if (blendModeCompat != null) {
                blendMode = c.a(blendModeCompat);
            }
            paint.setBlendMode(blendMode);
            return true;
        } else if (blendModeCompat != null) {
            PorterDuff.Mode b2 = c.b(blendModeCompat);
            if (b2 != null) {
                porterDuffXfermode = new PorterDuffXfermode(b2);
            }
            paint.setXfermode(porterDuffXfermode);
            return b2 != null;
        } else {
            paint.setXfermode(null);
            return true;
        }
    }

    private static androidx.core.i.f<Rect, Rect> a() {
        androidx.core.i.f<Rect, Rect> fVar = f908c.get();
        if (fVar == null) {
            androidx.core.i.f<Rect, Rect> fVar2 = new androidx.core.i.f<>(new Rect(), new Rect());
            f908c.set(fVar2);
            return fVar2;
        }
        fVar.f972a.setEmpty();
        fVar.f973b.setEmpty();
        return fVar;
    }
}
