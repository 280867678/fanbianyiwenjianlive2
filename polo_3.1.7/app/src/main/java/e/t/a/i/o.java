package e.t.a.i;

import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.R$string;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.d.h;
import e.t.a.i.k0.j;
import java.util.List;

/* compiled from: LogEventUtils.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public static volatile List<String> f14040a;

    public static void a(String str, String str2) {
        if (!b("LiveListDuration") && !TextUtils.isEmpty(str)) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("type", str2);
            t.b(str, b2.a());
        }
    }

    public static boolean b(String str) {
        return !a() || !c(str);
    }

    public static boolean c(String str) {
        return f14040a != null && f14040a.contains(str);
    }

    public static void d(String str) {
        if (!b("RechargeClick")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("entrance", str);
            t.a("RechargeClick", b2.a());
        }
    }

    public static void e() {
        if (!b("SearchButtonClick")) {
            SensorsDataAPI.t().d("SearchButtonClick");
        }
    }

    public static void f() {
        if (!b("SearchColumClick")) {
            SensorsDataAPI.t().d("SearchColumClick");
        }
    }

    public static String b() {
        if (b("LiveListDuration")) {
            return null;
        }
        return SensorsDataAPI.t().e("LiveListDuration");
    }

    public static void c() {
        if (!b("AppInstall")) {
            SensorsDataAPI.t().d("AppInstall");
        }
    }

    public static void e(String str) {
        if (!b("StartRealNameAuthentication")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("resultsSubmitted", str);
            t.a("StartRealNameAuthentication", b2.a());
        }
    }

    public static void b(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        if (!b("PropSend") && anchorEntity != null && giftItemEntity != null) {
            boolean z = NumberUtils.string2int(giftItemEntity.price) > 0;
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", anchorEntity.openId);
            b2.a("anchorAppId", anchorEntity.appId);
            b2.a("anchorLabel", anchorEntity.tag);
            b2.a("anchorLevel", anchorEntity.expGrade);
            b2.a("anchorNickName", anchorEntity.nickname);
            String str4 = "0";
            b2.a("cost", z ? a(giftItemEntity.price) : str4);
            b2.a("propName", giftItemEntity.name);
            if (z) {
                str4 = "1";
            }
            b2.a("propType", str4);
            b2.a("giftNumber", str);
            b2.a("liveId", str2);
            b2.a("userLevel", str3);
            t.a("PropSend", b2.a());
        }
    }

    public static void d() {
        if (!b("LoginButtonClick")) {
            SensorsDataAPI.t().d("LoginButtonClick");
        }
    }

    public static void a(String str, String str2, String str3, String str4) {
        if (!b("SearchResultClick")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", str);
            b2.a("anchorAppId", str2);
            b2.a("anchorNickName", str3);
            b2.a("keyWord", str4);
            t.a("SearchResultClick", b2.a());
        }
    }

    public static void a(AnchorEntity anchorEntity, int i2, String str) {
        if (!b("BarrageSend") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", anchorEntity.openId);
            b2.a("anchorAppId", anchorEntity.appId);
            b2.a("anchorLabel", anchorEntity.tag);
            b2.a("anchorLevel", anchorEntity.expGrade);
            b2.a("anchorNickName", anchorEntity.nickname);
            b2.a("barrageType", String.valueOf(i2));
            b2.a("isFollowAnchor", h.i(anchorEntity.userId) ? "1" : "0");
            b2.a("liveId", anchorEntity.liveId);
            b2.a("userLevel", str);
            t.a("BarrageSend", b2.a());
        }
    }

    public static void b(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!b("LeaveRoom") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", anchorEntity.openId);
            b2.a("anchorLabel", anchorEntity.tag);
            b2.a("anchorLevel", anchorEntity.expGrade);
            b2.a("anchorNickName", anchorEntity.nickname);
            b2.a("anchorAppId", anchorEntity.appId);
            b2.a(LocalMediaLoader.DURATION, str);
            b2.a("isFollowAnchor", h.i(anchorEntity.userId) ? "1" : "0");
            b2.a("liveId", str2);
            b2.a("userLevel", str3);
            t.a("LeaveRoom", b2.a());
        }
    }

    public static void a(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        String str4;
        if (!b("GiftSend") && anchorEntity != null && giftItemEntity != null) {
            String str5 = "0";
            if (giftItemEntity.isScoreGift()) {
                str4 = str5;
            } else {
                str5 = a(giftItemEntity.price);
                str4 = String.valueOf(NumberUtils.string2int(str5) * 10);
            }
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", anchorEntity.openId);
            b2.a("anchorAppId", anchorEntity.appId);
            b2.a("anchorLabel", anchorEntity.tag);
            b2.a("anchorLevel", anchorEntity.expGrade);
            b2.a("anchorNickName", anchorEntity.nickname);
            b2.a("cost", str5);
            b2.a("exp", str4);
            b2.a("giftName", giftItemEntity.name);
            b2.a("giftType", giftItemEntity.isScoreGift() ? "1" : "2");
            b2.a("animationType", String.valueOf(giftItemEntity.effect_type));
            b2.a("giftNumber", str);
            b2.a("liveId", str2);
            b2.a("userLevel", str3);
            t.a("GiftSend", b2.a());
        }
    }

    public static void b(String str, boolean z) {
        if (!b("LoginSuccess")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("account", str);
            b2.a("isSuccess", z ? "1" : "0");
            t.a("LoginSuccess", b2.a());
        }
    }

    public static void a(String str, int i2) {
        if (!b("GetCodeResult")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("isSuccess", String.valueOf(i2));
            b2.a("phone", str);
            b2.a("serviceType", e0.a(R$string.fq_anchor_identy));
            t.a("GetCodeResult", b2.a());
        }
    }

    public static void a(boolean z, boolean z2, boolean z3, String str) {
        if (!b("SendSearchRequest")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            String str2 = "1";
            b2.a("hasResult", z ? str2 : "0");
            b2.a("usedHistoryWords", z2 ? str2 : "0");
            if (!z3) {
                str2 = "0";
            }
            b2.a("usedRecommendWords", str2);
            b2.a("keyWord", str);
            t.a("SendSearchRequest", b2.a());
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5) {
        if (!b("GiftButtonClick")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", str);
            b2.a("anchorAppId", str2);
            b2.a("anchorNickName", str3);
            b2.a("liveId", str4);
            b2.a("userLevel", str5);
            t.a("GiftButtonClick", b2.a());
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        if (!b("Follow")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", str);
            b2.a("anchorAppId", str2);
            b2.a("anchorLabel", str3);
            b2.a("anchorLevel", str4);
            b2.a("anchorNickName", str5);
            b2.a("entrance", str6);
            b2.a("action", z ? "1" : "0");
            b2.a("liveId", str7);
            t.a("Follow", b2.a());
        }
    }

    public static void a(LiveDataEntity liveDataEntity) {
        if (!b("LeaveRoom") && liveDataEntity != null) {
            long j = ((liveDataEntity.endTime - liveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI t = SensorsDataAPI.t();
                h b2 = h.b();
                b2.a("anchorOpenId", liveDataEntity.anchorId);
                b2.a("anchorLabel", liveDataEntity.tag);
                b2.a("anchorLevel", liveDataEntity.expGrade);
                b2.a("anchorNickName", liveDataEntity.nickname);
                b2.a("anchorAppId", liveDataEntity.appId);
                b2.a(LocalMediaLoader.DURATION, Long.valueOf(j));
                b2.a("isFollowAnchor", h.i(liveDataEntity.anchorId) ? "1" : "0");
                b2.a("liveId", liveDataEntity.liveId);
                b2.a("userLevel", liveDataEntity.viewerLevel);
                t.a("LeaveRoom", b2.a());
            }
        }
    }

    public static void a(String str, String str2, int i2) {
        if (!b("RegisterSuccess")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("account", str);
            b2.a("registerMethod", str2);
            b2.a("isSuccess", String.valueOf(i2));
            t.a("RegisterSuccess", b2.a());
        }
    }

    public static void a(AnchorLiveDataEntity anchorLiveDataEntity) {
        if (!b("EndLive") && anchorLiveDataEntity != null) {
            long j = ((anchorLiveDataEntity.endTime - anchorLiveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI t = SensorsDataAPI.t();
                h b2 = h.b();
                b2.a("anchorOpenId", anchorLiveDataEntity.anchorId);
                b2.a("anchorAppId", anchorLiveDataEntity.appId);
                b2.a("anchorLabel", anchorLiveDataEntity.tag);
                b2.a("anchorLevel", anchorLiveDataEntity.expGrade);
                b2.a("anchorNickName", anchorLiveDataEntity.nickname);
                b2.a("coinPrice", a(anchorLiveDataEntity.coinNum));
                b2.a("barrageCount", anchorLiveDataEntity.barrageNum);
                b2.a(LocalMediaLoader.DURATION, String.valueOf(j));
                b2.a("viewerCount", anchorLiveDataEntity.viewerCount);
                b2.a("liveId", anchorLiveDataEntity.liveId);
                t.a("EndLive", b2.a());
            }
        }
    }

    public static void a(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!b("InRoom") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("anchorOpenId", anchorEntity.openId);
            b2.a("anchorAppId", anchorEntity.appId);
            b2.a("anchorLabel", anchorEntity.tag);
            b2.a("anchorLevel", anchorEntity.expGrade);
            b2.a("anchorNickName", anchorEntity.nickname);
            b2.a(GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, str3);
            b2.a("isFollowAnchor", h.i(anchorEntity.userId) ? "1" : "0");
            b2.a("liveId", str);
            b2.a("userLevel", str2);
            t.a("InRoom", b2.a());
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!b("BuyCar")) {
            SensorsDataAPI t = SensorsDataAPI.t();
            h b2 = h.b();
            b2.a("carId", str);
            b2.a("carType", str2);
            b2.a(LocalMediaLoader.DURATION, str3);
            b2.a("carName", str4);
            b2.a("cost", a(str5));
            b2.a("userLevel", str6);
            t.a("BuyCar", b2.a());
        }
    }

    public static void a(String str, Runnable runnable, long j, long j2) {
        if (!b(str)) {
            j.c().a(runnable, j, j2);
        }
    }

    public static void a(String str, boolean z) {
        if (!b(str)) {
            if (z) {
                j.c().b();
                h.a(AnchorLiveDataEntity.class);
                return;
            }
            j.c().b();
            h.a(LiveDataEntity.class);
        }
    }

    public static String a(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    public static boolean a() {
        return AppUtils.isEnableLogEventReport();
    }
}
