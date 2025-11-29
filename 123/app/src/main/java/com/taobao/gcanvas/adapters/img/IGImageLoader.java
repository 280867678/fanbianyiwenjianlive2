package com.taobao.gcanvas.adapters.img;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public interface IGImageLoader {

    /* loaded from: classes12.dex */
    public interface ImageCallback {
        void onCancel();

        void onFail(Object obj);

        void onSuccess(Bitmap bitmap);
    }

    void load(Context context, String str, ImageCallback imageCallback);
}
