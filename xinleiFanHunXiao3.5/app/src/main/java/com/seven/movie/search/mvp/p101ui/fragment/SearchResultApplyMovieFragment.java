package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import com.seven.movie.search.mvp.p101ui.adapter.SearchNewFragmentAdapter;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter;
import com.seven.movie.search.p100di.component.DaggerSearchResultApplyMovieComponent;
import com.seven.movie.search.p100di.module.SearchResultApplyMovieModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0018H\u0014J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010%\u001a\u00020\u000fH\u0016J\u0012\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006,"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/fragment/SearchResultApplyMovieFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/search/mvp/presenter/SearchResultApplyMoviePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchResultApplyMovieContract$View;", "()V", "adapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchNewFragmentAdapter;", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getMFragments", "()Ljava/util/ArrayList;", "setMFragments", "(Ljava/util/ArrayList;)V", "position", "", "titles", "", "", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "clearSelectData", "", "commitBtn", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "searchContent", "upId", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchResultApplyMovieFragment */
/* loaded from: classes3.dex */
public final class SearchResultApplyMovieFragment extends HLWBaseFragment<SearchResultApplyMoviePresenter> implements SearchResultApplyMovieContract.View {
    private HashMap _$_findViewCache;
    private SearchNewFragmentAdapter adapter;
    @NotNull
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private int position;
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

    public SearchResultApplyMovieFragment() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"长视频", "短视频"});
        this.titles = listOf;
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

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchResultApplyMovieComponent.builder().appComponent(appComponent).searchResultApplyMovieModule(new SearchResultApplyMovieModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5441R.C5448layout.activity_searchresultapplymovie, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…ymovie, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.View
    public void initViewPager(@Nullable String str, int i) {
        this.mFragments.clear();
        SearchApplyLongMoiveFragment searchApplyLongMoiveFragment = new SearchApplyLongMoiveFragment();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("keyWord", str);
        }
        bundle.putInt(ApiConstant.UP_ID, i);
        searchApplyLongMoiveFragment.setArguments(bundle);
        this.mFragments.add(searchApplyLongMoiveFragment);
        SearchApplySMoiveFragment searchApplySMoiveFragment = new SearchApplySMoiveFragment();
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString("keyWord", str);
        }
        bundle2.putInt(ApiConstant.UP_ID, i);
        searchApplySMoiveFragment.setArguments(bundle2);
        this.mFragments.add(searchApplySMoiveFragment);
        this.adapter = new SearchNewFragmentAdapter(getChildFragmentManager(), this.mFragments, this.titles, str);
        ViewPager vp_movie = (ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie);
        Intrinsics.checkNotNullExpressionValue(vp_movie, "vp_movie");
        vp_movie.setAdapter(this.adapter);
        ((SmartTabLayout) _$_findCachedViewById(C5441R.C5446id.st_movie)).setViewPager((ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie));
        ViewPager vp_movie2 = (ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie);
        Intrinsics.checkNotNullExpressionValue(vp_movie2, "vp_movie");
        vp_movie2.setOffscreenPageLimit(2);
        ((ViewPager) _$_findCachedViewById(C5441R.C5446id.vp_movie)).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchResultApplyMovieFragment$initViewPager$3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                SearchResultApplyMovieFragment.this.position = i2;
            }
        });
    }

    public final void clearSelectData() {
        int size = this.mFragments.size();
        int i = this.position;
        if (size > i) {
            Fragment fragment = this.mFragments.get(i);
            Intrinsics.checkNotNullExpressionValue(fragment, "mFragments[position]");
            Fragment fragment2 = fragment;
            if (fragment2 instanceof SearchApplyLongMoiveFragment) {
                ((SearchApplyLongMoiveFragment) fragment2).clearSelectData();
            } else if (fragment2 instanceof SearchApplySMoiveFragment) {
                ((SearchApplySMoiveFragment) fragment2).clearSelectData();
            }
        }
    }

    public final void commitBtn() {
        int size = this.mFragments.size();
        int i = this.position;
        if (size > i) {
            Fragment fragment = this.mFragments.get(i);
            Intrinsics.checkNotNullExpressionValue(fragment, "mFragments[position]");
            Fragment fragment2 = fragment;
            if (fragment2 instanceof SearchApplyLongMoiveFragment) {
                ((SearchApplyLongMoiveFragment) fragment2).commitBtn();
            } else if (fragment2 instanceof SearchApplySMoiveFragment) {
                ((SearchApplySMoiveFragment) fragment2).commitBtn();
            }
        }
    }
}
