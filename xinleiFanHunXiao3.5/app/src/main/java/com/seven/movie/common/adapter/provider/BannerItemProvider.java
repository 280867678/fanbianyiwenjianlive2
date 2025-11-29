package com.seven.movie.common.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.ArrayUtils;
import com.p051ms.banner.Banner;
import com.p051ms.banner.holder.BannerData;
import com.p051ms.banner.listener.OnBannerClickListener;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

/* loaded from: classes10.dex */
public class BannerItemProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    private Banner bannerAdView;
    private int bannerStyle = 5;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    public void setBannerStyle(int i) {
        this.bannerStyle = i;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3954R.C3961layout.item_adapter_banner;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        this.bannerAdView = (Banner) hLWBaseViewHolder.getView(C3954R.C3959id.banner_ad);
        List<PBootADs> posterBanner = multiTypePoster.getPosterBanner();
        if (!ArrayUtils.isEmpty(posterBanner)) {
            initBanner(posterBanner);
        }
    }

    private void initBanner(List<PBootADs> list) {
        if (!ArrayUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (PBootADs pBootADs : list) {
                String title = pBootADs.getTitle();
                BannerData bannerData = new BannerData();
                bannerData.setTitle(title);
                bannerData.setBannerUrl(pBootADs.getThumbnailUrl());
                bannerData.setData(pBootADs);
                arrayList2.add(title);
                arrayList.add(bannerData);
            }
            this.bannerAdView.setBannerTitles(arrayList2).setAutoPlay(true).setOffscreenPageLimit(arrayList.size()).setPages(arrayList, new BannerViewHolder()).setBannerStyle(this.bannerStyle).setOnBannerClickListener(new OnBannerClickListener() { // from class: com.seven.movie.common.adapter.provider.BannerItemProvider.1
                @Override // com.p051ms.banner.listener.OnBannerClickListener
                public void onBannerClick(List list2, int i) {
                    BannerData bannerData2;
                    PBootADs pBootADs2;
                    if (!ArrayUtils.hasNotItem(list2, i) && (bannerData2 = (BannerData) list2.get(i)) != null && (pBootADs2 = (PBootADs) bannerData2.getData()) != null) {
                        EventBus.getDefault().post(pBootADs2, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                    }
                }
            }).start();
        }
    }
}
