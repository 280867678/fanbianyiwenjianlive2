package cc.shinichi.library.view.photoview;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* renamed from: cc.shinichi.library.view.photoview.l */
/* loaded from: classes.dex */
class Util {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m33595a(int i) {
        return (i & MotionEventCompat.f5570f) >> 8;
    }

    Util() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m33596a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m33593a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* compiled from: Util.java */
    /* renamed from: cc.shinichi.library.view.photoview.l$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C15001 {

        /* renamed from: a */
        static final /* synthetic */ int[] f10492a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f10492a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m33594a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C15001.f10492a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalStateException("Matrix scale type is not supported");
    }
}
