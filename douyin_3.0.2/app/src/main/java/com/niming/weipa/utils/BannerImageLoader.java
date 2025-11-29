package com.niming.weipa.utils;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.youth.banner.loader.ImageLoader;

/* loaded from: classes2.dex */
public class BannerImageLoader extends ImageLoader {
    public void displayImage(Context context, Object obj, ImageView imageView) {
        if (obj instanceof Integer) {
            ImageLoaderUtils.m9165a(context.getApplicationContext(), ((Integer) obj).intValue(), imageView, ConvertUtils.m26054a(6.0f));
        } else if (obj instanceof String) {
            ImageLoaderUtils.m9159a(context.getApplicationContext(), (String) obj, ImageLoaderUtils.f26879a, ImageLoaderUtils.f26879a, imageView, ConvertUtils.m26054a(6.0f));
        }
    }
}
