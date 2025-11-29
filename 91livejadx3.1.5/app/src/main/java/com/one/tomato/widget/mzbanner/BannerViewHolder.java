package com.one.tomato.widget.mzbanner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.mzbanner.holder.MZViewHolder;
import com.totfq.liverr.R;

/* loaded from: classes3.dex */
public class BannerViewHolder implements MZViewHolder<AdPage> {
    private boolean isShowViewBg;
    private ImageView mImageView;
    private View view_bg;

    @Override // com.one.tomato.widget.mzbanner.holder.MZViewHolder
    public View createView(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.banner_item, (ViewGroup) null);
        this.mImageView = (ImageView) inflate.findViewById(R.id.banner_image);
        this.view_bg = inflate.findViewById(R.id.view_bg);
        return inflate;
    }

    public void onBind(Context context, int i, AdPage adPage) {
        ImageLoaderUtil.loadRecyclerThumbImage(context, this.mImageView, new ImageBean(adPage.getImageUrlSec()));
        if (this.isShowViewBg) {
            this.view_bg.setVisibility(0);
        }
    }
}
