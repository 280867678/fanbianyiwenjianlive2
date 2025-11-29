package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commondata.entity.rep.GroupPoster;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

public interface ColumnContract$Model extends IModel {
    Observable<BaseRep<List<GroupPoster>>> queryModule(BasePageReq<Integer> basePageReq);
}
