package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.model.api.MultiBrandCtl;
import com.seven.movie.search.mvp.p101ui.fragment.SearchHotFragment;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SearchHistoryPresenter extends HLWBasePresenter<SearchHistoryContract.Model, SearchHistoryContract.View> {
    private MultiBrandCtl multiBrandCtl;
    private boolean isRankInfo = false;
    private boolean isSearchBy7Days = false;
    private int searchType = 0;
    private Integer[] tableSort = {0, 1, 3, 4, 2, 21, 22, 23, 24, 25};
    SearchService mSearchService = (SearchService) ARouterUtils.convertServiceForUri(RouterHub.SEARCH_SERVICE);

    public int getSearchType() {
        return this.searchType;
    }

    @Inject
    public SearchHistoryPresenter(SearchHistoryContract.Model model, SearchHistoryContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.multiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.search");
        if (bundle != null) {
            this.searchType = bundle.getInt("type");
        }
    }

    public void setHisoryData() {
        LinkedList<String> historyData = HistoryUtils.getHistoryData();
        if (historyData == null || historyData.size() <= 0) {
            ((SearchHistoryContract.View) this.mRootView).hideHistoryData();
        } else {
            ((SearchHistoryContract.View) this.mRootView).showHistoryData(historyData);
        }
    }

    public void initRankInfo() {
        this.mSearchService.getRankInfo(Transformer.getInstance().composeHasLoading(this.mRootView), new NetModelCallback<Map<Integer, List<RankInfo>>>() { // from class: com.seven.movie.search.mvp.presenter.SearchHistoryPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Map<Integer, List<RankInfo>> map) {
                if (((BasePresenter) SearchHistoryPresenter.this).mRootView != null) {
                    if ((map == null || map.size() <= 0) && SearchHistoryPresenter.this.multiBrandCtl.hasLongVideo()) {
                        ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).hideRankInfo();
                        SearchHistoryPresenter.this.isRankInfo = false;
                    } else {
                        ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).getTagDataSuccess(map);
                        SearchHistoryPresenter.this.isRankInfo = true;
                        ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).showRankInfo();
                    }
                    SearchHistoryPresenter.this.showEmptyData();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (((BasePresenter) SearchHistoryPresenter.this).mRootView != null) {
                    SearchHistoryPresenter.this.isRankInfo = false;
                    ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).hideRankInfo();
                    SearchHistoryPresenter.this.showEmptyData();
                }
            }
        });
    }

    public void querySearchBy7Days() {
        ((SearchHistoryContract.Model) this.mModel).querySearchBy7Days().compose(Transformer.getInstance().composeHasLoading(this.mRootView)).subscribe(new ResultHandleSubscriber<LinkedList<String>>(this.mApplication) { // from class: com.seven.movie.search.mvp.presenter.SearchHistoryPresenter.2
            public void onSuccessHandler(LinkedList<String> linkedList) throws Exception {
                if (((BasePresenter) SearchHistoryPresenter.this).mRootView != null) {
                    if (linkedList == null || linkedList.size() <= 0) {
                        ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).hideSearchData();
                        SearchHistoryPresenter.this.isSearchBy7Days = false;
                        return;
                    }
                    ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).showSearchData(linkedList);
                    SearchHistoryPresenter.this.isSearchBy7Days = true;
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (((BasePresenter) SearchHistoryPresenter.this).mRootView != null) {
                    ((SearchHistoryContract.View) ((BasePresenter) SearchHistoryPresenter.this).mRootView).hideSearchData();
                    SearchHistoryPresenter.this.isSearchBy7Days = false;
                }
            }
        });
    }

    public void showEmptyData() {
        LinkedList<String> historyData = HistoryUtils.getHistoryData();
        if ((historyData == null || (historyData != null && historyData.size() == 0)) && !this.isRankInfo && !this.isSearchBy7Days) {
            ((SearchHistoryContract.View) this.mRootView).showEmptyView();
        }
    }

    @Subscriber(tag = EventBusHub.HISTORY_DATA)
    public void showHistoryData(boolean z) {
        setHisoryData();
    }

    public int handleData(Map<Integer, List<RankInfo>> map, List<String> list, List<Fragment> list2) {
        String str = "热门推荐";
        int i = 0;
        if (this.multiBrandCtl.hasLongVideo()) {
            Integer[] numArr = this.tableSort;
            int length = numArr.length;
            int i2 = 0;
            while (i < length) {
                Integer num = numArr[i];
                if (map.containsKey(num)) {
                    if (num.intValue() == 0) {
                        list.add(str);
                    } else {
                        list.add(CommonUtils.getVideoType(num.intValue()));
                    }
                    if (getSearchType() == num.intValue()) {
                        i2 = list.size() - 1;
                    }
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    arrayList.addAll(map.get(num));
                    SearchHotFragment searchHotFragment = new SearchHotFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList(SearchHotPresenter.SEARCH_RANK_INFO, arrayList);
                    searchHotFragment.setArguments(bundle);
                    list2.add(searchHotFragment);
                }
                i++;
            }
            i = getSearchType() == 6 ? 5 : i2;
        }
        if (this.multiBrandCtl.hasLongVideo()) {
            str = "短视频";
        }
        list.add(str);
        SearchHotFragment searchHotFragment2 = new SearchHotFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(SearchHotPresenter.SEARCH_TYPE, 6);
        searchHotFragment2.setArguments(bundle2);
        list2.add(searchHotFragment2);
        return i;
    }
}
