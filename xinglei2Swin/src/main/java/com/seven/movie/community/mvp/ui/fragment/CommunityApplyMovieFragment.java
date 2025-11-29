package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieModule;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$View;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0012\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$H\u0016R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMoviePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;", "()V", "mlMarquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "getMlMarquee", "()Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "setMlMarquee", "(Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;)V", "dismissFilterView", "", "initFilterListener", "initRecyclerView", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setData", "data", "", "setFilterText", "text", "setMarqueeData", "listName", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieFragment extends HLWBasePageFragment<CommunityApplyMoviePresenter> implements CommunityApplyMovieContract$View {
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
        DaggerCommunityApplyMovieComponent.builder().appComponent(appComponent).communityApplyMovieModule(new CommunityApplyMovieModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_community_apply_movie, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…_movie, container, false)");
        return layoutInflater;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.addItemDecoration(new GridLayoutDecoration(0, 1, (int) DeviceUtils.dpToPixel(getContext(), 8.0f)));
        }
    }

    public void initWidget() {
        super.initWidget();
        this.mlMarquee = (MarqueeLayout) findViewById(R.id.ml_marquee);
        CommunityApplyMoviePresenter communityApplyMoviePresenter = (CommunityApplyMoviePresenter) this.mPresenter;
        if (communityApplyMoviePresenter != null) {
            communityApplyMoviePresenter.showMarquee();
        }
        initFilterListener();
    }

    public void setMarqueeData(@Nullable List<String> list) {
        MarqueeLayout marqueeLayout = this.mlMarquee;
        if (marqueeLayout != null) {
            marqueeLayout.setCloseClickListener(new CommunityApplyMovieFragment$setMarqueeData$1(this, 1000));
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
            marqueeLayout.setItemClick(new CommunityApplyMovieFragment$setMarqueeData$2(this));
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

    public final void initFilterListener() {
        ((LinearLayout) _$_findCachedViewById(R.id.ll_filter)).setOnClickListener(new CommunityApplyMovieFragment$initFilterListener$1(this));
    }

    public void dismissFilterView() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_filter);
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.commu_req_fliter_unfold);
        }
    }

    public void setFilterText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_filter);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_filter");
        textView.setText(str);
    }
}
