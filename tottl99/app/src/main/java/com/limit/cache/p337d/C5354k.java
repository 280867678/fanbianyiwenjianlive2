package com.limit.cache.p337d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.basics.frame.bean.Auth;
import com.limit.cache.ApplicationC5319b;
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
import com.limit.cache.p341h.C5513p;
import com.limit.shortvideo.p348dc.LongAdData;
import com.limit.shortvideo.p348dc.MarqueeData;
import com.limit.shortvideo.p348dc.UpLoadLimit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p194z.C2912a;
import p063c.p242k.p243a.p244e.C3139b;
import p423f.p426c0.C7082f;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.d.k */
/* loaded from: classes.dex */
public final class C5354k {

    /* renamed from: a */
    public static final C5354k f20744a = new C5354k();

    /* renamed from: com.limit.cache.d.k$a */
    /* loaded from: classes.dex */
    public static final class C5355a extends C2912a<List<? extends Category>> {
        C5355a() {
        }
    }

    /* renamed from: com.limit.cache.d.k$b */
    /* loaded from: classes.dex */
    public static final class C5356b extends C2912a<List<? extends WinNewEntity>> {
        C5356b() {
        }
    }

    private C5354k() {
    }

    /* renamed from: C */
    public static final void m23858C(MyShareEntity myShareEntity) {
        C1460w.f6870a.mo6781d("MyShareEntity", new C2765f().mo9876r(myShareEntity));
    }

    /* renamed from: D */
    private final void m23859D(SystemPlacard systemPlacard) {
        C1460w.f6870a.mo6781d("SystemPlacard", new C2765f().mo9876r(systemPlacard));
    }

    /* renamed from: G */
    private final void m23860G(String str) {
        C1460w.f6870a.mo6781d(C1425a.f6836g, str);
    }

    /* renamed from: H */
    public static final void m23861H(String str) {
        C1460w.f6870a.mo6781d("video_last_page", str);
    }

