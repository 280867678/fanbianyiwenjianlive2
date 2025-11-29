package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import io.reactivex.Observable;

public interface ReportContract$Model extends IModel {
    Observable<BaseRep<String>> submitShortVideoFeedback(BaseReq baseReq);
}
