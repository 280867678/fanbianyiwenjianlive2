package com.niming.weipa.p272d;

import com.blankj.utilcode.util.EncodeUtils;
import com.blankj.utilcode.util.LogUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.p256b.AbsCallback;
import com.lzy.okgo.p256b.StringCallback;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.ActivityModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.utils.TestUtil;
import com.niming.weipa.utils.VideoUploadUtils;
import java.io.File;
import java.io.IOException;
import java.util.List;
import okhttp3.C6415ad;

/* renamed from: com.niming.weipa.d.c */
/* loaded from: classes2.dex */
public class HttpHelper {

    /* renamed from: a */
    public static String f27012a = "/api/v3";

    /* renamed from: b */
    private static HttpHelper f27013b;

    /* renamed from: c */
    private final String f27014c = "2";

    /* renamed from: a */
    public static HttpHelper m9008a() {
        if (f27013b == null) {
            f27013b = new HttpHelper();
        }
        return f27013b;
    }

    /* renamed from: a */
    public String m8999a(String str) {
        return "http://app.dylite.ipx.mx" + f27012a + str;
    }

    /* renamed from: a */
    public void m9004a(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/domain")).tag("getApiDomain")).execute(aVar);
    }

    /* renamed from: a */
    public void m8986a(String str, String str2, String str3, String str4, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/register-device")).tag("deviceRegister")).params("device_code", str, new boolean[0])).params("invite_code", str2, new boolean[0])).params("channel", str3, new boolean[0])).params("from", str4, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8979b(AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/version")).tag("getAppVersion")).params("platform", "A", new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8964c(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/startup")).tag("getAppSplashAd")).execute(aVar);
    }

    /* renamed from: d */
    public void m8955d(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/invitation/rules")).tag("getRewardRules")).execute(aVar);
    }

    /* renamed from: e */
    public void m8949e(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/monitor/m3u8ts")).tag("getMonitorM3U8")).execute(aVar);
    }

    /* renamed from: a */
    public C6415ad m8993a(String str, String str2) throws IOException {
        return ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/monitor/report")).tag("reportMonitor")).params(CacheEntity.KEY, str, new boolean[0])).params(TtmlNode.f17436c, str2, new boolean[0])).execute();
    }

    /* renamed from: a */
    public void m8991a(String str, String str2, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/feed-reply")).tag("replyFeedback")).params("feed_id", str, new boolean[0])).params("type", i, new boolean[0])).params(FirebaseAnalytics.C4012b.f22900N, str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m9005a(int i, String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/feed-reply-list")).tag("getMyFeedbackReplyList")).params("feed_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m9006a(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/feedback/mine")).tag("getMyFeedbackList")).params("page", i, new boolean[0])).params("limit", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8994a(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/feedback")).tag("addFeedback")).params("title", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8944f(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8999a("/share")).tag("clickShare")).execute(aVar);
    }

    /* renamed from: g */
    public void m8940g(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/question/lists")).tag("getFeedbackQuestionList")).execute(aVar);
    }

    /* renamed from: a */
    public void m9003a(File file, StringCallback eVar) {
        ((PostRequest) OkGo.m10364b(m8999a("/feedback/upload")).tag("uploadImage")).params("image", file).execute(eVar);
    }

    /* renamed from: b */
    public void m8978b(File file, StringCallback eVar) {
        ((PostRequest) OkGo.m10364b(m8999a("/topic/content-upload")).tag("uploadImage")).params("image", file).execute(eVar);
    }

    /* renamed from: a */
    public void m8983a(String str, String str2, List<String> list, List<String> list2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/feedback/create")).tag("commitFeedback")).params("title", str, new boolean[0])).params("contact", str2, new boolean[0])).params("keys", JSONUtil.m9780a(list), new boolean[0])).params("cover_filename", JSONUtil.m9780a(list2), new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8936h(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/notice")).tag("getAppNotice")).execute(aVar);
    }

    /* renamed from: a */
    public void m8996a(String str, AbsCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/view/auth")).tag("videoViewAuth")).params("video_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8981b(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/home")).tag("getHotVideoList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8966c(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/home-flow")).tag("getHotVideoList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8957d(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/home-recommend")).tag("getHotVideoWithAdList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8997a(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/comment/lists")).tag("getVideoCommentList")).params("video_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8974b(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/ad/comment/lists")).tag("getVideoAdCommentList")).params("ad_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8989a(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/comment")).tag("commentVideo")).params("video_id", str, new boolean[0])).params(FirebaseAnalytics.C4012b.f22900N, str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8971b(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/ad/comment")).tag("commentVideoAd")).params("ad_id", str, new boolean[0])).params(FirebaseAnalytics.C4012b.f22900N, str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8973b(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/appraise")).tag("appraiseVideo")).params("video_id", str, new boolean[0])).params("action", "recommend", new boolean[0])).params("status", "1", new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8960c(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/appraise")).tag("appraiseVideo")).params("video_id", str, new boolean[0])).params("action", "recommend", new boolean[0])).params("status", "0", new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8953d(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/ad/appraise")).tag("appraiseVideoAd")).params("ad_id", str, new boolean[0])).params("action", "recommend", new boolean[0])).params("status", "1", new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8947e(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/user/ad/appraise")).tag("notAppraiseVideoAd")).params("ad_id", str, new boolean[0])).params("action", "recommend", new boolean[0])).params("status", "0", new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m8932i(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/video/channel")).tag("getVideoChannels")).execute(aVar);
    }

    /* renamed from: f */
    public void m8942f(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/channel/save")).tag("saveVideoChannels")).params(CacheEntity.KEY, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m8928j(AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/keys/lists")).tag("getSeriesVideoTypes")).params("type", "XILIE", new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8961c(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/series/video-lists")).tag("getSeriesVideoList")).params("view_key_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8954d(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/search/video")).tag("getSearchResult")).params("title", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8948e(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/lists")).tag("getRecommendSearchResult")).params("play_count", "desc", new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8943f(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/recommend/user")).tag("getRecommendUserSearchResult")).params("play_count", "desc", new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8939g(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/recommend/topic")).tag("getRecommendDynamicSearchResult")).params("play_count", "desc", new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8951e(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/recommend/dynamic")).tag("getRecommendDynamicSearchResult")).params("play_count", "desc", new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8924k(AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/keys/lists")).tag("getRecommendSearchWords")).params("type", "SEARCH", new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8935h(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/search/lists")).tag("searchHotWords")).params("keywords", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8920l(AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/keys/lists")).tag("getDiscoveredTopInfo")).params("type", "FAXIAN1", new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8945f(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/keys/lists")).tag("getDiscoveredInfoList")).params("type", "FAXIAN2", new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8980b(int i, String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/lists")).tag("getDiscoveredDetailList")).params("play_count", "desc", new boolean[0])).params("key_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8965c(int i, String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/lists")).tag("getDiscoveredDetailList")).params("updateded_at", "desc", new boolean[0])).params("key_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8956d(int i, String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/lists")).tag("getDiscoveredDetailOtherList")).params("key_id", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8941g(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/lists")).tag("getDiscoveredDetailOriginalList")).params("is_coins", 1, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m8916m(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/vip/list")).tag("getVipCardList")).execute(aVar);
    }

    /* renamed from: n */
    public void m8912n(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/service/list")).tag("getServiceList")).execute(aVar);
    }

    /* renamed from: o */
    public void m8908o(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/coins-list")).tag("getCoinsPackageList")).execute(aVar);
    }

    /* renamed from: h */
    public void m8937h(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/order/list")).tag("getBuyVipCardRecordList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8938g(String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/vip")).tag("getBuyVipCardInfoList")).params("vip_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8988a(String str, String str2, String str3, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/order/add")).tag("submitOrder")).params("order_type", i, new boolean[0])).params("vc_id", str, new boolean[0])).params("u_wc_id", str2, new boolean[0])).params("pay_type", str3, new boolean[0])).params("device_type", "android", new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m8904p(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/pay-list")).tag("getPayLists")).execute(aVar);
    }

    /* renamed from: i */
    public void m8931i(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/auto-pay-list")).tag("getPayLists")).params("amount", str, new boolean[0])).params("order_type", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m8900q(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/info")).tag("getMyUserInfo")).execute(aVar);
    }

    /* renamed from: j */
    public void m8927j(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/recommend/list")).tag("getMyLikeVideoList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).params(FocusOnActivity.f28185e, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m8933i(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/invitation/list")).tag("getUserInviteList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8934h(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/mobile/verify-code")).tag("getVerifyCode")).params("mobile", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8987a(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/bind-mobile")).tag("bindPhone")).params("mobile", str, new boolean[0])).params("verification_key", str2, new boolean[0])).params("code", str3, new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m8929j(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/message/list")).tag("getUserMessageList")).params("page", i, new boolean[0])).params("type", "USER", new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8925k(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/message/list")).tag("getUserMessageList")).params("page", i, new boolean[0])).params("type", "SYSTEM", new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m8897r(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/message/list")).tag("getUserMessageList")).execute(aVar);
    }

    /* renamed from: i */
    public void m8930i(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/invitation/bind-code")).tag("bindInviteCode")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8970b(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/account/recallByMobile")).tag("findAccountByPhone")).params("mobile", str, new boolean[0])).params("verification_key", str2, new boolean[0])).params("code", str3, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8969b(String str, String str2, String str3, String str4, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/find-msg")).tag("findAccountByInfo")).params("username", str, new boolean[0])).params("order_no", str2, new boolean[0])).params("register_at", str3, new boolean[0])).params("remark", str4, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m8926j(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/account/recallByCard")).tag("findAccountByQrCode")).params("token", str, new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8922k(String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user-fans/count")).tag("getFansCount")).params(FocusOnActivity.f28185e, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8918l(String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user-follow/count")).tag("getFlowCount")).params(FocusOnActivity.f28185e, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8959c(String str, String str2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user-follow/status")).tag("getUserFollowStatus")).params(FocusOnActivity.f28185e, str, new boolean[0])).params("current_uid", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8952d(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user-follow")).tag("getUserFollow")).params(FocusOnActivity.f28185e, str, new boolean[0])).params("current_uid", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8946e(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user-unfollow")).tag("getUserUnFollow")).params(FocusOnActivity.f28185e, str, new boolean[0])).params("current_uid", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8992a(String str, String str2, int i, int i2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user-fans")).tag("getUserFans")).params(FocusOnActivity.f28185e, str2, new boolean[0])).params("current_uid", str, new boolean[0])).params(TtmlNode.f17438e, i, new boolean[0])).params("limit", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8972b(String str, String str2, int i, int i2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user-follow")).tag("getUserFollow")).params(FocusOnActivity.f28185e, str2, new boolean[0])).params("current_uid", str, new boolean[0])).params(TtmlNode.f17438e, i, new boolean[0])).params("limit", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m8914m(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/update-info")).tag("updateInfo")).params(CacheEntity.KEY, "nikename", new boolean[0])).params("value", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m8910n(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/update-info")).tag("updateInfoIntro")).params(CacheEntity.KEY, "intro", new boolean[0])).params("value", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m8906o(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/update-info")).tag("updateInfoIntro")).params(CacheEntity.KEY, "sex", new boolean[0])).params("value", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m8902p(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/update-info")).tag("updateInfoIntro")).params(CacheEntity.KEY, "birth", new boolean[0])).params("value", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m9001a(File file, AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8999a("/user/avatar/upload")).tag("avatarUpload")).params("avatar", file).execute(aVar);
    }

    /* renamed from: a */
    public C6415ad m9002a(File file, ProgressRequestBody.AbstractC4639b bVar) {
        try {
            return ((PostRequest) OkGo.m10364b(m8999a("/user/avatar/upload")).uploadInterceptor(bVar)).params("avatar", file).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: s */
    public void m8894s(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/welfare/unowned-lists")).tag("getWelfareCardUnOwnList")).execute(aVar);
    }

    /* renamed from: l */
    public void m8921l(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/welfare/unused-lists")).tag("getWelfareCardUnUseList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m8917m(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/welfare/invalid-lists")).tag("getWelfareCardiInvalidList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m8899q(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/get-welfare")).tag("exchangeWelfareCard")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m8891t(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/video/rank")).tag("getVideoRank")).execute(aVar);
    }

    /* renamed from: u */
    public void m8888u(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/activity/items")).tag("getActivityItems")).execute(aVar);
    }

    /* renamed from: v */
    public void m8886v(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/video/upload/type")).tag("getVideoUploadTypes")).execute(aVar);
    }

    /* renamed from: w */
    public void m8884w(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/upload/review-info")).tag("getUserUploadReviewInfo")).execute(aVar);
    }

    /* renamed from: x */
    public void m8882x(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/upload/count-info")).tag("getUserUploadCountInfo")).execute(aVar);
    }

    /* renamed from: a */
    public void m8985a(String str, String str2, String str3, String str4, String str5, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/upload/review-data")).tag("submitUserUploadReviewInfo")).params(FirebaseAnalytics.C4012b.f22900N, str, new boolean[0])).params("contact", str2, new boolean[0])).params("file_name", str3, new boolean[0])).params("file_path", str4, new boolean[0])).params("cover_oss_filename", str5, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m9000a(File file, AbsNoEHttpCallback bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String b = VideoUploadUtils.m6494b(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26850f));
        String a = EncodeUtils.m25977a(b);
        sb.append("&nonce=");
        sb.append(a);
        String str = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2) + b;
        LogUtils.m27671b("postwork", "===sign 原文:" + str);
        String upperCase = VideoUploadUtils.m6495a(str).toUpperCase();
        LogUtils.m27671b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        ((PostRequest) OkGo.m10364b(m8962c("upload" + sb.toString())).params("file", file).headers("dy_down", "true")).execute(bVar);
    }

    /* renamed from: b */
    public void m8976b(File file, AbsNoEHttpCallback bVar) {
        OkGo.m10364b(m8999a("/video/cover/upload")).params("image", file).execute(bVar);
    }

    /* renamed from: b */
    public C6415ad m8977b(File file, ProgressRequestBody.AbstractC4639b bVar) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("?platform=A");
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            sb.append("&timestamp=");
            sb.append(currentTimeMillis);
            String b = VideoUploadUtils.m6494b(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26850f));
            String a = EncodeUtils.m25977a(b);
            sb.append("&nonce=");
            sb.append(a);
            String str = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2) + b;
            LogUtils.m27671b("postwork", "===sign 原文:" + str);
            String upperCase = VideoUploadUtils.m6495a(str).toUpperCase();
            LogUtils.m27671b("postwork", "===sign md5:" + upperCase);
            sb.append("&sign=");
            sb.append(upperCase);
            return ((PostRequest) ((PostRequest) OkGo.m10364b(m8962c("upload" + sb.toString())).uploadInterceptor(bVar)).params("file", file).headers("dy_down", "true")).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private String m8962c(String str) {
        return "/遗弃方法" + str;
    }

    /* renamed from: c */
    public C6415ad m8963c(File file, ProgressRequestBody.AbstractC4639b bVar) {
        try {
            return ((PostRequest) OkGo.m10364b(m8999a("/video/cover/upload")).uploadInterceptor(bVar)).params("image", file).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public C6415ad m8990a(String str, String str2, long j, List<String> list, String str3, String str4, String str5, int i) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/video/upload/data")).params("title", str, new boolean[0])).params("cover_oss_filename", str2, new boolean[0])).params("duration", j, new boolean[0])).params("key_id", JSONUtil.m9780a(list), new boolean[0])).params("file_name", str3, new boolean[0])).params("file_path", str4, new boolean[0])).params("topic_id", str5, new boolean[0])).params("coins", i, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public void m8923k(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/video/upload/lists")).tag("getUserPostWorkList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).params(FocusOnActivity.f28185e, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8919l(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/buy/list")).tag("getUserBuyVideoList")).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).params(FocusOnActivity.f28185e, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m8896r(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/video/upload/destroy")).tag("deleteUserPostWork")).params("video_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: y */
    public void m8880y(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/wallet/info")).tag("getUserWalletInfo")).execute(aVar);
    }

    /* renamed from: n */
    public void m8913n(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/money/coins")).tag("coinExchangeMoney")).params("coins", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m8909o(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/wallet/record/list")).tag("getUserWalletRecordList")).params("page", i, new boolean[0])).params("limit", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m8905p(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/money/details")).tag("getMoneyDetail")).params("page", i, new boolean[0])).params("limit", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m8901q(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/coins/details")).tag("getMoneyDetail")).params("page", i, new boolean[0])).params("limit", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8958c(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/wallet/withdraw")).tag("getUserWalletWithdraw")).params("money", str, new boolean[0])).params("withdraw_type", 1, new boolean[0])).params("withdraw_name", str2, new boolean[0])).params("withdraw_alipayno", str3, new boolean[0])).params("device_type", "android", new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8968b(String str, String str2, String str3, String str4, String str5, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/wallet/withdraw")).tag("getUserWalletWithdraw")).params("money", str, new boolean[0])).params("withdraw_type", 2, new boolean[0])).params("withdraw_name", str2, new boolean[0])).params("withdraw_bankname", str3, new boolean[0])).params("withdraw_bankopen", str2, new boolean[0])).params("withdraw_cardno", str5, new boolean[0])).params("device_type", "android", new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute(aVar);
    }

    /* renamed from: z */
    public void m8878z(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/search/key-word")).tag("getUserWalletRecordList")).execute(aVar);
    }

    /* renamed from: r */
    public void m8898r(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video-cat/list")).tag("getVideoCatRecommendes")).params("page", i, new boolean[0])).params("limit", 100, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m8895s(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video-cat/recommendes")).tag("getVideoCatList")).params("limit", 20, new boolean[0])).params("page", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: A */
    public void m9016A(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/ad-banner")).tag("getAdBanner")).execute(aVar);
    }

    /* renamed from: B */
    public void m9014B(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/ad-detail")).tag("getAdDetail")).execute(aVar);
    }

    /* renamed from: C */
    public void m9013C(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/video-rank/list")).tag("getVideoRankList")).execute(aVar);
    }

    /* renamed from: m */
    public void m8915m(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video-rank")).tag("getVideoRank")).params("type", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 30, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m8911n(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/search/user")).tag("searchUser")).params("w", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m8907o(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/search/topic")).tag("searchTopic")).params("title", str, new boolean[0])).params("page", i, new boolean[0])).params("limit", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m9007a(int i, int i2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/topic")).tag("getTopicList")).params("page", i2, new boolean[0])).params("limit", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m8892t(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/topic/collect-add")).tag("topicCollectAdd")).params("topic_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: u */
    public void m8889u(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/topic/collect-del")).tag("topicCollectDel")).params("topic_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: v */
    public void m8887v(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/user/info")).tag("getUserInfoById")).params("uid", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m8893s(String str, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/exchange-info")).tag("getExchangeCodeInfo")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m8890t(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/exchange")).tag("exchangeCode")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8984a(String str, String str2, List<String> list, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m10364b(m8999a("/topic/content-add")).tag("topicContentAdd");
        if (list == null) {
            ((PostRequest) ((PostRequest) postRequest.params("title", str, new boolean[0])).params("topic_id", str2, new boolean[0])).execute(aVar);
        } else {
            ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("title", str, new boolean[0])).params("topic_id", str2, new boolean[0])).params("resource", JSONUtil.m9780a(list), new boolean[0])).execute(aVar);
        }
    }

    /* renamed from: D */
    public void m9012D(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/invite-link")).tag("getInviteLink")).execute(aVar);
    }

    /* renamed from: p */
    public void m8903p(String str, int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/activity/rank")).tag("getActivityRank")).params(CacheEntity.KEY, str, new boolean[0])).params("page", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8998a(String str, int i, int i2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/activity/rank")).tag("getActivityDynamicRank")).params(CacheEntity.KEY, str, new boolean[0])).params("topic", i, new boolean[0])).params("page", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: w */
    public void m8885w(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/video/buy")).tag("videoBuy")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: x */
    public void m8883x(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/game/index-tiger")).tag("index_tiger")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8950e(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/game/play")).tag("tiger_play")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).params("json_data", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: y */
    public void m8881y(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/game/index-news")).tag("tiger_notice")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8982b(int i, int i2, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/game/my-prize")).tag("tiger_my_prize")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).params("page", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: E */
    public void m9011E(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/user/game/task")).tag("game_task")).execute(aVar);
    }

    /* renamed from: z */
    public void m8879z(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/user/task/get")).tag("task_get")).params("task_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8967c(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/game/convert-prize")).tag("convert_prize")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).params("prizero_sid", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: A */
    public void m9017A(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/game/convert-list")).tag("convert_list")).params(ActivityModel.ACTIVITY_ID, i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8995a(String str, HttpParams httpParams, AbsCallback aVar) {
        ((GetRequest) OkGo.m10368a(str).params(httpParams)).execute(aVar);
    }

    /* renamed from: b */
    public C6415ad m8975b(String str) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8999a("/crash-log")).params("error_message", str, new boolean[0])).params("platform", "A", new boolean[0])).params("device_code", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: B */
    public void m9015B(int i, AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8999a("/video/info")).tag("userInfo2")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: F */
    public void m9010F(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/ad-game")).tag("adGame")).execute(aVar);
    }

    /* renamed from: G */
    public void m9009G(AbsHttpCallback aVar) {
        ((GetRequest) OkGo.m10368a(m8999a("/chess/url")).tag("chessUrl")).execute(aVar);
    }
}
