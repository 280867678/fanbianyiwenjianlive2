package com.lzy.okgo.p256b;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.lzy.okgo.p257c.BitmapConvert;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.b.b */
/* loaded from: classes2.dex */
public abstract class BitmapCallback extends AbsCallback<Bitmap> {

    /* renamed from: a */
    private BitmapConvert f26073a;

    public BitmapCallback() {
        this.f26073a = new BitmapConvert();
    }

    public BitmapCallback(int i, int i2) {
        this.f26073a = new BitmapConvert(i, i2);
    }

    public BitmapCallback(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f26073a = new BitmapConvert(i, i2, config, scaleType);
    }

    /* renamed from: a */
    public Bitmap convertResponse(C6415ad adVar) throws Throwable {
        Bitmap a = this.f26073a.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
