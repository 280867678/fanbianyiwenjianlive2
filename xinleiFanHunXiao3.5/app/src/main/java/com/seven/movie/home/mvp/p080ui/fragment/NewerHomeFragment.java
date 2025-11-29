package com.seven.movie.home.mvp.p080ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.p051ms.banner.Banner;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.view.BannerViewHolder;
import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.p080ui.adapter.NewerHomeRVAdapter;
import com.seven.movie.home.mvp.p080ui.adapter.NewerHomeVPAdapter;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import com.seven.movie.home.p079di.component.DaggerNewerHomeComponent;
import com.seven.movie.home.p079di.module.NewerHomeModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.HomeComponent.NEWER_HOME_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001MB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0002J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0016J&\u0010.\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020!H\u0014J\b\u00101\u001a\u00020!H\u0016J,\u00102\u001a\u00020!2\u0014\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020605\u0018\u0001042\f\u00107\u001a\b\u0012\u0004\u0012\u00020804H\u0016J\u0010\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020;H\u0016J\u0012\u0010<\u001a\u00020!2\b\u00103\u001a\u0004\u0018\u00010=H\u0016J\u0018\u0010>\u001a\u00020!2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u000104H\u0016J\u001e\u0010?\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A042\u0006\u0010B\u001a\u00020\u001fH\u0016J\u0010\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u001fH\u0016J\u0012\u0010E\u001a\u00020!2\b\u0010F\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010G\u001a\u00020!2\b\u0010H\u001a\u0004\u0018\u000108H\u0016J\u0010\u0010I\u001a\u00020!2\u0006\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020!H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006N"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/home/mvp/presenter/NewerHomePresenter;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "()V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "marqueeLayout", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getMarqueeLayout", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMarqueeLayout", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "tabAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "getTabAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;", "setTabAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeRVAdapter;)V", "vpAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "getVpAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;", "setVpAdapter", "(Lcom/seven/movie/home/mvp/ui/adapter/NewerHomeVPAdapter;)V", "getCurrentItem", "", "initClickListener", "", "initImmersionBar", "initMarqueeLayout", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPagerAndTab", "initWidget", "onCreateView", "onDestroy", "onLoadRetry", "onPageResume", "setBannerData", "data", "", "Lcom/ms/banner/holder/BannerData;", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "titles", "", "setBannerShow", "show", "", "setData", "", "setMarqueeData", "setPageData", "pageData", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "selectPosition", "setPageSelect", "gameSelectPosition", "setSubTitle", "subTitle", "setUserInfo", "userName", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showErrorView", "VpCallBack", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment */
/* loaded from: classes12.dex */
public final class NewerHomeFragment extends HLWBaseFragment<NewerHomePresenter> implements NewerHomeContract.View {
    private HashMap _$_findViewCache;
    @Nullable
    private LinearLayoutManager layoutManager;
    @Nullable
    private MarqueeLayout<SessionNotice> marqueeLayout;
    @Nullable
    private NewerHomeRVAdapter tabAdapter;
    @Nullable
    private NewerHomeVPAdapter vpAdapter;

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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ NewerHomePresenter access$getMPresenter$p(NewerHomeFragment newerHomeFragment) {
        return (NewerHomePresenter) newerHomeFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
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

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4541R.C4548layout.fragment_newer_home_1, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…home_1, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View view = this.contentLayout;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        view.setBackgroundColor(ContextCompat.getColor(context, C4541R.C4544color.white));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarDarkFont();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initMarqueeLayout();
        initClickListener();
        initViewPagerAndTab();
    }

