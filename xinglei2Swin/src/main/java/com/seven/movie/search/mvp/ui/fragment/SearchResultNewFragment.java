package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.FragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchResultNewComponent;
import com.seven.movie.search.mvp.contract.SearchResultNewContract.View;
import com.seven.movie.search.mvp.presenter.SearchResultNewPresenter;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/search/SearchResultNewFragment")
public class SearchResultNewFragment extends HLWBaseFragment<SearchResultNewPresenter> implements View {
    List<Fragment> fragments;
    @BindView(2131428001)
    SmartTabLayout stmTabLayout;
    @BindView(2131428288)
    ViewPager2 vpSearchResult;

    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public static SearchResultNewFragment newInstance() {
        Fragment searchResultNewFragment = new SearchResultNewFragment();
        searchResultNewFragment.setArguments(new Bundle());
        return searchResultNewFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchResultNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_result_new, viewGroup, false);
    }

    protected boolean asActivity() {
        return getArguments().getBoolean(EventBusHub.SEARCH_AS_ACTIVITY);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void showTitle(Bundle bundle) {
        this.mTitleBarView.updateTitle(bundle.getString(EventBusHub.SEARCH_TITLE));
        this.mTitleBarView.updateLeftRes(R.mipmap.common_nav_back_black);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void bindViewPager() {
        this.fragments = new ArrayList();
        for (String str : ((SearchResultNewPresenter) this.mPresenter).getFragmentRouter()) {
            Bundle bundle = new Bundle();
            bundle.putString("keyWord", getArguments().getString(EventBusHub.SEARCH_TAG));
            Bundle arguments = getArguments();
            String str2 = EventBusHub.SEARCH_TYPE;
            if (arguments.containsKey(str2)) {
                bundle.putInt(str2, getArguments().getInt(str2));
            }
            bundle.putInt(EventBusHub.PLAY_TYPE, ((SearchResultNewPresenter) this.mPresenter).isActivity() ? 8 : 4);
            Fragment fragment = (Fragment) ARouter.getInstance().build(str).navigation();
            fragment.setArguments(bundle);
            this.fragments.add(fragment);
        }
        Adapter fragmentAdapter = new FragmentAdapter(getChildFragmentManager(), getLifecycle());
        fragmentAdapter.setFragmentData(((SearchResultNewPresenter) this.mPresenter).getTitles(), this.fragments);
        this.vpSearchResult.setOffscreenPageLimit(2);
        this.vpSearchResult.setAdapter(fragmentAdapter);
        this.stmTabLayout.setViewPager(this.vpSearchResult);
        if (((SearchResultNewPresenter) this.mPresenter).isShortVideo()) {
            this.vpSearchResult.setCurrentItem(1, false);
        }
    }
}
