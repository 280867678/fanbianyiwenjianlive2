package com.seven.movie.game.app;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameBookMarkListp;
import com.seven.movie.commonservice.game.bean.GameBookMarkq;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.game.bean.GameSearchq;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.game.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\b0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0016J(\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\b0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0016J(\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\b0\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0016JV\u0010\u0016\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0016J>\u0010\u0019\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\b0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0013H\u0016¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/game/app/GameModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "()V", "likeGame", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/game/bean/GameLikep;", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "id", "", "queryExchangeOrderPage", "Lio/reactivex/Observable;", "", "Lcom/seven/movie/commonservice/pay/bean/req/FeedBackOrderInfo;", "basePageReq", "Lcom/seven/movie/commonservice/api/BasePageReq;", "queryHomePageDetailForBigIcon", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "queryHomePageDetailForGameName", "gameSearchq", "Lcom/seven/movie/commonservice/game/bean/GameSearchq;", "queryHomePageDetailForSmallGroup", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkListp;", "queryHomePageDetailForSmallIcon", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkq;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "游戏中心", path = "/game/service/GameModelServiceImpl")
public final class GameModelServiceImpl extends HModelService implements GameModelService {
    public void likeGame(@NotNull ObservableTransformer<BaseRep<GameLikep>, BaseRep<GameLikep>> observableTransformer, @NotNull NetModelCallback<GameLikep> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).likeGame(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new GameModelServiceImpl$likeGame$1(netModelCallback));
    }

    public void queryHomePageDetailForGameName(@NotNull ObservableTransformer<BaseRep<List<Gamep>>, BaseRep<List<Gamep>>> observableTransformer, @NotNull NetModelCallback<List<Gamep>> netModelCallback, @NotNull BasePageReq<GameSearchq> basePageReq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(basePageReq, "gameSearchq");
        ((Api) getApi(Api.class)).queryHomePageDetailForGameName(basePageReq).compose(observableTransformer).subscribe(new GameModelServiceImpl$queryHomePageDetailForGameName$1(netModelCallback));
    }

    public void queryHomePageDetailForSmallGroup(@NotNull ObservableTransformer<BaseRep<GameBookMarkListp>, BaseRep<GameBookMarkListp>> observableTransformer, @NotNull NetModelCallback<GameBookMarkListp> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryHomePageDetailForSmallGroup(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new GameModelServiceImpl$queryHomePageDetailForSmallGroup$1(netModelCallback));
    }

    @NotNull
    public Observable<BaseRep<List<FeedBackOrderInfo>>> queryExchangeOrderPage(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryExchangeOrderPage(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…ngeOrderPage(basePageReq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<Gamep>>> queryHomePageDetailForGameName(@NotNull BasePageReq<GameSearchq> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "gameSearchq");
        basePageReq = ((Api) getApi(Api.class)).queryHomePageDetailForGameName(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…lForGameName(gameSearchq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<Gamep>>> queryHomePageDetailForBigIcon(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryHomePageDetailForBigIcon(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…ilForBigIcon(basePageReq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<Gamep>>> queryHomePageDetailForSmallIcon(@NotNull BasePageReq<GameBookMarkq> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryBookMarkGames(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…ookMarkGames(basePageReq)");
        return basePageReq;
    }
}
