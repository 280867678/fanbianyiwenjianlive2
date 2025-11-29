package com.github.chrisbanes.photoview;

import android.widget.ImageView;

/* compiled from: Util.java */
/* renamed from: com.github.chrisbanes.photoview.l */
/* loaded from: classes.dex */
class C3032l {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m9833a(int i) {
        return (i & 65280) >> 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m9834a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m9831a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* compiled from: Util.java */
    /* renamed from: com.github.chrisbanes.photoview.l$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C30331 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14936a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f14936a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m9832a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C30331.f14936a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalStateException("Matrix scale type is not supported");
    }
}
