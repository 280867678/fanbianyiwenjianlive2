package com.seven.movie.search.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IFilterView;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes3.dex */
public interface AVSearchFilterContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchInfoq> basePageReq);

        Observable<BaseRep<List<SearchTypep>>> getSearchTypes(int i);

        Observable<BaseRep<List<Yearp>>> searchYearType();
    }

    /* loaded from: classes3.dex */
    public interface View extends IFilterView {
        void addAvHeadHeader();

        void addSVideoHeader();

        MyRecyclerView getRecyclerView();

        void setData(List<PVideoPage> list);

        void setFilterInfo(int i, String str);

        void setMoreData(List<PVideoPage> list);

        void setTitle(String str);

        void showTypeError(boolean z);
    }
}
