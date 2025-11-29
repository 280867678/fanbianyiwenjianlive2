package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes13.dex */
public interface HotHeaderVIewContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<LVideoPage>>> queryShortRank(BasePageReq basePageReq);

        Observable<BaseRep<List<HotTopBean>>> queryShortUserRankTopOne(BaseReq baseReq);
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void showRank(List<LVideoPage> list);

        void showTopOne(List<HotTopBean> list);
    }
}
