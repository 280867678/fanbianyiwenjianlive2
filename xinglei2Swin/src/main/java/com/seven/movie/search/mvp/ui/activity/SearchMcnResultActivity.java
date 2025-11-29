package com.seven.movie.search.mvp.ui.activity;

import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.KeyboardUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchMcnResultComponent;
import com.seven.movie.search.di.module.SearchMcnResultModule;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract.View;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0006\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¨\u0006\u001c"}, d2 = {"Lcom/seven/movie/search/mvp/ui/activity/SearchMcnResultActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/search/mvp/presenter/SearchMcnResultPresenter;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;", "()V", "getLayoutId", "", "initLoadingStatusViewIfNeed", "", "initRecyclerView", "initSearchView", "initTitleBarView", "initWidget", "killMyself", "setSearchHit", "text", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showData", "show", "", "showEmptyRecommend", "result", "", "", "showSearchResult", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/search/SearchMcnResultActivity")
public final class SearchMcnResultActivity extends HLWBasePageActivity<SearchMcnResultPresenter> implements View {
    private HashMap _$_findViewCache;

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
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void showEmptyRecommend(@Nullable List<? extends Object> list) {
    }

    public void showSearchResult(@Nullable List<? extends Object> list) {
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchMcnResultComponent.builder().appComponent(appComponent).searchMcnResultModule(new SearchMcnResultModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_search_mcn_result;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    protected void initWidget() {
        super.initWidget();
        initSearchView();
    }

    public final void initSearchView() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        editTextFilterUtils.setEditTextInputSpace(editText);
        ((EditText) _$_findCachedViewById(R.id.et_search)).setOnEditorActionListener(new SearchMcnResultActivity$initSearchView$1(this));
        ((EditText) _$_findCachedViewById(R.id.et_search)).addTextChangedListener(new SearchMcnResultActivity$initSearchView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_cancel)).setOnClickListener(new SearchMcnResultActivity$initSearchView$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_cancel)).setOnClickListener(new SearchMcnResultActivity$initSearchView$4(this));
    }

    protected void initRecyclerView() {
        LayoutManager searchMcnResultActivity$initRecyclerView$mGridLayoutManager$1 = new SearchMcnResultActivity$initRecyclerView$mGridLayoutManager$1(this, this, 2);
        this.ptrRecyclerView.clipPaddingTop(12);
        this.ptrRecyclerView.configRecyclerView(searchMcnResultActivity$initRecyclerView$mGridLayoutManager$1);
    }

    public void showData(boolean z) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = (PullToRefreshRecyclerView) _$_findCachedViewById(R.id.ptr_recycler_view);
        Intrinsics.checkNotNullExpressionValue(pullToRefreshRecyclerView, "ptr_recycler_view");
        pullToRefreshRecyclerView.setVisibility(z ? 0 : 8);
        if (!z) {
            hiddenLoading();
            KeyboardUtils.hideSoftInput(this);
        }
    }

    public void setSearchHit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        editText.setHint(str);
    }

    public void killMyself() {
        onLeftTitleClick();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        if (this.mGloadingHolder != null) {
            this.mGloadingHolder.withData(new LoadEntity("未搜索到相关片名", "建议更换关键词"));
        }
    }
}
