package com.seven.movie.search.mvp.p101ui.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import com.seven.movie.search.mvp.p101ui.adapter.SearchContentAdapter;
import com.seven.movie.search.mvp.p101ui.fragment.SearchResultApplyMovieFragment;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter;
import com.seven.movie.search.p100di.component.DaggerApplyMovieSearchComponent;
import com.seven.movie.search.p100di.module.ApplyMovieSearchModule;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.SEARCH_APPLY_MOVIE_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0006H\u0002J\u0006\u0010!\u001a\u00020\u0018J\b\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0018H\u0014J\u0006\u0010%\u001a\u00020\u0018J\b\u0010&\u001a\u00020\u0018H\u0014J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\u0012\u0010*\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010,\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010\u001fH\u0016J\u0018\u0010.\u001a\u00020\u00182\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u000100H\u0016J\u0006\u00101\u001a\u00020\u0018J\u0012\u00102\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010\u001fH\u0016J\u000e\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0006J\u0010\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u0006H\u0016J\u0010\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020(H\u0016J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006?"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/activity/ApplyMovieSearchActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;", "()V", "currentIndex", "", "fragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchResultApplyMovieFragment;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "searchContentAdapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "getSearchContentAdapter", "()Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "searchContentAdapter$delegate", "Lkotlin/Lazy;", AopConstants.TIME_KEY, "", "getTime", "()J", "setTime", "(J)V", "clearSelect", "", "commitBtn", "getCurrentIndex", "getEditText", "Landroid/widget/EditText;", "getLayoutId", "getSearchText", "", "getUpId", "initSearchRecyclerView", "initTabClickListener", "initTitle", "initTitleBarView", "initView", "initWidget", "isShowContentView", "", "killMyself", "replaceFragment", "searchContent", "setContentData", UriUtil.LOCAL_CONTENT_SCHEME, "setDatas", "list", "Ljava/util/ArrayList;", "setEditTextInputSpace", "setSearchText", "text", "setSelectBtn", "index", "setSelectNum", "num", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showCancelText", "show", "showContentView", "status", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity */
/* loaded from: classes3.dex */
public final class ApplyMovieSearchActivity extends HLWBaseActivity<ApplyMovieSearchPresenter> implements ApplyMovieSearchContract.View {
    private HashMap _$_findViewCache;
    private int currentIndex;
    private SearchResultApplyMovieFragment fragment;
    private LinearLayoutManager linearLayoutManager;
    private final Lazy searchContentAdapter$delegate;
    private long time;

    /* JADX INFO: Access modifiers changed from: private */
    public final SearchContentAdapter getSearchContentAdapter() {
        return (SearchContentAdapter) this.searchContentAdapter$delegate.getValue();
    }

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

    public final void clearSelect() {
    }

    public ApplyMovieSearchActivity() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(ApplyMovieSearchActivity$searchContentAdapter$2.INSTANCE);
        this.searchContentAdapter$delegate = lazy;
    }

    public static final /* synthetic */ ApplyMovieSearchPresenter access$getMPresenter$p(ApplyMovieSearchActivity applyMovieSearchActivity) {
        return (ApplyMovieSearchPresenter) applyMovieSearchActivity.mPresenter;
    }

    public final long getTime() {
        return this.time;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerApplyMovieSearchComponent.builder().appComponent(appComponent).applyMovieSearchModule(new ApplyMovieSearchModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5441R.C5448layout.activity_applymoviesearch;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(_$_findCachedViewById(C5441R.C5446id.v_status)).statusBarDarkFont(true, 0.2f).init();
        initView();
        initSearchRecyclerView();
    }

    public final void initView() {
        initTitle();
        setEditTextInputSpace();
        ((ImageView) _$_findCachedViewById(C5441R.C5446id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplyMovieSearchActivity.this.killMyself();
            }
        });
        initTabClickListener();
        ((EditText) _$_findCachedViewById(C5441R.C5446id.et_search)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$2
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
                if (System.currentTimeMillis() - ApplyMovieSearchActivity.this.getTime() > 100) {
                    ApplyMovieSearchActivity.this.setTime(System.currentTimeMillis());
                    ApplyMovieSearchPresenter access$getMPresenter$p = ApplyMovieSearchActivity.access$getMPresenter$p(ApplyMovieSearchActivity.this);
                    if (access$getMPresenter$p != null) {
                        String obj = s.toString();
                        if (obj == null) {
                            obj = "";
                        }
                        access$getMPresenter$p.searchTextChange(obj);
                    }
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C5441R.C5446id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                ApplyMovieSearchPresenter access$getMPresenter$p = ApplyMovieSearchActivity.access$getMPresenter$p(ApplyMovieSearchActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setCancelOnClick();
                }
                i = ApplyMovieSearchActivity.this.currentIndex;
                if (i == 1) {
                    ApplyMovieSearchActivity.this.showContentView(3);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_search)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText et_search = (EditText) ApplyMovieSearchActivity.this._$_findCachedViewById(C5441R.C5446id.et_search);
                Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
                if (!TextUtils.isEmpty(et_search.getText().toString())) {
                    ApplyMovieSearchActivity applyMovieSearchActivity = ApplyMovieSearchActivity.this;
                    EditText et_search2 = (EditText) applyMovieSearchActivity._$_findCachedViewById(C5441R.C5446id.et_search);
                    Intrinsics.checkNotNullExpressionValue(et_search2, "et_search");
                    applyMovieSearchActivity.replaceFragment(et_search2.getText().toString());
                }
            }
        });
        ((EditText) _$_findCachedViewById(C5441R.C5446id.et_search)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
                ApplyMovieSearchPresenter access$getMPresenter$p = ApplyMovieSearchActivity.access$getMPresenter$p(ApplyMovieSearchActivity.this);
                if (access$getMPresenter$p != null) {
                    return access$getMPresenter$p.isActionSearch(i);
                }
                return false;
            }
        });
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initView$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplyMovieSearchActivity.this.commitBtn();
                ApplyMovieSearchPresenter access$getMPresenter$p = ApplyMovieSearchActivity.access$getMPresenter$p(ApplyMovieSearchActivity.this);
                StartActivityUtils.startSearchCommit(access$getMPresenter$p != null ? access$getMPresenter$p.getObjId() : 0);
            }
        });
    }

    public final void setEditTextInputSpace() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText et_search = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
        editTextFilterUtils.setEditTextInputSpace(et_search);
    }

    private final void initTitle() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        Intrinsics.checkNotNull(sessionBrand);
        Intrinsics.checkNotNullExpressionValue(sessionBrand, "MMKVSessionManager.getDefault().sessionBrand!!");
        if (sessionBrand.isVideoUpFlag()) {
            TextView tv_my = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_my);
            Intrinsics.checkNotNullExpressionValue(tv_my, "tv_my");
            tv_my.setVisibility(0);
            return;
        }
        TextView tv_my2 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_my);
        Intrinsics.checkNotNullExpressionValue(tv_my2, "tv_my");
        tv_my2.setVisibility(8);
    }

    private final int getUpId() {
        if (this.currentIndex == 0) {
            return 0;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        return sessionManager.getUserId();
    }

    private final void initTabClickListener() {
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_system)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initTabClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplyMovieSearchActivity.this.setSelectBtn(0);
            }
        });
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_my)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initTabClickListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplyMovieSearchActivity.this.setSelectBtn(1);
            }
        });
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void replaceFragment(@Nullable String str) {
        this.fragment = new SearchResultApplyMovieFragment();
        SearchResultApplyMovieFragment searchResultApplyMovieFragment = this.fragment;
        if (searchResultApplyMovieFragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyWord", str);
            bundle.putInt(ApiConstant.UP_ID, getUpId());
            searchResultApplyMovieFragment.setArguments(bundle);
            getSupportFragmentManager().beginTransaction().replace(C5441R.C5446id.fl_fragment, searchResultApplyMovieFragment).commit();
        }
        showContentView(3);
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public int getCurrentIndex() {
        return this.currentIndex;
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    @NotNull
    public EditText getEditText() {
        EditText et_search = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
        return et_search;
    }

    public final void setSelectBtn(int i) {
        if (i != this.currentIndex) {
            this.currentIndex = i;
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_system), C5441R.C5450style.text_66_17_regular);
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_my), C5441R.C5450style.text_66_17_regular);
            ((EditText) _$_findCachedViewById(C5441R.C5446id.et_search)).setText("");
            if (i == 0) {
                TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_system), C5441R.C5450style.text_main_17_bold);
                showContentView(1);
            } else if (i == 1) {
                TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_my), C5441R.C5450style.text_main_17_bold);
                replaceFragment(ApiConstant.SEARCH_EMPTY_DATA);
            }
        }
    }

    public final void initSearchRecyclerView() {
        this.linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(this.linearLayoutManager);
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setAdapter(getSearchContentAdapter());
        getSearchContentAdapter().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$initSearchRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                SearchContentAdapter searchContentAdapter;
                searchContentAdapter = ApplyMovieSearchActivity.this.getSearchContentAdapter();
                String emptyString = StringUtils.emptyString(searchContentAdapter.getData().get(i));
                ((EditText) ApplyMovieSearchActivity.this._$_findCachedViewById(C5441R.C5446id.et_search)).setText(emptyString);
                ApplyMovieSearchActivity.this.replaceFragment(emptyString.toString());
            }
        });
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void setSelectNum(int i) {
        if (i > 0) {
            TextView tv_edit = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(tv_edit, "tv_edit");
            tv_edit.setText("提交(" + i + ')');
            TextView tv_edit2 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(tv_edit2, "tv_edit");
            tv_edit2.setEnabled(true);
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit), C5441R.C5450style.text_theme1_15_bold);
            return;
        }
        TextView tv_edit3 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(tv_edit3, "tv_edit");
        tv_edit3.setText("提交");
        TextView tv_edit4 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(tv_edit4, "tv_edit");
        tv_edit4.setEnabled(false);
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C5441R.C5446id.tv_edit), C5441R.C5450style.text_99_15_regular);
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    @Nullable
    public String getSearchText() {
        EditText et_search = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        Intrinsics.checkNotNullExpressionValue(et_search, "et_search");
        return et_search.getText().toString();
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void showCancelText(boolean z) {
        ImageView iv_cancel = (ImageView) _$_findCachedViewById(C5441R.C5446id.iv_cancel);
        Intrinsics.checkNotNullExpressionValue(iv_cancel, "iv_cancel");
        iv_cancel.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public boolean isShowContentView() {
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        return rv_list.getVisibility() == 0;
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void showContentView(int i) {
        if (i == 1) {
            TextView tv_empty = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(tv_empty, "tv_empty");
            tv_empty.setVisibility(0);
            RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
            Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
            rv_list.setVisibility(8);
            FrameLayout fl_fragment = (FrameLayout) _$_findCachedViewById(C5441R.C5446id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(fl_fragment, "fl_fragment");
            fl_fragment.setVisibility(8);
        } else if (i == 2) {
            TextView tv_empty2 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(tv_empty2, "tv_empty");
            tv_empty2.setVisibility(8);
            RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
            Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
            rv_list2.setVisibility(0);
            FrameLayout fl_fragment2 = (FrameLayout) _$_findCachedViewById(C5441R.C5446id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(fl_fragment2, "fl_fragment");
            fl_fragment2.setVisibility(8);
        } else if (i == 3) {
            TextView tv_empty3 = (TextView) _$_findCachedViewById(C5441R.C5446id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(tv_empty3, "tv_empty");
            tv_empty3.setVisibility(8);
            RecyclerView rv_list3 = (RecyclerView) _$_findCachedViewById(C5441R.C5446id.rv_list);
            Intrinsics.checkNotNullExpressionValue(rv_list3, "rv_list");
            rv_list3.setVisibility(8);
            FrameLayout fl_fragment3 = (FrameLayout) _$_findCachedViewById(C5441R.C5446id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(fl_fragment3, "fl_fragment");
            fl_fragment3.setVisibility(0);
        }
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void setContentData(@Nullable String str) {
        SearchContentAdapter searchContentAdapter = getSearchContentAdapter();
        if (str == null) {
            str = "";
        }
        searchContentAdapter.setContent(str);
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void setDatas(@Nullable ArrayList<String> arrayList) {
        getSearchContentAdapter().setNewData(arrayList);
    }

    @Override // com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View
    public void setSearchText(@Nullable String str) {
        EditText editText = (EditText) _$_findCachedViewById(C5441R.C5446id.et_search);
        if (str == null) {
            str = "";
        }
        editText.setText(str);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    public final void commitBtn() {
        SearchResultApplyMovieFragment searchResultApplyMovieFragment = this.fragment;
        if ((searchResultApplyMovieFragment instanceof SearchResultApplyMovieFragment) && searchResultApplyMovieFragment != null) {
            searchResultApplyMovieFragment.commitBtn();
        }
    }
}
