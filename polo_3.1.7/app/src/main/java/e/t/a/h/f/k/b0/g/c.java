package e.t.a.h.f.k.b0.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* compiled from: SVGABitmapDecoder.kt */
/* loaded from: classes2.dex */
public abstract class c<T> {
    public final Bitmap a(T t, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = i2 > 0 && i3 > 0;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap a2 = a(t, options);
        if (!options.inJustDecodeBounds) {
            return a2;
        }
        options.inSampleSize = a.f13164a.a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return a(t, options);
    }

    public abstract Bitmap a(T t, BitmapFactory.Options options);
}
