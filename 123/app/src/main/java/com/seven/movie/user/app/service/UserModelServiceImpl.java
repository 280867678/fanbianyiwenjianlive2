package com.seven.movie.user.app.service;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.req.RedCountq;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.HistoryRecordp;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.user.bean.BaseJcData;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.commonservice.user.bean.EditToolsInfo;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.bean.FeedBackNewq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.bean.IdentifyLoginp;
import com.seven.movie.commonservice.user.bean.MessageCountp;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.commonservice.user.bean.Messagep;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.bean.OrderJcPaymentq;
import com.seven.movie.commonservice.user.bean.OrderPaymentp;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.QaTypeInfo;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.commonservice.user.bean.RedCountp;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.bean.WalletBalancep;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.model.api.Api;
import com.seven.movie.user.mvp.model.entity.data.QATypeHelper;
import com.seven.movie.user.mvp.model.entity.data.QuestionQAHelper;
import com.slzhibo.library.utils.DateUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Route(name = "用户Model服务", path = RouterHub.USER_MODEL_SERVICE)
/* loaded from: classes6.dex */
public class UserModelServiceImpl extends HModelService implements UserModelService {
    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getUserInfo(ObservableTransformer observableTransformer, final NetModelCallback<UserInfop> netModelCallback) {
        ((Api) getApi(Api.class)).getUserInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UserInfop>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.1
            public void onSuccessHandler(UserInfop userInfop) throws Exception {
                if (userInfop.getUserDetail() != null) {
                    userInfop.getUserDetail().setWithdrawTimeLimit(userInfop.getWithdrawTimeLimit());
                    SessionManager.getDefault().setSessionUser(userInfop.getUserDetail());
                    if (userInfop.getUserDetail().isShowRed()) {
                        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(205);
                    } else {
                        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(205);
                    }
                    EventBus.getDefault().post(true, "launcher_password");
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(userInfop);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getRedCountInfo(ObservableTransformer observableTransformer, final NetModelCallback<RedCountp> netModelCallback) {
        if (TextUtils.isEmpty(ChannelInfoMgr.getChannelInfo().getToadAgentDomain())) {
            netModelCallback.onFail("域名不能为空");
            return;
        }
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        RedCountq redCountq = new RedCountq();
        redCountq.setAppFlag(StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getToadAppFlag()));
        redCountq.setAppUserId(sessionUser.getUserId() + "");
        RetrofitUrlManager.getInstance().putDomain(ApiConstant.JC_URL, ChannelInfoMgr.getChannelInfo().getToadAgentDomain());
        ((Api) getApi(Api.class)).getRedCount(redCountq).compose(observableTransformer).subscribe(new Consumer() { // from class: com.seven.movie.user.app.service.-$$Lambda$UserModelServiceImpl$_1pY8rwo6yWzgn4Km4wHuLjyrwI
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UserModelServiceImpl.lambda$getRedCountInfo$0(NetModelCallback.this, (RedCountp) obj);
            }
        }, new Consumer() { // from class: com.seven.movie.user.app.service.-$$Lambda$UserModelServiceImpl$KGiicoJrE0kiaGhJbVPde6PejEg
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UserModelServiceImpl.lambda$getRedCountInfo$1(NetModelCallback.this, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getRedCountInfo$0(NetModelCallback netModelCallback, RedCountp redCountp) throws Exception {
        if (netModelCallback != null) {
            if (redCountp.getResultCode() == 200) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(302);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(302, redCountp.getData().getMessageCount());
                netModelCallback.onSuccess(redCountp);
            } else {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(302);
                netModelCallback.onFail(redCountp.getResultCode() + "");
            }
            EventBus.getDefault().post(true, EventBusHub.RED.BUY_VIP);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getRedCountInfo$1(NetModelCallback netModelCallback, Throwable th) throws Exception {
        if (netModelCallback != null) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(302);
            netModelCallback.onFail(th.getMessage());
            EventBus.getDefault().post(true, EventBusHub.RED.BUY_VIP);
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getPaymentTypes(ObservableTransformer observableTransformer, final NetModelCallback<PaymentTypep> netModelCallback) {
        ((Api) getApi(Api.class)).getPaymentTypes(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PaymentTypep>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.2
            public void onSuccessHandler(PaymentTypep paymentTypep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(paymentTypep);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getMessageInfo(ObservableTransformer observableTransformer, final NetModelCallback<Messagep> netModelCallback, Messageq messageq) {
        BaseReq<Messageq> baseReq = new BaseReq<>();
        baseReq.setData(messageq);
        ((Api) getApi(Api.class)).getMessage(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Messagep>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.3
            public void onSuccessHandler(Messagep messagep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(messagep);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void findSettlement(ObservableTransformer observableTransformer, final NetModelCallback<WalletBalancep> netModelCallback) {
        ((Api) getApi(Api.class)).findSettlement(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<WalletBalancep>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.4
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryAllHistory(ObservableTransformer observableTransformer, final NetModelCallback<HistoryRecordp> netModelCallback) {
        ((Api) getApi(Api.class)).queryAllHistory(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<HistoryRecordp>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.5
            public void onSuccessHandler(HistoryRecordp historyRecordp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(historyRecordp);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public Observable<BaseRep<MessageNewp>> queryTypeUserMessage(BasePageReq<Messageq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryTypeUserMessage(basePageReq);
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryUserMessageHome(ObservableTransformer observableTransformer, final NetModelCallback<Map<String, Integer>> netModelCallback) {
        ((Api) getApi(Api.class)).queryUserMessageHome(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<String, Integer>>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.6
            public void onSuccessHandler(Map<String, Integer> map) throws Exception {
                UserModelServiceImpl.this.setMessageCount(map);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(map);
                }
                EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(4);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(5);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(6);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(403);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(401);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(402);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(404);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(405);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getMsgRedDot(ObservableTransformer observableTransformer, final NetModelCallback<Map<String, Integer>> netModelCallback) {
        if (!TimeUtils.isToday(SessionManager.getDefault().getCommonLongCache(ApiConstant.RED_POINT_TIME))) {
            ((Api) getApi(Api.class)).getMsgRedDot(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<String, Integer>>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.7
                public void onSuccessHandler(Map<String, Integer> map) throws Exception {
                    SessionManager.getDefault().putCommonCache(ApiConstant.RED_POINT_TIME, System.currentTimeMillis());
                    UserModelServiceImpl.this.setMessageCount(map);
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(map);
                    }
                    EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(4);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(5);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(6);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(403);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(401);
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(402);
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail(str);
                    }
                    EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void createCenter(ObservableTransformer observableTransformer, final NetModelCallback<CreationInfo> netModelCallback) {
        ((Api) getApi(Api.class)).createCenter(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CreationInfo>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.8
            public void onSuccessHandler(CreationInfo creationInfo) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(creationInfo);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public Observable<BaseRep<List<EditToolsInfo>>> queryEditToolsList(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryEditToolsList(basePageReq);
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public Observable<BaseRep<List<CreatorRankInfop>>> createCenterRank(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).createCenterRank(basePageReq);
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void createCenterRank(ObservableTransformer observableTransformer, final NetModelCallback<List<CreatorRankInfop>> netModelCallback, BasePageReq basePageReq) {
        ((Api) getApi(Api.class)).createCenterRank(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<CreatorRankInfop>>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.9
            public void onSuccessHandler(List<CreatorRankInfop> list) throws Exception {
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public Observable<BaseRep<List<SearchResultUserInfop>>> searchUserVodOptScoll(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).searchUserVodOptScoll(basePageReq);
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void identifyCardSignIn(ObservableTransformer observableTransformer, final NetModelCallback<IdentifyLoginp> netModelCallback, String str) {
        ((Api) getApi(Api.class)).identifyCardSignIn(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<IdentifyLoginp>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.10
            public void onSuccessHandler(IdentifyLoginp identifyLoginp) throws Exception {
                SessionManager.getDefault().setUserId(identifyLoginp.getUserId());
                ServiceTransfer.getInstance().setPackageCode(identifyLoginp.getPackageCode());
                ServiceTransfer instance = ServiceTransfer.getInstance();
                instance.setChannel(identifyLoginp.getPackageId() + "");
                if (!TextUtils.isEmpty(identifyLoginp.getAccessToken()) && !TextUtils.isEmpty(identifyLoginp.getRefreshToken())) {
                    SessionToken sessionToken = new SessionToken();
                    sessionToken.setAccessToken(identifyLoginp.getAccessToken());
                    sessionToken.setAccessTokenExpired(identifyLoginp.getAccessTokenExpired());
                    sessionToken.setRefreshToken(identifyLoginp.getRefreshToken());
                    sessionToken.setRefreshTokenExpired(identifyLoginp.getRefreshTokenExpired());
                    SessionManager.getDefault().setSessionToken(sessionToken);
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(identifyLoginp);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void identifyCardSwitch(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback, Integer num) {
        ((Api) getApi(Api.class)).identifyCardSwitch(convertBaseReq(num)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.11
            public void onSuccessHandler(Integer num2) throws Exception {
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                sessionUser.setCanIdentifyCard(num2);
                SessionManager.getDefault().setSessionUser(sessionUser);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num2);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void yellowSwitch(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback, Integer num) {
        ((Api) getApi(Api.class)).yellowSwitch(convertBaseReq(num)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.12
            public void onSuccessHandler(Integer num2) throws Exception {
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                sessionUser.setYellowState(num2.intValue());
                SessionManager.getDefault().setSessionUser(sessionUser);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num2);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void changeAppAgentStatus(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).changeAppAgentStatus(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.13
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getFeedbackUploadToken(ObservableTransformer observableTransformer, final NetModelCallback<UploadTokenFeedBackResponse> netModelCallback) {
        ((Api) getApi(Api.class)).getFeedbackUploadToken(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.14
            public void onSuccessHandler(UploadTokenFeedBackResponse uploadTokenFeedBackResponse) throws Exception {
                UploadFeedBackInfoUtils.INSTANCE.saveUploadInfoConfig(uploadTokenFeedBackResponse);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(uploadTokenFeedBackResponse);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void submitFeedback(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, Feedbackq feedbackq) {
        ((Api) getApi(Api.class)).submitFeedback(convertBaseReq(feedbackq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.15
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void getOrderList(ObservableTransformer<BaseJcData<List<OrderPaymentp>>, BaseJcData<List<OrderPaymentp>>> observableTransformer, final NetModelCallback<List<OrderPaymentp>> netModelCallback, int i) {
        if (TextUtils.isEmpty(ChannelInfoMgr.getChannelInfo().getToadAgentDomain())) {
            netModelCallback.onFail("域名不能为空");
            return;
        }
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        OrderJcPaymentq orderJcPaymentq = new OrderJcPaymentq();
        orderJcPaymentq.setPage(i);
        orderJcPaymentq.setAppFlag(StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getToadAppFlag()));
        orderJcPaymentq.setAppUserId(sessionUser.getUserId() + "");
        orderJcPaymentq.setClientSecretKey(ChannelInfoMgr.getChannelInfo().getToadSecretKey());
        orderJcPaymentq.setClientApiKey(ChannelInfoMgr.getChannelInfo().getToadApiKey());
        long diffServerTime = SessionManager.getDefault().getDiffServerTime() * 1000;
        orderJcPaymentq.setCreateTimeBegin(TimesUtils.getEastEightTime(diffServerTime - 2505600000L));
        orderJcPaymentq.setCreateTimeEnd(TimesUtils.getEastEightTime(diffServerTime + DateUtils.ONE_DAY_MILLIONS));
        RetrofitUrlManager.getInstance().putDomain(ApiConstant.JC_URL, ChannelInfoMgr.getChannelInfo().getToadAgentDomain());
        ((Api) getApi(Api.class)).getOrderList(orderJcPaymentq).compose(observableTransformer).subscribe(new Consumer() { // from class: com.seven.movie.user.app.service.-$$Lambda$UserModelServiceImpl$nT37AMiWxIbRaum_f0unVusReGw
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UserModelServiceImpl.lambda$getOrderList$2(NetModelCallback.this, (BaseJcData) obj);
            }
        }, new Consumer() { // from class: com.seven.movie.user.app.service.-$$Lambda$UserModelServiceImpl$Yc93jkbthvRQUl_RphpZN-dD0Ek
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UserModelServiceImpl.lambda$getOrderList$3(NetModelCallback.this, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getOrderList$2(NetModelCallback netModelCallback, BaseJcData baseJcData) throws Exception {
        if (netModelCallback != null) {
            netModelCallback.onSuccess(baseJcData.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getOrderList$3(NetModelCallback netModelCallback, Throwable th) throws Exception {
        if (netModelCallback != null) {
            netModelCallback.onError(th);
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryQaTypePage(ObservableTransformer<BaseRep<QaTypeInfo>, BaseRep<QaTypeInfo>> observableTransformer, final NetModelCallback<QaTypeInfo> netModelCallback) {
        ((Api) getApi(Api.class)).queryQaTypePage(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<QaTypeInfo>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.16
            public void onSuccessHandler(QaTypeInfo qaTypeInfo) throws Exception {
                QATypeHelper.INSTANCE.cacheQAType(qaTypeInfo);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(qaTypeInfo);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void save(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, FeedBackNewq feedBackNewq) {
        ((Api) getApi(Api.class)).save(convertBaseReq(feedBackNewq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.17
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void workOrderMsgCount(ObservableTransformer observableTransformer, final NetModelCallback<Integer> netModelCallback) {
        ((Api) getApi(Api.class)).workOrderMsgCount(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.18
            public void onSuccessHandler(Integer num) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(8);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(8, num.intValue());
                EventBus.getDefault().post(true, EventBusHub.RED.FEED_BACK);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(8);
                EventBus.getDefault().post(true, EventBusHub.RED.FEED_BACK);
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryQa(ObservableTransformer observableTransformer, final NetModelCallback<List<QuestionQAp>> netModelCallback, BasePageReq basePageReq) {
        ((Api) getApi(Api.class)).queryQa(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<QuestionQAp>>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.19
            public void onSuccessHandler(List<QuestionQAp> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
                QuestionQAHelper.INSTANCE.cacheQuestionQA(list);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public Observable<BaseRep<List<FeedBackHistoryPageInfo>>> queryHistoryPage(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).queryHistoryPage(basePageReq);
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void logoutPhone(ObservableTransformer observableTransformer, final NetModelCallback<Double> netModelCallback, PhoneCheckq phoneCheckq) {
        ((Api) getApi(Api.class)).logoutPhone(convertBaseReq(phoneCheckq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Double>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.20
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void resetIdentifyCard(ObservableTransformer observableTransformer, final NetModelCallback<Double> netModelCallback, PhoneCheckq phoneCheckq) {
        ((Api) getApi(Api.class)).resetIdentifyCard(convertBaseReq(phoneCheckq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Double>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.21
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void phoneCaptchaSend(ObservableTransformer observableTransformer, final NetModelCallback<Double> netModelCallback, SendCodeq sendCodeq) {
        ((Api) getApi(Api.class)).getSendCode(convertBaseReq(sendCodeq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Double>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.22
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryIndexWork(ObservableTransformer observableTransformer, final NetModelCallback<List<FeedBackHistoryPageInfo>> netModelCallback) {
        ((Api) getApi(Api.class)).queryIndexWork(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<FeedBackHistoryPageInfo>>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.23
            public void onSuccessHandler(List<FeedBackHistoryPageInfo> list) throws Exception {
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void validateWorkOrder(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, int i) {
        ((Api) getApi(Api.class)).validateWorkOrder(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.24
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                if (StringUtils.emptyString(str).contains(ResultCode.FEEDBACK_LIKE_QUESTION)) {
                    StartActivityUtils.startChatOrder((String) this.mBaseResponse.getData());
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void queryUserVipInviteLogForCode(ObservableTransformer observableTransformer, final NetModelCallback<Promotionp> netModelCallback, String str) {
        ((Api) getApi(Api.class)).queryUserVipInviteLogForCode(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Promotionp>() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.25
            public void onSuccessHandler(Promotionp promotionp) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(promotionp);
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

    @Override // com.seven.movie.commonservice.user.service.UserModelService
    public void signature(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, String str) {
        ((Api) getApi(Api.class)).signature(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.user.app.service.UserModelServiceImpl.26
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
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

    public void setMessageCount(Map<String, Integer> map) {
        MessageCountp messageCountp = new MessageCountp();
        messageCountp.setMessageCount(map);
        if (messageCountp.getSystemCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(4);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(4);
        }
        if (messageCountp.getCommentCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(403);
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(403, messageCountp.getCommentCount());
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(403);
        }
        if (messageCountp.getFansCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(401);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(401);
        }
        if (messageCountp.getFeedBackCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(5);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(5);
        }
        if (messageCountp.getLikeCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(402);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(402);
        }
        if (messageCountp.getUserCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(6);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(6);
        }
        if (messageCountp.getRewardCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(404);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(404);
        }
        if (messageCountp.getApplyMoiveCount() > 0) {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(405);
        } else {
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(405);
        }
    }
}
