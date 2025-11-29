package com.seven.movie.commonservice.user.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.HistoryRecordp;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.user.bean.BaseJcData;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.commonservice.user.bean.EditToolsInfo;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.bean.FeedBackNewq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.bean.IdentifyLoginp;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.commonservice.user.bean.Messagep;
import com.seven.movie.commonservice.user.bean.Messageq;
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
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public interface UserModelService extends ModelService {
    void changeAppAgentStatus(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback);

    void createCenter(ObservableTransformer observableTransformer, NetModelCallback<CreationInfo> netModelCallback);

    Observable<BaseRep<List<CreatorRankInfop>>> createCenterRank(BasePageReq basePageReq);

    void createCenterRank(ObservableTransformer observableTransformer, NetModelCallback<List<CreatorRankInfop>> netModelCallback, BasePageReq basePageReq);

    void findSettlement(ObservableTransformer observableTransformer, NetModelCallback<WalletBalancep> netModelCallback);

    void getFeedbackUploadToken(ObservableTransformer observableTransformer, NetModelCallback<UploadTokenFeedBackResponse> netModelCallback);

    void getMessageInfo(ObservableTransformer observableTransformer, NetModelCallback<Messagep> netModelCallback, Messageq messageq);

    void getMsgRedDot(ObservableTransformer observableTransformer, NetModelCallback<Map<String, Integer>> netModelCallback);

    void getOrderList(ObservableTransformer<BaseJcData<List<OrderPaymentp>>, BaseJcData<List<OrderPaymentp>>> observableTransformer, NetModelCallback<List<OrderPaymentp>> netModelCallback, int i);

    void getPaymentTypes(ObservableTransformer observableTransformer, NetModelCallback<PaymentTypep> netModelCallback);

    void getRedCountInfo(ObservableTransformer observableTransformer, NetModelCallback<RedCountp> netModelCallback);

    void getUserInfo(ObservableTransformer observableTransformer, NetModelCallback<UserInfop> netModelCallback);

    void identifyCardSignIn(ObservableTransformer observableTransformer, NetModelCallback<IdentifyLoginp> netModelCallback, String str);

    void identifyCardSwitch(ObservableTransformer observableTransformer, NetModelCallback<Integer> netModelCallback, Integer num);

    void logoutPhone(ObservableTransformer observableTransformer, NetModelCallback<Double> netModelCallback, PhoneCheckq phoneCheckq);

    void phoneCaptchaSend(ObservableTransformer observableTransformer, NetModelCallback<Double> netModelCallback, SendCodeq sendCodeq);

    void queryAllHistory(ObservableTransformer observableTransformer, NetModelCallback<HistoryRecordp> netModelCallback);

    Observable<BaseRep<List<EditToolsInfo>>> queryEditToolsList(BasePageReq basePageReq);

    Observable<BaseRep<List<FeedBackHistoryPageInfo>>> queryHistoryPage(BasePageReq basePageReq);

    void queryIndexWork(ObservableTransformer observableTransformer, NetModelCallback<List<FeedBackHistoryPageInfo>> netModelCallback);

    void queryQa(ObservableTransformer observableTransformer, NetModelCallback<List<QuestionQAp>> netModelCallback, BasePageReq basePageReq);

    void queryQaTypePage(ObservableTransformer<BaseRep<QaTypeInfo>, BaseRep<QaTypeInfo>> observableTransformer, NetModelCallback<QaTypeInfo> netModelCallback);

    Observable<BaseRep<MessageNewp>> queryTypeUserMessage(BasePageReq<Messageq> basePageReq);

    void queryUserMessageHome(ObservableTransformer observableTransformer, NetModelCallback<Map<String, Integer>> netModelCallback);

    void queryUserVipInviteLogForCode(ObservableTransformer observableTransformer, NetModelCallback<Promotionp> netModelCallback, String str);

    void resetIdentifyCard(ObservableTransformer observableTransformer, NetModelCallback<Double> netModelCallback, PhoneCheckq phoneCheckq);

    void save(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback, FeedBackNewq feedBackNewq);

    Observable<BaseRep<List<SearchResultUserInfop>>> searchUserVodOptScoll(BasePageReq basePageReq);

    void signature(ObservableTransformer observableTransformer, NetModelCallback netModelCallback, String str);

    void submitFeedback(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, Feedbackq feedbackq);

    void validateWorkOrder(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback, int i);

    void workOrderMsgCount(ObservableTransformer observableTransformer, NetModelCallback<Integer> netModelCallback);

    void yellowSwitch(ObservableTransformer observableTransformer, NetModelCallback<Integer> netModelCallback, Integer num);
}
