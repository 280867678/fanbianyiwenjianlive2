package com.github.chrisbanes.photoview;

import android.widget.ImageView;

/* renamed from: com.github.chrisbanes.photoview.l */
/* loaded from: classes.dex */
class C4210l {

    /* renamed from: com.github.chrisbanes.photoview.l$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C4211a {

        /* renamed from: a */
        static final /* synthetic */ int[] f15847a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f15847a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18150a(float f, float f2, float f3) {
        if (f < f2) {
            if (f2 >= f3) {
                throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
            }
            return;
        }
        throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m18151b(int i) {
        return (i & 65280) >> 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m18152c(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m18153d(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C4211a.f15847a[scaleType.ordinal()] == 1) {
            throw new IllegalStateException("Matrix scale type is not supported");
        }
        return true;
    }
}
