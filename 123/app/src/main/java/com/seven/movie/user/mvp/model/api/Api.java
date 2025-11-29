package com.seven.movie.user.mvp.model.api;

import com.seven.movie.commondata.entity.rep.SignUpq;
import com.seven.movie.commondata.entity.req.RedCountq;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.entity.ResgisterShowq;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.HistoryRecordp;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.user.bean.Avatarp;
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
import com.seven.movie.user.mvp.model.entity.proxy.OrderInfoResponse;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfoTaskp;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import com.seven.movie.user.mvp.model.entity.rep.Redemptionp;
import com.seven.movie.user.mvp.model.entity.rep.SignUpBeforep;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import com.seven.movie.user.mvp.model.entity.req.RedemptionCodeListq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import com.seven.movie.user.mvp.model.entity.req.UpLoginReq;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes5.dex */
public interface Api {
    @POST("/api/app/member/user/changeAppAgentStatus")
    Observable<BaseRep> changeAppAgentStatus(@Body BaseReq baseReq);

    @POST("/api/app/member/user/checkBeforeSignUp")
    Observable<BaseRep<SignUpBeforep>> checkBeforeSignUp(@Body BaseReq<SignUpq> baseReq);

    @POST("/api/app/video/createCenter/createCenter")
    Observable<BaseRep<CreationInfo>> createCenter(@Body BaseReq baseReq);

    @POST("/api/app/video/createCenter/createCenterRank")
    Observable<BaseRep<List<CreatorRankInfop>>> createCenterRank(@Body BasePageReq basePageReq);