    private final void initMarqueeLayout() {
        this.marqueeLayout = (MarqueeLayout) findViewById(C4541R.C4546id.ml_layout);
        MarqueeLayout<SessionNotice> marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.setRightViewShow(false);
        }
        MarqueeLayout<SessionNotice> marqueeLayout2 = this.marqueeLayout;
        if (marqueeLayout2 != null) {
            marqueeLayout2.setMarqueeProvider(new MarqueeProvider<SessionNotice>() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initMarqueeLayout$1
                @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
                public /* synthetic */ View providerItemView() {
                    return MarqueeProvider.CC.$default$providerItemView(this);
                }

                public final void setUpItem(SessionNotice sessionNotice, View view, int i) {
                    NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.setMarqueeText(sessionNotice, view);
                    }
                }
            });
        }
        MarqueeLayout<SessionNotice> marqueeLayout3 = this.marqueeLayout;
        if (marqueeLayout3 != null) {
            marqueeLayout3.setItemClick(new MarqueeItemClick<SessionNotice>() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initMarqueeLayout$2
                public final void onItemClick(SessionNotice sessionNotice, int i) {
                    NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.onMarqueeItemClick(i);
                    }
                }
            });
        }
    }

    private final void initClickListener() {
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_user_name)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onLoginOrRegisterClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_copy_share)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onCopyClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_charge)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onChargeClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_cash)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onCashClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_exchange)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onExchangeClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_share)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$initClickListener$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewerHomePresenter access$getMPresenter$p = NewerHomeFragment.access$getMPresenter$p(NewerHomeFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onShareClick();
                }
            }
        });
    }

    private final void initViewPagerAndTab() {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(C4541R.C4546id.vp_home_content);
        viewPager2.setOrientation(1);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        this.vpAdapter = new NewerHomeVPAdapter(childFragmentManager, lifecycle);
        viewPager2.setAdapter(this.vpAdapter);
        viewPager2.registerOnPageChangeCallback(new VpCallBack());
        int childCount = viewPager2.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (viewPager2.getChildAt(i) instanceof RecyclerView) {
                View childAt = viewPager2.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(index)");
                childAt.setOverScrollMode(2);
                break;
            } else {
                i++;
            }
        }
        this.tabAdapter = new NewerHomeRVAdapter();
        NewerHomeRVAdapter newerHomeRVAdapter = this.tabAdapter;
        if (newerHomeRVAdapter != null) {
            ViewPager2 vp_home_content = (ViewPager2) _$_findCachedViewById(C4541R.C4546id.vp_home_content);
            Intrinsics.checkNotNullExpressionValue(vp_home_content, "vp_home_content");
            newerHomeRVAdapter.setupViewPager(vp_home_content);
        }
        this.layoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(C4541R.C4546id.rv_home_tab);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "this");
        recyclerView.setLayoutManager(this.layoutManager);
        recyclerView.setAdapter(this.tabAdapter);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        LinearLayout ll_newer_root = (LinearLayout) _$_findCachedViewById(C4541R.C4546id.ll_newer_root);
        Intrinsics.checkNotNullExpressionValue(ll_newer_root, "ll_newer_root");
        ll_newer_root.setVisibility(8);
        super.showErrorView();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment$VpCallBack;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "(Lcom/seven/movie/home/mvp/ui/fragment/NewerHomeFragment;)V", "onPageSelected", "", "position", "", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment$VpCallBack */
    /* loaded from: classes12.dex */
    public final class VpCallBack extends ViewPager2.OnPageChangeCallback {
        public VpCallBack() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            LinearLayoutManager layoutManager = NewerHomeFragment.this.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(i, 400);
            }
        }
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setSubTitle(@Nullable String str) {
        if (str != null) {
            TextView tv_home_sub_web = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_sub_web);
            Intrinsics.checkNotNullExpressionValue(tv_home_sub_web, "tv_home_sub_web");
            tv_home_sub_web.setText(str);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setUserInfo(@Nullable String str) {
        if (str != null) {
            TextView tv_home_user_name = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_home_user_name);
            Intrinsics.checkNotNullExpressionValue(tv_home_user_name, "tv_home_user_name");
            tv_home_user_name.setText(str);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setBannerShow(boolean z) {
        Banner cb_newer_ad_banner = (Banner) _$_findCachedViewById(C4541R.C4546id.cb_newer_ad_banner);
        Intrinsics.checkNotNullExpressionValue(cb_newer_ad_banner, "cb_newer_ad_banner");
        cb_newer_ad_banner.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setBannerData(@Nullable List<? extends BannerData<PBootADs>> list, @NotNull List<String> titles) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        if (!(list == null || list.isEmpty())) {
            ((Banner) _$_findCachedViewById(C4541R.C4546id.cb_newer_ad_banner)).setAutoPlay(true).setPages(list, new BannerViewHolder()).setBannerStyle(1).setIndicatorGravity(6).setOnBannerClickListener(NewerHomeFragment$setBannerData$1.INSTANCE).start();
        }
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setMarqueeData(@Nullable List<? extends SessionNotice> list) {
        MarqueeLayout<SessionNotice> marqueeLayout;
        CardView cv_banner = (CardView) _$_findCachedViewById(C4541R.C4546id.cv_banner);
        Intrinsics.checkNotNullExpressionValue(cv_banner, "cv_banner");
        ViewGroup.LayoutParams layoutParams = cv_banner.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            MarqueeLayout ml_layout = (MarqueeLayout) _$_findCachedViewById(C4541R.C4546id.ml_layout);
            Intrinsics.checkNotNullExpressionValue(ml_layout, "ml_layout");
            int i = 0;
            if (list == null || list.isEmpty()) {
                layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
                i = 8;
            } else {
                layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, 0);
            }
            ml_layout.setVisibility(i);
            if (list != null && (marqueeLayout = this.marqueeLayout) != null) {
                marqueeLayout.setData(list);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        NewerHomePresenter newerHomePresenter = (NewerHomePresenter) this.mPresenter;
        if (newerHomePresenter != null) {
            newerHomePresenter.initLoad();
        }
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setPageData(@NotNull List<HomePageTabRep> pageData, int i) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        LinearLayout ll_newer_root = (LinearLayout) _$_findCachedViewById(C4541R.C4546id.ll_newer_root);
        Intrinsics.checkNotNullExpressionValue(ll_newer_root, "ll_newer_root");
        ll_newer_root.setVisibility(0);
        NewerHomeVPAdapter newerHomeVPAdapter = this.vpAdapter;
        if (newerHomeVPAdapter != null) {
            newerHomeVPAdapter.initData(pageData);
        }
        NewerHomeRVAdapter newerHomeRVAdapter = this.tabAdapter;
        if (newerHomeRVAdapter != null) {
            newerHomeRVAdapter.setNewData(pageData);
        }
        ((ViewPager2) _$_findCachedViewById(C4541R.C4546id.vp_home_content)).setCurrentItem(i, false);
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public int getCurrentItem() {
        ViewPager2 vp_home_content = (ViewPager2) _$_findCachedViewById(C4541R.C4546id.vp_home_content);
        Intrinsics.checkNotNullExpressionValue(vp_home_content, "vp_home_content");
        return vp_home_content.getCurrentItem();
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.View
    public void setPageSelect(int i) {
        ViewPager2 viewPager2 = (ViewPager2) _$_findCachedViewById(C4541R.C4546id.vp_home_content);
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i, false);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout<SessionNotice> marqueeLayout = this.marqueeLayout;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }
}
