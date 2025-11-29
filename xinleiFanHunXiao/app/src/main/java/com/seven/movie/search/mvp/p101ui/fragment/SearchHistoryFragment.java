package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.WrapContentHeightViewPager;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.C5437R;
import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.p101ui.adapter.SearchFragmentAdapter;
import com.seven.movie.search.mvp.p101ui.adapter.SearchListAdapter;
import com.seven.movie.search.mvp.presenter.SearchHistoryPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchHistoryComponent;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment */
/* loaded from: classes4.dex */
public class SearchHistoryFragment extends HLWBaseFragment<SearchHistoryPresenter> implements SearchHistoryContract.View {
    SearchListAdapter avAdapter;
    @BindView(2131427669)
    ImageView ivSearchDelete;
    RecyclerView.LayoutManager mLayoutManager;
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
    WrapContentHeightViewPager vpHot;
    List<Fragment> mFragmentList = new ArrayList();
    private List<String> titles = new ArrayList();

    private void initAvView() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static SearchHistoryFragment newInstance() {
        SearchHistoryFragment searchHistoryFragment = new SearchHistoryFragment();
        searchHistoryFragment.setArguments(new Bundle());
        return searchHistoryFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchHistoryComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5437R.C5444layout.fragment_search_history, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3955R.C3958color.bg_color));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.tagSearchRecommend = (TagView) findViewById(C5437R.C5442id.tag_search_recommend);
        this.mTvSearch = (TextView) findViewById(C5437R.C5442id.tv_search);
        this.vpHot = (WrapContentHeightViewPager) findViewById(C5437R.C5442id.vp_hot);
        this.stlHot = (SmartTabLayout) findViewById(C5437R.C5442id.stl_hot);
        initView();
    }

    public void initView() {
        this.tagSearchHistory.setOnLabelClickListener($$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0.INSTANCE);
        this.tagSearchRecommend.setOnLabelClickListener($$Lambda$SearchHistoryFragment$XVKag5po9Xv6B4uJ78mocGiXtHo.INSTANCE);
        initAvView();
        initSvView();
        initRecyclerView(this.rvSearchVideo);
        ((SearchHistoryPresenter) this.mPresenter).querySearchBy7Days();
        ((SearchHistoryPresenter) this.mPresenter).setHisoryData();
        ((SearchHistoryPresenter) this.mPresenter).initRankInfo();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initView$1(TextView textView, Object obj, int i) {
        HistoryUtils.saveData((String) obj);
        EventBus.getDefault().post(obj, EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(true, EventBusHub.HISTORY_DATA);
    }

    private void initSvView() {
        this.rvSearchVideo.setLayoutManager(getLayoutManager());
        this.svAdapter = getAdapter();
        this.rvSearchVideo.setAdapter(this.svAdapter);
        this.svAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.-$$Lambda$SearchHistoryFragment$eDlBpxJJEZDCyd4c_fceVG8uIeI
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchHistoryFragment.this.lambda$initSvView$2$SearchHistoryFragment(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initSvView$2$SearchHistoryFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        EventBus.getDefault().post(Integer.valueOf(this.svAdapter.getData().get(i).getId()), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
    }

    private void initRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(getLayoutManager());
    }

    public RecyclerView.LayoutManager getLayoutManager() {
        return new LinearLayoutManager(getActivity()) { // from class: com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
    }

    public SearchListAdapter getAdapter() {
        return new SearchListAdapter(C5437R.C5444layout.item_main_search);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void getTagDataSuccess(Map<Integer, List<RankInfo>> map) {
        this.titles.clear();
        this.mFragmentList.clear();
        int handleData = ((SearchHistoryPresenter) this.mPresenter).handleData(map, this.titles, this.mFragmentList);
        FragmentManager childFragmentManager = getChildFragmentManager();
        List<Fragment> list = this.mFragmentList;
        List<String> list2 = this.titles;
        this.vpHot.setAdapter(new SearchFragmentAdapter(childFragmentManager, list, (String[]) list2.toArray(new String[list2.size()])));
        this.vpHot.setOffscreenPageLimit(3);
        this.stlHot.setViewPager(this.vpHot);
        this.vpHot.setCurrentItem(handleData);
        String rankInfo = getRankInfo(map, handleData);
        if (!TextUtils.isEmpty(rankInfo)) {
            EventBus.getDefault().post(rankInfo, EventBusHub.SEARCH_HOT);
        }
    }

    public String getRankInfo(Map<Integer, List<RankInfo>> map, int i) {
        if (map == null || map.size() == 0 || map.size() - 1 < i) {
            return null;
        }
        int nextInt = new Random().nextInt(map.get(Integer.valueOf(i)).size());
        if (nextInt <= map.get(Integer.valueOf(i)).size() - 1) {
            return map.get(Integer.valueOf(i)).get(nextInt).getName();
        }
        return map.get(Integer.valueOf(i)).get(i).getName();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void showHistoryData(LinkedList<String> linkedList) {
        this.tagSearchHistory.setLabels(linkedList, $$Lambda$SearchHistoryFragment$2eli9EGJMIl7mQHBgMuxFUxz9w.INSTANCE);
        this.mllHistory.setVisibility(0);
        this.tagSearchHistory.setVisibility(0);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void hideHistoryData() {
        this.mllHistory.setVisibility(8);
        this.tagSearchHistory.setVisibility(8);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void showSearchData(LinkedList<String> linkedList) {
        this.tagSearchRecommend.setLabels(linkedList, $$Lambda$SearchHistoryFragment$KwhJSrPEsMnpYuQYtK1alwHpXhg.INSTANCE);
        this.mTvSearch.setVisibility(0);
        this.tagSearchRecommend.setVisibility(0);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void hideSearchData() {
        TextView textView = this.mTvSearch;
        if (textView != null && this.tagSearchRecommend != null) {
            textView.setVisibility(8);
            this.tagSearchRecommend.setVisibility(8);
        }
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void showRankInfo() {
        this.stlHot.setVisibility(0);
        this.vpHot.setVisibility(0);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.View
    public void hideRankInfo() {
        this.stlHot.setVisibility(8);
        this.vpHot.setVisibility(8);
    }

    @OnClick({2131427669})
    public void onClick(View view) {
        if (view.getId() == C5437R.C5442id.iv_search_delete) {
            HistoryUtils.clearHistoryData();
            ((SearchHistoryPresenter) this.mPresenter).setHisoryData();
            ((SearchHistoryPresenter) this.mPresenter).showEmptyData();
        }
    }
}
