package com.github.piasy.biv.loader.glide;

import android.content.Context;
import okhttp3.OkHttpClient;

public class GlideCustomImageLoader extends GlideImageLoader {
    private final Class<? extends GlideModel> mModel;

    private GlideCustomImageLoader(Context context, OkHttpClient okHttpClient, Class<? extends GlideModel> cls) {
        super(context, okHttpClient);
        this.mModel = cls;
    }

    public static GlideCustomImageLoader with(Context context, Class<? extends GlideModel> cls) {
        return with(context, null, cls);
    }

    public static GlideCustomImageLoader with(Context context, OkHttpClient okHttpClient, Class<? extends GlideModel> cls) {
        return new GlideCustomImageLoader(context, okHttpClient, cls);
    }

    protected void downloadImageInto(android.net.Uri r3, com.bumptech.glide.request.target.Target<java.io.File> r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mModel;
        if (r0 == 0) goto L_0x0023;
    L_0x0004:
        r0 = r0.newInstance();	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r0 = (com.github.piasy.biv.loader.glide.GlideModel) r0;	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r0.setBaseImageUrl(r3);	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r1 = r2.mRequestManager;	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r1 = r1.downloadOnly();	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r0 = r1.load(r0);	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        r0.into(r4);	 Catch:{ InstantiationException -> 0x001f, IllegalAccessException -> 0x001b }
        goto L_0x0026;
    L_0x001b:
        super.downloadImageInto(r3, r4);
        goto L_0x0026;
    L_0x001f:
        super.downloadImageInto(r3, r4);
        goto L_0x0026;
    L_0x0023:
        super.downloadImageInto(r3, r4);
    L_0x0026:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.piasy.biv.loader.glide.GlideCustomImageLoader.downloadImageInto(android.net.Uri, com.bumptech.glide.request.target.Target):void");
    }
}
