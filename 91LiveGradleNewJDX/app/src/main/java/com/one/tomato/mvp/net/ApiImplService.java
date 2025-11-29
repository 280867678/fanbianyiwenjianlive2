package com.one.tomato.mvp.net;

import com.one.tomato.entity.Ad;
import com.one.tomato.entity.AdLive;
import com.one.tomato.entity.AgentIncomeBean;
import com.one.tomato.entity.AgentPerformanceBean;
import com.one.tomato.entity.AgentPromoteRecordBean;
import com.one.tomato.entity.ApprealBean;
import com.one.tomato.entity.BalanceBean;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.ChangePoneVirify;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.entity.CommentList;
import com.one.tomato.entity.FeedbackOrderCheck;
import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.entity.GameBGLoginBean;
import com.one.tomato.entity.GameBalance;
import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.entity.GameTaskItem;
import com.one.tomato.entity.GameTypeData;
import com.one.tomato.entity.IncomeCenterAccount;
import com.one.tomato.entity.InspectRecord;
import com.one.tomato.entity.JCOrderMsg;
import com.one.tomato.entity.JCOrderRecord;
import com.one.tomato.entity.MainNotifyBean;
import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.entity.PeripheralBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.entity.RechargeFeedbackIssues;
import com.one.tomato.entity.RechargeOnlineUnCallback;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeOrderConfirm;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.RegisterGiftBean;
import com.one.tomato.entity.TTSts;
import com.one.tomato.entity.UpdateInfo;
import com.one.tomato.entity.VipHistory;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.entity.db.CountryDB;
import com.one.tomato.entity.db.GameRegisterUserBean;
import com.one.tomato.entity.db.InitAppInfo;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.LookTimeBean;
import com.one.tomato.entity.db.ShareParamsBean;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.entity.db.WebAppChannel;
import com.one.tomato.mvp.base.okhttp.RetrofitClient;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: ApiImplService.kt */
/* loaded from: classes3.dex */
public interface ApiImplService {
    public static final Companion Companion = Companion.$$INSTANCE;

