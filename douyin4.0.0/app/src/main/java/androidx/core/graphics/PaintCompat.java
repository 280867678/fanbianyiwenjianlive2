package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.Pair;

/* renamed from: androidx.core.graphics.f */
/* loaded from: classes.dex */
public final class PaintCompat {

    /* renamed from: a */
    private static final String f4811a = "\udfffd";

    /* renamed from: b */
    private static final String f4812b = "m";

    /* renamed from: c */
    private static final ThreadLocal<Pair<Rect, Rect>> f4813c = new ThreadLocal<>();

    /* renamed from: a */
    public static boolean m39434a(@NonNull Paint paint, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return paint.hasGlyph(str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText(f4811a);
        float measureText2 = paint.measureText(f4812b);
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
        Pair<Rect, Rect> a = m39436a();
        paint.getTextBounds(f4811a, 0, 2, a.f4871a);
        paint.getTextBounds(str, 0, length, a.f4872b);
        return !a.f4871a.equals(a.f4872b);
    }

    /* renamed from: a */
    public static boolean m39435a(@NonNull Paint paint, @Nullable BlendModeCompat blendModeCompat) {
        PorterDuffXfermode porterDuffXfermode = null;
        BlendMode blendMode = null;
        if (Build.VERSION.SDK_INT >= 29) {
            if (blendModeCompat != null) {
                blendMode = BlendModeUtils.m39557a(blendModeCompat);
            }
            paint.setBlendMode(blendMode);
            return true;
        } else if (blendModeCompat != null) {
            PorterDuff.Mode b = BlendModeUtils.m39556b(blendModeCompat);
            if (b != null) {
                porterDuffXfermode = new PorterDuffXfermode(b);
            }
            paint.setXfermode(porterDuffXfermode);
            return b != null;
        } else {
            paint.setXfermode(null);
            return true;
        }
    }

    /* renamed from: a */
    private static Pair<Rect, Rect> m39436a() {
        Pair<Rect, Rect> fVar = f4813c.get();
        if (fVar == null) {
            Pair<Rect, Rect> fVar2 = new Pair<>(new Rect(), new Rect());
            f4813c.set(fVar2);
            return fVar2;
        }
        fVar.f4871a.setEmpty();
        fVar.f4872b.setEmpty();
        return fVar;
    }

    private PaintCompat() {
    }
}
