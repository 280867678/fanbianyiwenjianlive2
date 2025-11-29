package com.limit.cache.p341d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HostEntity;
import com.limit.cache.bean.HostItemEntity;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.Recommend;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.p346h.C5682u;
import com.limit.shortvideo.p352dc.LongAdData;
import com.limit.shortvideo.p352dc.MarqueeData;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p196z.C2954a;
import p063c.p244l.p245a.p246e.C3181b;
import p426f.p429c0.C7451f;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.l */
/* loaded from: classes.dex */
public final class C5479l {

    /* renamed from: a */
    public static final C5479l f23177a = new C5479l();

    /* renamed from: com.limit.cache.d.l$a */
    /* loaded from: classes.dex */
    public static final class C5480a extends C2954a<List<? extends Category>> {
        C5480a() {
        }
    }

    /* renamed from: com.limit.cache.d.l$b */
    /* loaded from: classes.dex */
    public static final class C5481b extends C2954a<HashMap<Integer, ReceiptItemBean>> {
        C5481b() {
        }
    }

    /* renamed from: com.limit.cache.d.l$c */
    /* loaded from: classes.dex */
    public static final class C5482c extends C2954a<List<? extends WinNewEntity>> {
        C5482c() {
        }
    }

    private C5479l() {
    }

    /* renamed from: A */
    public static final void m8277A(Auth auth) {
        C1495y.f6883a.m21624d("KEY_VISITOR_USER_AUTH", new C2807f().m17041r(auth));
    }

    /* renamed from: B */
    public static final void m8276B(List<? extends WinNewEntity> list) {
        C1495y.f6883a.m21624d("winData", new C2807f().m17041r(list));
    }

    /* renamed from: C */
    private final void m8275C(ConfigEntity.CategoryHome categoryHome) {
        C1495y.f6883a.m21624d("categoryV2", new C2807f().m17041r(categoryHome));
    }

    /* renamed from: D */
    public static final void m8274D(List<? extends Category> list) {
        C1495y.f6883a.m21624d("channelsKey", new C2807f().m17041r(list));
    }

    /* renamed from: H */
    public static final void m8270H(Recommend.RecommendList recommendList) {
        C1495y.f6883a.m21624d("recommendKey", new C2807f().m17041r(recommendList));
    }

    /* renamed from: I */
    public static final void m8269I(MyShareEntity myShareEntity) {
        C1495y.f6883a.m21624d("MyShareEntity", new C2807f().m17041r(myShareEntity));
    }

    /* renamed from: J */
    private final void m8268J(SystemPlacard systemPlacard) {
        C1495y.f6883a.m21624d("SystemPlacard", new C2807f().m17041r(systemPlacard));
    }

    /* renamed from: N */
    private final void m8264N(String str) {
        C1495y.f6883a.m21624d(C1452a.f6835g, str);
    }

    /* renamed from: O */
    public static final void m8263O(String str) {
        C1495y.f6883a.m21624d("video_last_page", str);
    }

