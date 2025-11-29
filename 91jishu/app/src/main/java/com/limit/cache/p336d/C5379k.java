package com.limit.cache.p336d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HostEntity;
import com.limit.cache.bean.HostItemEntity;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.p340h.C5539p;
import com.limit.shortvideo.p347dc.LongAdData;
import com.limit.shortvideo.p347dc.MarqueeData;
import com.limit.shortvideo.p347dc.UpLoadLimit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p194z.C2930a;
import p063c.p242k.p243a.p244e.C3157b;
import p421f.p424c0.C7109f;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.d.k */
/* loaded from: classes.dex */
public final class C5379k {

    /* renamed from: a */
    public static final C5379k f22897a = new C5379k();

    /* renamed from: com.limit.cache.d.k$a */
    /* loaded from: classes.dex */
    public static final class C5380a extends C2930a<List<? extends Category>> {
        C5380a() {
        }
    }

    /* renamed from: com.limit.cache.d.k$b */
    /* loaded from: classes.dex */
    public static final class C5381b extends C2930a<List<? extends WinNewEntity>> {
        C5381b() {
        }
    }

    private C5379k() {
    }

    /* renamed from: C */
    public static final void m7476C(MyShareEntity myShareEntity) {
        C1478w.f6876a.m20612d("MyShareEntity", new C2783f().m16034r(myShareEntity));
    }

    /* renamed from: D */
    private final void m7475D(SystemPlacard systemPlacard) {
        C1478w.f6876a.m20612d("SystemPlacard", new C2783f().m16034r(systemPlacard));
    }

    /* renamed from: G */
    private final void m7472G(String str) {
        C1478w.f6876a.m20612d(C1443a.f6842g, str);
    }

    /* renamed from: H */
    public static final void m7471H(String str) {
        C1478w.f6876a.m20612d("video_last_page", str);
    }

