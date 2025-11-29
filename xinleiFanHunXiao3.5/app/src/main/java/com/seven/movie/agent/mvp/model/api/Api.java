package com.seven.movie.agent.mvp.model.api;

import com.seven.movie.agent.mvp.model.rep.AccountExistp;
import com.seven.movie.agent.mvp.model.rep.PromotionFriendp;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.agent.mvp.model.req.CountryInfoq;
import com.seven.movie.commondata.entity.rep.PromotionOTCTp;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.game.bean.GameGifAmountq;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.pay.bean.req.VerifyPwq;
import com.seven.movie.commonservice.user.bean.WalletBalancep;
import com.seven.movie.commonservice.wallet.bean.AppPromotionConfigp;
import com.seven.movie.commonservice.wallet.bean.Blockp;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.commonservice.wallet.bean.Customerp;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.GameMarqueep;
import com.seven.movie.commonservice.wallet.bean.MineAdp;
import com.seven.movie.commonservice.wallet.bean.ProIncomeAddressp;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import com.seven.movie.commonservice.wallet.bean.PromotionParameterp;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.bean.UserSettlementp;
import com.seven.movie.commonservice.wallet.bean.Walletp;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes9.dex */
public interface Api {
    @POST("/api/app/gamecenter/access/exitRecord")
    Observable<BaseRep> exitRecord(@Body BaseReq<Integer> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/agent/home/findCustomer")
    Observable<BaseRep<List<Customerp>>> findCustomer(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/findMyWallet")
    Observable<BaseRep<FindMyWalletp>> findMyWallet(@Body BaseReq baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/agent/home/findSettlement")
    Observable<BaseRep<WalletBalancep>> findSettlement(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/findWalletBalance")
    Observable<BaseRep> findWalletBalance(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/access/gameGiftAmount")
    Observable<BaseRep<Integer>> gameGiftAmount(@Body BaseReq<GameGifAmountq> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("api/app/promotion/app/getAccount")
    Observable<BaseRep<AccountExistp>> getAccount(@Body BaseReq<CountryInfoq> baseReq);

    @POST("/api/app/member/promtion/getAppPromotionConfig")
    Observable<BaseRep<AppPromotionConfigp>> getAppPromotionConfig(@Body BaseReq baseReq);

    @POST("/api/app/member/captcha/getCaptchaCode")
    Observable<BaseRep<CaptchaCodep>> getCaptchaCode(@Body BaseReq baseReq);

    @POST("/api/app/member/promtion/getFivePromotionAdConfig")
    Observable<BaseRep<ProIncomeAddressp>> getFivePromotionAdConfig(@Body BaseReq baseReq);

    @POST("/api/app/member/user/signOut")
    Observable<BaseRep<Loginp>> getLogout(@Body BaseReq baseReq);

    @POST("/api/app/member/promtion/getMarqueeExchange")
    Observable<BaseRep<List<GameMarqueep>>> getMarqueeExchange(@Body BaseReq baseReq);

    @POST("/api/app/member/promtion/getPromotionList")
    Observable<BaseRep<List<PromotionFriendp>>> getPromotionFriends(@Body BasePageReq basePageReq);

    @POST("/api/app/member/promtion/getPromotionGames")
    Observable<BaseRep<List<PromotionGamep>>> getPromotionGames(@Body BaseReq baseReq);

    @POST("/api/app/member/token/getPromotionOTCToken")
    Observable<BaseRep<PromotionOTCTp>> getPromotionOTCToken(@Body BaseReq baseReq);

    @POST("/api/app/member/token/getPromotionParameter")
    Observable<BaseRep<PromotionParameterp>> getPromotionParameter(@Body BaseReq<Integer> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/app/queryPromotionRecord")
    Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(@Body BasePageReq basePageReq);

    @POST("/api/app/member/message/sendPromotion")
    Observable<BaseRep> getSendPromotion(@Body BaseReq<String> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/wallet/queryWalletBalance")
    Observable<BaseRep<Walletp>> getWalletInfo(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/access/logon")
    Observable<BaseRep<GameLoginp>> login(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/pay/third/logon")
    Observable<BaseRep<ThirdLoginp>> logon(@Body BaseReq<Integer> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/app/queryBlockUrl")
    Observable<BaseRep<Blockp>> queryBlockUrl(@Body BaseReq baseReq);

    @POST("/api/app/video/bootads/queryBootads")
    Observable<BaseRep<List<PBootADs>>> queryBootads(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/access/queryGameGiftDetail")
    Observable<BaseRep<GameGiftDetailp>> queryGameGiftDetail(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/access/queryGameGiftList")
    Observable<BaseRep<List<GameGiftp>>> queryGameGiftList(@Body BasePageReq basePageReq);

    @POST("/api/app/gamecenter/access/queryGameList2")
    Observable<BaseRep<List<GameCenterp>>> queryGameList(@Body BaseReq<Integer[]> baseReq);

    @POST("/api/app/gamecenter/access/queryGameList3")
    Observable<BaseRep<List<List<GameCenterListp>>>> queryGameList3(@Body BaseReq<Integer[]> baseReq);

    @POST("/api/app/gamecenter/access/queryGameWallet")
    Observable<BaseRep<List<QuotaConversionWalletp>>> queryGameWallet(@Body BaseReq baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/app/queryHomeAd")
    Observable<BaseRep<MineAdp>> queryHomeAd(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/access/queryHomeGameGiftList")
    Observable<BaseRep<List<GameGiftp>>> queryHomeGameGiftList(@Body BaseReq baseReq);

    @POST("/api/app/video/domain/queryShareAddr")
    Observable<BaseRep<Sharep>> queryShareAddr(@Body BaseReq<String> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/wallet/queryUserSettlement")
    Observable<BaseRep<UserSettlementp>> queryUserSettlement(@Body BaseReq baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/wallet/queryWithDrawConfig")
    Observable<BaseRep<CashConfigp>> queryWithDrawConfig(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/live/reflushUserInfoFromKd")
    Observable<BaseRep> reflushUserInfoFromKd(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/access/setAutoTransfer")
    Observable<BaseRep> setAutoTransfer(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/access/syncGameWallet")
    Observable<BaseRep<QuotaConversionWalletp>> syncGameWallet(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/gamecenter/exchange/transfer")
    Observable<BaseRep> transfer(@Body BaseReq<Recyclingq> baseReq);

    @POST("/api/app/member/wallet/walletPasswordMatch")
    Observable<BaseRep<Object>> walletPasswordMatch(@Body BaseReq<VerifyPwq> baseReq);

    @POST("/api/app/pay/platform/withdraw")
    Observable<BaseRep<String>> withdraw(@Body BaseReq baseReq);
}
