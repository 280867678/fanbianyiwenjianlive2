package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.mvp.contract.SearchHotContract.Model;
import com.seven.movie.search.mvp.contract.SearchHotContract.View;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class SearchHotPresenter extends HLWBasePresenter<Model, View> {
    public static String SEARCH_RANK_INFO = "search_rank_info";
    public static String SEARCH_TYPE = "search_rank_type";
    private List<RankInfo> rankInfos;
    private List<LVideoPage> videoList;

    @Inject
    public SearchHotPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.rankInfos = bundle.getParcelableArrayList(SEARCH_RANK_INFO);
            if (bundle.containsKey(SEARCH_TYPE) && bundle.getInt(SEARCH_TYPE) == 6) {
                this.videoList = RankDataHelper.INSTANCE.getShortRankInfo(false);
            }
        }
        ((View) this.mRootView).initView(this.rankInfos);
    }

    public LVideoPage getVideoData(int i) {
        List list = this.videoList;
        return (list == null || list.size() <= i) ? 0 : (LVideoPage) this.videoList.get(i);
    }

    public List<RankInfo> getLVideoList() {
        List list = this.videoList;
        if (list != null) {
            return RankDataHelper.INSTANCE.convertRankInfoResult(list);
        }
        return new ArrayList();
    }

    public ArrayList<LVideoPage> getVideoList() {
        return (ArrayList) this.videoList;
    }
}
