package p067e.slzhibo.library.ui.view.widget.p357b0.p358g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* renamed from: e.t.a.h.f.k.b0.g.c */
/* loaded from: classes2.dex */
public abstract class SVGABitmapDecoder<T> {
    /* renamed from: a */
    public final Bitmap m2803a(T t, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = i > 0 && i2 > 0;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap a = mo2802a(t, options);
        if (!options.inJustDecodeBounds) {
            return a;
        }
        options.inSampleSize = BitmapSampleSizeCalculator.f19089a.m2805a(options, i, i2);
        options.inJustDecodeBounds = false;
        return mo2802a(t, options);
    }

    /* renamed from: a */
    public abstract Bitmap mo2802a(T t, BitmapFactory.Options options);
}
