package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.ms.banner.Banner;
import com.ms.banner.holder.BannerData;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerNewerHomeComponent;
import com.seven.movie.home.di.module.NewerHomeModule;
import com.seven.movie.home.mvp.contract.NewerHomeContract$View;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import com.seven.movie.home.mvp.ui.adapter.NewerHomeRVAdapter;
import com.seven.movie.home.mvp.ui.adapter.NewerHomeVPAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/home/NewerHomeFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001MB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0002J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0016J&\u0010.\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020!H\u0014J\b\u00101\u001a\u00020!H\u0016J,\u00102\u001a\u00020!2\u0014\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020605\u0018\u0001042\f\u00107\u001a\b\u0012\u0004\u0012\u00020804H\u0016J\u0010\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020;H\u0016J\u0012\u0010<\u001a\u00020!2\b\u00103\u001a\u0004\u0018\u00010=H\u0016J\u0018\u0010>\u001a\u00020!2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u000104H\u0016J\u001e\u0010?\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A042\u0006\u0010B\u001a\u00020\u001fH\u0016J\u0010\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u001fH\u0016J\u0012\u0010E\u001a\u00020!2\b\u0010F\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010G\u001a\u00020!2\b\u0010H\u001a\u0004\u0018\u000108H\u0016J\u0010\u0010I\u001a\u00020!2\u0006\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020!H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006N"}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/NewerHomePresenter;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "()V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "marqueeLayout", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getMarqueeLayout", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMarqueeLayout", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "tabAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "getTabAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "setTabAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;)V", "vpAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "getVpAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "setVpAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;)V", "getCurrentItem", "", "initClickListener", "", "initImmersionBar", "initMarqueeLayout", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPagerAndTab", "initWidget", "onCreateView", "onDestroy", "onLoadRetry", "onPageResume", "setBannerData", "data", "", "Lcom/ms/banner/holder/BannerData;", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "titles", "", "setBannerShow", "show", "", "setData", "", "setMarqueeData", "setPageData", "pageData", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "selectPosition", "setPageSelect", "gameSelectPosition", "setSubTitle", "subTitle", "setUserInfo", "userName", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showErrorView", "VpCallBack", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class NewerHomeFragment extends HLWBaseFragment<NewerHomePresenter> implements NewerHomeContract$View {
    private HashMap _$_findViewCache;
    @Nullable
    private LinearLayoutManager layoutManager;
    @Nullable
    private MarqueeLayout<SessionNotice> marqueeLayout;
    @Nullable
    private NewerHomeRVAdapter tabAdapter;
    @Nullable
    private NewerHomeVPAdapter vpAdapter;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment$VpCallBack;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "(Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment;)V", "onPageSelected", "", "position", "", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class VpCallBack extends OnPageChangeCallback {
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            LinearLayoutManager layoutManager = NewerHomeFragment.this.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(i, 400);
            }
        }
    }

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerNewerHomeComponent.builder().appComponent(appComponent).newerHomeModule(new NewerHomeModule(this)).build().inject(this);
    }

    @Nullable
    public final NewerHomeVPAdapter getVpAdapter() {
        return this.vpAdapter;
    }

    public final void setVpAdapter(@Nullable NewerHomeVPAdapter newerHomeVPAdapter) {
        this.vpAdapter = newerHomeVPAdapter;
    }

    @Nullable
    public final MarqueeLayout<SessionNotice> getMarqueeLayout() {
        return this.marqueeLayout;
    }

    public final void setMarqueeLayout(@Nullable MarqueeLayout<SessionNotice> marqueeLayout) {
        this.marqueeLayout = marqueeLayout;
    }

    @Nullable
    public final LinearLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final void setLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.layoutManager = linearLayoutManager;
    }

    @Nullable
    public final NewerHomeRVAdapter getTabAdapter() {
        return this.tabAdapter;
    }

    public final void setTabAdapter(@Nullable NewerHomeRVAdapter newerHomeRVAdapter) {
        this.tabAdapter = newerHomeRVAdapter;
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_newer_home_1, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…home_1, container, false)");
        return layoutInflater;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        viewGroup = this.contentLayout;
        bundle = getContext();
        Intrinsics.checkNotNull(bundle);
        viewGroup.setBackgroundColor(ContextCompat.getColor(bundle, R.color.white));
        return layoutInflater;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarDarkFont();
    }

    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    public void initWidget() {
        super.initWidget();
        initMarqueeLayout();
        initClickListener();
        initViewPagerAndTab();
    }

    private final void initMarqueeLayout() {
        this.marqueeLayout = (MarqueeLayout) findViewById(R.id.ml_layout);
        MarqueeLayout marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.setRightViewShow(false);
        }
        marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.setMarqueeProvider(new NewerHomeFragment$initMarqueeLayout$1(this));
        }
        marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.setItemClick(new NewerHomeFragment$initMarqueeLayout$2(this));
        }
    }

    private final void initClickListener() {
        ((TextView) _$_findCachedViewById(R.id.tv_home_user_name)).setOnClickListener(new NewerHomeFragment$initClickListener$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_home_copy_share)).setOnClickListener(new NewerHomeFragment$initClickListener$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_home_charge)).setOnClickListener(new NewerHomeFragment$initClickListener$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_home_cash)).setOnClickListener(new NewerHomeFragment$initClickListener$4(this));
        ((TextView) _$_findCachedViewById(R.id.tv_home_exchange)).setOnClickListener(new NewerHomeFragment$initClickListener$5(this));
        ((TextView) _$_findCachedViewById(R.id.tv_home_share)).setOnClickListener(new NewerHomeFragment$initClickListener$6(this));
    }

    private final void initViewPagerAndTab() {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_home_content);
        viewPager2.setOrientation(1);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        this.vpAdapter = new NewerHomeVPAdapter(childFragmentManager, lifecycle);
        viewPager2.setAdapter(this.vpAdapter);
        viewPager2.registerOnPageChangeCallback(new VpCallBack());
        int childCount = viewPager2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (viewPager2.getChildAt(i) instanceof RecyclerView) {
                View childAt = viewPager2.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(index)");
                childAt.setOverScrollMode(2);
                break;
            }
        }
        this.tabAdapter = new NewerHomeRVAdapter();
        NewerHomeRVAdapter newerHomeRVAdapter = this.tabAdapter;
        if (newerHomeRVAdapter != null) {
            ViewPager2 viewPager22 = (ViewPager2) _$_findCachedViewById(R.id.vp_home_content);
            Intrinsics.checkNotNullExpressionValue(viewPager22, "vp_home_content");
            newerHomeRVAdapter.setupViewPager(viewPager22);
        }
        this.layoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_home_tab);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "this");
        recyclerView.setLayoutManager(this.layoutManager);
        recyclerView.setAdapter(this.tabAdapter);
    }

    public void showErrorView() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_newer_root);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_newer_root");
        linearLayout.setVisibility(8);
        super.showErrorView();
    }

    public void setSubTitle(@Nullable String str) {
        if (str != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_home_sub_web);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_home_sub_web");
            textView.setText(str);
        }
    }

    public void setUserInfo(@Nullable String str) {
        if (str != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_home_user_name);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_home_user_name");
            textView.setText(str);
        }
    }

    public void setBannerShow(boolean z) {
        Banner banner = (Banner) _$_findCachedViewById(R.id.cb_newer_ad_banner);
        Intrinsics.checkNotNullExpressionValue(banner, "cb_newer_ad_banner");
        banner.setVisibility(z ? false : true);
    }

    public void setBannerData(@Nullable List<? extends BannerData<PBootADs>> list, @NotNull List<String> list2) {
        Object obj;
        Intrinsics.checkNotNullParameter(list2, "titles");
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    ((Banner) _$_findCachedViewById(R.id.cb_newer_ad_banner)).setAutoPlay(true).setPages(list, new BannerViewHolder()).setBannerStyle(1).setIndicatorGravity(6).setOnBannerClickListener(NewerHomeFragment$setBannerData$1.INSTANCE).start();
                }
            }
        }
        obj = 1;
        if (obj == null) {
            ((Banner) _$_findCachedViewById(R.id.cb_newer_ad_banner)).setAutoPlay(true).setPages(list, new BannerViewHolder()).setBannerStyle(1).setIndicatorGravity(6).setOnBannerClickListener(NewerHomeFragment$setBannerData$1.INSTANCE).start();
        }
    }

    public void setMarqueeData(@Nullable List<? extends SessionNotice> list) {
        CardView cardView = (CardView) _$_findCachedViewById(R.id.cv_banner);
        Intrinsics.checkNotNullExpressionValue(cardView, "cv_banner");
        LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams != null) {
            Object obj;
            MarqueeLayout marqueeLayout;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            MarqueeLayout marqueeLayout2 = (MarqueeLayout) _$_findCachedViewById(R.id.ml_layout);
            Intrinsics.checkNotNullExpressionValue(marqueeLayout2, "ml_layout");
            int i = 0;
            if (list != null) {
                if (!list.isEmpty()) {
                    obj = null;
                    if (obj == null) {
                        layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
                        i = 8;
                    } else {
                        layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, 0);
                    }
                    marqueeLayout2.setVisibility(i);
                    if (list != null) {
                        marqueeLayout = this.marqueeLayout;
                        if (marqueeLayout != null) {
                            marqueeLayout.setData(list);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            obj = 1;
            if (obj == null) {
                layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, 0);
            } else {
                layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
                i = 8;
            }
            marqueeLayout2.setVisibility(i);
            if (list != null) {
                marqueeLayout = this.marqueeLayout;
                if (marqueeLayout != null) {
                    marqueeLayout.setData(list);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        NewerHomePresenter newerHomePresenter = (NewerHomePresenter) this.mPresenter;
        if (newerHomePresenter != null) {
            newerHomePresenter.initLoad();
        }
    }

    public void setPageData(@NotNull List<HomePageTabRep> list, int i) {
        Intrinsics.checkNotNullParameter(list, "pageData");
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_newer_root);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_newer_root");
        linearLayout.setVisibility(0);
        NewerHomeVPAdapter newerHomeVPAdapter = this.vpAdapter;
        if (newerHomeVPAdapter != null) {
            newerHomeVPAdapter.initData(list);
        }
        BaseQuickAdapter baseQuickAdapter = this.tabAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(list);
        }
        ((ViewPager2) _$_findCachedViewById(R.id.vp_home_content)).setCurrentItem(i, false);
    }

    public int getCurrentItem() {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_home_content);
        Intrinsics.checkNotNullExpressionValue(viewPager2, "vp_home_content");
        return viewPager2.getCurrentItem();
    }

    public void setPageSelect(int i) {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(R.id.vp_home_content);
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i, false);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }
}
