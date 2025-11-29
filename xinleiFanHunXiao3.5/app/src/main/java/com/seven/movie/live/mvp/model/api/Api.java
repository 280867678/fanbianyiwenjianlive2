package com.seven.movie.live.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;
import com.seven.movie.live.mvp.model.entity.rep.ChannalInfo;
import com.seven.movie.live.mvp.model.entity.rep.GameList;
import com.seven.movie.live.mvp.model.entity.rep.LiveAdResponse;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import com.seven.movie.live.mvp.model.entity.rep.LiveNoticeResponse;
import com.seven.movie.live.mvp.model.entity.rep.LivePayResultResponse;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public interface Api {
    @POST("api/app/pay/live/show/fetchLiveShowToken")
    Observable<BaseRep<String>> fetchLiveShowToken(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/live/getChannelInfo")
    Observable<BaseRep<ChannalInfo>> getChannelInfo(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/live/getGameList")
    Observable<BaseRep<List<GameList>>> getGameList(@Body BaseReq baseReq);

    @POST("/api/app/pay/live/adv/list")
    Observable<BaseRep<List<LiveAdResponse>>> liveAdList(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/queryLiveConfig")
    Observable<BaseRep<LiveConfigResponse>> queryLiveConfig(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/queryLivePayList")
    Observable<BaseRep<LiveDepositConfigResponse>> queryLivePayList(@Body BaseReq baseReq);

    @POST("/api/app/live/queryPayResult")
    Observable<BaseRep<LivePayResultResponse>> queryPayResult(@Body BaseReq baseReq);

    @POST("/api/app/pay/live/notice/selectLiveNotice")
    Observable<BaseRep<LiveNoticeResponse>> selectLiveNotice(@Body BaseReq baseReq);
}
