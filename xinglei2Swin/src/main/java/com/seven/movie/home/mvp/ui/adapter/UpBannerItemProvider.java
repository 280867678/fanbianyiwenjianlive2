package com.seven.movie.home.mvp.ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.ms.banner.Banner;
import com.ms.banner.holder.BannerData;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.home.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpBannerItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "bannerView", "Lcom/ms/banner/Banner;", "convert", "", "helper", "data", "position", "", "initBanner", "banner", "", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "layout", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpBannerItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private Banner bannerView;

    public int viewType() {
        return 22;
    }

    public int layout() {
        return R.layout.item_adapter_home_up_banner;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        i = 0;
        this.bannerView = hLWBaseViewHolder != null ? (Banner) hLWBaseViewHolder.getView(R.id.banner_ad) : null;
        if (multiTypeItem != null) {
            i = (List) multiTypeItem.getData();
        }
        if (i != 0) {
            if (i.isEmpty() == null) {
                hLWBaseViewHolder = null;
                if (hLWBaseViewHolder != null) {
                    initBanner(i);
                }
            }
        }
        hLWBaseViewHolder = true;
        if (hLWBaseViewHolder != null) {
            initBanner(i);
        }
    }

    private final void initBanner(List<? extends PBootADs> list) {
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        for (PBootADs pBootADs : list) {
            BannerData bannerData = new BannerData();
            bannerData.setTitle(pBootADs.getTitle());
            bannerData.setBannerUrl(pBootADs.getThumbnailUrl());
            bannerData.setData(pBootADs);
            arrayList2.add(pBootADs.getTitle());
            arrayList.add(bannerData);
        }
        list = this.bannerView;
        if (list != null) {
            list = list.setBannerTitles(arrayList2);
            if (list != null) {
                list = list.setAutoPlay(true);
                if (list != null) {
                    list = list.setOffscreenPageLimit(arrayList.size());
                    if (list != null) {
                        list = list.setPages(arrayList, new BannerViewHolder());
                        if (list != null) {
                            list = list.setBannerStyle(5);
                            if (list != null) {
                                list = list.setOnBannerClickListener(UpBannerItemProvider$initBanner$2.INSTANCE);
                                if (list != null) {
                                    list.start();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