    @FormUrlEncoded
    @POST("/app/advert/memberLogin")
    Observable<BaseResponse<Object>> activeApp(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/app/appeal/checkAccount")
    Observable<BaseResponse<Object>> apprealCheckAccount(@Field("account") String str, @Field("captchaCode") String str2);

    @FormUrlEncoded
    @POST("/app/appeal/checkPassword")
    Observable<BaseResponse<ApprealBean>> apprealCheckPassWord(@Field("account") String str, @Field("password") String str2, @Field("countryCode") String str3);

    @FormUrlEncoded
    @POST("/app/email/changeBindEmail")
    Observable<BaseResponse<Object>> bindChangeEmail(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/email/bindEmail")
    Observable<BaseResponse<Object>> bindEmail(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/withdraw/reApply")
    Observable<BaseResponse<Object>> cashPaymentAgain(@Field("orderId") String str, @Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/withdraw/reFund")
    Observable<BaseResponse<Object>> cashReturnAccount(@Field("orderId") String str, @Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/email/changeEmail/auth")
    Observable<BaseResponse<ChangePoneVirify>> changeEmailByVerify(@Field("memberId") int i, @Field("verifyCode") String str);

    @FormUrlEncoded
    @POST("/app/comment/authorDeleteComment")
    Observable<BaseResponse<Object>> delateAuthComment(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/comment/delete")
    Observable<BaseResponse<Object>> delateComment(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/support/isFaver")
    Observable<BaseResponse<Object>> faverPost(@Field("memberId") int i, @Field("articleId") int i2);

    @FormUrlEncoded
    @POST("/app/newFeedback/save")
    Observable<BaseResponse<Object>> feedbackRecharge(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/app/memberInfo/sendVerifyCode")
    Observable<BaseResponse<Object>> forgetPsBySendPhone(@Field("countryCode") String str, @Field("phone") String str2, @Field("moduleType") int i);

    @FormUrlEncoded
    @POST("/app/memberInfo/getUserInfo")
    Observable<BaseResponse<InitAppInfo>> getAppInfoFormService(@Field("deviceNo") String str, @Field("token") String str2, @Field("versionNo") String str3, @Field("parentInviteCode") String str4);

    @POST("/app/memberInfo/country")
    Observable<BaseResponse<ArrayList<CountryDB>>> getCountryList();

    @FormUrlEncoded
    @Headers({"serverType:report"})
    @POST("/app/article/initLookTimes")
    Observable<BaseResponse<LookTimeBean>> getLookTime(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/comment/commentList")
    Observable<BaseResponse<ArrayList<CommentList>>> getPostCommentList(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/sts/getToken")
    Observable<BaseResponse<TTSts>> getSTSToken(@Field("memberId") int i, @Field("md5") String str, @Field("fileSize") long j);

    @FormUrlEncoded
    @POST("/app/version/list")
    Observable<BaseResponse<UpdateInfo>> getUpdateInfo(@Field("versionNo") String str, @Field("packageId") String str2);

    @FormUrlEncoded
    @POST("/app/memberInfo/member")
    Observable<BaseResponse<UserInfo>> getUserInfoFormService(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/memberInfo/logout")
    Observable<BaseResponse<LoginInfo>> loginOut(@Field("deviceNo") String str, @Field("memberId") int i, @Field("token") String str2);

    @FormUrlEncoded
    @POST("/app/favor/save")
    Observable<BaseResponse<Object>> postCollect(@Field("memberId") int i, @Field("articleId") int i2);

    @FormUrlEncoded
    @POST("/app/favor/list")
    Observable<BaseResponse<ArrayList<PostList>>> postCollectPost(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<Object>> postCommentTumb(@Url String str, @Field("memberId") int i, @Field("commentId") int i2);

    @POST("/app/notice/newTopNoticeList")
    Observable<BaseResponse<ArrayList<MainNotifyBean>>> postHomeMainNotify();

    @FormUrlEncoded
    @Headers({"serverType:report"})
    @POST("/app/article/browser")
    Observable<BaseResponse<Object>> postUpdatePostBro(@Field("id") int i, @Field("memberId") int i2);

    @POST("/app/game/center/listMemberNameByRandom")
    Observable<BaseResponse<GameRegisterUserBean>> queryGameUser();

    @FormUrlEncoded
    @POST("/app/messageCenter/queryUnReadMessageCount")
    Observable<BaseResponse<String>> queryMyMessage(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/log/report")
    Observable<BaseResponse<Object>> reportCrashInfo(@Field("info") String str);

    @FormUrlEncoded
    @POST("/app/share/report")
    Observable<BaseResponse<Object>> reportPostShare(@Field("id") String str);

    @FormUrlEncoded
    @POST("/app/withdraw/queryProfitBalance")
    Observable<BaseResponse<IncomeCenterAccount>> requestAccountAll(@Field("memberId") int i);

    @GET("/app/advert/init")
    Observable<BaseResponse<Ad>> requestAd();

    @POST("/app/memberAgent/getAccount")
    Observable<BaseResponse<AgentPerformanceBean>> requestAgentAccount();

    @POST("/app/memberAgent/top")
    Observable<BaseResponse<AgentIncomeBean>> requestAgentIncomeTop();

    @FormUrlEncoded
    @POST("/app/memberAgent/getInviteProfitRecords")
    Observable<BaseResponse<ArrayList<AgentPromoteRecordBean>>> requestAgentPromoteRecord(@Field("pageNo") int i, @Field("pageSize") int i2);

    @FormUrlEncoded
    @POST("/app/payment/feedbackIsYN")
    Observable<BaseResponse<FeedbackOrderCheck>> requestCheckOrder(@Field("memberId") int i, @Field("orderId") String str);

    @FormUrlEncoded
    @POST("/app/movieAlbum/recommendDetail")
    Observable<BaseResponse<ArrayList<PostList>>> requestCinemaDetail(@FieldMap Map<String, Object> map);

    @POST("/app/article/movie/hot")
    Observable<BaseResponse<ArrayList<PostList>>> requestCinemaDetailHotPost();

    @FormUrlEncoded
    @POST("/app/article/movie/detail")
    Observable<BaseResponse<PostList>> requestCinemaInfo(@Field("id") int i, @Field("memberId") int i2);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<Object>> requestEx(@Url String str, @Field("amount") String str2, @Field("gameBrandId") String str3);

    @FormUrlEncoded
    @POST("/app/withdraw/transAgentBalanceToWallet")
    Observable<BaseResponse<Object>> requestExAgentToWallet(@Field("memberId") int i, @Field("amount") int i2);

    @FormUrlEncoded
    @POST("/app/walletGame/listWalletGameCfg")
    Observable<BaseResponse<ArrayList<RechargeExGame>>> requestExGameList(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/liveGame/queryBalance")
    Observable<BaseResponse<GameBalance>> requestGameBalance(@Field("memberId") int i, @Field("gameBrandId") String str);

    @FormUrlEncoded
    @POST("/app/liveGame/getGameToken")
    Observable<BaseResponse<GameBingBingToken>> requestGameBingBingToken(@Field("gameBrandId") String str);

    @FormUrlEncoded
    @POST("/app/game/center/listV3")
    Observable<BaseResponse<ArrayList<GameTypeData>>> requestGameCenterList(@FieldMap HashMap<String, Object> hashMap);

    @FormUrlEncoded
    @POST("/app/liveGame/daSheng/loginH5")
    Observable<BaseResponse<GameDaShengH5>> requestGameDaShengH5(@Field("memberId") int i, @Field("gameId") String str, @Field("type") int i2);

    @FormUrlEncoded
    @POST("/app/liveGame/daSheng/login")
    Observable<BaseResponse<GameDaShengWebapp>> requestGameDaShengWebapp(@Field("memberId") int i, @Field("gameId") String str);

    @FormUrlEncoded
    @POST("/app/task4game/list")
    Observable<BaseResponse<GameTaskItem>> requestGameTaskList(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/movieAlbum/recommend")
    Observable<BaseResponse<ArrayList<CinemaBean>>> requestHomeMovieAlbum(@Field("pageNo") int i, @Field("pageSize") int i2);

    @FormUrlEncoded
    @POST("/app/withdraw/money/balance")
    Observable<BaseResponse<BalanceBean>> requestIncomeAccountBalance(@Field("memberId") int i, @Field("accountType") int i2);

    @FormUrlEncoded
    @POST("/app/liveGame/recharge/auditList")
    Observable<BaseResponse<ArrayList<InspectRecord>>> requestInspectList(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/newFeedback/findFrequentQaList")
    Observable<BaseResponse<ArrayList<RechargeFeedbackIssues>>> requestIssues(@FieldMap HashMap<String, Object> hashMap);

    @Headers({"serverType:jc"})
    @POST
    Observable<JCOrderMsg> requestJCOrderMsg(@Url String str, @Body RequestBody requestBody);

    @Headers({"serverType:jc"})
    @POST
    Observable<JCOrderRecord> requestJCOrders(@Url String str, @Body RequestBody requestBody);

    @GET("/app/advert/live/init")
    Observable<BaseResponse<ArrayList<AdLive>>> requestLiveAd();

    @FormUrlEncoded
    @POST("/app/liveGame/h5common/login")
    Observable<BaseResponse<GameBGLoginBean>> requestLiveGameBGLogin(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<LoginInfo>> requestLogin(@Url String str, @FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/movieAlbum/listByPage")
    Observable<BaseResponse<ArrayList<CinemaBean>>> requestMovieAlbum(@Field("pageNo") int i, @Field("pageSize") int i2);

    @FormUrlEncoded
    @POST("/app/payment/getZXOrders")
    Observable<BaseResponse<ArrayList<RechargeOnlineUnCallback>>> requestOnlineProblemOrders(@Field("memberId") int i);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<Object>> requestPeriCollect(@Url String str, @Field("memberId") int i, @Field("uid") String str2);

    @FormUrlEncoded
    @POST("/app/lf/detail")
    Observable<BaseResponse<PeriDetailBean>> requestPeriDetail(@Field("uid") String str, @Field("memberId") int i);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<ArrayList<PeripheralBean>>> requestPeriHomeData(@Url String str, @FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse<Object>> requestPhoneCode(@Url String str, @Field("countryCode") String str2, @Field("phone") String str3, @Field("moduleType") int i);

    @FormUrlEncoded
    @POST("/app/payment/queryTomatoCoinBalance")
    Observable<BaseResponse<RechargeAccount>> requestRechargeAccount(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/payment/buyVIPUseBalance")
    Observable<BaseResponse<Object>> requestRechargeByPurse(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/payment/reCharge")
    Observable<BaseResponse<RechargeOrder>> requestRechargeOnline(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/payment/queryRechargeStatusByOrderId")
    Observable<BaseResponse<RechargeOrderConfirm>> requestRechargeOnlineConfirm(@FieldMap Map<String, Object> map);

    @POST("/app/payment/getLiveFaceValue")
    Observable<BaseResponse<ArrayList<RechargeTypeAndMoney>>> requestRechargeTypeAndMoneyList();

    @FormUrlEncoded
    @POST("/app/walletGame/recoveryFromGame")
    Observable<BaseResponse<Object>> requestRecycleAll(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/memberInfo/registerGift")
    Observable<BaseResponse<RegisterGiftBean>> requestRegisterGift(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/memberInfo/updateMemberInfo")
    Observable<BaseResponse<Object>> requestRegisterUpdate(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/upzhu/payMovie")
    Observable<BaseResponse<String>> requestRewardPay(@FieldMap Map<String, Object> map);

    @GET("/app/init/sysParam")
    Observable<BaseResponse<SystemParam>> requestSystemParams();

    @FormUrlEncoded
    @POST("/app/memberInfo/modify")
    Observable<BaseResponse<Object>> requestUpdateUserInfo(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/vip/buy/list")
    Observable<BaseResponse<ArrayList<VipHistory>>> requestVipHistory(@Field("memberId") int i, @Field("pageNo") int i2, @Field("pageSize") int i3);

    @POST("/app/vip/package/listOfWallet")
    Observable<BaseResponse<ArrayList<VipPackage>>> requestVipPackage();

    @POST("/app/mini/program/getChannel")
    Observable<BaseResponse<ArrayList<WebAppChannel>>> requestWebappChannel();

    @FormUrlEncoded
    @POST("/app/email/sendVerifyCode")
    Observable<BaseResponse<Object>> senMail(@Field("mail") String str, @Field("moduleType") int i);

    @FormUrlEncoded
    @POST("/app/acticleComments/save")
    Observable<BaseResponse<CommentList>> sendComment(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/acticleComments/save")
    Observable<BaseResponse<CommentList>> sendReplyComment(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/email/sendVerifyCodeByMemberId")
    Observable<BaseResponse<Object>> sendVerifyEmailCode(@Field("memberId") int i);

    @FormUrlEncoded
    @POST("/app/share/address")
    Observable<BaseResponse<ShareParamsBean>> shareApp(@Field("branch") int i);

    @FormUrlEncoded
    @POST("/app/share/list")
    Observable<BaseResponse<ShareParamsBean>> sharePost(@Field("memberId") int i, @Field("branch") int i2);

    @FormUrlEncoded
    @Headers({"serverType:report"})
    @POST("/app/advert/report")
    Observable<BaseResponse<Object>> uploadAD(@Field("adId") int i, @Field("memberId") int i2, @Field("type") int i3);

    @FormUrlEncoded
    @POST("/app/report/saveReportApplication")
    Observable<BaseResponse<Object>> uploadAppListInfo(@Field("json") String str);

    @FormUrlEncoded
    @Headers({"serverType:report"})
    @POST("/app/error/report")
    Observable<BaseResponse<Object>> uploadPlayError(@Field("errType") String str, @Field("errMsg") String str2);

    @FormUrlEncoded
    @POST("/app/memberInfo/saveQrCode")
    Observable<BaseResponse<Object>> uploadQRToServer(@Field("memberId") int i);

    @FormUrlEncoded
    @Headers({"serverType:report"})
    @POST("/app/init/usedTime")
    Observable<BaseResponse<Object>> uploadUseTime(@Field("time") long j, @Field("memberId") int i, @Field("userType") int i2);

    @FormUrlEncoded
    @POST("/app/report/article/half")
    Observable<BaseResponse<Object>> uploadVideoPlayHalf(@Field("articleId") int i, @Field("memberId") int i2);

    @FormUrlEncoded
    @POST("/app/report/article/whole")
    Observable<BaseResponse<Object>> uploadVideoPlayWhole(@Field("articleId") int i, @Field("memberId") int i2);

    @FormUrlEncoded
    @POST("/app/email/validateEmailCode")
    Observable<BaseResponse<ForgetPsSec>> varifyEmail(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/app/memberInfo/validatePhoneAndCode")
    Observable<BaseResponse<ForgetPsSec>> verifyPhoneCode(@FieldMap Map<String, Object> map);

    /* compiled from: ApiImplService.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ApiImplService getApiImplService() {
            Object create = RetrofitClient.getInstance().create(ApiImplService.class);
            Intrinsics.checkExpressionValueIsNotNull(create, "RetrofitClient.getInstan…iImplService::class.java)");
            return (ApiImplService) create;
        }
    }
}
