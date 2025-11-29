package com.seven.movie.search.mvp.ui.activity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.EditTextFilterUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent;
import com.seven.movie.search.di.module.ApplyMovieSearchModule;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchContentAdapter;
import com.seven.movie.search.mvp.ui.fragment.SearchResultApplyMovieFragment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0006H\u0002J\u0006\u0010!\u001a\u00020\u0018J\b\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0018H\u0014J\u0006\u0010%\u001a\u00020\u0018J\b\u0010&\u001a\u00020\u0018H\u0014J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\u0012\u0010*\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010,\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010\u001fH\u0016J\u0018\u0010.\u001a\u00020\u00182\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u000100H\u0016J\u0006\u00101\u001a\u00020\u0018J\u0012\u00102\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010\u001fH\u0016J\u000e\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0006J\u0010\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u0006H\u0016J\u0010\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020(H\u0016J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006?"}, d2 = {"Lcom/seven/movie/search/mvp/ui/activity/ApplyMovieSearchActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;", "()V", "currentIndex", "", "fragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchResultApplyMovieFragment;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "searchContentAdapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "getSearchContentAdapter", "()Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "searchContentAdapter$delegate", "Lkotlin/Lazy;", "time", "", "getTime", "()J", "setTime", "(J)V", "clearSelect", "", "commitBtn", "getCurrentIndex", "getEditText", "Landroid/widget/EditText;", "getLayoutId", "getSearchText", "", "getUpId", "initSearchRecyclerView", "initTabClickListener", "initTitle", "initTitleBarView", "initView", "initWidget", "isShowContentView", "", "killMyself", "replaceFragment", "searchContent", "setContentData", "content", "setDatas", "list", "Ljava/util/ArrayList;", "setEditTextInputSpace", "setSearchText", "text", "setSelectBtn", "index", "setSelectNum", "num", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showCancelText", "show", "showContentView", "status", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/search/ApplyMovieSearchActivity")
public final class ApplyMovieSearchActivity extends HLWBaseActivity<ApplyMovieSearchPresenter> implements View {
    private HashMap _$_findViewCache;
    private int currentIndex;
    private SearchResultApplyMovieFragment fragment;
    private LinearLayoutManager linearLayoutManager;
    private final Lazy searchContentAdapter$delegate = LazyKt.lazy(ApplyMovieSearchActivity$searchContentAdapter$2.INSTANCE);
    private long time;

    private final SearchContentAdapter getSearchContentAdapter() {
        return (SearchContentAdapter) this.searchContentAdapter$delegate.getValue();
    }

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

    public final void clearSelect() {
    }

    public final long getTime() {
        return this.time;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerApplyMovieSearchComponent.builder().appComponent(appComponent).applyMovieSearchModule(new ApplyMovieSearchModule(this)).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected int getLayoutId() {
        return R.layout.activity_applymoviesearch;
    }

    protected void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(_$_findCachedViewById(R.id.v_status)).statusBarDarkFont(true, 0.2f).init();
        initView();
        initSearchRecyclerView();
    }

