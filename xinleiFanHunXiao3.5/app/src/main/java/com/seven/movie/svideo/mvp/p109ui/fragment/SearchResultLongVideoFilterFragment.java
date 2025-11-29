package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import com.seven.movie.svideo.mvp.p109ui.adpter.FragmentAdapter;
import com.seven.movie.svideo.mvp.presenter.SearchResultLongVideoFilterPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSearchResultLongVideoFilterComponent;
import com.seven.movie.svideo.p108di.module.SearchResultLongVideoFilterModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/svideo/SearchResultLongVideoFilterFragment")
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/ui/fragment/SearchResultLongVideoFilterFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/svideo/mvp/presenter/SearchResultLongVideoFilterPresenter;", "Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoFilterContract$View;", "()V", "mFragments", "", "Landroidx/fragment/app/Fragment;", "mTitles", "", "getMTitles", "()Ljava/util/List;", "setMTitles", "(Ljava/util/List;)V", "initBundle", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setData", "data", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "Companion", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFilterFragment */
/* loaded from: classes4.dex */
public final class SearchResultLongVideoFilterFragment extends HLWBaseFragment<SearchResultLongVideoFilterPresenter> implements SearchResultLongVideoFilterContract.View {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private List<Fragment> mFragments = new ArrayList();
    @NotNull
    private List<String> mTitles = new ArrayList();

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

    @NotNull
    public final List<String> getMTitles() {
        return this.mTitles;
    }

    public final void setMTitles(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mTitles = list;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/ui/fragment/SearchResultLongVideoFilterFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/svideo/mvp/ui/fragment/SearchResultLongVideoFilterFragment;", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFilterFragment$Companion */
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SearchResultLongVideoFilterFragment newInstance() {
            return new SearchResultLongVideoFilterFragment();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSearchResultLongVideoFilterComponent.builder().appComponent(appComponent).searchResultLongVideoFilterModule(new SearchResultLongVideoFilterModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5614R.C5621layout.fragment_search_result_long_video_filter, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…filter, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract.View
    public void initBundle() {
        SearchResultLongVideoFilterPresenter searchResultLongVideoFilterPresenter = (SearchResultLongVideoFilterPresenter) this.mPresenter;
        List<List<String>> filterConfig = searchResultLongVideoFilterPresenter != null ? searchResultLongVideoFilterPresenter.getFilterConfig() : null;
        this.mFragments = new ArrayList();
        this.mTitles = new ArrayList();
        Intrinsics.checkNotNull(filterConfig);
        for (List<String> list : filterConfig) {
            Bundle bundle = new Bundle();
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            bundle.putString("keyWord", arguments.getString("keyWord"));
            Bundle arguments2 = getArguments();
            Intrinsics.checkNotNull(arguments2);
            if (arguments2.containsKey(EventBusHub.SEARCH_TYPE)) {
                Bundle arguments3 = getArguments();
                Intrinsics.checkNotNull(arguments3);
                bundle.putInt(EventBusHub.SEARCH_TYPE, arguments3.getInt(EventBusHub.SEARCH_TYPE));
            }
            Bundle arguments4 = getArguments();
            Intrinsics.checkNotNull(arguments4);
            if (arguments4.containsKey(EventBusHub.PLAY_TYPE)) {
                Bundle arguments5 = getArguments();
                Intrinsics.checkNotNull(arguments5);
                bundle.putInt(EventBusHub.PLAY_TYPE, arguments5.getInt(EventBusHub.PLAY_TYPE));
            } else {
                bundle.putInt(EventBusHub.PLAY_TYPE, 4);
            }
            bundle.putInt(SearchResultLongVideoFragment.VOD_TYPE, Integer.parseInt(list.get(1)));
            Object navigation = ARouter.getInstance().build(RouterHub.SearchComponent.SEARCH_RESULT_LV).navigation();
            if (navigation != null) {
                Fragment fragment = (Fragment) navigation;
                fragment.setArguments(bundle);
                this.mTitles.add(list.get(0));
                this.mFragments.add(fragment);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
            }
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        FragmentAdapter fragmentAdapter = new FragmentAdapter(childFragmentManager, lifecycle);
        fragmentAdapter.setFragmentData(this.mTitles, this.mFragments);
        ViewPager2 vp_search_result = (ViewPager2) _$_findCachedViewById(C5614R.C5619id.vp_search_result);
        Intrinsics.checkNotNullExpressionValue(vp_search_result, "vp_search_result");
        vp_search_result.setOffscreenPageLimit(-1);
        ViewPager2 vp_search_result2 = (ViewPager2) _$_findCachedViewById(C5614R.C5619id.vp_search_result);
        Intrinsics.checkNotNullExpressionValue(vp_search_result2, "vp_search_result");
        vp_search_result2.setAdapter(fragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(C5614R.C5619id.stl_search_filter_tab)).setViewPager((ViewPager2) _$_findCachedViewById(C5614R.C5619id.vp_search_result));
    }
}
