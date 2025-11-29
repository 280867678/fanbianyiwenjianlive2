package com.lzy.okgo.p280b;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.lzy.okgo.p281c.BitmapConvert;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.b.b */
/* loaded from: classes2.dex */
public abstract class BitmapCallback extends AbsCallback<Bitmap> {

    /* renamed from: a */
    private BitmapConvert f28257a;

    public BitmapCallback() {
        this.f28257a = new BitmapConvert();
    }

    public BitmapCallback(int i, int i2) {
        this.f28257a = new BitmapConvert(i, i2);
    }

    public BitmapCallback(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f28257a = new BitmapConvert(i, i2, config, scaleType);
    }

    /* renamed from: a */
    public Bitmap convertResponse(C7483ad adVar) throws Throwable {
        Bitmap a = this.f28257a.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
