package com.seven.movie.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.commonres.image.HImageConfig;

/* loaded from: classes10.dex */
public class BannerViewHolder implements com.p051ms.banner.holder.BannerViewHolder<BannerData> {
    public View createView(Context context, int i, BannerData bannerData) {
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        HImageConfig hImageConfig = new HImageConfig(context);
        if (!TextUtils.isEmpty(bannerData.getBannerUrl()) || bannerData.getPlaceholderResId() == 0) {
            hImageConfig.loadImg(imageView, bannerData.getBannerUrl());
        } else {
            imageView.setImageResource(bannerData.getPlaceholderResId());
        }
        return imageView;
    }
}
