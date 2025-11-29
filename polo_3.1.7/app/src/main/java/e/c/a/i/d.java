package e.c.a.i;

import android.content.Context;
import android.support.transition.Transition;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.bean.ResponseJsonBean;
import com.blmvl.blvl.bean.UploadVideoBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.PostRequest;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.f.h0;
import e.c.a.k.b0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.f.a.d.m0;
import e.f.a.d.n0;
import e.f.a.d.t;
import java.util.List;
import java.util.Map;
import me.pzyhe.gdlrup.R;

/* compiled from: HttpUtil.java */
/* loaded from: classes.dex */
public class d {

    /* compiled from: HttpUtil.java */
    /* loaded from: classes.dex */
    public static class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e.c.a.h.a f8535a;

        public a(e.c.a.h.a aVar) {
            this.f8535a = aVar;
        }

        @Override // e.c.a.i.a
        public void onError() {
            e.c.a.h.a aVar = this.f8535a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            e.c.a.h.a aVar = this.f8535a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            e.c.a.h.a aVar = this.f8535a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                b0.D().c(str);
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject != null) {
                    b0.D().a(parseObject.getIntValue("watch_is_fee_count"));
                    int intValue = parseObject.getIntValue("watch_count");
                    if (intValue > 0) {
                        b0.D().d(intValue);
                    }
                    long longValue = parseObject.getLongValue("timestamp");
                    long w = b0.D().w();
                    b0.D().k(parseObject.getString("feature_page_ads"));
                    if (longValue != w) {
                        b0.D().b(longValue);
                        b0.D().d();
                        b0.D().c();
                    }
                    b0.D().b(parseObject.getIntValue("game_bottom_nav_show"));
                }
                ConfigBean configBean = (ConfigBean) JSON.parseObject(str, ConfigBean.class);
                if (configBean != null && !TextUtils.isEmpty(configBean.getSpareUrls())) {
                    b0.D().i(configBean.getSpareUrls());
                }
                if (this.f8535a != null) {
                    this.f8535a.a(configBean);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                e.c.a.h.a aVar = this.f8535a;
                if (aVar != null) {
                    aVar.a(null);
                }
            }
        }
    }

    /* compiled from: HttpUtil.java */
    /* loaded from: classes.dex */
    public static class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e.c.a.h.a f8536a;

        public b(e.c.a.h.a aVar) {
            this.f8536a = aVar;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            e.c.a.h.a aVar = this.f8536a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            e.c.a.h.a aVar = this.f8536a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            e.c.a.h.a aVar = this.f8536a;
            if (aVar != null) {
                aVar.a(null);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                b0.D().j(str);
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject != null) {
                    int intValue = parseObject.getIntValue("can_watch");
                    if (intValue >= 0) {
                        b0.D().c(intValue);
                    }
                    long longValue = parseObject.getLongValue("expired_at");
                    if (longValue > 0) {
                        b0.D().a(longValue);
                    }
                    b0.D().a(parseObject.getBooleanValue("isCanWatchLive"));
                    b0.D().c(parseObject.getBooleanValue("isRealUser"));
                }
                UserBean userBean = (UserBean) JSON.parseObject(str, UserBean.class);
                if (userBean != null) {
                    if (this.f8536a != null) {
                        this.f8536a.a(userBean);
                        d.d(str);
                    }
                } else if (this.f8536a != null) {
                    this.f8536a.a(null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: HttpUtil.java */
    /* loaded from: classes.dex */
    public static class c implements SLLiveSDK.LiveSDKLoginCallbackListener {
        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginFailListener(Context context) {
            t.a("---------onLoginFail---------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginSuccessListener(Context context) {
            t.a("---------onLoginSuccess---------");
        }
    }

    /* compiled from: HttpUtil.java */
    /* renamed from: e.c.a.i.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0076d extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8537a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.c.a.h.a f8538b;

        public C0076d(int i2, e.c.a.h.a aVar) {
            this.f8537a = i2;
            this.f8538b = aVar;
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(AppContext.a(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                JSONObject parseObject = JSON.parseObject(str);
                int intValue = parseObject.getIntValue("is_attention");
                String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                if (!TextUtils.isEmpty(string)) {
                    m0.c(AppContext.a(), string);
                }
                h.a.a.c.d().a(new FollowEvent(this.f8537a, intValue));
                if (this.f8538b != null) {
                    this.f8538b.a(Integer.valueOf(intValue));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void b(String str) {
        e.c.a.i.b.b().a(str);
    }

    public static HttpParams c(String str) {
        HttpParams a2 = a();
        a2.put("type", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void d(String str) {
        try {
            JSONObject parseObject = JSON.parseObject(str);
            String string = parseObject.getString("zbToken");
            String string2 = parseObject.getString("zbUid");
            UserBean userBean = (UserBean) JSON.parseObject(str, UserBean.class);
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(string2);
            userEntity.setName(userBean.getNickname());
            userEntity.setAvatar(userBean.getAvatar_url());
            userEntity.setToken(string);
            userEntity.setIsRisk("0");
            userEntity.setSex(String.valueOf(userBean.getSexType()));
            UserInfoManager.getInstance().loadUserInfo(userEntity);
            SLLiveSDK.getSingleton().loginSDK(AppContext.a(), new c());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static HttpParams e() {
        HttpParams a2 = a();
        a(a2);
        return a2;
    }

    public static void f(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/videoincome/hottest", "getHotWorkIncomeList").params(h(i2))).execute(aVar);
    }

    public static void g(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/videoincome/newest", "getLatestWorkIncomeList").params(i(i2))).execute(aVar);
    }

    public static void h(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/users/creatorStudy", "getCreateCourse");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams i(int i2) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams j(int i2) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void k(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/toggle_like", "likeVideoCollectAction").params(n(i2))).execute(aVar);
    }

    public static HttpParams l(int i2) {
        HttpParams a2 = a();
        a2.put("to_uid", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void m(e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/product/list", "getSystemNoticeList").params(f())).execute(aVar);
    }

    public static void n(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/mv/preUpload", "prePostVideo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void o(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/users/yqzq", "getPromoteEarnData");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams p(int i2) {
        HttpParams a2 = a();
        a2.put("to_uid", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void q(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/search/conf", "getSearchNormalInfo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams r(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams s(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void t(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/Topcreator/recommend", "get_video_creator_recommend");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void u(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/topvideo/commentTop1", "getVideoHotTalk");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void v(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/videoIncome/videoProfit", "getFollowList");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void w(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/creator/preCheck", "getVideoMakerConditions");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void x(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/creator/info", "getVideoMakerHomePageInfo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void y(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/p/getAccount", "getWithdrawAccount");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams a() {
        HttpParams httpParams = new HttpParams();
        httpParams.put("oauth_type", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME, new boolean[0]);
        httpParams.put("oauth_id", b0.D().i(), new boolean[0]);
        httpParams.put(LitePalParser.NODE_VERSION, n0.a(AppContext.a()), new boolean[0]);
        if (AppUser.getInstance().getUser() == null || TextUtils.isEmpty(AppUser.getInstance().getUser().getToken())) {
            httpParams.put("token", "", new boolean[0]);
        } else {
            httpParams.put("token", AppUser.getInstance().getUser().getToken(), new boolean[0]);
        }
        httpParams.put("new_player", "fx", new boolean[0]);
        httpParams.put("bundle_id", AppContext.a().getPackageName(), new boolean[0]);
        return httpParams;
    }

    public static HttpParams b() {
        HttpParams a2 = a();
        a(a2);
        return a2;
    }

    public static void e(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/ChargeVideo/index", "getCoinVideoBaseData");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void b(e.c.a.h.a<UserBean> aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/getBaseInfo", "getBaseInfo").params(b())).execute(new b(aVar));
    }

    public static HttpParams c() {
        HttpParams a2 = a();
        a2.put("type", 2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams f() {
        HttpParams a2 = a();
        a2.put("type", 1, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams g(String str) {
        HttpParams a2 = a();
        a2.put("aff", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams h(int i2) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void i(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/getUserHome", "get_user_info").params(l(i2))).execute(aVar);
    }

    public static void j(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/listmvOfTopic", "getVideoCollectDetail").params(m(i2))).execute(aVar);
    }

    public static HttpParams k(int i2) {
        HttpParams a2 = a();
        a2.put("mv_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void l(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/works/upShelves", "onShelf").params(o(i2))).execute(aVar);
    }

    public static void m(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/works/downShelves", "removeShelf").params(q(i2))).execute(aVar);
    }

    public static void n(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/system/appclick", "appDownloadClick").params(r(i2))).execute(aVar);
    }

    public static HttpParams o(int i2) {
        HttpParams a2 = a();
        a2.put("mv_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void p(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/comments/saoTalk", "getSaoTalkList");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams q(int i2) {
        HttpParams a2 = a();
        a2.put("mv_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void r(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/tab/category", "getSortTag");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void s(e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/uploadAnswer", "getUploadRuleAnswer").params(g())).execute(aVar);
    }

    public static HttpParams t(int i2) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams e(String str, String str2) {
        HttpParams a2 = a();
        a2.put("nickname", str, new boolean[0]);
        a2.put("person_signnatrue", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void b(String str, String str2, String str3, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b(str, str).params(a(i2, str2, str3))).execute(aVar);
    }

    public static void c(String str, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/system/exchange", "writeExchangeCode").params(f(str))).execute(aVar);
    }

    public static HttpParams f(String str) {
        HttpParams a2 = a();
        a2.put("code", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void g(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/users/getSMSCountry", "get_country_code");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void h(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/proxy/userMoney", "getPromoteIncomeInfo").params(j(i2))).execute(aVar);
    }

    public static void i(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/game/productList", "getGameProduct");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void j(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/game/drawConf", "getGameWithdrawInfo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void k(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/home/verifyUrl", "getGraphVerifyCode");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void l(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/tab/index", "getHomePageSortInfo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams m(int i2) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams n(int i2) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void o(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/toggleTop", "toggleTop").params(s(i2))).execute(aVar);
    }

    public static void p(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/toggle_top", "topVideoCollectAction").params(t(i2))).execute(aVar);
    }

    public static void q(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/userbuy/checkByTicket", "ticketBuyCoinVideo").params(k(i2))).execute(aVar);
    }

    public static HttpParams b(String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("mobile_prefix", str, new boolean[0]);
        a2.put("phone", str2, new boolean[0]);
        a2.put("verify_code", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void c(String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/sms", "getFindPwdCode").params(b(str, str2, str3))).execute(aVar);
    }

    public static HttpParams e(String str) {
        HttpParams a2 = a();
        a2.put("thumb", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void f(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/login", "switch_account").params(c(str, str2))).execute(aVar);
    }

    public static void g(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/personal", "updateUserInfo").params(e(str, str2))).execute(aVar);
    }

    public static void h(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/hasPhone", "verify_phone_num").params(d(str, str2))).execute(aVar);
    }

    public static HttpParams a(HttpParams httpParams) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : httpParams.urlParamsMap.entrySet()) {
                jSONObject.put(entry.getKey(), (Object) entry.getValue().get(0));
            }
            httpParams.urlParamsMap.clear();
            JSONObject parseObject = JSON.parseObject(e.c.a.i.c.a(jSONObject.toJSONString()));
            httpParams.put("timestamp", parseObject.getString("timestamp"), new boolean[0]);
            httpParams.put(CacheEntity.DATA, parseObject.getString(CacheEntity.DATA), new boolean[0]);
            httpParams.put("sign", parseObject.getString("sign"), new boolean[0]);
            t.a("請求參數加密後=====" + httpParams.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return httpParams;
    }

    public static HttpParams c(String str, String str2) {
        HttpParams a2 = a();
        a2.put("phone", str, new boolean[0]);
        a2.put("password", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void e(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/watching", "submit_play_data").params(a(str, b0.D().w(), str2))).execute(aVar);
    }

    public static void f(e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/report_type", "complaintOptionsList").params(d())).execute(aVar);
    }

    public static HttpParams g() {
        HttpParams a2 = a();
        a(a2);
        return a2;
    }

    public static void b(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/login_account", "loginAction").params(a(str, str2))).execute(aVar);
    }

    public static void d(e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/product/list", "getCoinRechargeList").params(c())).execute(aVar);
    }

    public static HttpParams g(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams f(int i2) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a2.put("limit", 24, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams c(String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("phone", str, new boolean[0]);
        a2.put("password", str2, new boolean[0]);
        a2.put("identify", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams e(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void b(String str, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/thumb", "updateAvatar").params(e(str))).execute(aVar);
    }

    public static void d(String str, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/invitation", "writeInviteCode").params(g(str))).execute(aVar);
    }

    public static void e(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/game/enter", "getGameInfo").params(g(i2))).execute(aVar);
    }

    public static void b(String str, String str2, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/helper/feedSave", "onlineFeedback").params(a(str, str2, i2))).execute(aVar);
    }

    public static void d(int i2, int i3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/videoIncome/videoIncomeList", "getVideoIncomeDetail").params(d(i2, i3))).execute(aVar);
    }

    public static void c(int i2, int i3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/comments/list", "getVideoCommentList").params(c(i2, i3))).execute(aVar);
    }

    public static void a(e.c.a.h.a<ConfigBean> aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/home/getConfig", "getConfigInfo").params(e())).execute(new a(aVar));
    }

    public static void e(String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/game/transAccount", "transfer_balance").params(e(str, str2, str3))).execute(aVar);
    }

    public static void b(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/Chargevideo/buy", "get_coin_video_info").params(e(i2))).execute(aVar);
    }

    public static HttpParams d(int i2, int i3) {
        HttpParams a2 = a();
        a2.put("page", i3, new boolean[0]);
        a2.put("vid", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams c(int i2, int i3) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a2.put("page", i3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, e.c.a.h.a<Integer> aVar) {
        if (i2 == AppUser.getInstance().getUser().getUid()) {
            m0.c(AppContext.a(), n.a((int) R.string.cannot_follow_self));
        } else {
            ((PostRequest) e.c.a.i.b.b().b("/api/users/following", "addAttention").params(p(i2))).execute(new C0076d(i2, aVar));
        }
    }

    public static HttpParams e(String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("from_account", str, new boolean[0]);
        a2.put("to_account", str2, new boolean[0]);
        a2.put("account_value", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams b(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void d(String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/sms", "getRegisterCode").params(d(str, str2, str3))).execute(aVar);
    }

    public static HttpParams c(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void b(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/system/appcenter", "getAppCenter");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void a(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b(str, str).params(c(str2))).execute(aVar);
    }

    public static HttpParams d(String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("mobile_prefix", str, new boolean[0]);
        a2.put("phone", str2, new boolean[0]);
        a2.put("verify_code", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void c(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/changePassword", "modPwd").params(b(str, str2))).execute(aVar);
    }

    public static void b(long j, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mvnew/detail", "getVideoDetail").params(b(j))).execute(aVar);
    }

    public static void a(String str, e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b(str, str);
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void c(String str, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/report_push", "submitComplaintOptions").params(b(str, i2))).execute(aVar);
    }

    public static HttpParams b(long j) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, j, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams d(String str, String str2) {
        HttpParams a2 = a();
        a2.put("mobile_prefix", str, new boolean[0]);
        a2.put("phone", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/Api/p/createP", "getPayLink").params(a(i2, str, str2, str3))).execute(aVar);
    }

    public static void c(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/delete", "delVideoCollectAction").params(a(i2))).execute(aVar);
    }

    public static HttpParams b(String str, String str2) {
        HttpParams a2 = a();
        a2.put("oldPassword", str, new boolean[0]);
        a2.put("password", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams a(int i2, String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("product_id", i2, new boolean[0]);
        a2.put("pt", str, new boolean[0]);
        a2.put("pw", str2, new boolean[0]);
        a2.put("is_sdk", "0", new boolean[0]);
        a2.put("verify_code", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void d(String str, String str2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/register_account", "registerAction").params(a(str, str2))).execute(aVar);
    }

    public static void c(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/game/transInfo", "getBalanceInfo");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static HttpParams b(String str, int i2) {
        HttpParams a2 = a();
        a2.put("content", str, new boolean[0]);
        a2.put("mv_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams d(int i2) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void d(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/p/delAccount", "delWithdrawAccount").params(b(i2))).execute(aVar);
    }

    public static void a(String str, String str2, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b(str, str).params(a(i2, str2))).execute(aVar);
    }

    public static void b(int i2, int i3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/topic/mv", "getVideoCollect").params(b(i2, i3))).execute(aVar);
    }

    public static HttpParams d() {
        HttpParams a2 = a();
        a(a2);
        return a2;
    }

    public static HttpParams a(int i2, String str) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a2.put("kwy", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams b(int i2, int i3) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a2.put("page", i3, new boolean[0]);
        a2.put("limit", 24, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams a(int i2, String str, String str2) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a2.put("uid", str, new boolean[0]);
        a2.put("kwy", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void b(String str, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/listmv", "getForSelectVideoList").params(a(str, i2))).execute(aVar);
    }

    public static HttpParams b(int i2, String str) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a2.put("mv_id", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(String str, String str2, String str3, String str4, String str5, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/register", "register").params(a(str, str2, str3, str4, str5))).execute(aVar);
    }

    public static HttpParams a(String str, String str2, String str3, String str4, String str5) {
        HttpParams a2 = a();
        a2.put("mobile_prefix", str, new boolean[0]);
        a2.put("phone", str2, new boolean[0]);
        a2.put("identify", str3, new boolean[0]);
        a2.put("password", str4, new boolean[0]);
        a2.put("aff", str5, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void b(String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/game/draw", "gameWithdraw").params(a(str, str2, str3))).execute(aVar);
    }

    public static HttpParams a(String str, String str2) {
        HttpParams a2 = a();
        a2.put("username", str, new boolean[0]);
        a2.put("password", str2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/users/findPassword", "findPwd").params(c(str, str2, str3))).execute(aVar);
    }

    public static HttpParams a(String str, String str2, int i2) {
        HttpParams a2 = a();
        a2.put("thumb", str, new boolean[0]);
        a2.put("content", str2, new boolean[0]);
        a2.put("platform", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, int i3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/helper/feedList", "onlineFeedbackList").params(a(i2, i3))).execute(aVar);
    }

    public static HttpParams a(int i2, int i3) {
        HttpParams a2 = a();
        a2.put("page", i2, new boolean[0]);
        a2.put("platform", i3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(Context context, int i2, int i3, e.c.a.i.a aVar) {
        if (i2 == 1) {
            try {
                if (!b0.D().k()) {
                    p.a(context, new h0(context));
                    b0.D().e(true);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/liking", "addLike").params(d(i3))).execute(aVar);
    }

    public static void a(UploadVideoBean uploadVideoBean, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/upload", "postVideo").params(a(uploadVideoBean))).execute(aVar);
    }

    public static HttpParams a(UploadVideoBean uploadVideoBean) {
        HttpParams a2 = a();
        a2.put("title", uploadVideoBean.title, new boolean[0]);
        a2.put("img_url", uploadVideoBean.thumbUrl, new boolean[0]);
        a2.put("url", uploadVideoBean.videoUrl, new boolean[0]);
        a2.put("tags", uploadVideoBean.tags, new boolean[0]);
        a2.put("thumb_height", uploadVideoBean.thumbHeight, new boolean[0]);
        a2.put("thumb_width", uploadVideoBean.thumbWidth, new boolean[0]);
        a2.put("coins", uploadVideoBean.coins, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/comments/liking", "addCommentLike").params(c(i2))).execute(aVar);
    }

    public static void a(int i2, String str, int i3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/comments/create", "addComment").params(a(i2, str, i3))).execute(aVar);
    }

    public static HttpParams a(int i2, String str, int i3) {
        HttpParams a2 = a();
        a2.put("mv_id", i2, new boolean[0]);
        a2.put("c_id", 0, new boolean[0]);
        if (i3 > 0) {
            a2.put("s_id", i3, new boolean[0]);
        }
        a2.put("comment", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, String str, int i3, int i4, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/comments/create", "setComment").params(a(i2, str, i3, i4))).execute(aVar);
    }

    public static HttpParams a(int i2, String str, int i3, int i4) {
        HttpParams a2 = a();
        a2.put("mv_id", i2, new boolean[0]);
        a2.put("c_id", i3, new boolean[0]);
        if (i4 > 0) {
            a2.put("s_id", i4, new boolean[0]);
        }
        a2.put("comment", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams a(String str, long j, String str2) {
        HttpParams a2 = a();
        a2.put("timestamp", j, new boolean[0]);
        a2.put("id_log", str2, new boolean[0]);
        a2.put("log", str, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(String str, String str2, String str3, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/p/addAccount", "addWithdrawAccount").params(a(str, str2, str3, i2))).execute(aVar);
    }

    public static HttpParams a(String str, String str2, String str3, int i2) {
        HttpParams a2 = a();
        a2.put("account", str, new boolean[0]);
        a2.put("name", str2, new boolean[0]);
        a2.put("account_bank", str3, new boolean[0]);
        a2.put("type", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, int i3, String str, String str2, String str3, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/proxy/withdraw", "withdrawAction").params(a(i2, i3, str, str2, str3))).execute(aVar);
    }

    public static HttpParams a(int i2, int i3, String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("withdraw_from", i2, new boolean[0]);
        a2.put("withdraw_type", i3, new boolean[0]);
        a2.put("withdraw_account", str, new boolean[0]);
        a2.put("withdraw_name", str2, new boolean[0]);
        a2.put("withdraw_amount", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(long j, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/mv/long", "getLongDetail").params(a(j))).execute(aVar);
    }

    public static HttpParams a(long j) {
        HttpParams a2 = a();
        a2.put(Transition.MATCH_ID_STR, j, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(e.c.a.i.a aVar) {
        PostRequest<ResponseJsonBean> b2 = e.c.a.i.b.b().b("/api/creator/apply", "applyVideoMaker");
        HttpParams a2 = a();
        a(a2);
        ((PostRequest) b2.params(a2)).execute(aVar);
    }

    public static void a(String str, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b(str, str).params(f(i2))).execute(aVar);
    }

    public static HttpParams a(String str, int i2) {
        HttpParams a2 = a();
        a2.put("kwy", str, new boolean[0]);
        a2.put("page", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(String str, String str2, String str3, String str4, int i2, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/create", "createVideoCollectAction").params(a(str, str2, str3, str4, i2))).execute(aVar);
    }

    public static HttpParams a(String str, String str2, String str3, String str4, int i2) {
        HttpParams a2 = a();
        a2.put("title", str, new boolean[0]);
        a2.put("desc", str2, new boolean[0]);
        a2.put(PictureConfig.IMAGE, str3, new boolean[0]);
        a2.put("mv_id", str4, new boolean[0]);
        a2.put("determine", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(int i2, String str, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/usertopic/update", "updateVideoCollectVideoList").params(b(i2, str))).execute(aVar);
    }

    public static HttpParams a(int i2) {
        HttpParams a2 = a();
        a2.put("topic_id", i2, new boolean[0]);
        a(a2);
        return a2;
    }

    public static HttpParams a(String str, String str2, String str3) {
        HttpParams a2 = a();
        a2.put("bankcard", str, new boolean[0]);
        a2.put("name", str2, new boolean[0]);
        a2.put("amount", str3, new boolean[0]);
        a(a2);
        return a2;
    }

    public static void a(String str, String str2, String str3, String str4, e.c.a.i.a aVar) {
        ((PostRequest) e.c.a.i.b.b().b("/api/game/pay", "gameRecharge").params(a(str, str2, str3, str4))).execute(aVar);
    }

    public static HttpParams a(String str, String str2, String str3, String str4) {
        HttpParams a2 = a();
        a2.put("amount", str, new boolean[0]);
        a2.put("type", str2, new boolean[0]);
        a2.put("way", str3, new boolean[0]);
        a2.put("verify_code", str4, new boolean[0]);
        a(a2);
        return a2;
    }
}
