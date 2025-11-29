package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;
import io.reactivex.Observable;
import java.util.List;

public interface LVHotRankContract$Model extends IModel {
    Observable<BaseRep<List<HotRankBean>>> queryShortUserRank(BasePageReq basePageReq);
}
