package com.seven.movie.svideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes4.dex */
public interface SVideoColumnContract {

    /* loaded from: classes5.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PosterInfo>>> queryShortFilmFlow(BasePageReq<QPosterFlow> basePageReq);
    }

    /* loaded from: classes.dex */
    public interface View extends IPageView {
    }
}