    /* renamed from: I */
    public static final void m23862I(boolean z) {
        C1460w.f6870a.mo6781d("isUseMobileNet", Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static final AdData m23863a() {
        String str = (String) C1460w.f6870a.mo6778a("KEY_BANNER_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AdData) new C2765f().mo9868i(str, AdData.class);
    }

    /* renamed from: c */
    public static final ConfigEntity.CategoryHome m23864c() {
        String str = (String) C1460w.f6870a.mo6778a("categoryV2", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.CategoryHome) new C2765f().mo9868i(str, ConfigEntity.CategoryHome.class);
    }

    /* renamed from: d */
    public static final List<Category> m23865d() {
        String str = (String) C1460w.f6870a.mo6778a("channelsKey", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object mo9869j = new C2765f().mo9869j(str, new C5355a().mo10111e());
        C7234l.m30616d(mo9869j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<Category?>?>() {}.type\n            )");
        return (List) mo9869j;
    }

    /* renamed from: f */
    public static final ConfigEntity m23866f() {
        String str = (String) C1460w.f6870a.mo6778a("ConfigEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity) new C2765f().mo9868i(str, ConfigEntity.class);
    }

    /* renamed from: g */
    public static final ConfigEntity.VideoCornerMaker m23867g() {
        String str = (String) C1460w.f6870a.mo6778a("cornerMaker", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ConfigEntity.VideoCornerMaker) new C2765f().mo9868i(str, ConfigEntity.VideoCornerMaker.class);
    }

    /* renamed from: h */
    public static final String m23868h() {
        return (String) C1460w.f6870a.mo6778a("hostUrlKey", "https://api.a.dhbd5854.top");
    }

    /* renamed from: i */
    public static final LongAdData m23869i() {
        String str = (String) C1460w.f6870a.mo6778a("KEY_LONG_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (LongAdData) new C2765f().mo9868i(str, LongAdData.class);
    }

    /* renamed from: j */
    public static final List<String> m23870j() {
        List m30488i;
        SharedPreferences mo6780c = C1460w.f6870a.mo6780c(ApplicationC5319b.f20658h);
        String string = mo6780c == null ? null : mo6780c.getString("myChannelIds", "");
        if (!TextUtils.isEmpty(string)) {
            C7234l.m30615c(string);
            Object[] array = new C7082f(",").mo24813c(string, 0).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            m30488i = C7143l.m30488i(Arrays.copyOf(strArr, strArr.length));
            return new ArrayList(m30488i);
        }
        return new ArrayList();
    }

    /* renamed from: k */
    public static final MarqueeData m23871k() {
        String str = (String) C1460w.f6870a.mo6778a("KEY_SCROLL_AD", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MarqueeData) new C2765f().mo9868i(str, MarqueeData.class);
    }

    /* renamed from: l */
    public static final MyShareEntity m23872l() {
        String str = (String) C1460w.f6870a.mo6778a("MyShareEntity", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (MyShareEntity) new C2765f().mo9868i(str, MyShareEntity.class);
    }

    /* renamed from: m */
    public static final Auth m23873m() {
        String str = (String) C1460w.f6870a.mo6778a("KEY_VISITOR_USER_AUTH", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Auth) new C2765f().mo9868i(str, Auth.class);
    }

    /* renamed from: n */
    public static final List<WinNewEntity> m23874n() {
        String str = (String) C1460w.f6870a.mo6778a("winData", "");
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Object mo9869j = new C2765f().mo9869j(str, new C5356b().mo10111e());
        C7234l.m30616d(mo9869j, "Gson().fromJson(\n                    json,\n                    object : TypeToken<List<WinNewEntity?>?>() {}.type\n            )");
        return (List) mo9869j;
    }

    /* renamed from: o */
    public static final boolean m23875o() {
        Object mo6778a = C1460w.f6870a.mo6778a("isUseMobileNet", Boolean.FALSE);
        Objects.requireNonNull(mo6778a, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) mo6778a).booleanValue();
    }

    /* renamed from: p */
    public static final void m23876p(AdData adData) {
        C1460w.f6870a.mo6781d("KEY_BANNER_AD", new C2765f().mo9876r(adData));
    }

    /* renamed from: q */
    private final void m23877q(HostEntity hostEntity) {
        C1460w.f6870a.mo6781d("hostEntityKeyV2", new C2765f().mo9876r(hostEntity));
    }

    /* renamed from: r */
    public static final void m23878r(String str) {
        C7234l.m30617e(str, "json");
        C1460w.f6870a.mo6781d("hostUrlKey", str);
    }

    /* renamed from: s */
    public static final void m23879s(LongAdData longAdData) {
        C1460w.f6870a.mo6781d("KEY_LONG_AD", new C2765f().mo9876r(longAdData));
    }

    /* renamed from: t */
    public static final void m23880t(List<String> list) {
        C5354k c5354k = f20744a;
        C7234l.m30615c(list);
        c5354k.mo20834v("myChannelIds", TextUtils.join(",", list));
    }

    /* renamed from: u */
    public static final void m23881u(MarqueeData marqueeData) {
        C1460w.f6870a.mo6781d("KEY_SCROLL_AD", new C2765f().mo9876r(marqueeData));
    }

    /* renamed from: w */
    public static final void m23882w(Auth auth) {
        C1460w.f6870a.mo6781d("KEY_VISITOR_USER_AUTH", new C2765f().mo9876r(auth));
    }

    /* renamed from: x */
    public static final void m23883x(List<? extends WinNewEntity> list) {
        C1460w.f6870a.mo6781d("winData", new C2765f().mo9876r(list));
    }

    /* renamed from: y */
    private final void m23884y(ConfigEntity.CategoryHome categoryHome) {
        C1460w.f6870a.mo6781d("categoryV2", new C2765f().mo9876r(categoryHome));
    }

    /* renamed from: z */
    public static final void m23885z(List<? extends Category> list) {
        C1460w.f6870a.mo6781d("channelsKey", new C2765f().mo9876r(list));
    }

    /* renamed from: A */
    public final void mo20828A(AppVersion appVersion) {
        C1460w.f6870a.mo6781d("CheckApk", new C2765f().mo9876r(appVersion));
    }

    /* renamed from: B */
    public final void mo20829B(ConfigEntity configEntity) {
        C1460w.f6870a.mo6781d("ConfigEntity", new C2765f().mo9876r(configEntity));
        if (configEntity != null) {
            mo20828A(configEntity.getCheckVesrion());
            m23859D(configEntity.getMsgHome());
            m23884y(configEntity.getHomeCategory());
            m23860G(TextUtils.isEmpty(configEntity.getVideo_url()) ? C3139b.f13168a : configEntity.getVideo_url());
            mo20831F(configEntity.getMovie_Subscript());
            m23877q(configEntity.getGetHost());
            ApplicationC5319b.f20658h.mo12214p(configEntity.getPromo_link());
            List<Banner> movie_play_adv = configEntity.getMovie_play_adv();
            if (movie_play_adv == null || movie_play_adv.size() <= 0) {
                return;
            }
            for (Banner banner : movie_play_adv) {
                if (!TextUtils.isEmpty(banner.getPic())) {
                    C1427c.f6839a.mo6746l(ApplicationC5319b.f20658h, banner.getPic());
                }
            }
        }
    }

    /* renamed from: E */
    public final void mo20830E(UpLoadLimit upLoadLimit) {
        C1460w.C1461a c1461a = C1460w.f6870a;
        c1461a.mo6781d(C1425a.f6833d, new C2765f().mo9876r(upLoadLimit));
        String str = C1425a.f6832c;
        boolean z = false;
        if (upLoadLimit != null && upLoadLimit.is_tag() == 1) {
            z = true;
        }
        c1461a.mo6781d(str, Boolean.valueOf(!z));
    }

    /* renamed from: F */
    public final void mo20831F(ConfigEntity.VideoCornerMaker videoCornerMaker) {
        C1460w.f6870a.mo6781d("cornerMaker", new C2765f().mo9876r(videoCornerMaker));
    }

    /* renamed from: b */
    public final HostEntity mo20832b(Context context) {
        List<HostItemEntity> json;
        String str = (String) C1460w.f6870a.mo6778a("hostEntityKeyV2", "");
        HostEntity hostEntity = null;
        HostEntity hostEntity2 = TextUtils.isEmpty(str) ? null : (HostEntity) new C2765f().mo9868i(str, HostEntity.class);
        String m24472a = C5513p.m24472a(context, "host.json");
        if (!TextUtils.isEmpty(m24472a)) {
            hostEntity = (HostEntity) new C2765f().mo9868i(m24472a, HostEntity.class);
        }
        if (hostEntity2 != null && hostEntity != null && hostEntity2.getJson() != null && (json = hostEntity.getJson()) != null) {
            List<HostItemEntity> json2 = hostEntity2.getJson();
            C7234l.m30616d(json2, "hostEntitySP.json");
            json.addAll(json2);
        }
        return hostEntity;
    }

    /* renamed from: e */
    public final AppVersion mo20833e() {
        String str = (String) C1460w.f6870a.mo6778a("CheckApk", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (AppVersion) new C2765f().mo9868i(str, AppVersion.class);
    }

    /* renamed from: v */
    public final void mo20834v(String str, String... strArr) {
        C7234l.m30617e(strArr, "strings");
        C1460w.f6870a.mo6781d(str, strArr[0]);
    }
}
