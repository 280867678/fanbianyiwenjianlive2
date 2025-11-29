package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

public interface ColumnFlowContract$Model extends IModel {
    Observable<BaseRep<List<PosterInfo>>> queryModuleFlow(BasePageReq<QPosterFlow> basePageReq);
}
