package com.seven.movie.search.mvp.p101ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.util.C1050l;
import com.common.use.util.KeyboardUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchMcnResultComponent;
import com.seven.movie.search.p100di.module.SearchMcnResultModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.SEARCH_MCN_RESULT_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0006\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/activity/SearchMcnResultActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/search/mvp/presenter/SearchMcnResultPresenter;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;", "()V", "getLayoutId", "", "initLoadingStatusViewIfNeed", "", "initRecyclerView", "initSearchView", "initTitleBarView", "initWidget", "killMyself", "setSearchHit", "text", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showData", "show", "", "showEmptyRecommend", C1050l.f661c, "", "", "showSearchResult", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity */
/* loaded from: classes3.dex */
public final class SearchMcnResultActivity extends HLWBasePageActivity<SearchMcnResultPresenter> implements SearchMcnResultContract.View {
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
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchMcnResultContract.View
    public void showEmptyRecommend(@Nullable List<? extends Object> list) {
    }

    @Override // com.seven.movie.search.mvp.contract.SearchMcnResultContract.View
    public void showSearchResult(@Nullable List<? extends Object> list) {
    }

    public static final /* synthetic */ SearchMcnResultPresenter access$getMPresenter$p(SearchMcnResultActivity searchMcnResultActivity) {
        return (SearchMcnResultPresenter) searchMcnResultActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchMcnResultComponent.builder().appComponent(appComponent).searchMcnResultModule(new SearchMcnResultModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5441R.C5448layout.activity_search_mcn_result;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        initSearchView();
    }

    public final void initSearchView() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText et_search = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
        editTextFilterUtils.setEditTextInputSpace(et_search);
        ((EditText) _$_findCachedViewById(C5441R.C5446id.et_search)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity$initSearchView$1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                SearchMcnResultPresenter access$getMPresenter$p;
                if (SearchMcnResultActivity.access$getMPresenter$p(SearchMcnResultActivity.this) == null || (access$getMPresenter$p = SearchMcnResultActivity.access$getMPresenter$p(SearchMcnResultActivity.this)) == null) {
                    return false;
                }
                EditText et_search2 = (EditText) SearchMcnResultActivity.this._$_findCachedViewById(C5441R.C5446id.et_search);
                Intrinsics.checkNotNullExpressionValue(et_search2, "et_search");
                return access$getMPresenter$p.isActionSearch(i, et_search2.getText().toString());
            }
        });
        ((EditText) _$_findCachedViewById(C5441R.C5446id.et_search)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity$initSearchView$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                ImageView iv_cancel = (ImageView) SearchMcnResultActivity.this._$_findCachedViewById(C5441R.C5446id.iv_cancel);
                Intrinsics.checkNotNullExpressionValue(iv_cancel, "iv_cancel");
                boolean z = true;
                iv_cancel.setVisibility(s.toString().length() > 0 ? 0 : 8);
                if (s.toString().length() != 0) {
                    z = false;
                }
                if (z) {
                    SearchMcnResultActivity.this.showData(false);
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5441R.C5446id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity$initSearchView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) SearchMcnResultActivity.this._$_findCachedViewById(C5441R.C5446id.et_search)).setText("");
            }
        });
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity$initSearchView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchMcnResultActivity.this.killMyself();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity
    protected void initRecyclerView() {
        GridLayoutManager searchMcnResultActivity$initRecyclerView$mGridLayoutManager$1 = new GridLayoutManager(this, 2) { // from class: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity$initRecyclerView$mGridLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        };
        this.ptrRecyclerView.clipPaddingTop(12);
        this.ptrRecyclerView.configRecyclerView(searchMcnResultActivity$initRecyclerView$mGridLayoutManager$1);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchMcnResultContract.View
    public void showData(boolean z) {
        PullToRefreshRecyclerView ptr_recycler_view = (PullToRefreshRecyclerView) _$_findCachedViewById(C5441R.C5446id.ptr_recycler_view);
        Intrinsics.checkNotNullExpressionValue(ptr_recycler_view, "ptr_recycler_view");
        ptr_recycler_view.setVisibility(z ? 0 : 8);
        if (!z) {
            hiddenLoading();
            KeyboardUtils.hideSoftInput(this);
        }
    }

    @Override // com.seven.movie.search.mvp.contract.SearchMcnResultContract.View
    public void setSearchHit(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText et_search = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
        et_search.setHint(text);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        onLeftTitleClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        if (this.mGloadingHolder != null) {
            this.mGloadingHolder.withData(new LoadEntity("未搜索到相关片名", "建议更换关键词"));
        }
    }
}
