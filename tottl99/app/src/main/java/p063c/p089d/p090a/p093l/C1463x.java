package p063c.p089d.p090a.p093l;

import android.content.Context;
import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.bean.Auth;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6520d;
import com.umeng.commonsdk.UMConfigure;
import java.util.HashMap;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: c.d.a.l.x */
/* loaded from: classes.dex */
public final class C1463x {

    /* renamed from: a */
    public static final C1463x f6874a = new C1463x();

    private C1463x() {
    }

    /* renamed from: j */
    public static final void m7437j(String str, String str2, String str3, String str4) {
        Auth mo12199b;
        C7234l.m30617e(str, "key");
        HashMap hashMap = new HashMap();
        hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, String.valueOf(str2));
        hashMap.put("eventId", String.valueOf(str4));
        hashMap.put("title", String.valueOf(str3));
        ApplicationC3307b applicationC3307b = ApplicationC3307b.f13548a;
        String str5 = null;
        if (applicationC3307b != null && (mo12199b = applicationC3307b.mo12199b()) != null) {
            str5 = mo12199b.getUser_id();
        }
        hashMap.put("user_id", String.valueOf(str5));
        MobclickAgent.onEventObject(ApplicationC3307b.f13548a, str, hashMap);
    }

    /* renamed from: a */
    public final void mo6784a(Context context, String str, String str2) {
        C7234l.m30617e(context, C6520d.f24300R);
        C7234l.m30617e(str, "key");
        C7234l.m30617e(str2, "channel");
        UMConfigure.setLogEnabled(false);
        UMConfigure.init(context, str, str2, 1, null);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.AUTO);
    }

    /* renamed from: b */
    public final void mo6785b(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        MobclickAgent.onPageEnd(str);
    }

    /* renamed from: c */
    public final void mo6786c(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        MobclickAgent.onPageStart(str);
    }

    /* renamed from: d */
    public final void mo6787d(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        MobclickAgent.onPause(context);
    }

    /* renamed from: e */
    public final void mo6788e(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        MobclickAgent.onResume(context);
    }

    /* renamed from: f */
    public final void mo6789f(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        C7234l.m30617e(str, "string");
        MobclickAgent.reportError(context, str);
    }

    /* renamed from: g */
    public final void mo6790g(String str) {
        C7234l.m30617e(str, "key");
        m7437j(str, "", "", "");
    }

    /* renamed from: h */
    public final void mo6791h(String str, String str2) {
        C7234l.m30617e(str, "key");
        m7437j(str, str2, "", "");
    }

    /* renamed from: i */
    public final void mo6792i(String str, String str2, String str3) {
        C7234l.m30617e(str, "key");
        m7437j(str, str2, str3, "");
    }

    /* renamed from: k */
    public final void mo6793k(String str, String str2) {
        C7234l.m30617e(str, "key");
        m7437j(str, "", str2, "");
    }
}
