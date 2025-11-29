package cc.shinichi.library.view.photoview;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* renamed from: cc.shinichi.library.view.photoview.l */
/* loaded from: classes.dex */
class Util {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m29738a(int i) {
        return (i & MotionEventCompat.f4142f) >> 8;
    }

    Util() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29739a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29736a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* compiled from: Util.java */
    /* renamed from: cc.shinichi.library.view.photoview.l$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C12941 {

        /* renamed from: a */
        static final /* synthetic */ int[] f8968a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f8968a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29737a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C12941.f8968a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalStateException("Matrix scale type is not supported");
    }
}
