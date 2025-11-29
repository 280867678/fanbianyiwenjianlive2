package com.seven.movie.agent.app.service;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.google.gson.internal.LinkedTreeMap;
import com.seven.movie.agent.mvp.model.api.Api;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.GameDataHelper;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameGifAmountq;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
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
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.bean.UserSettlementp;
import com.seven.movie.commonservice.wallet.bean.Walletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import org.jetbrains.annotations.NotNull;

@Route(name = "推广员相关", path = RouterHub.AgentComponent.AGRENT_MODEL_SERVICE)
/* loaded from: classes9.dex */
public class AgentModelServiceImpl extends HModelService implements WalletModelService {
    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getWalletInfo(ObservableTransformer observableTransformer, final NetModelCallback<Walletp> netModelCallback) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getWalletInfo(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Walletp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.1
            public void onSuccessHandler(Walletp walletp) throws Exception {
                MoneyDataHelper.saveWalletInfo(walletp);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(walletp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getPromotionParameter(ObservableTransformer observableTransformer, final NetModelCallback<PromotionParameterp> netModelCallback) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPromotionParameter(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PromotionParameterp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.2
            public void onSuccessHandler(PromotionParameterp promotionParameterp) throws Exception {
                SessionManager.getDefault().setPromotionToken(StringUtils.emptyString(promotionParameterp.getPromotionToken()));
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setPromotionPlatformUrl(StringUtils.emptyString(promotionParameterp.getPromotionUrl()));
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                if (TextUtils.isEmpty(SessionManager.getDefault().getPromotionToken()) || TextUtils.isEmpty(sessionSysConfig.getPromotionPlatformUrl())) {
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail("");
                        return;
                    }
                    return;
                }
                RetrofitUrlManager.getInstance().putDomain(ApiConstant.PROMOTION_URL, SessionManager.getDefault().getSessionSysConfig().getPromotionPlatformUrl());
                NetModelCallback netModelCallback3 = netModelCallback;
                if (netModelCallback3 != null) {
                    netModelCallback3.onSuccess(promotionParameterp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                if (TextUtils.isEmpty(sessionSysConfig.getPromotionPlatformUrl()) || !sessionSysConfig.getPromotionPlatformUrl().startsWith("http") || TextUtils.isEmpty(SessionManager.getDefault().getPromotionToken())) {
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail(str);
                        return;
                    }
                    return;
                }
                NetModelCallback netModelCallback3 = netModelCallback;
                if (netModelCallback3 != null) {
                    netModelCallback3.onSuccess(new PromotionParameterp());
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryHomeAd(ObservableTransformer observableTransformer, final NetModelCallback<MineAdp> netModelCallback) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHomeAd(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<MineAdp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.3
            public void onSuccessHandler(MineAdp mineAdp) throws Exception {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setProIncomeAddress(StringUtils.emptyString(mineAdp.getProIncomeAddress()));
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(mineAdp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryUserSettlement(ObservableTransformer observableTransformer, final NetModelCallback<UserSettlementp> netModelCallback) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUserSettlement(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UserSettlementp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.4
            public void onSuccessHandler(UserSettlementp userSettlementp) throws Exception {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setUserSettlement(userSettlementp.getUserSettlement());
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(userSettlementp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getPromotionGames(ObservableTransformer observableTransformer, final NetModelCallback<List<PromotionGamep>> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPromotionGames(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PromotionGamep>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.5
            public void onSuccessHandler(List<PromotionGamep> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void findCustomer(ObservableTransformer observableTransformer, final NetModelCallback<List<Customerp>> netModelCallback) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findCustomer(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<Customerp>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.6
            public void onSuccessHandler(List<Customerp> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void findWalletBalance(ObservableTransformer observableTransformer, final NetModelCallback<Double> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findWalletBalance(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Double>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.7
            public void onSuccessHandler(Double d) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(d);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryShareAddr(ObservableTransformer observableTransformer, String str, final NetModelCallback<Sharep> netModelCallback) {
        BaseReq<String> baseReq = new BaseReq<>();
        baseReq.setData(str);
        ((Api) getApi(Api.class)).queryShareAddr(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Sharep>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.8
            public void onSuccessHandler(Sharep sharep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(sharep);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getMarqueeExchange(ObservableTransformer observableTransformer, final NetModelCallback<List<GameMarqueep>> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getMarqueeExchange(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<GameMarqueep>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.9
            public void onSuccessHandler(List<GameMarqueep> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void findSettlement(ObservableTransformer observableTransformer, final NetModelCallback<WalletBalancep> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findSettlement(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<WalletBalancep>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.10
            public void onSuccessHandler(WalletBalancep walletBalancep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(walletBalancep);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryWithDrawConfig(ObservableTransformer observableTransformer, final NetModelCallback<CashConfigp> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryWithDrawConfig(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CashConfigp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.11
            public void onSuccessHandler(CashConfigp cashConfigp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(cashConfigp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryBlockUrl(ObservableTransformer observableTransformer, final NetModelCallback<Blockp> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBlockUrl(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Blockp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.12
            public void onSuccessHandler(Blockp blockp) throws Exception {
                if (blockp != null) {
                    SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                    sessionSysConfig.setBlockChainWalletAndroid(StringUtils.emptyString(blockp.getBlockChainWalletAndroid()));
                    sessionSysConfig.setBlockChainWhiteUrl(StringUtils.emptyString(blockp.getBlockChainWhiteUrl()));
                    sessionSysConfig.setCoinIconUrl(StringUtils.emptyString(blockp.getCoinIconUrl()));
                    SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(blockp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void findMyWallet(ObservableTransformer observableTransformer, final NetModelCallback<FindMyWalletp> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).findMyWallet(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<FindMyWalletp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.13
            public void onSuccessHandler(FindMyWalletp findMyWalletp) throws Exception {
                MoneyDataHelper.saveFindMyWalletInfo(findMyWalletp);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(findMyWalletp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getFivePromotionAdConfig(ObservableTransformer observableTransformer, final NetModelCallback<ProIncomeAddressp> netModelCallback) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFivePromotionAdConfig(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<ProIncomeAddressp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.14
            public void onSuccessHandler(ProIncomeAddressp proIncomeAddressp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(proIncomeAddressp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void reflushUserInfoFromKd(ObservableTransformer observableTransformer, NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).reflushUserInfoFromKd(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.15
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void transfer(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, Recyclingq recyclingq) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).transfer(convertBaseReq(recyclingq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LinkedTreeMap<String, Double>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.16
            public void onSuccessHandler(LinkedTreeMap<String, Double> linkedTreeMap) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(linkedTreeMap);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryGameList(ObservableTransformer observableTransformer, final NetModelCallback<List<GameCenterp>> netModelCallback, Integer[] numArr) {
        ((Api) getApi(Api.class)).queryGameList(convertBaseReq(numArr)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<GameCenterp>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.17
            public void onSuccessHandler(List<GameCenterp> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryGameListNew(ObservableTransformer observableTransformer, final NetModelCallback<List<List<GameCenterListp>>> netModelCallback, Integer[] numArr) {
        ((Api) getApi(Api.class)).queryGameList3(convertBaseReq(numArr)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<List<GameCenterListp>>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.18
            public void onSuccessHandler(List<List<GameCenterListp>> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public Observable<BaseRep<List<List<GameCenterListp>>>> queryGameListNew(ObservableTransformer observableTransformer, Integer[] numArr) {
        return ((Api) getApi(Api.class)).queryGameList3(convertBaseReq(numArr));
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void getAppPromotionConfig(ObservableTransformer observableTransformer, final NetModelCallback<AppPromotionConfigp> netModelCallback) {
        ((Api) getApi(Api.class)).getAppPromotionConfig(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<AppPromotionConfigp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.19
            public void onSuccessHandler(AppPromotionConfigp appPromotionConfigp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(appPromotionConfigp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryHomeGameGiftList(ObservableTransformer observableTransformer, final NetModelCallback<List<GameGiftp>> netModelCallback) {
        ((Api) getApi(Api.class)).queryHomeGameGiftList(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<GameGiftp>>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.20
            public void onSuccessHandler(List<GameGiftp> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public Observable<BaseRep<List<GameGiftp>>> queryGameGiftList(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryGameGiftList(basePageReq);
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void queryGameGiftDetail(ObservableTransformer observableTransformer, final NetModelCallback<GameGiftDetailp> netModelCallback, int i) {
        ((Api) getApi(Api.class)).queryGameGiftDetail(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<GameGiftDetailp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.21
            public void onSuccessHandler(GameGiftDetailp gameGiftDetailp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(gameGiftDetailp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void gameGiftAmount(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback, GameGifAmountq gameGifAmountq) {
        ((Api) getApi(Api.class)).gameGiftAmount(convertBaseReq(gameGifAmountq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.22
            public void onSuccessHandler(Integer num) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void walletPasswordMatch(ObservableTransformer observableTransformer, final NetModelCallback<Object> netModelCallback, String str) {
        VerifyPwq verifyPwq = new VerifyPwq();
        verifyPwq.setPassword(str);
        ((Api) getApi(Api.class)).walletPasswordMatch(convertBaseReq(verifyPwq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.23
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str2) {
                super.onErrorHandlerMsg(str2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void login(ObservableTransformer observableTransformer, final NetModelCallback<GameLoginp> netModelCallback, final int i, final int i2) {
        ((Api) getApi(Api.class)).login(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<GameLoginp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.24
            public void onSuccessHandler(GameLoginp gameLoginp) throws Exception {
                SessionManager.getDefault().putCommonCache(ApiConstant.GAME_PLATFORMID, i2);
                GameDataHelper.INSTANCE.saveHistoryGameData(i);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(gameLoginp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void thirdLogin(ObservableTransformer observableTransformer, final NetModelCallback<ThirdLoginp> netModelCallback, final int i) {
        ((Api) getApi(Api.class)).logon(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<ThirdLoginp>() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.25
            public void onSuccessHandler(ThirdLoginp thirdLoginp) throws Exception {
                if (netModelCallback != null) {
                    SessionManager.getDefault().putCommonCache(ApiConstant.THIRD_APP_ID, i);
                    netModelCallback.onSuccess(thirdLoginp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletModelService
    public void exitRecord(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, int i) {
        ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).exitRecord(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.agent.app.service.AgentModelServiceImpl.26
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