    /* renamed from: I */
    public static final void m7470I(boolean z) {
        C1478w.f6876a.m20612d("isUseMobileNet", Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static final AdData m7469a() {
        String str = (String) C1478w.f6876a.m20615a("KEY_BANNER_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AdData) new C2783f().m16043i(str, AdData.class);
    }

    /* renamed from: c */
    public static final ConfigEntity.CategoryHome m7467c() {
        String str = (String) C1478w.f6876a.m20615a("categoryV2", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.CategoryHome) new C2783f().m16043i(str, ConfigEntity.CategoryHome.class);
    }

    /* renamed from: d */
    public static final List<Category> m7466d() {
        String str = (String) C1478w.f6876a.m20615a("channelsKey", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object m16042j = new C2783f().m16042j(str, new C5380a().m15769e());
        C7261l.m1864d(m16042j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<Category?>?>() {}.type\n            )");
        return (List) m16042j;
    }

    /* renamed from: f */
    public static final ConfigEntity m7464f() {
        String str = (String) C1478w.f6876a.m20615a("ConfigEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity) new C2783f().m16043i(str, ConfigEntity.class);
    }

    /* renamed from: g */
    public static final ConfigEntity.VideoCornerMaker m7463g() {
        String str = (String) C1478w.f6876a.m20615a("cornerMaker", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.VideoCornerMaker) new C2783f().m16043i(str, ConfigEntity.VideoCornerMaker.class);
    }

    /* renamed from: h */
    public static final String m7462h() {
        return (String) C1478w.f6876a.m20615a("hostUrlKey", "https://api.a.bbav5.com");
    }

    /* renamed from: i */
    public static final LongAdData m7461i() {
        String str = (String) C1478w.f6876a.m20615a("KEY_LONG_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (LongAdData) new C2783f().m16043i(str, LongAdData.class);
    }

    /* renamed from: j */
    public static final List<String> m7460j() {
        List m1978i;
        SharedPreferences m20613c = C1478w.f6876a.m20613c(ApplicationC5344b.f22811h);
        String string = m20613c == null ? null : m20613c.getString("myChannelIds", "");
        if (!TextUtils.isEmpty(string)) {
            C7261l.m1865c(string);
            Object[] array = new C7109f(",").m2188c(string, 0).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            m1978i = C7170l.m1978i(Arrays.copyOf(strArr, strArr.length));
            return new ArrayList(m1978i);
        }
        return new ArrayList();
    }

    /* renamed from: k */
    public static final MarqueeData m7459k() {
        String str = (String) C1478w.f6876a.m20615a("KEY_SCROLL_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MarqueeData) new C2783f().m16043i(str, MarqueeData.class);
    }

    /* renamed from: l */
    public static final MyShareEntity m7458l() {
        String str = (String) C1478w.f6876a.m20615a("MyShareEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MyShareEntity) new C2783f().m16043i(str, MyShareEntity.class);
    }

    /* renamed from: m */
    public static final Auth m7457m() {
        String str = (String) C1478w.f6876a.m20615a("KEY_VISITOR_USER_AUTH", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Auth) new C2783f().m16043i(str, Auth.class);
    }

    /* renamed from: n */
    public static final List<WinNewEntity> m7456n() {
        String str = (String) C1478w.f6876a.m20615a("winData", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object m16042j = new C2783f().m16042j(str, new C5381b().m15769e());
        C7261l.m1864d(m16042j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<WinNewEntity?>?>() {}.type\n            )");
        return (List) m16042j;
    }

    /* renamed from: o */
    public static final boolean m7455o() {
        Object m20615a = C1478w.f6876a.m20615a("isUseMobileNet", Boolean.FALSE);
        Objects.requireNonNull(m20615a, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) m20615a).booleanValue();
    }

    /* renamed from: p */
    public static final void m7454p(AdData adData) {
        C1478w.f6876a.m20612d("KEY_BANNER_AD", new C2783f().m16034r(adData));
    }

    /* renamed from: q */
    private final void m7453q(HostEntity hostEntity) {
        C1478w.f6876a.m20612d("hostEntityKeyV2", new C2783f().m16034r(hostEntity));
    }

    /* renamed from: r */
    public static final void m7452r(String str) {
        C7261l.m1863e(str, "json");
        C1478w.f6876a.m20612d("hostUrlKey", str);
    }

    /* renamed from: s */
    public static final void m7451s(LongAdData longAdData) {
        C1478w.f6876a.m20612d("KEY_LONG_AD", new C2783f().m16034r(longAdData));
    }

    /* renamed from: t */
    public static final void m7450t(List<String> list) {
        C5379k c5379k = f22897a;
        C7261l.m1865c(list);
        c5379k.m7448v("myChannelIds", TextUtils.join(",", list));
    }

    /* renamed from: u */
    public static final void m7449u(MarqueeData marqueeData) {
        C1478w.f6876a.m20612d("KEY_SCROLL_AD", new C2783f().m16034r(marqueeData));
    }

    /* renamed from: w */
    public static final void m7447w(Auth auth) {
        C1478w.f6876a.m20612d("KEY_VISITOR_USER_AUTH", new C2783f().m16034r(auth));
    }

    /* renamed from: x */
    public static final void m7446x(List<? extends WinNewEntity> list) {
        C1478w.f6876a.m20612d("winData", new C2783f().m16034r(list));
    }

    /* renamed from: y */
    private final void m7445y(ConfigEntity.CategoryHome categoryHome) {
        C1478w.f6876a.m20612d("categoryV2", new C2783f().m16034r(categoryHome));
    }

    /* renamed from: z */
    public static final void m7444z(List<? extends Category> list) {
        C1478w.f6876a.m20612d("channelsKey", new C2783f().m16034r(list));
    }

    /* renamed from: A */
    public final void m7478A(AppVersion appVersion) {
        C1478w.f6876a.m20612d("CheckApk", new C2783f().m16034r(appVersion));
    }

    /* renamed from: B */
    public final void m7477B(ConfigEntity configEntity) {
        C1478w.f6876a.m20612d("ConfigEntity", new C2783f().m16034r(configEntity));
        if (configEntity != null) {
            m7478A(configEntity.getCheckVesrion());
            m7475D(configEntity.getMsgHome());
            m7445y(configEntity.getHomeCategory());
            m7472G(TextUtils.isEmpty(configEntity.getVideo_url()) ? C3157b.f13174a : configEntity.getVideo_url());
            m7473F(configEntity.getMovie_Subscript());
            m7453q(configEntity.getGetHost());
            ApplicationC5344b.f22811h.m14593p(configEntity.getPromo_link());
            List<Banner> movie_play_adv = configEntity.getMovie_play_adv();
            if (movie_play_adv == null || movie_play_adv.size() <= 0) {
                return;
            }
            for (Banner banner : movie_play_adv) {
                if (!TextUtils.isEmpty(banner.getPic())) {
                    C1445c.f6845a.m20696l(ApplicationC5344b.f22811h, banner.getPic());
                }
            }
        }
    }

    /* renamed from: E */
    public final void m7474E(UpLoadLimit upLoadLimit) {
        C1478w.C1479a c1479a = C1478w.f6876a;
        c1479a.m20612d(C1443a.f6839d, new C2783f().m16034r(upLoadLimit));
        String str = C1443a.f6838c;
        boolean z = false;
        if (upLoadLimit != null && upLoadLimit.is_tag() == 1) {
            z = true;
        }
        c1479a.m20612d(str, Boolean.valueOf(!z));
    }

    /* renamed from: F */
    public final void m7473F(ConfigEntity.VideoCornerMaker videoCornerMaker) {
        C1478w.f6876a.m20612d("cornerMaker", new C2783f().m16034r(videoCornerMaker));
    }

    /* renamed from: b */
    public final HostEntity m7468b(Context context) {
        List<HostItemEntity> json;
        String str = (String) C1478w.f6876a.m20615a("hostEntityKeyV2", "");
        HostEntity hostEntity = null;
        HostEntity hostEntity2 = TextUtils.isEmpty(str) ? null : (HostEntity) new C2783f().m16043i(str, HostEntity.class);
        String m6969a = C5539p.m6969a(context, "host.json");
        if (!TextUtils.isEmpty(m6969a)) {
            hostEntity = (HostEntity) new C2783f().m16043i(m6969a, HostEntity.class);
        }
        if (hostEntity2 != null && hostEntity != null && hostEntity2.getJson() != null && (json = hostEntity.getJson()) != null) {
            List<HostItemEntity> json2 = hostEntity2.getJson();
            C7261l.m1864d(json2, "hostEntitySP.json");
            json.addAll(json2);
        }
        return hostEntity;
    }

    /* renamed from: e */
    public final AppVersion m7465e() {
        String str = (String) C1478w.f6876a.m20615a("CheckApk", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AppVersion) new C2783f().m16043i(str, AppVersion.class);
    }

    /* renamed from: v */
    public final void m7448v(String str, String... strArr) {
        C7261l.m1863e(strArr, "strings");
        C1478w.f6876a.m20612d(str, strArr[0]);
    }
}
