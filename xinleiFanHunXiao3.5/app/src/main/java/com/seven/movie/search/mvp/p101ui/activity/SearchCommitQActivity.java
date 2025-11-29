package com.seven.movie.search.mvp.p101ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchApplyLongMoiveFragment;
import com.seven.movie.search.mvp.p101ui.fragment.SearchApplySMoiveFragment;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchCommitQComponent;
import com.seven.movie.search.p100di.module.SearchCommitQModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.SEARCH_COMMIT_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010&\u001a\u00020'H\u0014J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020'0 H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020'0 H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020+H\u0014J\u000e\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020'J\b\u00100\u001a\u00020+H\u0014J\b\u00101\u001a\u00020+H\u0016J\b\u00102\u001a\u00020+H\u0016J\u0010\u00103\u001a\u00020+2\u0006\u00104\u001a\u000205H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00066"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/activity/SearchCommitQActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/search/mvp/presenter/SearchCommitQPresenter;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "()V", "adapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "getAdapter", "()Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "setAdapter", "(Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;)V", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/ArrayList;", "setMFragments", "(Ljava/util/ArrayList;)V", "movieFragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;", "getMovieFragment", "()Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;", "setMovieFragment", "(Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;)V", "sMovieFragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "getSMovieFragment", "()Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "setSMovieFragment", "(Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;)V", "titles", "", "", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "getLayoutId", "", "getLongVideoIds", "getSVideoIds", "getTotalNum", "", "type", "num", "initTitleBarView", "initViewPager", "initWidget", "killMyself", "onBackPressed", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.activity.SearchCommitQActivity */
/* loaded from: classes3.dex */
public final class SearchCommitQActivity extends HLWBaseActivity<SearchCommitQPresenter> implements SearchCommitQContract.View, RefreshTotalNumListener {
    private HashMap _$_findViewCache;
    @Nullable
    private NormalFragmentAdapter adapter;
    @NotNull
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    @Nullable
    private SearchApplyLongMoiveFragment movieFragment;
    @Nullable
    private SearchApplySMoiveFragment sMovieFragment;
    @NotNull
    private List<String> titles;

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

    public SearchCommitQActivity() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"长视频", "短视频"});
        this.titles = listOf;
    }

    public static final /* synthetic */ SearchCommitQPresenter access$getMPresenter$p(SearchCommitQActivity searchCommitQActivity) {
        return (SearchCommitQPresenter) searchCommitQActivity.mPresenter;
    }

    @NotNull
    public final List<String> getTitles() {
        return this.titles;
    }

    public final void setTitles(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.titles = list;
    }

    @NotNull
    public final ArrayList<Fragment> getMFragments() {
        return this.mFragments;
    }

    public final void setMFragments(@NotNull ArrayList<Fragment> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mFragments = arrayList;
    }

    @Nullable
    public final NormalFragmentAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(@Nullable NormalFragmentAdapter normalFragmentAdapter) {
        this.adapter = normalFragmentAdapter;
    }

    @Nullable
    public final SearchApplyLongMoiveFragment getMovieFragment() {
        return this.movieFragment;
    }

    public final void setMovieFragment(@Nullable SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        this.movieFragment = searchApplyLongMoiveFragment;
    }

    @Nullable
    public final SearchApplySMoiveFragment getSMovieFragment() {
        return this.sMovieFragment;
    }

    public final void setSMovieFragment(@Nullable SearchApplySMoiveFragment searchApplySMoiveFragment) {
        this.sMovieFragment = searchApplySMoiveFragment;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchCommitQComponent.builder().appComponent(appComponent).searchCommitQModule(new SearchCommitQModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("提交答案");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5441R.C5448layout.fragment_search_commitq;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initViewPager(3);
        ((TextView) _$_findCachedViewById(C5441R.C5446id.tv_apply_mv)).setOnClickListener(new HOnClickListener(2000) { // from class: com.seven.movie.search.mvp.ui.activity.SearchCommitQActivity$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                SearchCommitQPresenter access$getMPresenter$p = SearchCommitQActivity.access$getMPresenter$p(SearchCommitQActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.saveOrUpdate();
                }
            }
        });
    }

    public final void initViewPager(int i) {
        this.mFragments.clear();
        this.movieFragment = new SearchApplyLongMoiveFragment();
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = this.movieFragment;
        if (searchApplyLongMoiveFragment != null) {
            searchApplyLongMoiveFragment.setRefreshTotalNumListener(this);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment2 = this.movieFragment;
        if (searchApplyLongMoiveFragment2 != null) {
            searchApplyLongMoiveFragment2.setArguments(bundle);
        }
        ArrayList<Fragment> arrayList = this.mFragments;
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment3 = this.movieFragment;
        Intrinsics.checkNotNull(searchApplyLongMoiveFragment3);
        arrayList.add(searchApplyLongMoiveFragment3);
        this.sMovieFragment = new SearchApplySMoiveFragment();
        SearchApplySMoiveFragment searchApplySMoiveFragment = this.sMovieFragment;
        if (searchApplySMoiveFragment != null) {
            searchApplySMoiveFragment.setRefreshTotalNumListener(this);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", i);
        SearchApplySMoiveFragment searchApplySMoiveFragment2 = this.sMovieFragment;
        if (searchApplySMoiveFragment2 != null) {
            searchApplySMoiveFragment2.setArguments(bundle2);
        }
        ArrayList<Fragment> arrayList2 = this.mFragments;
        SearchApplySMoiveFragment searchApplySMoiveFragment3 = this.sMovieFragment;
        Intrinsics.checkNotNull(searchApplySMoiveFragment3);
        arrayList2.add(searchApplySMoiveFragment3);
        this.adapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles);
        ViewPager vp_movie = (ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie);
        Intrinsics.checkNotNullExpressionValue(vp_movie, "vp_movie");
        vp_movie.setAdapter(this.adapter);
        ((SmartTabLayout) _$_findCachedViewById(C5441R.C5446id.st_movie)).setViewPager((ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie));
    }

    @Override // com.seven.movie.search.mvp.contract.SearchCommitQContract.View
    @NotNull
    public List<Integer> getLongVideoIds() {
        List<Integer> longVideoIds;
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = this.movieFragment;
        return (searchApplyLongMoiveFragment == null || (longVideoIds = searchApplyLongMoiveFragment.getLongVideoIds()) == null) ? new ArrayList() : longVideoIds;
    }

    @Override // com.seven.movie.search.mvp.contract.SearchCommitQContract.View
    @NotNull
    public List<Integer> getSVideoIds() {
        List<Integer> sVideoIds;
        SearchApplySMoiveFragment searchApplySMoiveFragment = this.sMovieFragment;
        return (searchApplySMoiveFragment == null || (sVideoIds = searchApplySMoiveFragment.getSVideoIds()) == null) ? new ArrayList() : sVideoIds;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SearchApplySMoiveFragment searchApplySMoiveFragment = this.sMovieFragment;
        if (searchApplySMoiveFragment != null) {
            searchApplySMoiveFragment.saveBtn();
        }
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = this.movieFragment;
        if (searchApplyLongMoiveFragment != null) {
            searchApplyLongMoiveFragment.saveBtn();
        }
        super.onBackPressed();
    }

    @Override // com.seven.movie.commonres.listener.RefreshTotalNumListener
    public void getTotalNum(int i, int i2) {
        View tabAt = ((SmartTabLayout) _$_findCachedViewById(C5441R.C5446id.st_movie)).getTabAt(i);
        if (tabAt != null) {
            ((TextView) tabAt).setText(this.titles.get(i) + '(' + i2 + ')');
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }
}
