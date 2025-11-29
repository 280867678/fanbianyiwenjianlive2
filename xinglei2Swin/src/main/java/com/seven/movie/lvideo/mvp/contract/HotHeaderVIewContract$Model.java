package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import io.reactivex.Observable;
import java.util.List;

public interface HotHeaderVIewContract$Model extends IModel {
    Observable<BaseRep<List<LVideoPage>>> queryShortRank(BasePageReq basePageReq);

    Observable<BaseRep<List<HotTopBean>>> queryShortUserRankTopOne(BaseReq baseReq);
}
