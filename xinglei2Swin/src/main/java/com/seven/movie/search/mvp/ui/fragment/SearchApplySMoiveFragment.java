package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchApplySMoiveComponent;
import com.seven.movie.search.di.module.SearchApplySMoiveModule;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.View;
import com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchApplyShortMovieAdapter$VideoGridInset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\n\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\b\u0010\u000e\u001a\u00020\bH\u0014J\b\u0010\u000f\u001a\u00020\bH\u0014J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\bJ\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/search/mvp/presenter/SearchApplySMoivePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;", "()V", "refreshTotalNumListener", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "clearSelectData", "", "commitBtn", "getRefreshTotalNumListener", "getSVideoIds", "", "", "initRecyclerView", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "saveBtn", "setData", "data", "", "setRefreshTotalNumListener", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchApplySMoiveFragment extends HLWBasePageFragment<SearchApplySMoivePresenter> implements View {
    private HashMap _$_findViewCache;
    private RefreshTotalNumListener refreshTotalNumListener;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public android.view.View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        android.view.View view = (android.view.View) this._$_findViewCache.get(Integer.valueOf(i));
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
        DaggerSearchApplySMoiveComponent.builder().appComponent(appComponent).searchApplySMoiveModule(new SearchApplySMoiveModule(this)).build().inject(this);
    }

    @NotNull
    public android.view.View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_searchapplysmoive, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…smoive, container, false)");
        return layoutInflater;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new SearchApplySMoiveFragment$initRecyclerView$mGridLayoutManager$1(this, this.mContext, 2));
        this.ptrRecyclerView.addItemDecoration(new SearchApplyShortMovieAdapter$VideoGridInset(1, 2, getActivity()));
    }

    public final void clearSelectData() {
        SearchApplySMoivePresenter searchApplySMoivePresenter = (SearchApplySMoivePresenter) this.mPresenter;
        if (searchApplySMoivePresenter != null) {
            searchApplySMoivePresenter.clearSelectData();
        }
    }

    public final void commitBtn() {
        SearchApplySMoivePresenter searchApplySMoivePresenter = (SearchApplySMoivePresenter) this.mPresenter;
        if (searchApplySMoivePresenter != null) {
            searchApplySMoivePresenter.commitBtn();
        }
    }

    public final void saveBtn() {
        SearchApplySMoivePresenter searchApplySMoivePresenter = (SearchApplySMoivePresenter) this.mPresenter;
        if (searchApplySMoivePresenter != null) {
            searchApplySMoivePresenter.saveBtn();
        }
    }

    @NotNull
    public final List<Integer> getSVideoIds() {
        SearchApplySMoivePresenter searchApplySMoivePresenter = (SearchApplySMoivePresenter) this.mPresenter;
        if (searchApplySMoivePresenter != null) {
            List<Integer> sVideoIds = searchApplySMoivePresenter.getSVideoIds();
            if (sVideoIds != null) {
                return sVideoIds;
            }
        }
        return new ArrayList();
    }

    public final void setRefreshTotalNumListener(@NotNull RefreshTotalNumListener refreshTotalNumListener) {
        Intrinsics.checkNotNullParameter(refreshTotalNumListener, "refreshTotalNumListener");
        this.refreshTotalNumListener = refreshTotalNumListener;
    }

    @Nullable
    public RefreshTotalNumListener getRefreshTotalNumListener() {
        return this.refreshTotalNumListener;
    }
}
