package p063c.p089d.p090a.p093l;

import android.content.Context;
import com.basics.frame.base.ApplicationC3325b;
import com.basics.frame.bean.Auth;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6547d;
import com.umeng.commonsdk.UMConfigure;
import java.util.HashMap;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.d.a.l.x */
/* loaded from: classes.dex */
public final class C1481x {

    /* renamed from: a */
    public static final C1481x f6880a = new C1481x();

    private C1481x() {
    }

    /* renamed from: j */
    public static final void m20599j(String str, String str2, String str3, String str4) {
        Auth m14607b;
        C7261l.m1863e(str, "key");
        HashMap hashMap = new HashMap();
        hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, String.valueOf(str2));
        hashMap.put("eventId", String.valueOf(str4));
        hashMap.put("title", String.valueOf(str3));
        ApplicationC3325b applicationC3325b = ApplicationC3325b.f13554a;
        String str5 = null;
        if (applicationC3325b != null && (m14607b = applicationC3325b.m14607b()) != null) {
            str5 = m14607b.getUser_id();
        }
        hashMap.put("user_id", String.valueOf(str5));
        MobclickAgent.onEventObject(ApplicationC3325b.f13554a, str, hashMap);
    }

    /* renamed from: a */
    public final void m20608a(Context context, String str, String str2) {
        C7261l.m1863e(context, C6547d.f26461R);
        C7261l.m1863e(str, "key");
        C7261l.m1863e(str2, "channel");
        UMConfigure.setLogEnabled(false);
        UMConfigure.init(context, str, str2, 1, null);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.AUTO);
    }

    /* renamed from: b */
    public final void m20607b(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        MobclickAgent.onPageEnd(str);
    }

    /* renamed from: c */
    public final void m20606c(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        MobclickAgent.onPageStart(str);
    }

    /* renamed from: d */
    public final void m20605d(Context context) {
        C7261l.m1863e(context, C6547d.f26461R);
        MobclickAgent.onPause(context);
    }

    /* renamed from: e */
    public final void m20604e(Context context) {
        C7261l.m1863e(context, C6547d.f26461R);
        MobclickAgent.onResume(context);
    }

    /* renamed from: f */
    public final void m20603f(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        C7261l.m1863e(str, "string");
        MobclickAgent.reportError(context, str);
    }

    /* renamed from: g */
    public final void m20602g(String str) {
        C7261l.m1863e(str, "key");
        m20599j(str, "", "", "");
    }

    /* renamed from: h */
    public final void m20601h(String str, String str2) {
        C7261l.m1863e(str, "key");
        m20599j(str, str2, "", "");
    }

    /* renamed from: i */
    public final void m20600i(String str, String str2, String str3) {
        C7261l.m1863e(str, "key");
        m20599j(str, str2, str3, "");
    }

    /* renamed from: k */
    public final void m20598k(String str, String str2) {
        C7261l.m1863e(str, "key");
        m20599j(str, "", str2, "");
    }
}
