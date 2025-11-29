package p063c.p089d.p090a.p093l;

import android.content.Context;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.Auth;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6889d;
import com.umeng.commonsdk.UMConfigure;
import java.util.HashMap;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.d.a.l.z */
/* loaded from: classes.dex */
public final class C1498z {

    /* renamed from: a */
    public static final C1498z f6887a = new C1498z();

    private C1498z() {
    }

    /* renamed from: j */
    public static final void m21611j(String str, String str2, String str3, String str4) {
        Auth m15544b;
        C7603l.m1980e(str, "key");
        HashMap hashMap = new HashMap();
        hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, String.valueOf(str2));
        hashMap.put("eventId", String.valueOf(str4));
        hashMap.put("title", String.valueOf(str3));
        ApplicationC3387b applicationC3387b = ApplicationC3387b.f13696a;
        String str5 = null;
        if (applicationC3387b != null && (m15544b = applicationC3387b.m15544b()) != null) {
            str5 = m15544b.getUser_id();
        }
        hashMap.put("user_id", String.valueOf(str5));
        MobclickAgent.onEventObject(ApplicationC3387b.f13696a, str, hashMap);
    }

    /* renamed from: a */
    public final void m21620a(Context context, String str, String str2) {
        C7603l.m1980e(context, C6889d.f27219R);
        C7603l.m1980e(str, "key");
        C7603l.m1980e(str2, "channel");
        UMConfigure.setLogEnabled(false);
        UMConfigure.init(context, str, str2, 1, null);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.AUTO);
    }

    /* renamed from: b */
    public final void m21619b(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        MobclickAgent.onPageEnd(str);
    }

    /* renamed from: c */
    public final void m21618c(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        MobclickAgent.onPageStart(str);
    }

    /* renamed from: d */
    public final void m21617d(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        MobclickAgent.onPause(context);
    }

    /* renamed from: e */
    public final void m21616e(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        MobclickAgent.onResume(context);
    }

    /* renamed from: f */
    public final void m21615f(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        C7603l.m1980e(str, "string");
        MobclickAgent.reportError(context, str);
    }

    /* renamed from: g */
    public final void m21614g(String str) {
        C7603l.m1980e(str, "key");
        m21611j(str, "", "", "");
    }

    /* renamed from: h */
    public final void m21613h(String str, String str2) {
        C7603l.m1980e(str, "key");
        m21611j(str, str2, "", "");
    }

    /* renamed from: i */
    public final void m21612i(String str, String str2, String str3) {
        C7603l.m1980e(str, "key");
        m21611j(str, str2, str3, "");
    }

    /* renamed from: k */
    public final void m21610k(String str, String str2) {
        C7603l.m1980e(str, "key");
        m21611j(str, "", str2, "");
    }
}
