package com.seven.movie.actress.mvp.model.api;

import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes8.dex */
public interface Api {
    @POST("/api/app/video/vodFemale/queryFemaleById")
    Observable<BaseRep<PActress>> queryFemaleById(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/vodFemale/queryFemaleByParams")
    Observable<BaseRep<List<PActress>>> queryFemaleByParams(@Body BasePageReq<AvQueryBean> basePageReq);
}
