package com.ms.banner;

import android.view.View;
import android.view.View.OnClickListener;
import com.ms.banner.BannerNew.BannerPagerAdapter;

class BannerNew$BannerPagerAdapter$1 implements OnClickListener {
    final /* synthetic */ BannerPagerAdapter this$1;
    final /* synthetic */ int val$position;

    BannerNew$BannerPagerAdapter$1(BannerPagerAdapter bannerPagerAdapter, int i) {
        this.this$1 = bannerPagerAdapter;
        this.val$position = i;
    }

    public void onClick(View view) {
        BannerNew.access$1200(this.this$1.this$0).onBannerClick(BannerNew.access$900(this.this$1.this$0), BannerNew.access$1100(this.this$1.this$0, this.val$position));
    }
}
