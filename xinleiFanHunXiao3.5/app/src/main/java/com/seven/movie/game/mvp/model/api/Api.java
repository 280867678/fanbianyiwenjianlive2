package com.seven.movie.game.mvp.model.api;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.game.bean.GameBookMarkListp;
import com.seven.movie.commonservice.game.bean.GameBookMarkq;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.game.bean.GameSearchq;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes12.dex */
public interface Api {
    @POST("/api/app/gamecenter/access/likeGame")
    Observable<BaseRep<GameLikep>> likeGame(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/access/queryBookMarkGames")
    Observable<BaseRep<List<Gamep>>> queryBookMarkGames(@Body BasePageReq<GameBookMarkq> basePageReq);

    @POST("/api/app/gamecenter/exchange/queryExchangeOrderPage")
    Observable<BaseRep<List<FeedBackOrderInfo>>> queryExchangeOrderPage(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/access/queryHomePageDetailForBigIcon")
    Observable<BaseRep<List<Gamep>>> queryHomePageDetailForBigIcon(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/gamecenter/access/queryHomePageDetailForGameName")
    Observable<BaseRep<List<Gamep>>> queryHomePageDetailForGameName(@Body BasePageReq<GameSearchq> basePageReq);

    @POST("/api/app/gamecenter/access/queryHomePageDetailForSmallGroup")
    Observable<BaseRep<GameBookMarkListp>> queryHomePageDetailForSmallGroup(@Body BaseReq<Integer> baseReq);
}
