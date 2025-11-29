package com.github.piasy.biv.loader.glide;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.Target;
import java.io.File;
import okhttp3.OkHttpClient;

/* loaded from: classes7.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.piasy.biv.loader.glide.GlideImageLoader
    public void downloadImageInto(Uri uri, Target<File> target) {
        Class<? extends GlideModel> cls = this.mModel;
        if (cls != null) {
            try {
                GlideModel glideModel = (GlideModel) cls.newInstance();
                glideModel.setBaseImageUrl(uri);
                this.mRequestManager.downloadOnly().load((Object) glideModel).into((RequestBuilder<File>) target);
            } catch (IllegalAccessException unused) {
                super.downloadImageInto(uri, target);
            } catch (InstantiationException unused2) {
                super.downloadImageInto(uri, target);
            }
        } else {
            super.downloadImageInto(uri, target);
        }
    }
}
