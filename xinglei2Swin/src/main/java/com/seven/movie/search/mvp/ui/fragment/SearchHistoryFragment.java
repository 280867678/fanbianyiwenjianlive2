package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.WrapContentHeightViewPager;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchHistoryComponent;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.View;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.presenter.SearchHistoryPresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchFragmentAdapter;
import com.seven.movie.search.mvp.ui.adapter.SearchListAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.simple.eventbus.EventBus;

public class SearchHistoryFragment extends HLWBaseFragment<SearchHistoryPresenter> implements View {
    SearchListAdapter avAdapter;
    @BindView(2131427669)
    ImageView ivSearchDelete;
    List<Fragment> mFragmentList = new ArrayList();
    LayoutManager mLayoutManager;
    TextView mTvSearch;
    @BindView(2131427726)
    LinearLayout mllHistory;
    @BindView(2131427935)
    RecyclerView rvSearchVideo;
    SmartTabLayout stlHot;
    SearchListAdapter svAdapter;
    @BindView(2131428017)
    TagView tagSearchHistory;
    TagView tagSearchRecommend;
    private List<String> titles = new ArrayList();
    WrapContentHeightViewPager vpHot;

    private void initAvView() {
    }

    public void setData(@Nullable Object obj) {
    }

    public static SearchHistoryFragment newInstance() {
        Fragment searchHistoryFragment = new SearchHistoryFragment();
        searchHistoryFragment.setArguments(new Bundle());
        return searchHistoryFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchHistoryComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_history, viewGroup, false);
    }

    @Nullable
    public android.view.View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(com.seven.movie.common.R.color.bg_color));
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        this.tagSearchRecommend = (TagView) findViewById(R.id.tag_search_recommend);
        this.mTvSearch = (TextView) findViewById(R.id.tv_search);
        this.vpHot = (WrapContentHeightViewPager) findViewById(R.id.vp_hot);
        this.stlHot = (SmartTabLayout) findViewById(R.id.stl_hot);
        initView();
    }

    public void initView() {
        this.tagSearchHistory.setOnLabelClickListener(-$$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0.INSTANCE);
        this.tagSearchRecommend.setOnLabelClickListener(-$$Lambda$SearchHistoryFragment$XVKag5po9Xv6B4uJ78mocGiXtHo.INSTANCE);
        initAvView();
        initSvView();
        initRecyclerView(this.rvSearchVideo);
        ((SearchHistoryPresenter) this.mPresenter).querySearchBy7Days();
        ((SearchHistoryPresenter) this.mPresenter).setHisoryData();
        ((SearchHistoryPresenter) this.mPresenter).initRankInfo();
    }

    static /* synthetic */ void lambda$initView$1(TextView textView, Object obj, int i) {
        HistoryUtils.saveData((String) obj);
        EventBus.getDefault().post(obj, EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.HISTORY_DATA);
    }

    private void initSvView() {
        this.rvSearchVideo.setLayoutManager(getLayoutManager());
        this.svAdapter = getAdapter();
        this.rvSearchVideo.setAdapter(this.svAdapter);
        this.svAdapter.setOnItemClickListener(new -$$Lambda$SearchHistoryFragment$eDlBpxJJEZDCyd4c_fceVG8uIeI(this));
    }

    public /* synthetic */ void lambda$initSvView$2$SearchHistoryFragment(BaseQuickAdapter baseQuickAdapter, android.view.View view, int i) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(Integer.valueOf(((RankInfo) this.svAdapter.getData().get(i)).getId()), PLAY_SCREEN.ENTRY_PLAY);
    }

    private void initRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(getLayoutManager());
    }

    public LayoutManager getLayoutManager() {
        return new SearchHistoryFragment$1(this, getActivity());
    }

    public SearchListAdapter getAdapter() {
        return new SearchListAdapter(R.layout.item_main_search);
    }

    public void getTagDataSuccess(Map<Integer, List<RankInfo>> map) {
        this.titles.clear();
        this.mFragmentList.clear();
        int handleData = ((SearchHistoryPresenter) this.mPresenter).handleData(map, this.titles, this.mFragmentList);
        FragmentManager childFragmentManager = getChildFragmentManager();
        List list = this.mFragmentList;
        List list2 = this.titles;
        this.vpHot.setAdapter(new SearchFragmentAdapter(childFragmentManager, list, (String[]) list2.toArray(new String[list2.size()])));
        this.vpHot.setOffscreenPageLimit(3);
        this.stlHot.setViewPager(this.vpHot);
        this.vpHot.setCurrentItem(handleData);
        map = getRankInfo(map, handleData);
        if (!TextUtils.isEmpty(map)) {
            EventBus.getDefault().post(map, EventBusHub.SEARCH_HOT);
        }
    }

    public String getRankInfo(Map<Integer, List<RankInfo>> map, int i) {
        if (map != null) {
            if (map.size() != 0) {
                if (map.size() - 1 < i) {
                    return null;
                }
                int nextInt = new Random().nextInt(((List) map.get(Integer.valueOf(i))).size());
                if (nextInt <= ((List) map.get(Integer.valueOf(i))).size() - 1) {
                    return ((RankInfo) ((List) map.get(Integer.valueOf(i))).get(nextInt)).getName();
                }
                return ((RankInfo) ((List) map.get(Integer.valueOf(i))).get(i)).getName();
            }
        }
        return null;
    }

    public void showHistoryData(LinkedList<String> linkedList) {
        this.tagSearchHistory.setLabels(linkedList, -$$Lambda$SearchHistoryFragment$2e-li9EGJMIl7mQHBgMuxFUxz9w.INSTANCE);
        this.mllHistory.setVisibility(0);
        this.tagSearchHistory.setVisibility(0);
    }

    public void hideHistoryData() {
        this.mllHistory.setVisibility(8);
        this.tagSearchHistory.setVisibility(8);
    }

    public void showSearchData(LinkedList<String> linkedList) {
        this.tagSearchRecommend.setLabels(linkedList, -$$Lambda$SearchHistoryFragment$KwhJSrPEsMnpYuQYtK1alwHpXhg.INSTANCE);
        this.mTvSearch.setVisibility(0);
        this.tagSearchRecommend.setVisibility(0);
    }

    public void hideSearchData() {
        TextView textView = this.mTvSearch;
        if (textView == null) {
            return;
        }
        if (this.tagSearchRecommend != null) {
            textView.setVisibility(8);
            this.tagSearchRecommend.setVisibility(8);
        }
    }

    public void showRankInfo() {
        this.stlHot.setVisibility(0);
        this.vpHot.setVisibility(0);
    }

    public void hideRankInfo() {
        this.stlHot.setVisibility(8);
        this.vpHot.setVisibility(8);
    }

    @OnClick({2131427669})
    public void onClick(android.view.View view) {
        if (view.getId() == R.id.iv_search_delete) {
            HistoryUtils.clearHistoryData();
            ((SearchHistoryPresenter) this.mPresenter).setHisoryData();
            ((SearchHistoryPresenter) this.mPresenter).showEmptyData();
        }
    }
}
