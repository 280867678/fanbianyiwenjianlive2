package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.List;

public interface ActressListContract$Model extends IModel {
    Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq);
}
