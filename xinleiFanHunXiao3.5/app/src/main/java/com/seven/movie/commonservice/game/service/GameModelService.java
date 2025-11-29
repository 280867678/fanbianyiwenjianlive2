package com.seven.movie.commonservice.game.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameBookMarkListp;
import com.seven.movie.commonservice.game.bean.GameBookMarkq;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.game.bean.GameSearchq;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00060\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H&J(\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u00060\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H&J(\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u00060\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H&JV\u0010\u0014\u001a\u00020\u00032*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H&J>\u0010\u0017\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u00060\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011H&¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/commonservice/game/service/GameModelService;", "Lcom/seven/movie/commonservice/common/ModelService;", "likeGame", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/game/bean/GameLikep;", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "id", "", "queryExchangeOrderPage", "Lio/reactivex/Observable;", "", "Lcom/seven/movie/commonservice/pay/bean/req/FeedBackOrderInfo;", "basePageReq", "Lcom/seven/movie/commonservice/api/BasePageReq;", "queryHomePageDetailForBigIcon", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "queryHomePageDetailForGameName", "Lcom/seven/movie/commonservice/game/bean/GameSearchq;", "gameSearchq", "queryHomePageDetailForSmallGroup", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkListp;", "queryHomePageDetailForSmallIcon", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkq;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface GameModelService extends ModelService {
    void likeGame(@NotNull ObservableTransformer<BaseRep<GameLikep>, BaseRep<GameLikep>> observableTransformer, @NotNull NetModelCallback<GameLikep> netModelCallback, int i);

    @NotNull
    Observable<BaseRep<List<FeedBackOrderInfo>>> queryExchangeOrderPage(@NotNull BasePageReq<Integer> basePageReq);

    @NotNull
    Observable<BaseRep<List<Gamep>>> queryHomePageDetailForBigIcon(@NotNull BasePageReq<Integer> basePageReq);

    @NotNull
    Observable<BaseRep<List<Gamep>>> queryHomePageDetailForGameName(@NotNull BasePageReq<GameSearchq> basePageReq);

    void queryHomePageDetailForGameName(@NotNull ObservableTransformer<BaseRep<List<Gamep>>, BaseRep<List<Gamep>>> observableTransformer, @NotNull NetModelCallback<List<Gamep>> netModelCallback, @NotNull BasePageReq<GameSearchq> basePageReq);

    void queryHomePageDetailForSmallGroup(@NotNull ObservableTransformer<BaseRep<GameBookMarkListp>, BaseRep<GameBookMarkListp>> observableTransformer, @NotNull NetModelCallback<GameBookMarkListp> netModelCallback, int i);

    @NotNull
    Observable<BaseRep<List<Gamep>>> queryHomePageDetailForSmallIcon(@NotNull BasePageReq<GameBookMarkq> basePageReq);
}
