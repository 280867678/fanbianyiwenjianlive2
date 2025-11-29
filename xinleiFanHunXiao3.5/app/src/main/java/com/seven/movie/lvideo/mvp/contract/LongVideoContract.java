package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes14.dex */
public interface LongVideoContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PosterInfo>>> buyLongVideo(BasePageReq basePageReq);

        Observable<BaseRep<List<LVideoPage>>> buyVideo(BasePageReq basePageReq);
    }

    /* loaded from: classes14.dex */
    public interface View extends IPageView {
    }
}