    @POST("/api/app/video/likes/removeHistory")
    Observable<BaseRep> deleteHistoryInfo(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/fastSignIn")
    Observable<BaseRep<Loginp>> fastLogin(@Body BaseReq<FastLoginq> baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/agent/home/findSettlement")
    Observable<BaseRep<WalletBalancep>> findSettlement(@Body BaseReq baseReq);

    @POST("/api/app/member/user/invitationBind")
    Observable<BaseRep<ResgisterShowq>> getBindInfo(@Body BaseReq<String> baseReq);

    @POST("/api/app/video/shortvideo/getFeedbackUploadToken")
    Observable<BaseRep<UploadTokenFeedBackResponse>> getFeedbackUploadToken(@Body BaseReq baseReq);

    @POST("/api/app/member/user/queryAllFunctionConfig")
    Observable<BaseRep<FunctionInfoTaskp>> getFunctionInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/likes/queryPlayHistory")
    Observable<BaseRep<List<PVideoPage>>> getHistoryInfo(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/member/user/signOut")
    Observable<BaseRep<Loginp>> getLogout(@Body BaseReq baseReq);

    @POST("/api/app/member/message/queryUserMessage")
    Observable<BaseRep<Messagep>> getMessage(@Body BaseReq<Messageq> baseReq);

    @POST("/api/app/member/message/getMsgRedDot")
    Observable<BaseRep<Map<String, Integer>>> getMsgRedDot(@Body BaseReq baseReq);

    @Headers({"Domain-Name: jc_url", "version:1.0.0"})
    @POST("/application/public/order/list")
    Observable<BaseJcData<List<OrderPaymentp>>> getOrderList(@Body OrderJcPaymentq orderJcPaymentq);

    @POST("/api/app/pay/platform/findPayWay")
    Observable<BaseRep<PaymentTypep>> getPaymentTypes(@Body BaseReq baseReq);

    @POST("/api/app/member/user/queryUserVipInviteLog")
    Observable<BaseRep<List<Promotionp>>> getPromotionInfos(@Body BasePageReq basePageReq);

    @POST("/api/app/member/user/queryEverydayTask")
    Observable<BaseRep<List<EveryDayTaskp>>> getQueryTask(@Body BaseReq baseReq);

    @Headers({"Domain-Name: jc_url", "version:1.0.0"})
    @POST(ApiConstant.MESSAGE_GET)
    Observable<RedCountp> getRedCount(@Body RedCountq redCountq);

    @POST("/api/app/member/user/phoneCaptchaSend")
    Observable<BaseRep> getSendCode(@Body BaseReq<SendCodeq> baseReq);

    @POST("/api/app/member/user/queryDetail")
    Observable<BaseRep<UserInfop>> getUserInfo(@Body BaseReq baseReq);

    @POST("/api/app/member/user/identifyCardSignIn")
    Observable<BaseRep<IdentifyLoginp>> identifyCardSignIn(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/identifyCardSwitch")
    Observable<BaseRep<Integer>> identifyCardSwitch(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/user/newSignUpChecking")
    Observable<BaseRep<PhoneCheckp>> isPhoneCheck(@Body BaseReq<PhoneCheckq> baseReq);

    @POST("/api/app/member/user/accountSignIn")
    Observable<BaseRep<Loginp>> login(@Body BaseReq<Loginq> baseReq);

    @POST("/api/app/member/user/reset/logoutPhone")
    Observable<BaseRep<Double>> logoutPhone(@Body BaseReq<PhoneCheckq> baseReq);

    @Headers({"Domain-Name: PROXY_ORDER"})
    @POST("{Path}")
    Observable<OrderInfoResponse> orderList(@Path("Path") String str, @Body HashMap hashMap);

    @POST("/api/app/member/user/phonePassForgot")
    Observable<BaseRep> passwordForget(@Body BaseReq<PasswordForgetq> baseReq);

    @POST("/api/app/video/likes/queryAllHistory")
    Observable<BaseRep<HistoryRecordp>> queryAllHistory(@Body BaseReq baseReq);

    @POST("/api/app/video/qa/queryEditCreateList")
    Observable<BaseRep<List<EditingSkillp>>> queryEditCreateList(@Body BaseReq baseReq);

    @POST("/api/app/video/qa/queryEditToolsList")
    Observable<BaseRep<List<EditToolsInfo>>> queryEditToolsList(@Body BasePageReq basePageReq);

    @POST("/api/app/member/workorder/queryHistoryPage")
    Observable<BaseRep<List<FeedBackHistoryPageInfo>>> queryHistoryPage(@Body BasePageReq basePageReq);

    @POST("/api/app/video/qa/queryHowMakeMoney")
    Observable<BaseRep<List<MakeMoneyp>>> queryHowMakeMoney(@Body BasePageReq basePageReq);

    @POST("/api/app/member/workorder/queryIndexWork")
    Observable<BaseRep<List<FeedBackHistoryPageInfo>>> queryIndexWork(@Body BaseReq baseReq);

    @POST("/api/app/video/qa/queryQa")
    Observable<BaseRep<List<QuestionQAp>>> queryQa(@Body BasePageReq basePageReq);

    @POST("/api/app/member/workorder/queryQaTypePage")
    Observable<BaseRep<QaTypeInfo>> queryQaTypePage(@Body BaseReq baseReq);

    @POST("/api/app/member/message/queryTypeUserMessage")
    Observable<BaseRep<MessageNewp>> queryTypeUserMessage(@Body BasePageReq<Messageq> basePageReq);

    @POST("/api/app/member/user/queryUserAgentCodeByPage")
    Observable<BaseRep<List<RedemptionMyCodep>>> queryUserAgentCodes(@Body BasePageReq basePageReq);

    @POST("/api/app/member/user/queryUserAvatar")
    Observable<BaseRep<List<Avatarp>>> queryUserAvatar(@Body BaseReq baseReq);

    @POST("/api/app/member/message/queryUserMessageHome")
    Observable<BaseRep<Map<String, Integer>>> queryUserMessageHome(@Body BaseReq baseReq);

    @POST("/api/app/member/user/queryUserActivityCodePage")
    Observable<BaseRep<List<RedemptionCodep>>> queryUserRedemption(@Body BasePageReq<RedemptionCodeListq> basePageReq);

    @POST("/api/app/member/user/queryUserVipInviteLogForCode")
    Observable<BaseRep<Promotionp>> queryUserVipInviteLogForCode(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/phoneSignUp")
    Observable<BaseRep<Loginp>> registerPhone(@Body BaseReq<Registerq> baseReq);

    @POST("/api/app/member/user/reset/resetIdentifyCard")
    Observable<BaseRep<Double>> resetIdentifyCard(@Body BaseReq<PhoneCheckq> baseReq);

    @POST("/api/app/member/workorder/save")
    Observable<BaseRep<String>> save(@Body BaseReq<FeedBackNewq> baseReq);

    @POST("/api/app/video/info/searchUserVodOptScoll")
    Observable<BaseRep<List<SearchResultUserInfop>>> searchUserVodOptScoll(@Body BasePageReq basePageReq);

    @POST("/api/app/member/user/exchangeUserActivityCode")
    Observable<BaseRep<Redemptionp>> setRedemption(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/setUserAvatar")
    Observable<BaseRep> setUserAvatar(@Body BaseReq<Long> baseReq);

    @POST("/api/app/member/user/setUserNickname")
    Observable<BaseRep> setUserNickname(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/signature")
    Observable<BaseRep> signature(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/feedback/submitFeedback")
    Observable<BaseRep<Boolean>> submitFeedback(@Body BaseReq<Feedbackq> baseReq);

    @POST("/api/app/member/user/upVideoLoginTokenBind")
    Observable<BaseRep<Object>> upVideoLoginTokenBind(@Body BaseReq<UpLoginReq> baseReq);

    @POST("/api/app/member/user/updateUserGender")
    Observable<BaseRep> updateUserGender(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/uploadAvatar")
    Observable<BaseRep> uploadAvatar(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/workorder/validateWorkOrder")
    Observable<BaseRep<String>> validateWorkOrder(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/workorder/workOrderMsgCount")
    Observable<BaseRep<Integer>> workOrderMsgCount(@Body BaseReq baseReq);

    @POST("/api/app/member/user/yellowSwitch")
    Observable<BaseRep<Integer>> yellowSwitch(@Body BaseReq<Integer> baseReq);
}
