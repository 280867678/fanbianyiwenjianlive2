package com.seven.movie.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.ms.banner.holder.BannerData;
import com.seven.movie.commonres.image.HImageConfig;

public class BannerViewHolder implements com.ms.banner.holder.BannerViewHolder<BannerData> {
    public View createView(Context context, int i, BannerData bannerData) {
        i = new ImageView(context);
        i.setLayoutParams(new LayoutParams(-1, -1));
        i.setScaleType(ScaleType.FIT_XY);
        HImageConfig hImageConfig = new HImageConfig(context);
        if (TextUtils.isEmpty(bannerData.getBannerUrl()) == null || bannerData.getPlaceholderResId() == null) {
            hImageConfig.loadImg(i, bannerData.getBannerUrl());
        } else {
            i.setImageResource(bannerData.getPlaceholderResId());
        }
        return i;
    }
}
