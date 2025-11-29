package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonservice.community.bean.rep.RefreshPageResponse;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityPageComponent;
import com.seven.movie.community.di.module.CommunityPageModule;
import com.seven.movie.community.mvp.contract.CommunityPageContract$View;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityPageView;
import com.seven.movie.community.mvp.ui.widget.listener.ICommunity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001-B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0010\u001a\u00020\u000eJ$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0012\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\bH\u0016J\u0018\u0010%\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010'H\u0016J\u0016\u0010(\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020)0'H\u0016J\u0010\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020,H\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006."}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityPagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;", "Lcom/seven/movie/community/mvp/ui/widget/listener/ICommunity;", "()V", "mlMarquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "getMlMarquee", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMlMarquee", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "dismissFilterView", "", "fullScroll", "initFilterListener", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onDestroy", "provideFragment", "Landroidx/fragment/app/Fragment;", "refreshData", "refreshPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshPageResponse;", "setData", "data", "", "setFilterText", "text", "setMarqueeData", "listName", "", "setResultPosts", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPageFragment extends HLWBaseFragment<CommunityPagePresenter> implements CommunityPageContract$View, ICommunity {
    public static final CommunityPageFragment$Companion Companion = new CommunityPageFragment$Companion(null);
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

    @NotNull
    public Fragment provideFragment() {
        return this;
    }

    public void setData(@Nullable Object obj) {
    }

    @Nullable
    public final MarqueeLayout<String> getMlMarquee() {
        return this.mlMarquee;
    }

    public final void setMlMarquee(@Nullable MarqueeLayout<String> marqueeLayout) {
        this.mlMarquee = marqueeLayout;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityPageComponent.builder().appComponent(appComponent).communityPageModule(new CommunityPageModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_community_page, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…y_page, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        this.mlMarquee = (MarqueeLayout) findViewById(R.id.ml_marquee);
        Bundle arguments = getArguments();
        if (arguments != null) {
            CommunityPagePresenter communityPagePresenter = (CommunityPagePresenter) this.mPresenter;
            if (communityPagePresenter != null) {
                communityPagePresenter.showMarquee();
            }
            CommunityPageView communityPageView = (CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view);
            Intrinsics.checkNotNullExpressionValue(arguments, "it");
            CommunityPageView.initData$default(communityPageView, arguments, 0, 2, null);
        }
        initFilterListener();
    }

    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }

    public void setMarqueeData(@Nullable List<String> list) {
        MarqueeLayout marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setCloseClickListener(new CommunityPageFragment$setMarqueeData$1(this, 1000));
        }
        marqueeLayout = this.mlMarquee;
        int i = 0;
        boolean z = true;
        if (marqueeLayout != null) {
            Intrinsics.checkNotNull(list);
            marqueeLayout.setData(list, list.size() > 1 ? 0 : 1);
        }
        marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setRightViewShow(true);
        }
        marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setRightResource(R.mipmap.common_icon_close_ad);
        }
        marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setItemClick(new CommunityPageFragment$setMarqueeData$2(this));
        }
        RelativeLayout relativeLayout = this.mlMarquee;
        if (relativeLayout != null) {
            if (list != null) {
                if (list.isEmpty() == null) {
                    z = false;
                }
            }
            if (z) {
                i = 8;
            }
            relativeLayout.setVisibility(i);
        }
    }

    public void fullScroll() {
        ((CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view)).fullScrollTop();
    }

    public final void initFilterListener() {
        ((LinearLayout) _$_findCachedViewById(R.id.ll_filter)).setOnClickListener(new CommunityPageFragment$initFilterListener$1(this));
    }

    public void dismissFilterView() {
        ((ImageView) _$_findCachedViewById(R.id.iv_filter)).setImageResource(R.mipmap.commu_req_fliter_unfold);
    }

    public void setFilterText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_filter);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_filter");
        textView.setText(str);
    }

    public void setResultPosts(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        ((CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view)).setResultData(list);
    }

    @Subscriber(tag = "refresh_community_data")
    public final void refreshData(@NotNull RefreshPageResponse refreshPageResponse) {
        Intrinsics.checkNotNullParameter(refreshPageResponse, "refreshPageResponse");
        ((CommunityPageView) _$_findCachedViewById(R.id.cpv_community_page_view)).refreshDataPosition(refreshPageResponse);
    }
}
