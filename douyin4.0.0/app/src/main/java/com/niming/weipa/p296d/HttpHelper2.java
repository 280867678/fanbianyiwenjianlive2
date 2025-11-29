package com.niming.weipa.p296d;

import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.p280b.StringCallback;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C5210a;
import com.niming.weipa.model.AddLadyModel;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.TestUtil;
import com.niming.weipa.utils.VideoUploadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.C7483ad;

/* renamed from: com.niming.weipa.d.c */
/* loaded from: classes2.dex */
public class HttpHelper2 {

    /* renamed from: a */
    public static String f29270a = "/app/api";

    /* renamed from: b */
    private static HttpHelper2 f29271b;

    /* renamed from: c */
    private final String f29272c = "2";

    /* renamed from: a */
    public static HttpHelper2 m11293a() {
        if (f29271b == null) {
            f29271b = new HttpHelper2();
        }
        return f29271b;
    }

    /* renamed from: b */
    public static List<String> m11257b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("http://dy-api.yjcykj.com");
        arrayList.add("http://api-dy-x.hshsxkj.com");
        arrayList.add("http://api.doyin.info");
        arrayList.add("http://api.duoyin.info");
        arrayList.add("http://api.dooyin.info");
        return arrayList;
    }

    /* renamed from: a */
    public String m11274a(String str) {
        String d = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29096n);
        if (!TextUtils.isEmpty(d)) {
            return d + f29270a + str;
        }
        return "http://app.dylite.ipx.mx" + f29270a + str;
    }

    /* renamed from: a */
    public void m11270a(String str, StringCallback eVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(str).tag(str)).tag("get")).execute(eVar);
    }

    /* renamed from: a */
    public void m11269a(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/version")).tag("getSiteVersion")).params("device_type", "A", new boolean[0])).params(SerializableCookie.DOMAIN, str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11260a(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/auth/login/device")).tag("authLoginDevice")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("code", str2, new boolean[0])).params("channel", str3, new boolean[0])).params("version", C5210a.f29065f, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public C7483ad m11268a(String str, String str2) throws IOException {
        return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/auth/refresh/token")).tag("authRefreshToken")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("old_token", str2, new boolean[0])).execute();
    }

    /* renamed from: a */
    public void m11282a(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/user/info")).tag("getUserInfo")).execute(aVar);
    }

    /* renamed from: a */
    public void m11262a(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/bindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11244b(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/unbindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11248b(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/bindcode")).tag("userBindcode")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11236c(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/findbyqr")).tag("userFindByQr")).params("qrcode", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11226d(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/update")).tag("userUpdateNick")).params("nick", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m11217e(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/update")).tag("userUpdateIntro")).params("intro", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11210f(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/update")).tag("userUpdateAvatar")).params("avatar", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m11203g(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/update")).tag("userUpdatePersonTopBg")).params("cover", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11288a(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/msg/list/v2")).tag("msgList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11255b(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/message/index")).tag("msgList")).params("page_size", 20, new boolean[0])).params("page", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11253b(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/user/upload/info")).tag("uploadInfo")).execute(aVar);
    }

    /* renamed from: c */
    public void m11239c(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/user/upload/can")).tag("uploadCan")).execute(aVar);
    }

    /* renamed from: a */
    public void m11275a(File file, String str, AbsHttpCallback aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.m31413b("postwork", "===sign 原文:" + str2);
        String upperCase = VideoUploadUtils.m6617a(str2).toUpperCase();
        LogUtils.m31413b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        OkGo.m12777b(m11238c(sb.toString())).params("file", file).execute(aVar);
    }

    /* renamed from: a */
    public void m11278a(File file, String str, StringCallback eVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.m31413b("postwork", "===sign 原文:" + str2);
        String upperCase = VideoUploadUtils.m6617a(str2).toUpperCase();
        LogUtils.m31413b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        OkGo.m12777b(m11238c(sb.toString())).params("file", file).execute(eVar);
    }

    /* renamed from: a */
    public C7483ad m11276a(File file, String str, ProgressRequestBody.AbstractC5028b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.m31413b("postwork", "===sign 原文:" + str2);
        String upperCase = VideoUploadUtils.m6617a(str2).toUpperCase();
        LogUtils.m31413b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        try {
            return ((PostRequest) OkGo.m12777b(m11238c(sb.toString())).uploadInterceptor(bVar)).params("file", file).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m11277a(File file, String str, StringCallback eVar, ProgressRequestBody.AbstractC5028b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.m31413b("postwork", "===sign 原文:" + str2);
        String upperCase = VideoUploadUtils.m6617a(str2).toUpperCase();
        LogUtils.m31413b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        ((PostRequest) OkGo.m12777b(m11238c(sb.toString())).uploadInterceptor(bVar)).params("file", file).execute(eVar);
    }

    /* renamed from: a */
    public void m11280a(PublishFloorModel publishFloorModel, AbsHttpCallback aVar) {
        String str;
        String str2;
        LogUtils.m31413b("发布 floorPublish PublishFloorModel = " + publishFloorModel.toString());
        String replaceAll = publishFloorModel.getServing_intro().replaceAll("\n", AbstractC5211a.f29081F);
        if (publishFloorModel.getServing_money().contains("#")) {
            str = publishFloorModel.getServing_money().replace("#", ",");
        } else {
            str = publishFloorModel.getServing_money().replace("＃", ",");
        }
        if (publishFloorModel.getServing().contains("#")) {
            str2 = publishFloorModel.getServing().replace("#", ",");
        } else {
            str2 = publishFloorModel.getServing().replace("＃", ",");
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/publish")).tag("floorPublish")).params("title", publishFloorModel.getTitle(), new boolean[0])).params("type", publishFloorModel.getType(), new boolean[0])).params("province", publishFloorModel.getProvince(), new boolean[0])).params("city", publishFloorModel.getCity(), new boolean[0])).params("people", publishFloorModel.getPeople(), new boolean[0])).params("age", publishFloorModel.getAge(), new boolean[0])).params("serving", str2, new boolean[0])).params("serving_money", str, new boolean[0])).params("serving_intro", replaceAll, new boolean[0])).params("contact", publishFloorModel.getContact(), new boolean[0])).params("milieu", publishFloorModel.getMilieu(), new boolean[0])).params("decide_coins", publishFloorModel.getDecide_coins(), new boolean[0])).params("images", publishFloorModel.getImages(), new boolean[0])).params("video", publishFloorModel.getVideo(), new boolean[0])).params("cover", publishFloorModel.getCover(), new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11281a(AddLadyModel addLadyModel, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/mm/add")).tag("yuepaShopMMAdd")).params("title", addLadyModel.getTitle(), new boolean[0])).params("video", addLadyModel.getVideo(), new boolean[0])).params("province", addLadyModel.getProvince(), new boolean[0])).params("city", addLadyModel.getCity(), new boolean[0])).params("images", addLadyModel.getImages(), new boolean[0])).params("is_top", addLadyModel.getIs_top(), new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11252b(AddLadyModel addLadyModel, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/mm/update")).tag("yuepaShopMMUpdate")).params("id", addLadyModel.getId(), new boolean[0])).params("title", addLadyModel.getTitle(), new boolean[0])).params("video", addLadyModel.getVideo(), new boolean[0])).params("province", addLadyModel.getProvince(), new boolean[0])).params("city", addLadyModel.getCity(), new boolean[0])).params("images", addLadyModel.getImages(), new boolean[0])).params("is_top", addLadyModel.getIs_top(), new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11279a(PublishFloorModel publishFloorModel, String str, AbsHttpCallback aVar) {
        String str2;
        String str3;
        LogUtils.m31413b("更新 floorUpdate PublishFloorModel = " + publishFloorModel.toString());
        if (publishFloorModel.getServing_money().contains("#")) {
            str2 = publishFloorModel.getServing_money().replace("#", ",");
        } else {
            str2 = publishFloorModel.getServing_money().replace("＃", ",");
        }
        String replaceAll = publishFloorModel.getServing_intro().replaceAll("\n", AbstractC5211a.f29081F);
        if (publishFloorModel.getServing().contains("#")) {
            str3 = publishFloorModel.getServing().replace("#", ",");
        } else {
            str3 = publishFloorModel.getServing().replace("＃", ",");
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/update")).tag("floorPublish")).params("title", publishFloorModel.getTitle(), new boolean[0])).params("type", publishFloorModel.getType(), new boolean[0])).params("province", publishFloorModel.getProvince(), new boolean[0])).params("city", publishFloorModel.getCity(), new boolean[0])).params("people", publishFloorModel.getPeople(), new boolean[0])).params("age", publishFloorModel.getAge(), new boolean[0])).params("serving", str3, new boolean[0])).params("serving_money", str2, new boolean[0])).params("serving_intro", replaceAll, new boolean[0])).params("contact", publishFloorModel.getContact(), new boolean[0])).params("milieu", publishFloorModel.getMilieu(), new boolean[0])).params("decide_coins", publishFloorModel.getDecide_coins(), new boolean[0])).params("images", publishFloorModel.getImages(), new boolean[0])).params("video", publishFloorModel.getVideo(), new boolean[0])).params("cover", publishFloorModel.getCover(), new boolean[0])).params("floor_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    private String m11238c(String str) {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (!ObjectUtils.m30698b(authLoginDeviceModel) || !ObjectUtils.m30698b(authLoginDeviceModel.getConfig().getSys())) {
            return "/" + str;
        }
        String upload_url = authLoginDeviceModel.getConfig().getSys().getUpload_url();
        return upload_url + str;
    }

    /* renamed from: d */
    public void m11228d(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/floor/authority")).tag("floorAuthority")).execute(aVar);
    }

    /* renamed from: h */
    public void m11196h(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/lists")).tag("vipLists")).params("order_type", 1, new boolean[0])).params("is_vip", "y".equals(str) ? 1 : 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11287a(int i, String str, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/buyvip")).tag("buyVip")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11290a(int i, int i2, String str, int i3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/buyvip")).tag("buyVip")).params("vip_id", i2, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", i3, new boolean[0])).params("amount", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11241c(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/recharge")).tag("vipRecharge")).params("amount", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11285a(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/buyvip")).tag("buyDiamond")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", 2, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m11192i(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/code/info")).tag("codeInfo")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m11188j(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/code/exchange")).tag("codeExchange")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public C7483ad m11251b(String str) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/crash/log")).params("message", str, new boolean[0])).params("ua", Build.MODEL, new boolean[0])).params("user_id", CommonExt.m6550a().getCode(), new boolean[0])).params("device_type", "A", new boolean[0])).params("device_no", ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a), new boolean[0])).params("version", C5210a.f29065f, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public void m11219e(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/home")).tag("videoHomeRecommend")).params("is_free", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11212f(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/home")).tag("videoHomeFree")).params("is_free", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m11205g(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/feedback/types")).tag("feedbackTypes")).execute(aVar);
    }

    /* renamed from: d */
    public void m11230d(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/log/viporder")).tag("logVipOrder")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m11221e(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/game/order")).tag("gameOrder")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11214f(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/invite/list")).tag("logInvite")).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m11198h(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/invite/rule")).tag("inviteRule")).execute(aVar);
    }

    /* renamed from: g */
    public void m11207g(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/feedback/list")).tag("feedbackList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m11200h(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/message/notice/list")).tag("messageNoticeList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m11185k(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/feedback/create")).tag("feedbackCreateText")).params(FirebaseAnalytics.C4375b.f24926N, str, new boolean[0])).params("type", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m11182l(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/feedback/create")).tag("feedbackCreateImg")).params(FirebaseAnalytics.C4375b.f24926N, str, new boolean[0])).params("type", 2, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m11193i(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/feedback/bot/index")).tag("feedbackList")).execute(aVar);
    }

    /* renamed from: c */
    public void m11233c(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/orders/proof")).tag("ordersProof")).params("order_sn", str, new boolean[0])).params("file_path", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m11195i(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/info")).tag("userInfo2")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11283a(int i, boolean z, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/like")).tag("videoLike")).params("video_id", i, new boolean[0])).params("is_long", z ? 1 : 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m11179m(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/relation/do")).tag("relationDo")).params("to_user_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m11176n(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/data")).tag("relationDo")).params("code", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11254b(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11240c(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11291a(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).params("order_key", "online_at", new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11256b(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11242c(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).params("order_key", "like", new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11231d(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 1, new boolean[0])).params("order_key", "online_at", new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m11222e(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 1, new boolean[0])).params("order_key", "like", new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m11191j(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11272a(String str, int i, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/like/list")).tag("videoLikeShortList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: k */
    public void m11187k(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11229d(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/relation/list")).tag("relationList")).params("page", i, new boolean[0])).params("type", str, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m11189j(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/list/hot")).tag("searchListHot")).execute(aVar);
    }

    /* renamed from: k */
    public void m11186k(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list/hot")).tag("searchLongVideoListHot")).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m11183l(AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list/hot")).tag("searchShortVideoListHot")).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11249b(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m11180m(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/tag/hot")).tag("searchTagHot")).execute(aVar);
    }

    /* renamed from: c */
    public void m11237c(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/tag")).tag("searchTag")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m11173o(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/sendmsg")).tag("sendmsg")).params("phone", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m11177n(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/user/sign")).tag("userSign")).execute(aVar);
    }

    /* renamed from: e */
    public void m11220e(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchPersonShortVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "0", new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11213f(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchPersonLongVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "1", new boolean[0])).execute(aVar);
    }

    /* renamed from: l */
    public void m11184l(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/buy")).tag("videoBuy")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: m */
    public void m11181m(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/buy/list")).tag("videoBuyShortList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11227d(String str, int i, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/buy/list")).tag("videoBuyShortList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: n */
    public void m11178n(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/buy/list")).tag("videoBuyLongList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m11170p(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/vip/lists")).tag("vipListsMember")).params("order_type", 2, new boolean[0])).params("is_vip", "y".equals(str) ? 1 : 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: o */
    public void m11174o(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/log/link")).tag("logLink")).execute(aVar);
    }

    /* renamed from: p */
    public void m11171p(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/video/keywordtop/list")).tag("videoKeywordtopList")).execute(aVar);
    }

    /* renamed from: q */
    public void m11168q(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/index")).tag("searchIndex")).execute(aVar);
    }

    /* renamed from: o */
    public void m11175o(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/index/tag/video")).tag("searchIndexTagVideo")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m11206g(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchShortList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m11199h(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchLongList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    /* renamed from: p */
    public void m11172p(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/modules")).tag("videoModule")).params("page", i, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11267a(String str, String str2, int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/tab/module")).tag("tabModule")).params("channel", str, new boolean[0])).params("tab_id", i, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11247b(String str, String str2, int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/tab/vip/module")).tag("tabModule")).params("channel", str, new boolean[0])).params("tab_id", i, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11263a(String str, String str2, int i, String str3, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/user/list")).tag("searchUserList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("keywords", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11245b(String str, String str2, int i, String str3, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("keywords", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11234c(String str, String str2, int i, String str3, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchLabelList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("tag_id", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11225d(String str, String str2, int i, String str3, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchTypeList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str3)) {
            postRequest.params("order_key", str3, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("type_id", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11265a(String str, String str2, int i, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchUserVideoList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m11218e(String str, int i, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/history/list")).tag("videoHistoryList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m11167q(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/history/remove")).tag("videoHistoryRemove")).params("video_ids", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11292a(int i, int i2, int i3, String str, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/play")).tag("videoPlay");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("type_ids", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("is_long", i3, new boolean[0])).params("video_id", i, new boolean[0])).params("duration", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11211f(String str, int i, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/attention")).tag("videoAttention");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: q */
    public void m11169q(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/recommend")).tag("videoRecommendShortVideo")).params("is_long", 0, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m11165r(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/share/index")).tag("shareIndex")).execute(aVar);
    }

    /* renamed from: f */
    public void m11215f(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/module/list")).tag("videoModuleList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("module_id", i2, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m11166r(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/log/coins")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m11163s(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/user/upload/detail")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m11160t(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/game/detail")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: s */
    public void m11162s(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/photos/search_type")).tag("photosSearchType")).execute(aVar);
    }

    /* renamed from: g */
    public void m11204g(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/list")).tag("photosList")).params("images_type", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: u */
    public void m11157u(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/info")).tag("photosInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: v */
    public void m11154v(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/like")).tag("photosLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: w */
    public void m11151w(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/buy")).tag("photosBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m11159t(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/floor/search_type")).tag("floorSearchType")).execute(aVar);
    }

    /* renamed from: x */
    public void m11149x(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/list/like")).tag("yuepaListLike")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: u */
    public void m11156u(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/tab/list")).tag("tabList")).execute(aVar);
    }

    /* renamed from: a */
    public void m11273a(String str, int i, int i2, int i3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/tab/change")).tag("tabChange")).params("protocol", str, new boolean[0])).params("module_id", i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", i3, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11250b(String str, int i, int i2, int i3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/tab/vip/change")).tag("tabVipChange")).params("module_id", i, new boolean[0])).params("protocol", str, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", i3, new boolean[0])).execute(aVar);
    }

    /* renamed from: y */
    public void m11147y(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/tab/h5/list")).tag("tabH5Lit")).params("position", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11264a(String str, String str2, int i, String str3, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/list")).tag("yuepaShopList")).params("channel", str, new boolean[0])).params("type", i, new boolean[0])).params("city", str3, new boolean[0])).params("page", i2, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11261a(String str, String str2, String str3, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/mm/list")).tag("yuepaShopMMList")).params("shop_code", str, new boolean[0])).params("city", str2, new boolean[0])).params("province", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: v */
    public void m11153v(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/yuepa/city")).tag("yuepaCity")).execute(aVar);
    }

    /* renamed from: b */
    public void m11246b(String str, String str2, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/list")).tag("floorSearchType")).params("province", str, new boolean[0])).params("city", str2, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11266a(String str, String str2, int i, int i2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/list")).tag("floorSearchType")).params("province", str, new boolean[0])).params("city", str2, new boolean[0])).params("page", i, new boolean[0])).params("type", i2, new boolean[0])).params("code", str3, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    /* renamed from: r */
    public void m11164r(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/order/add")).tag("floorOrderAdd")).params("floor_post_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11224d(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/comments/create")).tag("commentsCreate")).params("comment_msg", str, new boolean[0])).params("content_id", str2, new boolean[0])).params("comment_table", "2", new boolean[0])).execute(aVar);
    }

    /* renamed from: g */
    public void m11208g(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/order/list")).tag("floorOrderList")).params("type", i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: i */
    public void m11194i(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/comments/list")).tag("commentsList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).params("content_id", str, new boolean[0])).params("comment_table", "2", new boolean[0])).execute(aVar);
    }

    /* renamed from: z */
    public void m11145z(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/info")).tag("floorInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: b */
    public void m11243b(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/info")).tag("yuepaShopInfo")).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("channel", str, new boolean[0])).params("shop_code", str3, new boolean[0])).execute(aVar);
    }

    /* renamed from: A */
    public void m11314A(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/like")).tag("floorLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: B */
    public void m11312B(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/like")).tag("yuepaLike")).params("shop_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: C */
    public void m11310C(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/buy")).tag("floorBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: w */
    public void m11150w(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/relation/anchor")).tag("relationAnchor")).execute(aVar);
    }

    /* renamed from: x */
    public void m11148x(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/anchor/hot")).tag("searchAnchorHot")).execute(aVar);
    }

    /* renamed from: s */
    public void m11161s(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/anchor")).tag("searchAnchor")).params("keywords", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: D */
    public void m11308D(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: E */
    public void m11306E(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/photos/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: F */
    public void m11304F(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: G */
    public void m11303G(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: c */
    public void m11232c(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/error/images")).tag("errorImages")).params("from_type", "A", new boolean[0])).params("image_model", str, new boolean[0])).params("image_id", str2, new boolean[0])).params("image_ceb", str3, new boolean[0])).execute(aVar);
    }

    /* renamed from: H */
    public void m11302H(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/anchor/hot/v3")).tag("searchAnchorHotV2")).params("page", i, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    /* renamed from: I */
    public void m11301I(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/anchor/group")).tag("searchAnchorGroup")).params("page", i, new boolean[0])).params("page_size", 3, new boolean[0])).execute(aVar);
    }

    /* renamed from: h */
    public void m11201h(int i, int i2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/anchor/more")).tag("searchAnchorMore")).params(FirebaseAnalytics.C4375b.f24948k, i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11289a(int i, int i2, String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchVideoList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", i2, new boolean[0])).params("order_key", str2, new boolean[0])).params("keywords", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11286a(int i, String str, int i2, String str2, String str3, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/search/list")).tag("searchVideoList");
        ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0]);
        if (i2 != -1) {
            postRequest.params("tag_id", i2, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str3)) {
            postRequest.params("paytype", str3, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("order_key", str2, new boolean[0]);
        }
        postRequest.execute(aVar);
    }

    /* renamed from: h */
    public void m11197h(String str, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/msg/more/v2")).tag("msgMore")).params("other_code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: d */
    public void m11223d(String str, String str2, String str3, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/msg/send_user_msg/v2")).tag("msgSeedUserMsg")).params("to_code", str, new boolean[0])).params("msg_type", str2, new boolean[0])).params("msg_content", str3, new boolean[0])).execute(aVar);
    }

    /* renamed from: J */
    public void m11300J(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/like/type/list")).tag("videoLikeTypeList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: y */
    public void m11146y(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/recommend/tag")).tag("searchRecommendType")).execute(aVar);
    }

    /* renamed from: K */
    public void m11299K(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/tag/info")).tag("searchTagInfo")).params("type_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: t */
    public void m11158t(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/search/type/info")).tag("searchTypeInfo")).params("type_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: L */
    public void m11298L(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/like/type")).tag("videoLikeType")).params("type_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: z */
    public void m11144z(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/search/upload/tag")).tag("searchUploadTag")).execute(aVar);
    }

    /* renamed from: a */
    public void m11284a(int i, String str, String str2, AbsHttpCallback aVar) {
        PostRequest postRequest = (PostRequest) OkGo.m12777b(m11274a("/video/user/video")).tag("videoUserVideo");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("check", str, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0]);
        postRequest.execute(aVar);
    }

    /* renamed from: a */
    public C7483ad m11271a(String str, int i, String str2, String str3, String str4, String str5, String str6) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/user/upload")).tag("videoUserUpload")).params("title", str2, new boolean[0])).params("cover", str3, new boolean[0])).params("coins", i, new boolean[0])).params("cover", str3, new boolean[0])).params("is_long", str, new boolean[0])).params("duration", str4, new boolean[0])).params("type_ids", str5, new boolean[0])).params("mu", str6, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m11258a(String str, String str2, String str3, String str4, String str5, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/user/upload")).tag("videoUserUpload")).params("title", str, new boolean[0])).params("cover", str2, new boolean[0])).params("duration", str3, new boolean[0])).params("type_ids", str4, new boolean[0])).params("mu", str5, new boolean[0])).execute(aVar);
    }

    /* renamed from: M */
    public void m11297M(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/delete")).tag("videoDelete")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: N */
    public void m11296N(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/attention")).tag("videoAttention")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: j */
    public void m11190j(int i, String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/feel/list")).tag("floorFeelList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).params("floor_post_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: O */
    public void m11295O(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/list/my")).tag("floorListMy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: u */
    public void m11155u(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/delete/info")).tag("floorDeleteInfo")).params("floor_id", str, new boolean[0])).execute(aVar);
    }

    /* renamed from: e */
    public void m11216e(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/set_status")).tag("floorSetStatus")).params("status", str, new boolean[0])).params("floor_id", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: a */
    public void m11259a(String str, String str2, String str3, String str4, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/floor/feel/create")).tag("floorFeelCreate")).params("floor_post_id", str, new boolean[0])).params("comment_msg", str2, new boolean[0])).params("comment_image", str3, new boolean[0])).params("order_sn", str4, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    /* renamed from: A */
    public void m11313A(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/my/info")).tag("yuepaShopMyInfo")).execute(aVar);
    }

    /* renamed from: P */
    public void m11294P(int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/mm/del")).tag("yuepaShopMMDel")).params("id", i, new boolean[0])).execute(aVar);
    }

    /* renamed from: f */
    public void m11209f(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/my/update")).tag("yuepaShopMyUpdate")).params("contact", str, new boolean[0])).params("serving_intro", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: B */
    public void m11311B(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/yuepa/shop/mm/city")).tag("yuepaShopMMCity")).execute(aVar);
    }

    /* renamed from: C */
    public void m11309C(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/video/keyword/random/list")).tag("videoKeywordRandomList")).execute(aVar);
    }

    /* renamed from: c */
    public void m11235c(String str, String str2, int i, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/video/short")).tag("videoShort")).params("video_id", str, new boolean[0])).params("type_ids", str2, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    /* renamed from: D */
    public void m11307D(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/game/module")).tag("gameModule")).execute(aVar);
    }

    /* renamed from: g */
    public void m11202g(String str, String str2, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/game/enter")).tag("gameEnter")).params("code", str, new boolean[0])).params("device_type", "android", new boolean[0])).params("device_info", str2, new boolean[0])).execute(aVar);
    }

    /* renamed from: E */
    public void m11305E(AbsHttpCallback aVar) {
        ((PostRequest) OkGo.m12777b(m11274a("/game/price/list")).tag("gameModule")).execute(aVar);
    }

    /* renamed from: v */
    public void m11152v(String str, AbsHttpCallback aVar) {
        ((PostRequest) ((PostRequest) OkGo.m12777b(m11274a("/game/action")).tag("gameAction")).params("action", str, new boolean[0])).execute(aVar);
    }
}
