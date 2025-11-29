package com.seven.movie.search.mvp.p101ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract;
import com.seven.movie.search.mvp.p101ui.adapter.SearchApplyShortMovieAdapter;
import com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter;
import com.seven.movie.search.p100di.component.DaggerSearchApplySMoiveComponent;
import com.seven.movie.search.p100di.module.SearchApplySMoiveModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\n\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\b\u0010\u000e\u001a\u00020\bH\u0014J\b\u0010\u000f\u001a\u00020\bH\u0014J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\bJ\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/search/mvp/presenter/SearchApplySMoivePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;", "()V", "refreshTotalNumListener", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "clearSelectData", "", "commitBtn", "getRefreshTotalNumListener", "getSVideoIds", "", "", "initRecyclerView", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "saveBtn", "setData", "data", "", "setRefreshTotalNumListener", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchApplySMoiveFragment */
/* loaded from: classes3.dex */
public final class SearchApplySMoiveFragment extends HLWBasePageFragment<SearchApplySMoivePresenter> implements SearchApplySMoiveContract.View {
    private HashMap _$_findViewCache;
    private RefreshTotalNumListener refreshTotalNumListener;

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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchApplySMoiveComponent.builder().appComponent(appComponent).searchApplySMoiveModule(new SearchApplySMoiveModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5441R.C5448layout.activity_searchapplysmoive, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…smoive, container, false)");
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
        final Context context = this.mContext;
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(context, 2) { // from class: com.seven.movie.search.mvp.ui.fragment.SearchApplySMoiveFragment$initRecyclerView$mGridLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new SearchApplyShortMovieAdapter.VideoGridInset(1, 2, getActivity()));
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
        List<Integer> sVideoIds;
        SearchApplySMoivePresenter searchApplySMoivePresenter = (SearchApplySMoivePresenter) this.mPresenter;
        return (searchApplySMoivePresenter == null || (sVideoIds = searchApplySMoivePresenter.getSVideoIds()) == null) ? new ArrayList() : sVideoIds;
    }

    public final void setRefreshTotalNumListener(@NotNull RefreshTotalNumListener refreshTotalNumListener) {
        Intrinsics.checkNotNullParameter(refreshTotalNumListener, "refreshTotalNumListener");
        this.refreshTotalNumListener = refreshTotalNumListener;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.View
    @Nullable
    public RefreshTotalNumListener getRefreshTotalNumListener() {
        return this.refreshTotalNumListener;
    }
}
