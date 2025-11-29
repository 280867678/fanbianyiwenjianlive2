package androidx.core.graphics;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.p029h.Pair;

/* renamed from: androidx.core.graphics.c */
/* loaded from: classes.dex */
public final class PaintCompat {

    /* renamed from: a */
    private static final String f3379a = "\udfffd";

    /* renamed from: b */
    private static final String f3380b = "m";

    /* renamed from: c */
    private static final ThreadLocal<Pair<Rect, Rect>> f3381c = new ThreadLocal<>();

    /* renamed from: a */
    public static boolean m35740a(@NonNull Paint paint, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return paint.hasGlyph(str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText(f3379a);
        float measureText2 = paint.measureText(f3380b);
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
        Pair<Rect, Rect> a = m35741a();
        paint.getTextBounds(f3379a, 0, 2, a.f3497a);
        paint.getTextBounds(str, 0, length, a.f3498b);
        return !a.f3497a.equals(a.f3498b);
    }

    /* renamed from: a */
    private static Pair<Rect, Rect> m35741a() {
        Pair<Rect, Rect> fVar = f3381c.get();
        if (fVar == null) {
            Pair<Rect, Rect> fVar2 = new Pair<>(new Rect(), new Rect());
            f3381c.set(fVar2);
            return fVar2;
        }
        fVar.f3497a.setEmpty();
        fVar.f3498b.setEmpty();
        return fVar;
    }

    private PaintCompat() {
    }
}
