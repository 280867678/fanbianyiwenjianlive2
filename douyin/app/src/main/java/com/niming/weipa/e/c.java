package com.niming.weipa.e;

import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import c.f.a.b;
import c.f.a.e.e;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.base.b;
import com.niming.framework.basedb.h;
import com.niming.weipa.b.a;
import com.niming.weipa.model.AddLadyModel;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.utils.TestUtil;
import com.niming.weipa.utils.e0;
import com.niming.weipa.utils.j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.d0;

/* compiled from: HttpHelper2.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static c f8425b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f8426c = "/app/api";

    /* renamed from: a  reason: collision with root package name */
    private final String f8427a = "2";

    public static List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("http://dy-api.yjcykj.com");
        arrayList.add("http://api-dy-x.hshsxkj.com");
        arrayList.add("http://api.doyin.info");
        arrayList.add("http://api.duoyin.info");
        arrayList.add("http://api.dooyin.info");
        return arrayList;
    }

    public static c b() {
        if (f8425b == null) {
            f8425b = new c();
        }
        return f8425b;
    }

    private String c(String str) {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (!k0.c(authLoginDeviceModel) || !k0.c(authLoginDeviceModel.getConfig().getSys())) {
            return "/" + str;
        }
        String upload_url = authLoginDeviceModel.getConfig().getSys().getUpload_url();
        return upload_url + str;
    }

    public void A(a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/home")).tag("videoHomeRecommend")).params("is_free", 0, new boolean[0])).execute(aVar);
    }

    public void B(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/attention")).tag("videoAttention")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void C(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/buy")).tag("videoBuy")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    public void D(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/buy/list")).tag("videoBuyLongList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    public void E(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/buy/list")).tag("videoBuyShortList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    public void F(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/delete")).tag("videoDelete")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    public void G(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/info")).tag("userInfo2")).params("video_id", i, new boolean[0])).execute(aVar);
    }

    public void H(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    public void I(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/like/list")).tag("videoLikeShortList")).params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    public void J(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/like/type")).tag("videoLikeType")).params("type_id", i, new boolean[0])).execute(aVar);
    }

    public void K(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/like/type/list")).tag("videoLikeTypeList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void L(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/modules")).tag("videoModule")).params("page", i, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    public void M(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/recommend")).tag("videoRecommendShortVideo")).params("is_long", 0, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void N(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/vip/recharge")).tag("vipRecharge")).params("amount", i, new boolean[0])).execute(aVar);
    }

    public void O(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/yuepa/like")).tag("yuepaLike")).params("shop_id", i, new boolean[0])).execute(aVar);
    }

    public void P(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/yuepa/list/like")).tag("yuepaListLike")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void Q(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/yuepa/shop/mm/del")).tag("yuepaShopMMDel")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void d(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/feedback/create")).tag("feedbackCreateText")).params(FirebaseAnalytics.b.N, str, new boolean[0])).params("type", 1, new boolean[0])).execute(aVar);
    }

    public void e(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/feedback/game/create")).tag("feedbackCreateImg")).params(FirebaseAnalytics.b.N, str, new boolean[0])).params("type", 2, new boolean[0])).execute(aVar);
    }

    public void f(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/feedback/game/create")).tag("feedbackCreateText")).params(FirebaseAnalytics.b.N, str, new boolean[0])).params("type", 1, new boolean[0])).execute(aVar);
    }

    public void g(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void h(a aVar) {
        ((PostRequest) b.f(b("/user/info")).tag("getUserInfo")).execute(aVar);
    }

    public void i(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/user/unbindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    public void j(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/version")).tag("getSiteVersion")).params("device_type", "A", new boolean[0])).params(SerializableCookie.DOMAIN, str, new boolean[0])).execute(aVar);
    }

    public void k(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/relation/do")).tag("relationDo")).params("to_user_id", str, new boolean[0])).execute(aVar);
    }

    public void l(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/invite/list")).tag("logInvite")).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    public void m(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/log/viporder")).tag("logVipOrder")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void n(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/message/index")).tag("msgList")).params("page_size", 20, new boolean[0])).params("page", i, new boolean[0])).execute(aVar);
    }

    public void o(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/bindcode")).tag("userBindcode")).params("code", str, new boolean[0])).execute(aVar);
    }

    public void p(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/msg/list/v2")).tag("msgList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void q(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/findbyqr")).tag("userFindByQr")).params("qrcode", str, new boolean[0])).execute(aVar);
    }

    public void r(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/update")).tag("userUpdateAvatar")).params("avatar", str, new boolean[0])).execute(aVar);
    }

    public void s(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/update")).tag("userUpdateIntro")).params("intro", str, new boolean[0])).execute(aVar);
    }

    public void t(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/update")).tag("userUpdateNick")).params("nick", str, new boolean[0])).execute(aVar);
    }

    public void u(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/update")).tag("userUpdatePersonTopBg")).params("cover", str, new boolean[0])).execute(aVar);
    }

    public void v(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/history/remove")).tag("videoHistoryRemove")).params("video_ids", str, new boolean[0])).execute(aVar);
    }

    public void w(a aVar) {
        ((PostRequest) b.f(b("/user/upload/can")).tag("uploadCan")).execute(aVar);
    }

    public void x(a aVar) {
        ((PostRequest) b.f(b("/user/sign")).tag("userSign")).execute(aVar);
    }

    public void y(a aVar) {
        ((PostRequest) b.f(b("/user/upload/info")).tag("uploadInfo")).execute(aVar);
    }

    public void z(a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/video/home")).tag("videoHomeFree")).params("is_free", 1, new boolean[0])).execute(aVar);
    }

    public void h(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/user/bindphone")).tag("userBindphone")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    public void w(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/vip/lists")).tag("vipLists")).params("order_type", 1, new boolean[0])).params("is_vip", "y".equals(str) ? 1 : 0, new boolean[0])).execute(aVar);
    }

    public void x(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/vip/lists")).tag("vipListsMember")).params("order_type", 2, new boolean[0])).params("is_vip", "y".equals(str) ? 1 : 0, new boolean[0])).execute(aVar);
    }

    public void y(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/tag/info")).tag("searchTagInfo")).params("type_id", i, new boolean[0])).execute(aVar);
    }

    public void A(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/user/upload/detail")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void C(a aVar) {
        ((PostRequest) b.f(b("/video/keywordtop/list")).tag("videoKeywordtopList")).execute(aVar);
    }

    public void F(a aVar) {
        ((PostRequest) b.f(b("/yuepa/shop/my/info")).tag("yuepaShopMyInfo")).execute(aVar);
    }

    public String b(String str) {
        String c2 = h.a().c(a.n);
        if (!TextUtils.isEmpty(c2)) {
            return c2 + f8426c + str;
        }
        return "http://app.dylite.ipx.mx" + f8426c + str;
    }

    public void k(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/log/coins")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void o(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/message/notice/list")).tag("messageNoticeList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void q(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/photos/buy")).tag("photosBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void r(a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/list/hot")).tag("searchShortVideoListHot")).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    public void s(a aVar) {
        ((PostRequest) b.f(b("/search/tag/hot")).tag("searchTagHot")).execute(aVar);
    }

    public void t(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/photos/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void u(a aVar) {
        ((PostRequest) b.f(b("/share/index")).tag("shareIndex")).execute(aVar);
    }

    public void v(a aVar) {
        ((PostRequest) b.f(b("/tab/list")).tag("tabList")).execute(aVar);
    }

    public void z(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/tab/h5/list")).tag("tabH5Lit")).params("position", i, new boolean[0])).execute(aVar);
    }

    public void B(a aVar) {
        ((PostRequest) b.f(b("/video/keyword/random/list")).tag("videoKeywordRandomList")).execute(aVar);
    }

    public void d(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    public void e(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).params("order_key", "like", new boolean[0])).execute(aVar);
    }

    public void f(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/orders/proof")).tag("ordersProof")).params("order_sn", str, new boolean[0])).params("file_path", str2, new boolean[0])).execute(aVar);
    }

    public void i(a aVar) {
        ((PostRequest) b.f(b("/invite/rule")).tag("inviteRule")).execute(aVar);
    }

    public void j(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/game/order")).tag("gameOrder")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void l(a aVar) {
        ((PostRequest) b.f(b("/relation/anchor")).tag("relationAnchor")).execute(aVar);
    }

    public void m(a aVar) {
        ((PostRequest) b.f(b("/search/anchor/hot")).tag("searchAnchorHot")).execute(aVar);
    }

    public void n(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/sendmsg")).tag("sendmsg")).params("phone", str, new boolean[0])).execute(aVar);
    }

    public void p(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/user/data")).tag("relationDo")).params("code", str, new boolean[0])).execute(aVar);
    }

    public void D(a aVar) {
        ((PostRequest) b.f(b("/yuepa/city")).tag("yuepaCity")).execute(aVar);
    }

    public void E(a aVar) {
        ((PostRequest) b.f(b("/yuepa/shop/mm/city")).tag("yuepaShopMMCity")).execute(aVar);
    }

    public void s(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/photos/like")).tag("photosLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void u(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/photos/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void v(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/anchor/group")).tag("searchAnchorGroup")).params("page", i, new boolean[0])).params("page_size", 3, new boolean[0])).execute(aVar);
    }

    public void a(String str, e eVar) {
        ((PostRequest) ((PostRequest) b.f(str).tag(str)).tag("get")).execute(eVar);
    }

    public void c(a aVar) {
        ((PostRequest) b.f(b("/floor/authority")).tag("floorAuthority")).execute(aVar);
    }

    public void g(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("searchPersonLongVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "1", new boolean[0])).execute(aVar);
    }

    public void h(String str, int i, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/video/like/list")).tag("videoLikeShortList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    public void i(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("searchShortList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    public void l(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/anchor")).tag("searchAnchor")).params("keywords", str, new boolean[0])).execute(aVar);
    }

    public void m(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/type/info")).tag("searchTypeInfo")).params("type_id", str, new boolean[0])).execute(aVar);
    }

    public void q(a aVar) {
        ((PostRequest) b.f(b("/search/recommend/tag")).tag("searchRecommendType")).execute(aVar);
    }

    public void r(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/photos/info")).tag("photosInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void w(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/anchor/hot/v3")).tag("searchAnchorHotV2")).params("page", i, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    public void x(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/index/tag/video")).tag("searchIndexTagVideo")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void b(AddLadyModel addLadyModel, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/yuepa/shop/mm/update")).tag("yuepaShopMMUpdate")).params("id", addLadyModel.getId(), new boolean[0])).params("title", addLadyModel.getTitle(), new boolean[0])).params("video", addLadyModel.getVideo(), new boolean[0])).params("province", addLadyModel.getProvince(), new boolean[0])).params("city", addLadyModel.getCity(), new boolean[0])).params("images", addLadyModel.getImages(), new boolean[0])).params("is_top", addLadyModel.getIs_top(), new boolean[0])).execute(aVar);
    }

    public void k(a aVar) {
        ((PostRequest) b.f(b("/photos/search_type")).tag("photosSearchType")).execute(aVar);
    }

    public void n(a aVar) {
        ((PostRequest) b.f(b("/search/index")).tag("searchIndex")).execute(aVar);
    }

    public void o(a aVar) {
        ((PostRequest) b.f(b("/search/list/hot")).tag("searchListHot")).execute(aVar);
    }

    public void p(a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/search/list/hot")).tag("searchLongVideoListHot")).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    public void t(a aVar) {
        ((PostRequest) b.f(b("/search/upload/tag")).tag("searchUploadTag")).execute(aVar);
    }

    public void a(String str, String str2, String str3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/auth/login/device")).tag("authLoginDevice")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("code", str2, new boolean[0])).params("channel", str3, new boolean[0])).params("version", com.niming.weipa.a.f, new boolean[0])).execute(aVar);
    }

    public void c(String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/feedback/create")).tag("feedbackCreateImg")).params(FirebaseAnalytics.b.N, str, new boolean[0])).params("type", 2, new boolean[0])).execute(aVar);
    }

    public void f(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 0, new boolean[0])).params("page_size", 20, new boolean[0])).params("order_key", "online_at", new boolean[0])).execute(aVar);
    }

    public void j(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/user/list")).tag("videoUserList")).params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 0, new boolean[0])).execute(aVar);
    }

    public void d(String str, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/tag")).tag("searchTag")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    public void e(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/relation/list")).tag("relationList")).params("page", i, new boolean[0])).params("type", str, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void c(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 1, new boolean[0])).params("order_key", "online_at", new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    public void g(String str, int i, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/video/history/list")).tag("videoHistoryList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void h(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("searchPersonShortVideoList")).params("page", i, new boolean[0])).params("code", str, new boolean[0])).params("page_size", 15, new boolean[0])).params("is_long", "0", new boolean[0])).execute(aVar);
    }

    public void i(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/game/detail")).tag("logCoins")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void j(a aVar) {
        ((PostRequest) b.f(b("/log/link")).tag("logLink")).execute(aVar);
    }

    public d0 a(String str, String str2) throws IOException {
        return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/auth/refresh/token")).tag("authRefreshToken")).params("device_no", str, new boolean[0])).params("device_type", "A", new boolean[0])).params("old_token", str2, new boolean[0])).execute();
    }

    public void d(String str, String str2, int i, String str3, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/search/user/list")).tag("searchUserList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("keywords", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void f(String str, int i, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/video/buy/list")).tag("videoBuyShortList");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void b(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/code/info")).tag("codeInfo")).params("code", str, new boolean[0])).execute(aVar);
    }

    public void e(String str, int i, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/video/attention")).tag("videoAttention");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("is_long", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void i(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/game/action")).tag("gameAction")).params("action", str, new boolean[0])).execute(aVar);
    }

    public void j(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/yuepa/shop/my/update")).tag("yuepaShopMyUpdate")).params("contact", str, new boolean[0])).params("serving_intro", str2, new boolean[0])).execute(aVar);
    }

    public void g(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/floor/list/like")).tag("photosListLike")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void h(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/video/module/list")).tag("videoModuleList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("module_id", i2, new boolean[0])).execute(aVar);
    }

    public void b(a aVar) {
        ((PostRequest) b.f(b("/feedback/types")).tag("feedbackTypes")).execute(aVar);
    }

    public void c(String str, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("searchList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    public void a(File file, String str, a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.b("postwork", "===sign 原文:" + str2);
        String upperCase = e0.b(str2).toUpperCase();
        LogUtils.b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        b.f(c(sb.toString())).params("file", file).execute(aVar);
    }

    public void b(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/feedback/list")).tag("feedbackList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void f(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("searchLongList")).params("page", i, new boolean[0])).params("keywords", str, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", 1, new boolean[0])).execute(aVar);
    }

    public void e(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/floor/like")).tag("floorLike")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void g(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/floor/delete/info")).tag("floorDeleteInfo")).params("floor_id", str, new boolean[0])).execute(aVar);
    }

    public void d(a aVar) {
        ((PostRequest) b.f(b("/floor/search_type")).tag("floorSearchType")).execute(aVar);
    }

    public void h(String str, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/floor/order/add")).tag("floorOrderAdd")).params("floor_post_id", str, new boolean[0])).execute(aVar);
    }

    public void c(String str, String str2, int i, String str3, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/search/list")).tag("searchTypeList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str3)) {
            postRequest.params("order_key", str3, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("type_id", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void b(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/list")).tag("shortVideoListType")).params("type_id", i2, new boolean[0])).params("page", i, new boolean[0])).params("is_long", 1, new boolean[0])).params("order_key", "like", new boolean[0])).params("page_size", 12, new boolean[0])).execute(aVar);
    }

    public void d(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/floor/info")).tag("floorInfo")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void e(a aVar) {
        ((PostRequest) b.f(b("/game/image/code/create")).tag("gameImageCodeCreate")).execute(aVar);
    }

    public void g(a aVar) {
        ((PostRequest) b.f(b("/game/price/list")).tag("gameModule")).execute(aVar);
    }

    public void h(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/floor/list/my")).tag("floorListMy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void e(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/game/image/code/check")).tag("gameImageCodeCheck")).params("phone", str, new boolean[0])).params("img_code", str2, new boolean[0])).execute(aVar);
    }

    public void f(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/floor/list/buy")).tag("photosListBuy")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void g(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/report/action")).tag("reportAction")).params(NotificationCompat.i0, str, new boolean[0])).params("event_data", str2, new boolean[0])).execute(aVar);
    }

    public void d(String str, String str2, String str3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/yuepa/shop/info")).tag("yuepaShopInfo")).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("channel", str, new boolean[0])).params("shop_code", str3, new boolean[0])).execute(aVar);
    }

    public void f(a aVar) {
        ((PostRequest) b.f(b("/game/module")).tag("gameModule")).execute(aVar);
    }

    public void b(String str, String str2, int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/tab/vip/module")).tag("tabModule")).params("channel", str, new boolean[0])).params("tab_id", i, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    public void a(File file, String str, e eVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.b("postwork", "===sign 原文:" + str2);
        String upperCase = e0.b(str2).toUpperCase();
        LogUtils.b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        b.f(c(sb.toString())).params("file", file).execute(eVar);
    }

    public void c(int i, a aVar) {
        ((PostRequest) ((PostRequest) b.f(b("/floor/buy")).tag("floorBuy")).params("id", i, new boolean[0])).execute(aVar);
    }

    public void d(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/search/anchor/more")).tag("searchAnchorMore")).params(FirebaseAnalytics.b.k, i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void c(String str, String str2, String str3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/msg/send_user_msg/v2")).tag("msgSeedUserMsg")).params("to_code", str, new boolean[0])).params("msg_type", str2, new boolean[0])).params("msg_content", str3, new boolean[0])).execute(aVar);
    }

    public void d(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/game/enter")).tag("gameEnter")).params("code", str, new boolean[0])).params("device_type", "android", new boolean[0])).params("device_info", str2, new boolean[0])).execute(aVar);
    }

    public void b(String str, String str2, int i, String str3, a aVar) {
        PostRequest postRequest = (PostRequest) b.f(b("/search/list")).tag("searchLabelList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("tag_id", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void c(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) b.f(b("/floor/feel/list")).tag("floorFeelList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).params("floor_post_id", str, new boolean[0])).execute(aVar);
    }

    public d0 a(File file, String str, b.c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.b("postwork", "===sign 原文:" + str2);
        String upperCase = e0.b(str2).toUpperCase();
        LogUtils.b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        try {
            return ((PostRequest) c.f.a.b.f(c(sb.toString())).uploadInterceptor(cVar)).params("file", file).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void c(String str, String str2, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/video/short")).tag("videoShort")).params("video_id", str, new boolean[0])).params("type_ids", str2, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void b(String str, String str2, int i, a aVar) {
        PostRequest postRequest = (PostRequest) c.f.a.b.f(b("/search/list")).tag("searchUserVideoList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void c(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/game/bind/send")).tag("gameBindSend")).params("phone", str, new boolean[0])).params("code", str2, new boolean[0])).execute(aVar);
    }

    public void b(String str, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/photos/list")).tag("photosList")).params("images_type", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    public void b(String str, int i, int i2, int i3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/tab/vip/change")).tag("tabVipChange")).params("module_id", i, new boolean[0])).params("protocol", str, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", i3, new boolean[0])).execute(aVar);
    }

    public void a(File file, String str, e eVar, b.c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("?platform=A");
        sb.append("&dir=" + str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sb.append("&timestamp=");
        sb.append(currentTimeMillis);
        String str2 = "A" + currentTimeMillis + TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2);
        LogUtils.b("postwork", "===sign 原文:" + str2);
        String upperCase = e0.b(str2).toUpperCase();
        LogUtils.b("postwork", "===sign md5:" + upperCase);
        sb.append("&sign=");
        sb.append(upperCase);
        ((PostRequest) c.f.a.b.f(c(sb.toString())).uploadInterceptor(cVar)).params("file", file).execute(eVar);
    }

    public void b(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/comments/list")).tag("commentsList")).params("page", i, new boolean[0])).params("page_size", 15, new boolean[0])).params("content_id", str, new boolean[0])).params("comment_table", "2", new boolean[0])).execute(aVar);
    }

    public void b(String str, String str2, String str3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/error/images")).tag("errorImages")).params("from_type", "A", new boolean[0])).params("image_model", str, new boolean[0])).params("image_id", str2, new boolean[0])).params("image_ceb", str3, new boolean[0])).execute(aVar);
    }

    public void a(PublishFloorModel publishFloorModel, a aVar) {
        String str;
        String str2;
        LogUtils.b("发布 floorPublish PublishFloorModel = " + publishFloorModel.toString());
        String replaceAll = publishFloorModel.getServing_intro().replaceAll("\n", a.F);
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
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/publish")).tag("floorPublish")).params("title", publishFloorModel.getTitle(), new boolean[0])).params("type", publishFloorModel.getType(), new boolean[0])).params("province", publishFloorModel.getProvince(), new boolean[0])).params("city", publishFloorModel.getCity(), new boolean[0])).params("people", publishFloorModel.getPeople(), new boolean[0])).params("age", publishFloorModel.getAge(), new boolean[0])).params("serving", str2, new boolean[0])).params("serving_money", str, new boolean[0])).params("serving_intro", replaceAll, new boolean[0])).params("contact", publishFloorModel.getContact(), new boolean[0])).params("milieu", publishFloorModel.getMilieu(), new boolean[0])).params("decide_coins", publishFloorModel.getDecide_coins(), new boolean[0])).params("images", publishFloorModel.getImages(), new boolean[0])).params("video", publishFloorModel.getVideo(), new boolean[0])).params("cover", publishFloorModel.getCover(), new boolean[0])).execute(aVar);
    }

    public void b(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/set_status")).tag("floorSetStatus")).params("status", str, new boolean[0])).params("floor_id", str2, new boolean[0])).execute(aVar);
    }

    public void a(AddLadyModel addLadyModel, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/yuepa/shop/mm/add")).tag("yuepaShopMMAdd")).params("title", addLadyModel.getTitle(), new boolean[0])).params("video", addLadyModel.getVideo(), new boolean[0])).params("province", addLadyModel.getProvince(), new boolean[0])).params("city", addLadyModel.getCity(), new boolean[0])).params("images", addLadyModel.getImages(), new boolean[0])).params("is_top", addLadyModel.getIs_top(), new boolean[0])).execute(aVar);
    }

    public void a(PublishFloorModel publishFloorModel, String str, a aVar) {
        String str2;
        String str3;
        LogUtils.b("更新 floorUpdate PublishFloorModel = " + publishFloorModel.toString());
        if (publishFloorModel.getServing_money().contains("#")) {
            str2 = publishFloorModel.getServing_money().replace("#", ",");
        } else {
            str2 = publishFloorModel.getServing_money().replace("＃", ",");
        }
        String replaceAll = publishFloorModel.getServing_intro().replaceAll("\n", a.F);
        if (publishFloorModel.getServing().contains("#")) {
            str3 = publishFloorModel.getServing().replace("#", ",");
        } else {
            str3 = publishFloorModel.getServing().replace("＃", ",");
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/update")).tag("floorPublish")).params("title", publishFloorModel.getTitle(), new boolean[0])).params("type", publishFloorModel.getType(), new boolean[0])).params("province", publishFloorModel.getProvince(), new boolean[0])).params("city", publishFloorModel.getCity(), new boolean[0])).params("people", publishFloorModel.getPeople(), new boolean[0])).params("age", publishFloorModel.getAge(), new boolean[0])).params("serving", str3, new boolean[0])).params("serving_money", str2, new boolean[0])).params("serving_intro", replaceAll, new boolean[0])).params("contact", publishFloorModel.getContact(), new boolean[0])).params("milieu", publishFloorModel.getMilieu(), new boolean[0])).params("decide_coins", publishFloorModel.getDecide_coins(), new boolean[0])).params("images", publishFloorModel.getImages(), new boolean[0])).params("video", publishFloorModel.getVideo(), new boolean[0])).params("cover", publishFloorModel.getCover(), new boolean[0])).params("floor_id", str, new boolean[0])).execute(aVar);
    }

    public void a(int i, String str, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/vip/buyvip")).tag("buyVip")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", i2, new boolean[0])).execute(aVar);
    }

    public void a(int i, int i2, String str, int i3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/vip/buyvip")).tag("buyVip")).params("vip_id", i2, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", i3, new boolean[0])).params("amount", i, new boolean[0])).execute(aVar);
    }

    public void a(int i, String str, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/vip/buyvip")).tag("buyDiamond")).params("vip_id", i, new boolean[0])).params("payment_id", str, new boolean[0])).params("order_type", 2, new boolean[0])).execute(aVar);
    }

    public void a(String str, a aVar) {
        ((PostRequest) ((PostRequest) c.f.a.b.f(b("/code/exchange")).tag("codeExchange")).params("code", str, new boolean[0])).execute(aVar);
    }

    public d0 a(String str) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/crash/log")).params("message", str, new boolean[0])).params("ua", Build.MODEL, new boolean[0])).params("user_id", j.b().getCode(), new boolean[0])).params("device_type", "A", new boolean[0])).params("device_no", h.a().c(a.f8376a), new boolean[0])).params("version", com.niming.weipa.a.f, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/feedback/game/list")).tag("feedbackGameList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void a(a aVar) {
        ((PostRequest) c.f.a.b.f(b("/feedback/bot/index")).tag("feedbackList")).execute(aVar);
    }

    public void a(int i, boolean z, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/video/like")).tag("videoLike")).params("video_id", i, new boolean[0])).params("is_long", z ? 1 : 0, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/tab/module")).tag("tabModule")).params("channel", str, new boolean[0])).params("tab_id", i, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 5, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, int i, String str3, a aVar) {
        PostRequest postRequest = (PostRequest) c.f.a.b.f(b("/search/list")).tag("searchList");
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("keywords", str, new boolean[0])).params("order_key", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void a(int i, int i2, int i3, String str, a aVar) {
        PostRequest postRequest = (PostRequest) c.f.a.b.f(b("/video/play")).tag("videoPlay");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("type_ids", str, new boolean[0]);
        }
        ((PostRequest) ((PostRequest) ((PostRequest) postRequest.params("is_long", i3, new boolean[0])).params("video_id", i, new boolean[0])).params("duration", i2, new boolean[0])).execute(aVar);
    }

    public void a(String str, int i, int i2, int i3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/tab/change")).tag("tabChange")).params("protocol", str, new boolean[0])).params("module_id", i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", i3, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, int i, String str3, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/yuepa/shop/list")).tag("yuepaShopList")).params("channel", str, new boolean[0])).params("type", i, new boolean[0])).params("city", str3, new boolean[0])).params("page", i2, new boolean[0])).params("is_vip", "y".equals(str2) ? 1 : 0, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, String str3, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/yuepa/shop/mm/list")).tag("yuepaShopMMList")).params("shop_code", str, new boolean[0])).params("city", str2, new boolean[0])).params("province", str3, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/list")).tag("floorSearchType")).params("province", str, new boolean[0])).params("city", str2, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, int i, int i2, String str3, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/list")).tag("floorSearchType")).params("province", str, new boolean[0])).params("city", str2, new boolean[0])).params("page", i, new boolean[0])).params("type", i2, new boolean[0])).params("code", str3, new boolean[0])).params("page_size", 10, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/comments/create")).tag("commentsCreate")).params("comment_msg", str, new boolean[0])).params("content_id", str2, new boolean[0])).params("comment_table", "2", new boolean[0])).execute(aVar);
    }

    public void a(int i, int i2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/order/list")).tag("floorOrderList")).params("type", i, new boolean[0])).params("page", i2, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }

    public void a(int i, int i2, String str, String str2, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/search/list")).tag("searchVideoList")).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).params("is_long", i2, new boolean[0])).params("order_key", str2, new boolean[0])).params("keywords", str, new boolean[0])).execute(aVar);
    }

    public void a(int i, String str, int i2, String str2, String str3, a aVar) {
        PostRequest postRequest = (PostRequest) c.f.a.b.f(b("/search/list")).tag("searchVideoList");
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

    public void a(String str, int i, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/msg/more/v2")).tag("msgMore")).params("other_code", str, new boolean[0])).params("page", i, new boolean[0])).params("page_size", 20, new boolean[0])).execute(aVar);
    }

    public void a(int i, String str, String str2, a aVar) {
        PostRequest postRequest = (PostRequest) c.f.a.b.f(b("/video/user/video")).tag("videoUserVideo");
        if (!TextUtils.isEmpty(str)) {
            postRequest.params("check", str, new boolean[0]);
        }
        if (!TextUtils.isEmpty(str2)) {
            postRequest.params("is_long", str2, new boolean[0]);
        }
        ((PostRequest) postRequest.params("page", i, new boolean[0])).params("page_size", 20, new boolean[0]);
        postRequest.execute(aVar);
    }

    public d0 a(String str, int i, String str2, String str3, String str4, String str5, String str6) {
        try {
            return ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/video/user/upload")).tag("videoUserUpload")).params("title", str2, new boolean[0])).params("cover", str3, new boolean[0])).params("coins", i, new boolean[0])).params("cover", str3, new boolean[0])).params("is_long", str, new boolean[0])).params("duration", str4, new boolean[0])).params("type_ids", str5, new boolean[0])).params("mu", str6, new boolean[0])).execute();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/video/user/upload")).tag("videoUserUpload")).params("title", str, new boolean[0])).params("cover", str2, new boolean[0])).params("duration", str3, new boolean[0])).params("type_ids", str4, new boolean[0])).params("mu", str5, new boolean[0])).execute(aVar);
    }

    public void a(String str, String str2, String str3, String str4, a aVar) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) c.f.a.b.f(b("/floor/feel/create")).tag("floorFeelCreate")).params("floor_post_id", str, new boolean[0])).params("comment_msg", str2, new boolean[0])).params("comment_image", str3, new boolean[0])).params("order_sn", str4, new boolean[0])).params("page_size", 15, new boolean[0])).execute(aVar);
    }
}
