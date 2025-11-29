package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.FragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.C5437R;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.presenter.SearchResultNewPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchResultNewComponent;
import java.util.ArrayList;
import java.util.List;

@Route(path = RouterHub.SEARCH_RESULT)
/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchResultNewFragment */
/* loaded from: classes4.dex */
public class SearchResultNewFragment extends HLWBaseFragment<SearchResultNewPresenter> implements SearchResultNewContract.View {
    List<Fragment> fragments;
    @BindView(2131428001)
    SmartTabLayout stmTabLayout;
    @BindView(2131428288)
    ViewPager2 vpSearchResult;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    public static SearchResultNewFragment newInstance() {
        SearchResultNewFragment searchResultNewFragment = new SearchResultNewFragment();
        searchResultNewFragment.setArguments(new Bundle());
        return searchResultNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchResultNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5437R.C5444layout.fragment_search_result_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return getArguments().getBoolean(EventBusHub.SEARCH_AS_ACTIVITY);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchResultNewContract.View
    public void showTitle(Bundle bundle) {
        this.mTitleBarView.updateTitle(bundle.getString(EventBusHub.SEARCH_TITLE));
        this.mTitleBarView.updateLeftRes(C5437R.mipmap.common_nav_back_black);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchResultNewContract.View
    public void bindViewPager() {
        this.fragments = new ArrayList();
        for (String str : ((SearchResultNewPresenter) this.mPresenter).getFragmentRouter()) {
            Bundle bundle = new Bundle();
            bundle.putString("keyWord", getArguments().getString(EventBusHub.SEARCH_TAG));
            if (getArguments().containsKey(EventBusHub.SEARCH_TYPE)) {
                bundle.putInt(EventBusHub.SEARCH_TYPE, getArguments().getInt(EventBusHub.SEARCH_TYPE));
            }
            bundle.putInt(EventBusHub.PLAY_TYPE, ((SearchResultNewPresenter) this.mPresenter).isActivity() ? 8 : 4);
            Fragment fragment = (Fragment) ARouter.getInstance().build(str).navigation();
            fragment.setArguments(bundle);
            this.fragments.add(fragment);
        }
        FragmentAdapter fragmentAdapter = new FragmentAdapter(getChildFragmentManager(), getLifecycle());
        fragmentAdapter.setFragmentData(((SearchResultNewPresenter) this.mPresenter).getTitles(), this.fragments);
        this.vpSearchResult.setOffscreenPageLimit(2);
        this.vpSearchResult.setAdapter(fragmentAdapter);
        this.stmTabLayout.setViewPager(this.vpSearchResult);
        if (((SearchResultNewPresenter) this.mPresenter).isShortVideo()) {
            this.vpSearchResult.setCurrentItem(1, false);
        }
    }
}
