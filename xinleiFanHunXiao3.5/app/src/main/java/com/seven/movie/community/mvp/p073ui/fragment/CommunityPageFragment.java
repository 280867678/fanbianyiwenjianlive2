package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.community.bean.rep.RefreshPageResponse;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityPageContract;
import com.seven.movie.community.mvp.p073ui.widget.CommunityPageView;
import com.seven.movie.community.mvp.p073ui.widget.listener.ICommunity;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityPageComponent;
import com.seven.movie.community.p072di.module.CommunityPageModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001-B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0010\u001a\u00020\u000eJ$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0012\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\bH\u0016J\u0018\u0010%\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010'H\u0016J\u0016\u0010(\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020)0'H\u0016J\u0010\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020,H\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006."}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityPagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;", "Lcom/seven/movie/community/mvp/ui/widget/listener/ICommunity;", "()V", "mlMarquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "getMlMarquee", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMlMarquee", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "dismissFilterView", "", "fullScroll", "initFilterListener", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onDestroy", "provideFragment", "Landroidx/fragment/app/Fragment;", "refreshData", "refreshPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshPageResponse;", "setData", "data", "", "setFilterText", "text", "setMarqueeData", "listName", "", "setResultPosts", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment */
/* loaded from: classes.dex */
public final class CommunityPageFragment extends HLWBaseFragment<CommunityPagePresenter> implements CommunityPageContract.View, ICommunity {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    @Nullable
    private MarqueeLayout<String> mlMarquee;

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

    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.ICommunity
    @NotNull
    public Fragment provideFragment() {
        return this;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ CommunityPagePresenter access$getMPresenter$p(CommunityPageFragment communityPageFragment) {
        return (CommunityPagePresenter) communityPageFragment.mPresenter;
    }

    @Nullable
    public final MarqueeLayout<String> getMlMarquee() {
        return this.mlMarquee;
    }

    public final void setMlMarquee(@Nullable MarqueeLayout<String> marqueeLayout) {
        this.mlMarquee = marqueeLayout;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment;", "int", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CommunityPageFragment newInstance(int i) {
            CommunityPageFragment communityPageFragment = new CommunityPageFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(CommunityPagePresenter.DATA, i);
            Unit unit = Unit.INSTANCE;
            communityPageFragment.setArguments(bundle);
            return communityPageFragment;
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityPageComponent.builder().appComponent(appComponent).communityPageModule(new CommunityPageModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.fragment_community_page, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…y_page, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mlMarquee = (MarqueeLayout) findViewById(C4334R.C4339id.ml_marquee);
        Bundle it2 = getArguments();
        if (it2 != null) {
            CommunityPagePresenter communityPagePresenter = (CommunityPagePresenter) this.mPresenter;
            if (communityPagePresenter != null) {
                communityPagePresenter.showMarquee();
            }
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            CommunityPageView.initData$default((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view), it2, 0, 2, null);
        }
        initFilterListener();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout<String> marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityPageContract.View
    public void setMarqueeData(@Nullable List<String> list) {
        MarqueeLayout<String> marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setCloseClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment$setMarqueeData$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    MarqueeLayout<String> mlMarquee = CommunityPageFragment.this.getMlMarquee();
                    if (mlMarquee != null) {
                        mlMarquee.setVisibility(8);
                    }
                }
            });
        }
        MarqueeLayout<String> marqueeLayout2 = this.mlMarquee;
        int i = 0;
        boolean z = true;
        if (marqueeLayout2 != null) {
            Intrinsics.checkNotNull(list);
            marqueeLayout2.setData(list, list.size() > 1 ? 0 : 1);
        }
        MarqueeLayout<String> marqueeLayout3 = this.mlMarquee;
        if (marqueeLayout3 != null) {
            marqueeLayout3.setRightViewShow(true);
        }
        MarqueeLayout<String> marqueeLayout4 = this.mlMarquee;
        if (marqueeLayout4 != null) {
            marqueeLayout4.setRightResource(C4334R.mipmap.common_icon_close_ad);
        }
        MarqueeLayout<String> marqueeLayout5 = this.mlMarquee;
        if (marqueeLayout5 != null) {
            marqueeLayout5.setItemClick(new MarqueeItemClick<String>() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment$setMarqueeData$2
                public final void onItemClick(String str, int i2) {
                    CommunityPagePresenter access$getMPresenter$p = CommunityPageFragment.access$getMPresenter$p(CommunityPageFragment.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.showNoticePop(i2);
                    }
                }
            });
        }
        MarqueeLayout<String> marqueeLayout6 = this.mlMarquee;
        if (marqueeLayout6 != null) {
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (z) {
                i = 8;
            }
            marqueeLayout6.setVisibility(i);
        }
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.ICommunity
    public void fullScroll() {
        ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).fullScrollTop();
    }

    public final void initFilterListener() {
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_filter)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment$initFilterListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it2) {
                Bundle arguments = CommunityPageFragment.this.getArguments();
                int i = 0;
                if (arguments != null) {
                    i = arguments.getInt(CommunityPagePresenter.DATA, 0);
                }
                CommunityPagePresenter access$getMPresenter$p = CommunityPageFragment.access$getMPresenter$p(CommunityPageFragment.this);
                if (access$getMPresenter$p != null) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    access$getMPresenter$p.showFilterView(it2, i);
                }
                ((ImageView) CommunityPageFragment.this._$_findCachedViewById(C4334R.C4339id.iv_filter)).setImageResource(C4334R.mipmap.commu_req_fliter_up);
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityPageContract.View
    public void dismissFilterView() {
        ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_filter)).setImageResource(C4334R.mipmap.commu_req_fliter_unfold);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityPageContract.View
    public void setFilterText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tv_filter = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_filter);
        Intrinsics.checkNotNullExpressionValue(tv_filter, "tv_filter");
        tv_filter.setText(text);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityPageContract.View
    public void setResultPosts(@NotNull List<Integer> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).setResultData(data);
    }

    @Subscriber(tag = EventBusHub.REFRESH_COMMUNITY_DATA)
    public final void refreshData(@NotNull RefreshPageResponse refreshPageResponse) {
        Intrinsics.checkNotNullParameter(refreshPageResponse, "refreshPageResponse");
        ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).refreshDataPosition(refreshPageResponse);
    }
}
