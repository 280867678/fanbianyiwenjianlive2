package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import io.reactivex.Observable;

/* loaded from: classes14.dex */
public interface ReportContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<String>> submitShortVideoFeedback(BaseReq baseReq);
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void setRightText(String str);

        void setTitle(String str);

        void setVideoType(boolean z);
    }
}
