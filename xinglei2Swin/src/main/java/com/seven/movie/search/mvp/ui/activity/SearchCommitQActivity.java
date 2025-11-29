package com.seven.movie.search.mvp.ui.activity;

import android.os.Bundle;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchCommitQComponent;
import com.seven.movie.search.di.module.SearchCommitQModule;
import com.seven.movie.search.mvp.contract.SearchCommitQContract.View;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter;
import com.seven.movie.search.mvp.ui.fragment.SearchApplyLongMoiveFragment;
import com.seven.movie.search.mvp.ui.fragment.SearchApplySMoiveFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010&\u001a\u00020'H\u0014J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020'0 H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020'0 H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020+H\u0014J\u000e\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020'J\b\u00100\u001a\u00020+H\u0014J\b\u00101\u001a\u00020+H\u0016J\b\u00102\u001a\u00020+H\u0016J\u0010\u00103\u001a\u00020+2\u0006\u00104\u001a\u000205H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00066"}, d2 = {"Lcom/seven/movie/search/mvp/ui/activity/SearchCommitQActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/search/mvp/presenter/SearchCommitQPresenter;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "()V", "adapter", "Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "getAdapter", "()Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;", "setAdapter", "(Lcom/seven/movie/commonres/adapter/NormalFragmentAdapter;)V", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/ArrayList;", "setMFragments", "(Ljava/util/ArrayList;)V", "movieFragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;", "getMovieFragment", "()Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;", "setMovieFragment", "(Lcom/seven/movie/search/mvp/ui/fragment/SearchApplyLongMoiveFragment;)V", "sMovieFragment", "Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "getSMovieFragment", "()Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;", "setSMovieFragment", "(Lcom/seven/movie/search/mvp/ui/fragment/SearchApplySMoiveFragment;)V", "titles", "", "", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "getLayoutId", "", "getLongVideoIds", "getSVideoIds", "getTotalNum", "", "type", "num", "initTitleBarView", "initViewPager", "initWidget", "killMyself", "onBackPressed", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/search/SearchCommitQActivity")
public final class SearchCommitQActivity extends HLWBaseActivity<SearchCommitQPresenter> implements View, RefreshTotalNumListener {
    private HashMap _$_findViewCache;
    @Nullable
    private NormalFragmentAdapter adapter;
    @NotNull
    private ArrayList<Fragment> mFragments = new ArrayList();
    @Nullable
    private SearchApplyLongMoiveFragment movieFragment;
    @Nullable
    private SearchApplySMoiveFragment sMovieFragment;
    @NotNull
    private List<String> titles = CollectionsKt.listOf(new String[]{"长视频", "短视频"});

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

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchCommitQComponent.builder().appComponent(appComponent).searchCommitQModule(new SearchCommitQModule(this)).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("提交答案");
    }

    protected int getLayoutId() {
        return R.layout.fragment_search_commitq;
    }

    protected void initWidget() {
        super.initWidget();
        initViewPager(3);
        ((TextView) _$_findCachedViewById(R.id.tv_apply_mv)).setOnClickListener(new SearchCommitQActivity$initWidget$1(this, 2000));
    }

    public final void initViewPager(int i) {
        this.mFragments.clear();
        this.movieFragment = new SearchApplyLongMoiveFragment();
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = this.movieFragment;
        if (searchApplyLongMoiveFragment != null) {
            searchApplyLongMoiveFragment.setRefreshTotalNumListener(this);
        }
        Bundle bundle = new Bundle();
        String str = "type";
        bundle.putInt(str, i);
        Fragment fragment = this.movieFragment;
        if (fragment != null) {
            fragment.setArguments(bundle);
        }
        ArrayList arrayList = this.mFragments;
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment2 = this.movieFragment;
        Intrinsics.checkNotNull(searchApplyLongMoiveFragment2);
        arrayList.add(searchApplyLongMoiveFragment2);
        this.sMovieFragment = new SearchApplySMoiveFragment();
        SearchApplySMoiveFragment searchApplySMoiveFragment = this.sMovieFragment;
        if (searchApplySMoiveFragment != null) {
            searchApplySMoiveFragment.setRefreshTotalNumListener(this);
        }
        bundle = new Bundle();
        bundle.putInt(str, i);
        i = this.sMovieFragment;
        if (i != 0) {
            i.setArguments(bundle);
        }
        i = this.mFragments;
        searchApplySMoiveFragment = this.sMovieFragment;
        Intrinsics.checkNotNull(searchApplySMoiveFragment);
        i.add(searchApplySMoiveFragment);
        this.adapter = new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_movie);
        Intrinsics.checkNotNullExpressionValue(viewPager, "vp_movie");
        viewPager.setAdapter(this.adapter);
        ((SmartTabLayout) _$_findCachedViewById(R.id.st_movie)).setViewPager((ViewPager) _$_findCachedViewById(R.id.vp_movie));
    }

    @NotNull
    public List<Integer> getLongVideoIds() {
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = this.movieFragment;
        if (searchApplyLongMoiveFragment != null) {
            List<Integer> longVideoIds = searchApplyLongMoiveFragment.getLongVideoIds();
            if (longVideoIds != null) {
                return longVideoIds;
            }
        }
        return new ArrayList();
    }

    @NotNull
    public List<Integer> getSVideoIds() {
        SearchApplySMoiveFragment searchApplySMoiveFragment = this.sMovieFragment;
        if (searchApplySMoiveFragment != null) {
            List<Integer> sVideoIds = searchApplySMoiveFragment.getSVideoIds();
            if (sVideoIds != null) {
                return sVideoIds;
            }
        }
        return new ArrayList();
    }

    public void killMyself() {
        finish();
    }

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

    public void getTotalNum(int i, int i2) {
        android.view.View tabAt = ((SmartTabLayout) _$_findCachedViewById(R.id.st_movie)).getTabAt(i);
        if (tabAt != null) {
            TextView textView = (TextView) tabAt;
            String str = (String) this.titles.get(i);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(40);
            stringBuilder.append(i2);
            stringBuilder.append(41);
            textView.setText(stringBuilder.toString());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }
}