    /* renamed from: P */
    public static final void m8262P(boolean z) {
        C1495y.f6883a.m21624d("isUseMobileNet", Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static final AdData m8261a() {
        String str = (String) C1495y.f6883a.m21627a("KEY_BANNER_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AdData) new C2807f().m17050i(str, AdData.class);
    }

    /* renamed from: c */
    public static final ConfigEntity.CategoryHome m8259c() {
        String str = (String) C1495y.f6883a.m21627a("categoryV2", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.CategoryHome) new C2807f().m17050i(str, ConfigEntity.CategoryHome.class);
    }

    /* renamed from: d */
    public static final List<Category> m8258d() {
        String str = (String) C1495y.f6883a.m21627a("channelsKey", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object m17049j = new C2807f().m17049j(str, new C5480a().m16776e());
        C7603l.m1981d(m17049j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<Category?>?>() {}.type\n            )");
        return (List) m17049j;
    }

    /* renamed from: f */
    public static final ConfigEntity m8256f() {
        String str = (String) C1495y.f6883a.m21627a("ConfigEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity) new C2807f().m17050i(str, ConfigEntity.class);
    }

    /* renamed from: g */
    public static final ConfigEntity.VideoCornerMaker m8255g() {
        String str = (String) C1495y.f6883a.m21627a("cornerMaker", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.VideoCornerMaker) new C2807f().m17050i(str, ConfigEntity.VideoCornerMaker.class);
    }

    /* renamed from: h */
    public static final String m8254h() {
        return (String) C1495y.f6883a.m21627a("hostUrlKey", "https://api.a.hbydmy.com");
    }

    /* renamed from: j */
    public static final LongAdData m8252j() {
        String str = (String) C1495y.f6883a.m21627a("KEY_LONG_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (LongAdData) new C2807f().m17050i(str, LongAdData.class);
    }

    /* renamed from: k */
    public static final List<String> m8251k() {
        List m2097j;
        SharedPreferences m21625c = C1495y.f6883a.m21625c(ApplicationC5437b.f23061h);
        String string = m21625c == null ? null : m21625c.getString("myChannelIds", "");
        if (!TextUtils.isEmpty(string)) {
            C7603l.m1982c(string);
            Object[] array = new C7451f(",").m2317c(string, 0).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            m2097j = C7512l.m2097j(Arrays.copyOf(strArr, strArr.length));
            return new ArrayList(m2097j);
        }
        return new ArrayList();
    }

    /* renamed from: l */
    public static final HashMap<Integer, ReceiptItemBean> m8250l() {
        String str = (String) C1495y.f6883a.m21627a(C7603l.m1974k("KEY_NO_READ", ApplicationC5437b.f23061h.m15538h().getUserId()), "");
        return TextUtils.isEmpty(str) ? new HashMap<>() : (HashMap) new C2807f().m17049j(str, new C5481b().m16776e());
    }

    /* renamed from: m */
    public static final Recommend.RecommendList m8249m() {
        String str = (String) C1495y.f6883a.m21627a("recommendKey", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Recommend.RecommendList) new C2807f().m17050i(str, Recommend.RecommendList.class);
    }

    /* renamed from: n */
    public static final MarqueeData m8248n() {
        String str = (String) C1495y.f6883a.m21627a("KEY_SCROLL_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MarqueeData) new C2807f().m17050i(str, MarqueeData.class);
    }

    /* renamed from: o */
    public static final MyShareEntity m8247o() {
        String str = (String) C1495y.f6883a.m21627a("MyShareEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MyShareEntity) new C2807f().m17050i(str, MyShareEntity.class);
    }

    /* renamed from: q */
    public static final Auth m8245q() {
        String str = (String) C1495y.f6883a.m21627a("KEY_VISITOR_USER_AUTH", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Auth) new C2807f().m17050i(str, Auth.class);
    }

    /* renamed from: r */
    public static final List<WinNewEntity> m8244r() {
        String str = (String) C1495y.f6883a.m21627a("winData", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object m17049j = new C2807f().m17049j(str, new C5482c().m16776e());
        C7603l.m1981d(m17049j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<WinNewEntity?>?>() {}.type\n            )");
        return (List) m17049j;
    }

    /* renamed from: s */
    public static final boolean m8243s() {
        Object m21627a = C1495y.f6883a.m21627a("isUseMobileNet", Boolean.FALSE);
        Objects.requireNonNull(m21627a, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) m21627a).booleanValue();
    }

    /* renamed from: t */
    public static final void m8242t(AdData adData) {
        C1495y.f6883a.m21624d("KEY_BANNER_AD", new C2807f().m17041r(adData));
    }

    /* renamed from: u */
    private final void m8241u(HostEntity hostEntity) {
        C1495y.f6883a.m21624d("hostEntityKeyV2", new C2807f().m17041r(hostEntity));
    }

    /* renamed from: v */
    public static final void m8240v(String str) {
        C7603l.m1980e(str, "json");
        C1495y.f6883a.m21624d("hostUrlKey", str);
    }

    /* renamed from: w */
    public static final void m8239w(LongAdData longAdData) {
        C1495y.f6883a.m21624d("KEY_LONG_AD", new C2807f().m17041r(longAdData));
    }

    /* renamed from: x */
    public static final void m8238x(List<String> list) {
        C5479l c5479l = f23177a;
        C7603l.m1982c(list);
        c5479l.m8236z("myChannelIds", TextUtils.join(",", list));
    }

    /* renamed from: y */
    public static final void m8237y(MarqueeData marqueeData) {
        C1495y.f6883a.m21624d("KEY_SCROLL_AD", new C2807f().m17041r(marqueeData));
    }

    /* renamed from: E */
    public final void m8273E(AppVersion appVersion) {
        C1495y.f6883a.m21624d("CheckApk", new C2807f().m17041r(appVersion));
    }

    /* renamed from: F */
    public final void m8272F(ConfigEntity configEntity) {
        C1495y.f6883a.m21624d("ConfigEntity", new C2807f().m17041r(configEntity));
        if (configEntity != null) {
            m8273E(configEntity.getCheckVesrion());
            m8268J(configEntity.getMsgHome());
            m8275C(configEntity.getHomeCategory());
            m8264N(TextUtils.isEmpty(configEntity.getVideo_url()) ? C3181b.f13222a : configEntity.getVideo_url());
            m8265M(configEntity.getMovie_Subscript());
            m8241u(configEntity.getGetHost());
            ApplicationC5437b.f23061h.m15530p(configEntity.getPromo_link());
            List<Banner> movie_play_adv = configEntity.getMovie_play_adv();
            if (movie_play_adv == null || movie_play_adv.size() <= 0) {
                return;
            }
            for (Banner banner : movie_play_adv) {
                if (!TextUtils.isEmpty(banner.getPic())) {
                    C1457d.f6844a.m21737n(ApplicationC5437b.f23061h, banner.getPic());
                }
            }
        }
    }

    /* renamed from: G */
    public final void m8271G(HashMap<Integer, ReceiptItemBean> hashMap) {
        C1495y.f6883a.m21624d(C7603l.m1974k("KEY_NO_READ", ApplicationC5437b.f23061h.m15538h().getUserId()), new C2807f().m17041r(hashMap));
    }

    /* renamed from: K */
    public final void m8267K(UpLoadLimit upLoadLimit) {
        C1495y.C1496a c1496a = C1495y.f6883a;
        c1496a.m21624d(C1452a.f6832d, new C2807f().m17041r(upLoadLimit));
        String str = C1452a.f6831c;
        boolean z = false;
        if (upLoadLimit != null && upLoadLimit.is_tag() == 1) {
            z = true;
        }
        c1496a.m21624d(str, Boolean.valueOf(!z));
    }

    /* renamed from: L */
    public final void m8266L(String str) {
        C7603l.m1980e(str, "videoUpload");
        C1495y.f6883a.m21624d(C1452a.f6836h, str);
    }

    /* renamed from: M */
    public final void m8265M(ConfigEntity.VideoCornerMaker videoCornerMaker) {
        C1495y.f6883a.m21624d("cornerMaker", new C2807f().m17041r(videoCornerMaker));
    }

    /* renamed from: b */
    public final HostEntity m8260b(Context context) {
        List<HostItemEntity> json;
        String str = (String) C1495y.f6883a.m21627a("hostEntityKeyV2", "");
        HostEntity hostEntity = null;
        HostEntity hostEntity2 = TextUtils.isEmpty(str) ? null : (HostEntity) new C2807f().m17050i(str, HostEntity.class);
        String m7624a = C5682u.m7624a(context, "host.json");
        if (!TextUtils.isEmpty(m7624a)) {
            hostEntity = (HostEntity) new C2807f().m17050i(m7624a, HostEntity.class);
        }
        if (hostEntity2 != null && hostEntity != null && hostEntity2.getJson() != null && (json = hostEntity.getJson()) != null) {
            List<HostItemEntity> json2 = hostEntity2.getJson();
            C7603l.m1981d(json2, "hostEntitySP.json");
            json.addAll(json2);
        }
        return hostEntity;
    }

    /* renamed from: e */
    public final AppVersion m8257e() {
        String str = (String) C1495y.f6883a.m21627a("CheckApk", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AppVersion) new C2807f().m17050i(str, AppVersion.class);
    }

    /* renamed from: i */
    public final String m8253i() {
        return (String) C1495y.f6883a.m21627a("video_last_page", "");
    }

    /* renamed from: p */
    public final String m8246p() {
        return String.valueOf(C1495y.f6883a.m21627a(C1452a.f6836h, ""));
    }

    /* renamed from: z */
    public final void m8236z(String str, String... strArr) {
        C7603l.m1980e(strArr, "strings");
        C1495y.f6883a.m21624d(str, strArr[0]);
    }
}
