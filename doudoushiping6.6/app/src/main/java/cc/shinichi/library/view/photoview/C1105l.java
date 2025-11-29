package cc.shinichi.library.view.photoview;

import android.widget.ImageView;

/* renamed from: cc.shinichi.library.view.photoview.l */
/* loaded from: classes2.dex */
class C1105l {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m69669a(int i) {
        return (i & 65280) >> 8;
    }

    C1105l() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m69670a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m69667a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* renamed from: cc.shinichi.library.view.photoview.l$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C11061 {

        /* renamed from: a */
        static final /* synthetic */ int[] f3400a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f3400a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m69668a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C11061.f3400a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalStateException("Matrix scale type is not supported");
    }
}
