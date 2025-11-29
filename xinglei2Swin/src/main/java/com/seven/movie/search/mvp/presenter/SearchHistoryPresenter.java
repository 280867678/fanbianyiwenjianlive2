package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.Model;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.View;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.model.api.MultiBrandCtl;
import com.seven.movie.search.mvp.ui.fragment.SearchHotFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class SearchHistoryPresenter extends HLWBasePresenter<Model, View> {
    private boolean isRankInfo = false;
    private boolean isSearchBy7Days = false;
    SearchService mSearchService = ((SearchService) ARouterUtils.convertServiceForUri(RouterHub.SEARCH_SERVICE));
    private MultiBrandCtl multiBrandCtl;
    private int searchType = 0;
    private Integer[] tableSort = new Integer[]{Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(3), Integer.valueOf(4), Integer.valueOf(2), Integer.valueOf(21), Integer.valueOf(22), Integer.valueOf(23), Integer.valueOf(24), Integer.valueOf(25)};

    public int getSearchType() {
        return this.searchType;
    }

    @Inject
    public SearchHistoryPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.multiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.search");
        if (bundle != null) {
            this.searchType = bundle.getInt("type");
        }
    }

    public void setHisoryData() {
        LinkedList historyData = HistoryUtils.getHistoryData();
        if (historyData == null || historyData.size() <= 0) {
            ((View) this.mRootView).hideHistoryData();
        } else {
            ((View) this.mRootView).showHistoryData(historyData);
        }
    }

    public void initRankInfo() {
        this.mSearchService.getRankInfo(Transformer.getInstance().composeHasLoading(this.mRootView), new SearchHistoryPresenter$1(this));
    }

    public void querySearchBy7Days() {
        ((Model) this.mModel).querySearchBy7Days().compose(Transformer.getInstance().composeHasLoading(this.mRootView)).subscribe(new SearchHistoryPresenter$2(this, this.mApplication));
    }

    public void showEmptyData() {
        LinkedList historyData = HistoryUtils.getHistoryData();
        if ((historyData == null || (historyData != null && historyData.size() == 0)) && !this.isRankInfo && !this.isSearchBy7Days) {
            ((View) this.mRootView).showEmptyView();
        }
    }

    @Subscriber(tag = "history_data")
    public void showHistoryData(boolean z) {
        setHisoryData();
    }

    public int handleData(Map<Integer, List<RankInfo>> map, List<String> list, List<Fragment> list2) {
        Object obj = "热门推荐";
        int i = 0;
        if (this.multiBrandCtl.hasLongVideo()) {
            Integer[] numArr = this.tableSort;
            int length = numArr.length;
            int i2 = 0;
            while (i < length) {
                Integer num = numArr[i];
                if (map.containsKey(num)) {
                    if (num.intValue() == 0) {
                        list.add(obj);
                    } else {
                        list.add(CommonUtils.getVideoType(num.intValue()));
                    }
                    if (getSearchType() == num.intValue()) {
                        i2 = list.size() - 1;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll((Collection) map.get(num));
                    Fragment searchHotFragment = new SearchHotFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList(SearchHotPresenter.SEARCH_RANK_INFO, arrayList);
                    searchHotFragment.setArguments(bundle);
                    list2.add(searchHotFragment);
                }
                i++;
            }
            i = getSearchType() == 6 ? 5 : i2;
        }
        if (this.multiBrandCtl.hasLongVideo() != null) {
            obj = "短视频";
        }
        list.add(obj);
        map = new SearchHotFragment();
        list = new Bundle();
        list.putInt(SearchHotPresenter.SEARCH_TYPE, 6);
        map.setArguments(list);
        list2.add(map);
        return i;
    }
}
