package com.seven.movie.home.mvp.p080ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.p051ms.banner.Banner;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.home.C4541R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpBannerItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "bannerView", "Lcom/ms/banner/Banner;", "convert", "", "helper", "data", "position", "", "initBanner", "banner", "", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", TtmlNode.TAG_LAYOUT, "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.UpBannerItemProvider */
/* loaded from: classes12.dex */
public final class UpBannerItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private Banner bannerView;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 22;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_adapter_home_up_banner;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        List<? extends PBootADs> list = null;
        this.bannerView = hLWBaseViewHolder != null ? (Banner) hLWBaseViewHolder.getView(C4541R.C4546id.banner_ad) : null;
        if (multiTypeItem != null) {
            list = (List) multiTypeItem.getData();
        }
        if (!(list == null || list.isEmpty())) {
            initBanner(list);
        }
    }

    private final void initBanner(List<? extends PBootADs> list) {
        Banner bannerTitles;
        Banner autoPlay;
        Banner offscreenPageLimit;
        Banner pages;
        Banner bannerStyle;
        Banner onBannerClickListener;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PBootADs pBootADs : list) {
            BannerData bannerData = new BannerData();
            bannerData.setTitle(pBootADs.getTitle());
            bannerData.setBannerUrl(pBootADs.getThumbnailUrl());
            bannerData.setData(pBootADs);
            arrayList2.add(pBootADs.getTitle());
            arrayList.add(bannerData);
        }
        Banner banner = this.bannerView;
        if (!(banner == null || (bannerTitles = banner.setBannerTitles(arrayList2)) == null || (autoPlay = bannerTitles.setAutoPlay(true)) == null || (offscreenPageLimit = autoPlay.setOffscreenPageLimit(arrayList.size())) == null || (pages = offscreenPageLimit.setPages(arrayList, new BannerViewHolder())) == null || (bannerStyle = pages.setBannerStyle(5)) == null || (onBannerClickListener = bannerStyle.setOnBannerClickListener(UpBannerItemProvider$initBanner$2.INSTANCE)) == null)) {
            onBannerClickListener.start();
        }
    }
}