    public final void initView() {
        initTitle();
        setEditTextInputSpace();
        ((ImageView) _$_findCachedViewById(R.id.iv_back)).setOnClickListener(new ApplyMovieSearchActivity$initView$1(this));
        initTabClickListener();
        ((EditText) _$_findCachedViewById(R.id.et_search)).addTextChangedListener(new ApplyMovieSearchActivity$initView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_cancel)).setOnClickListener(new ApplyMovieSearchActivity$initView$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_search)).setOnClickListener(new ApplyMovieSearchActivity$initView$4(this));
        ((EditText) _$_findCachedViewById(R.id.et_search)).setOnEditorActionListener(new ApplyMovieSearchActivity$initView$5(this));
        ((TextView) _$_findCachedViewById(R.id.tv_edit)).setOnClickListener(new ApplyMovieSearchActivity$initView$6(this));
    }

    public final void setEditTextInputSpace() {
        EditTextFilterUtils editTextFilterUtils = EditTextFilterUtils.INSTANCE;
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        editTextFilterUtils.setEditTextInputSpace(editText);
    }

    private final void initTitle() {
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        Intrinsics.checkNotNull(sessionBrand);
        Intrinsics.checkNotNullExpressionValue(sessionBrand, "MMKVSessionManager.getDefault().sessionBrand!!");
        String str = "tv_my";
        if (sessionBrand.isVideoUpFlag()) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_my);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(0);
            return;
        }
        textView = (TextView) _$_findCachedViewById(R.id.tv_my);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setVisibility(8);
    }

    private final int getUpId() {
        if (this.currentIndex == 0) {
            return 0;
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        return iSessionUser.getUserId();
    }

    private final void initTabClickListener() {
        ((TextView) _$_findCachedViewById(R.id.tv_system)).setOnClickListener(new ApplyMovieSearchActivity$initTabClickListener$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_my)).setOnClickListener(new ApplyMovieSearchActivity$initTabClickListener$2(this));
    }

    public void replaceFragment(@Nullable String str) {
        this.fragment = new SearchResultApplyMovieFragment();
        Fragment fragment = this.fragment;
        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyWord", str);
            bundle.putInt(ApiConstant.UP_ID, getUpId());
            fragment.setArguments(bundle);
            getSupportFragmentManager().beginTransaction().replace(R.id.fl_fragment, fragment).commit();
        }
        showContentView(3);
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    @NotNull
    public EditText getEditText() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        return editText;
    }

    public final void setSelectBtn(int i) {
        if (i != this.currentIndex) {
            this.currentIndex = i;
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_system), R.style.text_66_17_regular);
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_my), R.style.text_66_17_regular);
            ((EditText) _$_findCachedViewById(R.id.et_search)).setText("");
            if (i == 0) {
                TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_system), R.style.text_main_17_bold);
                showContentView(1);
            } else if (i == 1) {
                TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_my), R.style.text_main_17_bold);
                replaceFragment(ApiConstant.SEARCH_EMPTY_DATA);
            }
        }
    }

    public final void initSearchRecyclerView() {
        this.linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        String str = "rv_list";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(this.linearLayoutManager);
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setAdapter(getSearchContentAdapter());
        getSearchContentAdapter().setOnItemClickListener(new ApplyMovieSearchActivity$initSearchRecyclerView$1(this));
    }

    public void setSelectNum(int i) {
        String str = "tv_edit";
        if (i > 0) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("提交(");
            stringBuilder.append(i);
            stringBuilder.append(41);
            textView.setText(stringBuilder.toString());
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView2, str);
            textView2.setEnabled(true);
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_edit), R.style.text_theme1_15_bold);
            return;
        }
        textView2 = (TextView) _$_findCachedViewById(R.id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(textView2, str);
        textView2.setText("提交");
        textView2 = (TextView) _$_findCachedViewById(R.id.tv_edit);
        Intrinsics.checkNotNullExpressionValue(textView2, str);
        textView2.setEnabled(false);
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_edit), R.style.text_99_15_regular);
    }

    @Nullable
    public String getSearchText() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(editText, "et_search");
        return editText.getText().toString();
    }

    public void showCancelText(boolean z) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_cancel);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_cancel");
        imageView.setVisibility(z ? false : true);
    }

    public boolean isShowContentView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
        return recyclerView.getVisibility() == 0;
    }

    public void showContentView(int i) {
        String str = "fl_fragment";
        String str2 = "rv_list";
        String str3 = "tv_empty";
        TextView textView;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        if (i == 1) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(textView, str3);
            textView.setVisibility(0);
            recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
            Intrinsics.checkNotNullExpressionValue(recyclerView, str2);
            recyclerView.setVisibility(8);
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str);
            frameLayout.setVisibility(8);
        } else if (i == 2) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(textView, str3);
            textView.setVisibility(8);
            recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
            Intrinsics.checkNotNullExpressionValue(recyclerView, str2);
            recyclerView.setVisibility(0);
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str);
            frameLayout.setVisibility(8);
        } else if (i == 3) {
            textView = (TextView) _$_findCachedViewById(R.id.tv_empty);
            Intrinsics.checkNotNullExpressionValue(textView, str3);
            textView.setVisibility(8);
            recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
            Intrinsics.checkNotNullExpressionValue(recyclerView, str2);
            recyclerView.setVisibility(8);
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_fragment);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str);
            frameLayout.setVisibility(0);
        }
    }

    public void setContentData(@Nullable String str) {
        SearchContentAdapter searchContentAdapter = getSearchContentAdapter();
        if (str == null) {
            str = "";
        }
        searchContentAdapter.setContent(str);
    }

    public void setDatas(@Nullable ArrayList<String> arrayList) {
        getSearchContentAdapter().setNewData(arrayList);
    }

    public void setSearchText(@Nullable String str) {
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_search);
        if (str == null) {
            str = "";
        }
        editText.setText(str);
    }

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
