package com.seven.movie.operation.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.operation.bean.CollectEvent;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes10.dex */
public interface Api {
    @POST("/api/app/member/user/eventNumPoint")
    Observable<BaseRep<String>> eventNumPoint(@Body BaseReq<List<SecondCollectEvent>> baseReq);

    @POST("/api/app/logger/recordLog")
    Observable<BaseRep<String>> recordLog(@Body BaseReq<List<CollectEvent>> baseReq);

    @POST("/api/app/logger/vod/uploadVodPlayLogNew")
    Observable<BaseRep<String>> uploadVodPlayLog(@Body BaseReq<List<PlayLog>> baseReq);
}
