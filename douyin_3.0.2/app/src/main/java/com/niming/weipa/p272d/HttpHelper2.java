package com.niming.weipa.p272d;

import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.p256b.StringCallback;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C4805a;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.TestUtil;
import com.niming.weipa.utils.VideoUploadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.C6415ad;

/* renamed from: com.niming.weipa.d.d */
/* loaded from: classes2.dex */
public class HttpHelper2 {

    /* renamed from: a */
    public static String f27015a = "/app/api";

    /* renamed from: b */
    private static HttpHelper2 f27016b;

    /* renamed from: c */
    private final String f27017c = "2";

    /* renamed from: a */
    public static HttpHelper2 m8877a() {
        if (f27016b == null) {
            f27016b = new HttpHelper2();
        }
        return f27016b;
    }

    /* renamed from: b */
    public static List<String> m8861b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("http://api.olo91.me");
        arrayList.add("http://dy-api.ctspjx.com");
        arrayList.add("http://dy-api.sdsjsp.com");
        arrayList.add("http://api.doyin.info");
        arrayList.add("http://api.duoyin.info");
        arrayList.add("http://api.dooyin.info");
        return arrayList;
    }

    /* renamed from: a */
    public String m8869a(String str) {
        String d = ConfigUtil.m9667a().m9659d(AbstractC4806a.f26858n);
        if (!TextUtils.isEmpty(d)) {
            return d + f27015a + str;
        }
        return "http://app.dylite.ipx.mx" + f27015a + str;
    }

    /* renamed from: a */
    public void m8867a(String str, StringCallback eVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(str).tag(str)).tag("get")).execute(eVar);
    }

    /* renamed from: a */
    public void m8871a(AbsHttpCallback aVar) {
        ((GetRequest) ((GetRequest) OkGo.m10368a(m8869a("/site/version")).tag("getSiteVersion")).params("device_type", "A", new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8862a(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/auth/login/device")).tag("authLoginDevice")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("code", str2, new boolean[0])).params("channel", str3, new boolean[0])).params("version", C4805a.f26830f, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public C6415ad m8865a(String str, String str2) throws IOException {
        return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/auth/refresh/token")).tag("authRefreshToken")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("old_token", str2, new boolean[0])).execute();
    }

    /* renamed from: b */
    public void m8857b(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/user/info")).tag("getUserInfo")).execute(aVar);
    }

    /* renamed from: a */
    public void m8863a(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/bindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8853b(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/unbindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8866a(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/bindcode")).tag("userBindcode")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8854b(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/findbyqr")).tag("userFindByQr")).params("qrcode", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8845c(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/update")).tag("userUpdateNick")).params("nick", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8840d(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/update")).tag("userUpdateIntro")).params("intro", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8836e(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/update")).tag("userUpdateAvatar")).params("avatar", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8870a(File file, String str, AbsHttpCallback aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.m27671b("postwork", "===sign 原文:" + str2);
        String upperCase = VideoUploadUtils.m6495a(str2).toUpperCase();
        LogUtils.m27671b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        OkGo.m10364b(m8847c(sb.toString())).params("file", file).execute(aVar);
    }

    /* renamed from: c */
    private String m8847c(String str) {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        if (!ObjectUtils.m27072b(authLoginDeviceModel) || !ObjectUtils.m27072b(authLoginDeviceModel.getConfig().getSys())) {
            return "/" + str;
        }
        String upload_url = authLoginDeviceModel.getConfig().getSys().getUpload_url();
        return upload_url + str;
    }

    /* renamed from: c */
    public void m8848c(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/vip/lists")).tag("vipLists")).params("order_type", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8874a(int i, String str, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/vip/buyvip")).tag("buyVip")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8873a(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/vip/buyvip")).tag("buyDiamond")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", 2, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8832f(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/code/info")).tag("codeInfo")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8828g(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/code/exchange")).tag("codeExchange")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public C6415ad m8856b(String str) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/crash/log")).params("message", str, new boolean[0])).params("ua", Build.MODEL, new boolean[0])).params("user_id", CommonExt.m6452b().getCode(), new boolean[0])).params("device_type", "A", new boolean[0])).params("device_no", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), new boolean[0])).params("version", C4805a.f26830f, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public void m8841d(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/home")).tag("videoHomeRecommend")).params("is_free", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8837e(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/home")).tag("videoHomeFree")).params("is_free", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8833f(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/feedback/types")).tag("feedbackTypes")).execute(aVar);
    }

    /* renamed from: a */
    public void m8875a(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/log/viporder")).tag("logVipOrder")).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8859b(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/invite/list")).tag("logInvite")).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8829g(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/invite/rule")).tag("inviteRule")).execute(aVar);
    }

    /* renamed from: c */
    public void m8850c(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/feedback/list")).tag("feedbackList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8824h(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/feedback/create")).tag("feedbackCreateText")).params(FirebaseAnalytics.C4012b.f22900N, str, new boolean[0])).params("type", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m8821i(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/feedback/create")).tag("feedbackCreateImg")).params(FirebaseAnalytics.C4012b.f22900N, str, new boolean[0])).params("type", 2, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8844c(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/orders/proof")).tag("ordersProof")).params("order_sn", str, new boolean[0])).params("file_path", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8843d(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/info")).tag("userInfo2")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8872a(int i, boolean z, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/like")).tag("videoLike")).params("video_id", i, new boolean[0])).params("is_long", z ? 1 : 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m8818j(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/relation/do")).tag("relationDo")).params("to_user_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8815k(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/user/data")).tag("relationDo")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8858b(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m8849c(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8876a(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/list/type")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8860b(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/list/type")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 1, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m8839e(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8835f(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m8842d(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/relation/list")).tag("relationList")).params("page", i, new boolean[0])).params("type", str, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8825h(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/search/list/hot")).tag("searchListHot")).execute(aVar);
    }

    /* renamed from: i */
    public void m8822i(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list/hot")).tag("searchLongVideoListHot")).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m8819j(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list/hot")).tag("searchShortVideoListHot")).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m8868a(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list")).tag("searchList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8816k(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/search/tag/hot")).tag("searchTagHot")).execute(aVar);
    }

    /* renamed from: b */
    public void m8855b(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/tag")).tag("searchTag")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8812l(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/sendmsg")).tag("sendmsg")).params("phone", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8813l(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/user/sign")).tag("userSign")).execute(aVar);
    }

    /* renamed from: e */
    public void m8838e(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list")).tag("searchPersonShortVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "0", new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m8834f(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list")).tag("searchPersonLongVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "1", new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m8831g(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/buy")).tag("videoBuy")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8827h(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/buy/list")).tag("videoBuyShortList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m8823i(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/buy/list")).tag("videoBuyLongList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m8810m(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/vip/lists")).tag("vipListsMember")).params("order_type", 2, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m8807n(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/log/link")).tag("logLink")).execute(aVar);
    }

    /* renamed from: o */
    public void m8805o(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/video/keywordtop/list")).tag("videoKeywordtopList")).execute(aVar);
    }

    /* renamed from: g */
    public void m8830g(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list")).tag("searchShortList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m8826h(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/list")).tag("searchLongList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m8803p(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/video/module")).tag("videoModule")).execute(aVar);
    }

    /* renamed from: j */
    public void m8820j(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/recommend")).tag("videoRecommendLongVideo")).params("is_long", 1, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m8817k(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/recommend")).tag("videoRecommendShortVideo")).params("is_long", 0, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m8801q(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/share/index")).tag("shareIndex")).execute(aVar);
    }

    /* renamed from: c */
    public void m8851c(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/video/module/list")).tag("videoModuleList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("module_id", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m8814l(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/log/coins")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m8799r(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/photos/search_type")).tag("photosSearchType")).execute(aVar);
    }

    /* renamed from: c */
    public void m8846c(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/list")).tag("photosList")).params("images_type", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m8811m(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/info")).tag("photosInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m8808n(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/like")).tag("photosLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m8806o(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/buy")).tag("photosBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m8797s(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/floor/search_type")).tag("floorSearchType")).execute(aVar);
    }

    /* renamed from: a */
    public void m8864a(String str, String str2, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/list")).tag("floorSearchType")).params("province", str, new boolean[0])).params("city", str2, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m8804p(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/info")).tag("floorInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m8802q(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/like")).tag("floorLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m8800r(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/buy")).tag("floorBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m8795t(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/relation/anchor")).tag("relationAnchor")).execute(aVar);
    }

    /* renamed from: u */
    public void m8793u(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m10364b(m8869a("/search/anchor/hot")).tag("searchAnchorHot")).execute(aVar);
    }

    /* renamed from: m */
    public void m8809m(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/search/anchor")).tag("searchAnchor")).params("keywords", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m8798s(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m8796t(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/photos/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: u */
    public void m8794u(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: v */
    public void m8792v(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/floor/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m8852b(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m10364b(m8869a("/error/images")).tag("errorImages")).params("from_type", "A", new boolean[0])).params("image_model", str, new boolean[0])).params("image_id", str2, new boolean[0])).params("image_ceb", str3, new boolean[0])).execute(aVar);
    }
}
