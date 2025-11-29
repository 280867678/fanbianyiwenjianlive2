package p067e.p273q.p276c.p280e;

import android.widget.ImageView;

/* compiled from: Util.java */
/* renamed from: e.q.c.e.l */
/* loaded from: classes.dex */
public class C4753l {

    /* compiled from: Util.java */
    /* renamed from: e.q.c.e.l$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4754a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17342a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f17342a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: a */
    public static int m4792a(int i) {
        return (i & 65280) >> 8;
    }

    /* renamed from: a */
    public static void m4793a(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* renamed from: a */
    public static boolean m4790a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* renamed from: a */
    public static boolean m4791a(ImageView.ScaleType scaleType) {
        return (scaleType == null || C4754a.f17342a[scaleType.ordinal()] == 1) ? false : true;
    }
}
