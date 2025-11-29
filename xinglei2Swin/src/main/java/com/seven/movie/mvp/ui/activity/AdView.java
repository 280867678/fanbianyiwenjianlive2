package com.seven.movie.mvp.ui.activity;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.seven.movie.R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.ad.bean.PBootADs;

public class AdView {
    private boolean isShowAdFloat = false;
    private boolean isShowRoundADFloat = false;
    ImageView ivFloatAD;
    ImageView ivFloatADClose;
    ImageView ivHomeAd;
    ImageView ivHomeAdClose;
    private LinearLayout llFloatAdContainer;
    private RelativeLayout rlHomeAdContainer;

    public AdView(LinearLayout linearLayout, RelativeLayout relativeLayout) {
        this.llFloatAdContainer = linearLayout;
        this.rlHomeAdContainer = relativeLayout;
        initView();
    }

    private void initView() {
        this.ivHomeAd = (ImageView) this.rlHomeAdContainer.findViewById(R.id.iv_main_ad);
        this.ivHomeAdClose = (ImageView) this.rlHomeAdContainer.findViewById(R.id.iv_main_ad_close);
        this.ivFloatAD = (ImageView) this.llFloatAdContainer.findViewById(R.id.iv_float_ad);
        this.ivFloatADClose = (ImageView) this.llFloatAdContainer.findViewById(R.id.iv_float_ad_close);
    }

    public void showHomeAdView(PBootADs pBootADs) {
        if (pBootADs == null) {
            this.rlHomeAdContainer.setVisibility(8);
            return;
        }
        String thumbnailUrl = pBootADs.getThumbnailUrl();
        this.isShowAdFloat = true;
        showAdView();
        HImageConfig hImageConfig = new HImageConfig(this.llFloatAdContainer.getContext());
        hImageConfig.providerPlaceholderShort();
        hImageConfig.loadImg(this.ivHomeAd, thumbnailUrl);
        this.ivHomeAdClose.setOnClickListener(new AdView$1(this));
        this.rlHomeAdContainer.setOnClickListener(new AdView$2(this, pBootADs));
    }

    public void showFloatADView(PBootADs pBootADs) {
        if (pBootADs == null) {
            this.llFloatAdContainer.setVisibility(8);
            return;
        }
        String thumbnailUrl = pBootADs.getThumbnailUrl();
        this.isShowRoundADFloat = true;
        showAdView();
        HImageConfig hImageConfig = new HImageConfig(this.llFloatAdContainer.getContext());
        hImageConfig.providerPlaceholderShort();
        hImageConfig.loadImg(this.ivFloatAD, thumbnailUrl);
        this.ivFloatADClose.setOnClickListener(new AdView$3(this));
        this.llFloatAdContainer.setOnClickListener(new AdView$4(this, pBootADs));
    }

    public void showAdView() {
        if (this.isShowAdFloat) {
            this.rlHomeAdContainer.setVisibility(0);
        }
        if (this.isShowRoundADFloat) {
            this.llFloatAdContainer.setVisibility(0);
        }
    }

    public void hiddenHomeAdView() {
        this.rlHomeAdContainer.setVisibility(8);
        this.llFloatAdContainer.setVisibility(8);
    }
}
