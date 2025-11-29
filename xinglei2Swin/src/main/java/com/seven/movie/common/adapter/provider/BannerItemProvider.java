package com.seven.movie.common.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.ArrayUtils;
import com.ms.banner.Banner;
import com.ms.banner.holder.BannerData;
import com.ms.banner.listener.OnBannerClickListener;
import com.seven.movie.common.R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

public class BannerItemProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    private Banner bannerAdView;
    private int bannerStyle = 5;

    public int viewType() {
        return 1;
    }

    public void setBannerStyle(int i) {
        this.bannerStyle = i;
    }

    public int layout() {
        return R.layout.item_adapter_banner;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        this.bannerAdView = (Banner) hLWBaseViewHolder.getView(R.id.banner_ad);
        hLWBaseViewHolder = multiTypePoster.getPosterBanner();
        if (ArrayUtils.isEmpty(hLWBaseViewHolder) == null) {
            initBanner(hLWBaseViewHolder);
        }
    }

    private void initBanner(List<PBootADs> list) {
        if (!ArrayUtils.isEmpty(list)) {
            List arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            for (PBootADs pBootADs : list) {
                String title = pBootADs.getTitle();
                BannerData bannerData = new BannerData();
                bannerData.setTitle(title);
                bannerData.setBannerUrl(pBootADs.getThumbnailUrl());
                bannerData.setData(pBootADs);
                arrayList2.add(title);
                arrayList.add(bannerData);
            }
            this.bannerAdView.setBannerTitles(arrayList2).setAutoPlay(true).setOffscreenPageLimit(arrayList.size()).setPages(arrayList, new BannerViewHolder()).setBannerStyle(this.bannerStyle).setOnBannerClickListener(new OnBannerClickListener() {
                public void onBannerClick(List list, int i) {
                    if (!ArrayUtils.hasNotItem(list, i)) {
                        BannerData bannerData = (BannerData) list.get(i);
                        if (bannerData != null) {
                            PBootADs pBootADs = (PBootADs) bannerData.getData();
                            if (pBootADs != null) {
                                EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
                            }
                        }
                    }
                }
            }).start();
        }
    }
}
