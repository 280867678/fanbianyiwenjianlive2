package com.seven.movie.commonservice.wallet.service;

import com.google.gson.internal.LinkedTreeMap;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameGifAmountq;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import com.seven.movie.commonservice.game.bean.GameGiftp;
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
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.bean.UserSettlementp;
import com.seven.movie.commonservice.wallet.bean.Walletp;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

/* loaded from: classes10.dex */
public interface WalletModelService extends ModelService {
    void exitRecord(ObservableTransformer observableTransformer, NetModelCallback netModelCallback, int i);

    void findCustomer(ObservableTransformer observableTransformer, NetModelCallback<List<Customerp>> netModelCallback);

    void findMyWallet(ObservableTransformer observableTransformer, NetModelCallback<FindMyWalletp> netModelCallback);

    void findSettlement(ObservableTransformer observableTransformer, NetModelCallback<WalletBalancep> netModelCallback);

    void findWalletBalance(ObservableTransformer observableTransformer, NetModelCallback<Double> netModelCallback);

    void gameGiftAmount(ObservableTransformer observableTransformer, NetModelCallback<Integer> netModelCallback, GameGifAmountq gameGifAmountq);

    void getAppPromotionConfig(ObservableTransformer observableTransformer, NetModelCallback<AppPromotionConfigp> netModelCallback);

    void getFivePromotionAdConfig(ObservableTransformer observableTransformer, NetModelCallback<ProIncomeAddressp> netModelCallback);

    void getMarqueeExchange(ObservableTransformer observableTransformer, NetModelCallback<List<GameMarqueep>> netModelCallback);

    void getPromotionGames(ObservableTransformer observableTransformer, NetModelCallback<List<PromotionGamep>> netModelCallback);

    void getPromotionParameter(ObservableTransformer observableTransformer, NetModelCallback<PromotionParameterp> netModelCallback);

    void getWalletInfo(ObservableTransformer observableTransformer, NetModelCallback<Walletp> netModelCallback);

    void login(ObservableTransformer observableTransformer, NetModelCallback<GameLoginp> netModelCallback, int i, int i2);

    void queryBlockUrl(ObservableTransformer observableTransformer, NetModelCallback<Blockp> netModelCallback);

    void queryGameGiftDetail(ObservableTransformer observableTransformer, NetModelCallback<GameGiftDetailp> netModelCallback, int i);

    Observable<BaseRep<List<GameGiftp>>> queryGameGiftList(BasePageReq basePageReq);

    void queryGameList(ObservableTransformer observableTransformer, NetModelCallback<List<GameCenterp>> netModelCallback, Integer[] numArr);

    Observable<BaseRep<List<List<GameCenterListp>>>> queryGameListNew(ObservableTransformer observableTransformer, Integer[] numArr);

    void queryGameListNew(ObservableTransformer observableTransformer, NetModelCallback<List<List<GameCenterListp>>> netModelCallback, Integer[] numArr);

    void queryHomeAd(ObservableTransformer observableTransformer, NetModelCallback<MineAdp> netModelCallback);

    void queryHomeGameGiftList(ObservableTransformer observableTransformer, NetModelCallback<List<GameGiftp>> netModelCallback);

    void queryShareAddr(ObservableTransformer observableTransformer, String str, NetModelCallback<Sharep> netModelCallback);

    void queryUserSettlement(ObservableTransformer observableTransformer, NetModelCallback<UserSettlementp> netModelCallback);

    void queryWithDrawConfig(ObservableTransformer observableTransformer, NetModelCallback<CashConfigp> netModelCallback);

    void reflushUserInfoFromKd(ObservableTransformer observableTransformer, NetModelCallback netModelCallback);

    void thirdLogin(ObservableTransformer observableTransformer, NetModelCallback<ThirdLoginp> netModelCallback, int i);

    void transfer(ObservableTransformer observableTransformer, NetModelCallback<LinkedTreeMap<String, Double>> netModelCallback, Recyclingq recyclingq);

    void walletPasswordMatch(ObservableTransformer observableTransformer, NetModelCallback<Object> netModelCallback, String str);
}
