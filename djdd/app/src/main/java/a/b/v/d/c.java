package a.b.v.d;

import a.b.a.g0;
import a.b.v.l.n;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: PaintCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f340a = "\udfffd";

    /* renamed from: b  reason: collision with root package name */
    private static final String f341b = "m";

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadLocal<n<Rect, Rect>> f342c = new ThreadLocal<>();

    private c() {
    }

    public static boolean a(@g0 Paint paint, @g0 String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return paint.hasGlyph(str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText(f340a);
        float measureText2 = paint.measureText(f341b);
        float measureText3 = paint.measureText(str);
        float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (measureText3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i2 = 0;
            while (i2 < length) {
                int charCount = Character.charCount(str.codePointAt(i2)) + i2;
                f2 += paint.measureText(str, i2, charCount);
                i2 = charCount;
            }
            if (measureText3 >= f2) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        n<Rect, Rect> a2 = a();
        paint.getTextBounds(f340a, 0, 2, a2.f634a);
        paint.getTextBounds(str, 0, length, a2.f635b);
        return !a2.f634a.equals(a2.f635b);
    }

    private static n<Rect, Rect> a() {
        n<Rect, Rect> nVar = f342c.get();
        if (nVar == null) {
            n<Rect, Rect> nVar2 = new n<>(new Rect(), new Rect());
            f342c.set(nVar2);
            return nVar2;
        }
        nVar.f634a.setEmpty();
        nVar.f635b.setEmpty();
        return nVar;
    }
}
