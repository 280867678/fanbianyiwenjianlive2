package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchResultApplyMovieComponent;
import com.seven.movie.search.di.module.SearchResultApplyMovieModule;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.View;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchNewFragmentAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0018H\u0014J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010%\u001a\u00020\u000fH\u0016J\u0012\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/seven/movie/search/mvp/ui/fragment/SearchResultApplyMovieFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/search/mvp/presenter/SearchResultApplyMoviePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;", "()V", "adapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchNewFragmentAdapter;", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/ArrayList;", "setMFragments", "(Ljava/util/ArrayList;)V", "position", "", "titles", "", "", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "clearSelectData", "", "commitBtn", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "searchContent", "upId", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchResultApplyMovieFragment extends HLWBaseFragment<SearchResultApplyMoviePresenter> implements View {
    private HashMap _$_findViewCache;
    private SearchNewFragmentAdapter adapter;
    @NotNull
    private ArrayList<Fragment> mFragments = new ArrayList();
    private int position;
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

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchResultApplyMovieComponent.builder().appComponent(appComponent).searchResultApplyMovieModule(new SearchResultApplyMovieModule(this)).build().inject(this);
    }

    @NotNull
    public android.view.View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_searchresultapplymovie, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…ymovie, container, false)");
        return layoutInflater;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void initViewPager(@Nullable String str, int i) {
        this.mFragments.clear();
        Fragment searchApplyLongMoiveFragment = new SearchApplyLongMoiveFragment();
        Bundle bundle = new Bundle();
        String str2 = "keyWord";
        if (str != null) {
            bundle.putString(str2, str);
        }
        String str3 = ApiConstant.UP_ID;
        bundle.putInt(str3, i);
        searchApplyLongMoiveFragment.setArguments(bundle);
        this.mFragments.add(searchApplyLongMoiveFragment);
        searchApplyLongMoiveFragment = new SearchApplySMoiveFragment();
        bundle = new Bundle();
        if (str != null) {
            bundle.putString(str2, str);
        }
        bundle.putInt(str3, i);
        searchApplyLongMoiveFragment.setArguments(bundle);
        this.mFragments.add(searchApplyLongMoiveFragment);
        this.adapter = new SearchNewFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles, str);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_movie);
        i = "vp_movie";
        Intrinsics.checkNotNullExpressionValue(viewPager, i);
        viewPager.setAdapter(this.adapter);
        ((SmartTabLayout) _$_findCachedViewById(R.id.st_movie)).setViewPager((ViewPager) _$_findCachedViewById(R.id.vp_movie));
        viewPager = (ViewPager) _$_findCachedViewById(R.id.vp_movie);
        Intrinsics.checkNotNullExpressionValue(viewPager, i);
        viewPager.setOffscreenPageLimit(2);
        ((ViewPager) _$_findCachedViewById(R.id.vp_movie)).setOnPageChangeListener(new SearchResultApplyMovieFragment$initViewPager$3(this));
    }

    public final void clearSelectData() {
        int size = this.mFragments.size();
        int i = this.position;
        if (size > i) {
            Object obj = this.mFragments.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "mFragments[position]");
            Fragment fragment = (Fragment) obj;
            if (fragment instanceof SearchApplyLongMoiveFragment) {
                ((SearchApplyLongMoiveFragment) fragment).clearSelectData();
            } else if (fragment instanceof SearchApplySMoiveFragment) {
                ((SearchApplySMoiveFragment) fragment).clearSelectData();
            }
        }
    }

    public final void commitBtn() {
        int size = this.mFragments.size();
        int i = this.position;
        if (size > i) {
            Object obj = this.mFragments.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "mFragments[position]");
            Fragment fragment = (Fragment) obj;
            if (fragment instanceof SearchApplyLongMoiveFragment) {
                ((SearchApplyLongMoiveFragment) fragment).commitBtn();
            } else if (fragment instanceof SearchApplySMoiveFragment) {
                ((SearchApplySMoiveFragment) fragment).commitBtn();
            }
        }
    }
}
