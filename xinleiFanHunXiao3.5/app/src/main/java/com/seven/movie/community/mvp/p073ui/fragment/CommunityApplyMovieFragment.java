package com.seven.movie.community.mvp.p073ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityApplyMovieComponent;
import com.seven.movie.community.p072di.module.CommunityApplyMovieModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0012\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$H\u0016R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006%"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMoviePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;", "()V", "mlMarquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "getMlMarquee", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMlMarquee", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "dismissFilterView", "", "initFilterListener", "initRecyclerView", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setData", "data", "", "setFilterText", "text", "setMarqueeData", "listName", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieFragment extends HLWBasePageFragment<CommunityApplyMoviePresenter> implements CommunityApplyMovieContract.View {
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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ CommunityApplyMoviePresenter access$getMPresenter$p(CommunityApplyMovieFragment communityApplyMovieFragment) {
        return (CommunityApplyMoviePresenter) communityApplyMovieFragment.mPresenter;
    }

    @Nullable
    public final MarqueeLayout<String> getMlMarquee() {
        return this.mlMarquee;
    }

    public final void setMlMarquee(@Nullable MarqueeLayout<String> marqueeLayout) {
        this.mlMarquee = marqueeLayout;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityApplyMovieComponent.builder().appComponent(appComponent).communityApplyMovieModule(new CommunityApplyMovieModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C4334R.C4341layout.activity_community_apply_movie, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…_movie, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.addItemDecoration(new GridLayoutDecoration(0, 1, (int) DeviceUtils.dpToPixel(getContext(), 8.0f)));
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mlMarquee = (MarqueeLayout) findViewById(C4334R.C4339id.ml_marquee);
        CommunityApplyMoviePresenter communityApplyMoviePresenter = (CommunityApplyMoviePresenter) this.mPresenter;
        if (communityApplyMoviePresenter != null) {
            communityApplyMoviePresenter.showMarquee();
        }
        initFilterListener();
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieContract.View
    public void setMarqueeData(@Nullable List<String> list) {
        MarqueeLayout<String> marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setCloseClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment$setMarqueeData$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    MarqueeLayout<String> mlMarquee = CommunityApplyMovieFragment.this.getMlMarquee();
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
            marqueeLayout5.setItemClick(new MarqueeItemClick<String>() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment$setMarqueeData$2
                public final void onItemClick(String str, int i2) {
                    CommunityApplyMoviePresenter access$getMPresenter$p = CommunityApplyMovieFragment.access$getMPresenter$p(CommunityApplyMovieFragment.this);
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

    public final void initFilterListener() {
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_filter)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment$initFilterListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityApplyMoviePresenter access$getMPresenter$p = CommunityApplyMovieFragment.access$getMPresenter$p(CommunityApplyMovieFragment.this);
                if (access$getMPresenter$p != null) {
                    Intrinsics.checkNotNull(view);
                    access$getMPresenter$p.showFilterView(view);
                }
                ((ImageView) CommunityApplyMovieFragment.this._$_findCachedViewById(C4334R.C4339id.iv_filter)).setImageResource(C4334R.mipmap.commu_req_fliter_up);
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieContract.View
    public void dismissFilterView() {
        ImageView imageView = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_filter);
        if (imageView != null) {
            imageView.setImageResource(C4334R.mipmap.commu_req_fliter_unfold);
        }
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieContract.View
    public void setFilterText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tv_filter = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_filter);
        Intrinsics.checkNotNullExpressionValue(tv_filter, "tv_filter");
        tv_filter.setText(text);
    }
}
