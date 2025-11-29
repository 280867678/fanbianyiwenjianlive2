package com.seven.movie.svideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.mvp.model.entity.req.SearchAvp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes4.dex */
public interface SVideoSearchResultContract {

    /* loaded from: classes5.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchAvp> basePageReq);
    }

    /* loaded from: classes5.dex */
    public interface View extends IPageView {
    }
}
