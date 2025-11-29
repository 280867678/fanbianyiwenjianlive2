package com.seven.movie.mvp.p094ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.C3623R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.mvp.ui.activity.AdView */
/* loaded from: classes13.dex */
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
        this.ivHomeAd = (ImageView) this.rlHomeAdContainer.findViewById(C3623R.C3628id.iv_main_ad);
        this.ivHomeAdClose = (ImageView) this.rlHomeAdContainer.findViewById(C3623R.C3628id.iv_main_ad_close);
        this.ivFloatAD = (ImageView) this.llFloatAdContainer.findViewById(C3623R.C3628id.iv_float_ad);
        this.ivFloatADClose = (ImageView) this.llFloatAdContainer.findViewById(C3623R.C3628id.iv_float_ad_close);
    }

    public void showHomeAdView(final PBootADs pBootADs) {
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
        this.ivHomeAdClose.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.AdView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                AdView.this.rlHomeAdContainer.setVisibility(8);
                AdView.this.isShowAdFloat = false;
            }
        });
        this.rlHomeAdContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.AdView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4272AD.CLICK_BOOT_ADS);
            }
        });
    }

    public void showFloatADView(final PBootADs pBootADs) {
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
        this.ivFloatADClose.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.AdView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                AdView.this.llFloatAdContainer.setVisibility(8);
                AdView.this.isShowRoundADFloat = false;
            }
        });
        this.llFloatAdContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.mvp.ui.activity.AdView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4272AD.CLICK_BOOT_ADS);
            }
        });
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
