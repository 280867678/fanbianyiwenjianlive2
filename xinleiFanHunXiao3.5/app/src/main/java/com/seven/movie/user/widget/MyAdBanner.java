package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.common.use.util.ArrayUtils;
import com.p051ms.banner.Banner;
import com.p051ms.banner.holder.BannerData;
import com.p051ms.banner.listener.OnBannerClickListener;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.user.C5753R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\u0006\u0010\u0018\u001a\u00020\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/user/widget/MyAdBanner;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "banner", "Lcom/ms/banner/Banner;", "getBanner", "()Lcom/ms/banner/Banner;", "setBanner", "(Lcom/ms/banner/Banner;)V", AopConstants.TIME_KEY, "", "getTime", "()J", "setTime", "(J)V", "initBanner", "", "bannerList", "", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "initView", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class MyAdBanner extends LinearLayout {
    private HashMap _$_findViewCache;
    @NotNull
    public Banner banner;
    private long time;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAdBanner(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ MyAdBanner(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final Banner getBanner() {
        Banner banner = this.banner;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        return banner;
    }

    public final void setBanner(@NotNull Banner banner) {
        Intrinsics.checkNotNullParameter(banner, "<set-?>");
        this.banner = banner;
    }

    public final long getTime() {
        return this.time;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_my_ad_banner, (ViewGroup) this, true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        View findViewById = view.findViewById(C5753R.C5758id.banner_ad);
        Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.banner_ad)");
        this.banner = (Banner) findViewById;
    }

    public final void initBanner(@NotNull List<? extends PBootADs> bannerList) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        if (!ArrayUtils.isEmpty(bannerList)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = bannerList.size();
            if (size > 10) {
                size = 10;
            }
            for (int i = 0; i < size; i++) {
                BannerData bannerData = new BannerData();
                bannerData.setTitle("");
                bannerData.setBannerUrl(((PBootADs) bannerList.get(i)).getThumbnailUrl());
                bannerData.setData(bannerList.get(i));
                arrayList2.add("");
                arrayList.add(bannerData);
            }
            Banner banner = this.banner;
            if (banner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
            }
            banner.setBannerTitles(arrayList2).setAutoPlay(true).setOffscreenPageLimit(arrayList.size()).setPages(arrayList, new BannerViewHolder()).setBannerStyle(1).setDelayTime(6000).setOnBannerClickListener(new OnBannerClickListener() { // from class: com.seven.movie.user.widget.MyAdBanner$initBanner$1
                @Override // com.p051ms.banner.listener.OnBannerClickListener
                public final void onBannerClick(List<Object> list, int i2) {
                    if (System.currentTimeMillis() - MyAdBanner.this.getTime() >= 1500.0d) {
                        MyAdBanner.this.setTime(System.currentTimeMillis());
                        if (!ArrayUtils.hasNotItem(list, i2)) {
                            Object obj = list.get(i2);
                            if (obj != null) {
                                BannerData bannerData2 = (BannerData) obj;
                                if (bannerData2 != null) {
                                    Object data = bannerData2.getData();
                                    if (data != null) {
                                        PBootADs pBootADs = (PBootADs) data;
                                        if (pBootADs != null) {
                                            EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                                            return;
                                        }
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.ad.bean.PBootADs");
                                }
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.ms.banner.holder.BannerData<*>");
                        }
                    }
                }
            }).start();
        }
    }
}
