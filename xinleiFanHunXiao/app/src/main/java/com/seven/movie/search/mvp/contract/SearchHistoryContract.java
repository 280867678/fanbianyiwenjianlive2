package com.seven.movie.search.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.search.bean.RankInfo;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface SearchHistoryContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Map<Integer, List<RankInfo>>>> getRankInfo();

        Observable<BaseRep<LinkedList<String>>> querySearchBy7Days();
    }

    /* loaded from: classes3.dex */
    public interface View extends IView {
        void getTagDataSuccess(Map<Integer, List<RankInfo>> map);

        void hideHistoryData();

        void hideRankInfo();

        void hideSearchData();

        void showHistoryData(LinkedList<String> linkedList);

        void showRankInfo();

        void showSearchData(LinkedList<String> linkedList);
    }
}
