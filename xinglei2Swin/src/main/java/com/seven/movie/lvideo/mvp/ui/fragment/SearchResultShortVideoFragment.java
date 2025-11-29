package com.seven.movie.lvideo.mvp.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent;
import com.seven.movie.lvideo.di.module.SearchResultShortVideoModule;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.ShortVideoDecoration;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/little_video/SearchResultShortVideoFragment")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0014J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\n2\u0010\u0010\u0015\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/fragment/SearchResultShortVideoFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/lvideo/mvp/presenter/SearchResultShortVideoPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;", "()V", "createLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "context", "Landroid/content/Context;", "initRecyclerView", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "setAdapter", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchResultShortVideoFragment extends HLWBasePageFragment<SearchResultShortVideoPresenter> implements SearchResultShortVideoContract$View {
    public static final SearchResultShortVideoFragment$Companion Companion = new SearchResultShortVideoFragment$Companion(null);
    private HashMap _$_findViewCache;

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
        DaggerSearchResultShortVideoComponent.builder().appComponent(appComponent).searchResultShortVideoModule(new SearchResultShortVideoModule(this)).build().inject(this);
    }

    @NotNull
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_search_result_short_video, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…_video, container, false)");
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
    }

    public void setAdapter(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        if (isUseDefaultRecycleView()) {
            initRecyclerView();
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
            Intrinsics.checkNotNullExpressionValue(pullToRefreshRecyclerView, "ptrRecyclerView");
            Intrinsics.checkNotNull(baseQuickAdapter);
            pullToRefreshRecyclerView.setAdapter(baseQuickAdapter);
            this.ptrRecyclerView.setOnRefreshLoadMoreListener(this);
        }
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(createLayoutManager(getContext()));
        this.ptrRecyclerView.addItemDecoration(new ShortVideoDecoration());
    }

    private final GridLayoutManager createLayoutManager(Context context) {
        return new GridLayoutManager(context, 12);
    }
}
