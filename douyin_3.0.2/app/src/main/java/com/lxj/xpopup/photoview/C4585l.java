package com.lxj.xpopup.photoview;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* compiled from: Util.java */
/* renamed from: com.lxj.xpopup.photoview.l */
/* loaded from: classes2.dex */
class C4585l {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m10428a(int i) {
        return (i & MotionEventCompat.f4142f) >> 8;
    }

    C4585l() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10429a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m10426a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* compiled from: Util.java */
    /* renamed from: com.lxj.xpopup.photoview.l$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C45861 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25950a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f25950a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m10427a(ImageView.ScaleType scaleType) {
        return (scaleType == null || C45861.f25950a[scaleType.ordinal()] == 1) ? false : true;
    }
}
