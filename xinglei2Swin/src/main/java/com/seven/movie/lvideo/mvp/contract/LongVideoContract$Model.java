package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import io.reactivex.Observable;
import java.util.List;

public interface LongVideoContract$Model extends IModel {
    Observable<BaseRep<List<PosterInfo>>> buyLongVideo(BasePageReq basePageReq);

    Observable<BaseRep<List<LVideoPage>>> buyVideo(BasePageReq basePageReq);
}
