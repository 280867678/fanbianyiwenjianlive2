package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes12.dex */
public interface ColumnFlowContract {

    /* loaded from: classes12.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PosterInfo>>> queryModuleFlow(BasePageReq<QPosterFlow> basePageReq);
    }

    /* loaded from: classes.dex */
    public interface View extends IPageView {
        void showBannerView();

        void updateTitle(String str);
    }
}
