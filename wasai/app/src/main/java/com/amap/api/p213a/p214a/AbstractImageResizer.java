package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.FileDescriptor;

/* renamed from: com.amap.api.a.a.ep */
/* loaded from: classes.dex */
public class AbstractImageResizer extends AbstractImageWorker {

    /* renamed from: a */
    protected int f9448a;

    /* renamed from: b */
    protected int f9449b;

    public AbstractImageResizer(Context context, int i, int i2) {
        super(context);
        m15369a(i, i2);
    }

    /* renamed from: a */
    public void m15369a(int i, int i2) {
        this.f9448a = i;
        this.f9449b = i2;
    }

    /* renamed from: a */
    private Bitmap m15370a(int i) {
        return m15368a(this.f9453d, i, this.f9448a, this.f9449b, m15365a());
    }

    @Override // com.amap.api.p213a.p214a.AbstractImageWorker
    /* renamed from: a */
    protected Bitmap mo15360a(Object obj) {
        return m15370a(Integer.parseInt(String.valueOf(obj)));
    }

    /* renamed from: a */
    public static Bitmap m15368a(Resources resources, int i, int i2, int i3, ImageCache erVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = m15367a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    /* renamed from: a */
    public static Bitmap m15366a(FileDescriptor fileDescriptor, int i, int i2, ImageCache erVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        options.inSampleSize = m15367a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* renamed from: a */
    public static int m15367a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int round = Math.round(i3 / i2);
        int round2 = Math.round(i4 / i);
        if (round >= round2) {
            round = round2;
        }
        while ((i4 * i3) / (round * round) > i * i2 * 2) {
            round++;
        }
        return round;
    }
}
