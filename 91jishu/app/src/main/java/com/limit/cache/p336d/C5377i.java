package com.limit.cache.p336d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.basics.frame.bean.Advertisment;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p340h.C5530h;
import com.limit.cache.p340h.C5552y;
import com.limit.cache.p342ui.fragment.mine.MyFootprintFragment;
import com.limit.cache.p342ui.page.dialogAct.CustomerServiceDialogActivity;
import com.limit.cache.p342ui.page.dialogAct.HintDialog1BtnActivity;
import com.limit.cache.p342ui.page.dialogAct.OffSiteDialogActivity;
import com.limit.cache.p342ui.page.dialogAct.RestartAppDialogActivity;
import com.limit.cache.p342ui.page.like.MyLikeActivity;
import com.limit.cache.p342ui.page.login.LoginKmActivity;
import com.limit.cache.p342ui.page.login.LoginKmSmsActivity;
import com.limit.cache.p342ui.page.main.ClassifyActivity;
import com.limit.cache.p342ui.page.main.MainActivity;
import com.limit.cache.p342ui.page.main.ProductListActivity;
import com.limit.cache.p342ui.page.main.ScanActivity;
import com.limit.cache.p342ui.page.main.StarsActivity;
import com.limit.cache.p342ui.page.main.UserMangerActivity;
import com.limit.cache.p342ui.page.main.WelComeActivity;
import com.limit.cache.p342ui.page.mine.BrowseHistoryActivity;
import com.limit.cache.p342ui.page.mine.CacheActivity;
import com.limit.cache.p342ui.page.mine.MyFollowActivity;
import com.limit.cache.p342ui.page.mine.MyShareActivity;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivityV2;
import com.limit.cache.p342ui.page.mine.user.AccountProofActivity;
import com.limit.cache.p342ui.page.mine.user.BindPhoneActivity;
import com.limit.cache.p342ui.page.mine.wallet.WalletKmActivity;
import com.limit.cache.p342ui.page.search.SearchActivity;
import com.limit.cache.p342ui.page.shortVideo.HotShortVideoActivity;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoHomeActivity;
import com.limit.cache.p342ui.page.vip.MyBuyVideoActivity;
import com.limit.cache.p342ui.page.vip.MyVipActivity;
import com.limit.cache.p342ui.page.vip.RechargeActivity;
import com.limit.cache.p342ui.page.vip.RechargeHistoryActivity;
import com.limit.cache.p342ui.page.web.AppWebSportActivity;
import com.limit.cache.p342ui.page.web.AppWebViewActivity;
import com.limit.cache.p342ui.page.web.GameWebViewActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6547d;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1469o;
import p063c.p089d.p090a.p093l.C1471p;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.i */
/* loaded from: classes.dex */
public final class C5377i {

    /* renamed from: a */
    public static final C5377i f22895a = new C5377i();

    private C5377i() {
    }

    /* renamed from: A */
    public static final void m7537A(Context context) {
        if (C5379k.m7464f() != null) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                m7489y(context);
            } else if (context == null) {
            } else {
                context.startActivity(new Intent(context, MyBuyVideoActivity.class));
            }
        }
    }

    /* renamed from: B */
    public static final void m7536B(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            C1469o.f6868a.m20646b(context, MyFootprintFragment.f23658c.m6416a(), (r12 & 2) != 0 ? 1 : 0, (r12 & 4) != 0 ? null : null, (r12 & 8) != 0 ? null : null);
        }
    }

    /* renamed from: C */
    public static final void m7535C(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyLikeActivity.class));
        }
    }

    /* renamed from: D */
    public static final void m7534D(Context context, int i) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
            return;
        }
        Intent intent = new Intent(context, MyLikeActivity.class);
        intent.putExtra("index", i);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: E */
    public static final void m7533E(Context context) {
        Intent intent = new Intent(context, MyShareActivity.class);
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(intent);
        }
    }

    /* renamed from: F */
    public static final void m7532F(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MySheetFolderActivityV2.class));
        }
    }

    /* renamed from: G */
    public static final void m7531G(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyVipActivity.class));
        }
    }

    /* renamed from: H */
    public static final void m7530H(Fragment fragment) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(fragment == null ? null : fragment.getContext());
        } else if (fragment == null) {
        } else {
            fragment.startActivityForResult(new Intent(fragment.getContext(), MyVipActivity.class), 1);
        }
    }

    /* renamed from: I */
    public static final void m7529I(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m7499o(context, str);
    }

    /* renamed from: J */
    public static final void m7528J(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, RechargeHistoryActivity.class));
        }
    }

    /* renamed from: K */
    public static final void m7527K(Context context) {
        m7524N((Activity) context, ScanActivity.class);
    }

    /* renamed from: L */
    public static final void m7526L(Activity activity, String str, ListEntity<KeyWords> listEntity, ListEntity<VideoTag> listEntity2) {
        C7261l.m1863e(activity, "activity");
        Intent intent = new Intent(activity, SearchActivity.class);
        intent.putExtra("strTag", str);
        intent.putExtra("mHistoryList", listEntity);
        intent.putExtra("mHotKeyList", listEntity2);
        activity.startActivityForResult(intent, 1);
        activity.overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    /* renamed from: M */
    public static final void m7525M(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        C7261l.m1863e(str, "userId");
        context.startActivity(new Intent(context, ShortVideoHomeActivity.class).putExtra("userId", str));
    }

    /* renamed from: N */
    public static final void m7524N(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: O */
    public static final void m7523O(Context context, Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(context, cls);
        C7261l.m1865c(bundle);
        intent.putExtras(bundle);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: P */
    public static final void m7522P(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (!C5530h.m6999b() || context == null) {
        } else {
            context.startActivity(new Intent(context, MyFollowActivity.class));
        }
    }

    /* renamed from: Q */
    public static final void m7521Q(Fragment fragment, int i) {
        C7261l.m1863e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), ProductListActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: R */
    public static final void m7520R(Context context) {
        Intent intent = new Intent(context, RechargeActivity.class);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: S */
    public static final void m7519S(Fragment fragment, int i) {
        C7261l.m1863e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), StarsActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: T */
    public static final void m7518T(Activity activity, double d) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7491w(activity);
            return;
        }
        Intent intent = new Intent(activity, WalletKmActivity.class);
        intent.putExtra("money", d);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, 1);
    }

    /* renamed from: U */
    public static final void m7517U(Context context) {
        if (context == null) {
            return;
        }
        m7520R(context);
    }

    /* renamed from: V */
    public static final void m7516V(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else {
            m7524N((Activity) context, UserMangerActivity.class);
        }
    }

    /* renamed from: W */
    public static final void m7515W(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        if (TextUtils.isEmpty(str)) {
            C1471p.m20642a("url muse is not empty");
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, "分享"));
    }

    /* renamed from: X */
    public static final void m7514X(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, 1);
    }

    /* renamed from: a */
    public static final void m7513a(Activity activity, Advertisment advertisment) {
        if (advertisment != null) {
            m7502l(activity, advertisment.getUrl(), advertisment.getTitle(), true);
            C5472d.f23102a.m7112a(activity, advertisment.getId());
        }
    }

    /* renamed from: b */
    public static final void m7512b(String str, String str2) {
        Intent intent = new Intent(ApplicationC5344b.f22811h.getBaseContext(), HintDialog1BtnActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString("hint", str2);
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5344b.f22811h.getBaseContext().startActivity(intent);
    }

    /* renamed from: c */
    public static final void m7511c(Context context) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static final void m7510d(String str) {
        C7261l.m1863e(str, "msg");
        Intent intent = new Intent(ApplicationC5344b.f22811h.getBaseContext(), OffSiteDialogActivity.class);
        intent.putExtra("msg", str);
        intent.setFlags(335544320);
        ApplicationC5344b.f22811h.getBaseContext().startActivity(intent);
    }

    /* renamed from: e */
    public static final void m7509e() {
        Intent intent = new Intent(ApplicationC5344b.f22811h.getBaseContext(), RestartAppDialogActivity.class);
        Bundle bundle = new Bundle();
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5344b.f22811h.getBaseContext().startActivity(intent);
    }

    /* renamed from: f */
    public static final void m7508f(Context context) {
        Intent intent = new Intent(context, WelComeActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: g */
    public static final void m7507g(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, AccountProofActivity.class));
        }
    }

    /* renamed from: h */
    public static final void m7506h(Fragment fragment, Class<?> cls) {
        C7261l.m1863e(fragment, "fragment");
        fragment.startActivityForResult(new Intent(fragment.getContext(), cls), 1);
    }

    /* renamed from: i */
    public static final void m7505i(Fragment fragment, Class<?> cls, Bundle bundle) {
        C7261l.m1863e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), cls);
        C7261l.m1865c(bundle);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: j */
    public static final void m7504j(Context context) {
        m7524N((Activity) context, AppWebSportActivity.class);
    }

    /* renamed from: k */
    public static final void m7503k(Context context, String str, String str2) {
        C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m7502l(context, str, str2, true);
    }

    /* renamed from: l */
    public static final void m7502l(Context context, String str, String str2, boolean z) {
        boolean m2132z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7261l.m1865c(str);
        m2132z = C7122p.m2132z(str, "kumi", false, 2, null);
        if (m2132z) {
            m7492v(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putString("title", str2);
        bundle.putBoolean("need_float_btn", z);
        m7523O(context, AppWebViewActivity.class, bundle);
    }

    /* renamed from: m */
    public static final void m7501m(Context context, int i) {
        C7261l.m1863e(context, C6547d.f26461R);
        context.startActivity(new Intent(context, BindPhoneActivity.class).putExtra("type", i));
    }

    /* renamed from: n */
    public static final void m7500n(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, BrowseHistoryActivity.class));
        }
    }

    /* renamed from: o */
    public static final void m7499o(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C1471p.m20642a("url muse is not empty");
            return;
        }
        try {
            C1459g.f6860a.m20682b("跳转默认浏览器", str);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (context == null) {
                return;
            }
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: p */
    public static final void m7498p(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, CacheActivity.class));
        }
    }

    /* renamed from: q */
    public static final void m7497q(Context context, String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("category_id", str);
        bundle.putInt("type_id", i);
        m7523O(context, ClassifyActivity.class, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0021, code lost:
        if (r2 == true) goto L9;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7496r(Context context, String str) {
        boolean m2132z;
        C1481x.f6880a.m20602g("online_service");
        if (TextUtils.isEmpty(str)) {
            C1471p.m20642a("qq muse is not empty");
            return;
        }
        boolean z = true;
        if (str != null) {
            m2132z = C7122p.m2132z(str, "http", false, 2, null);
        }
        z = false;
        if (z) {
            if (context == null) {
                return;
            }
            context.startActivity(new Intent(context, CustomerServiceDialogActivity.class).putExtra(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str).putExtra("title", "客服"));
            return;
        }
        C5552y.C5553a c5553a = C5552y.f23221a;
        C7261l.m1865c(context);
        if (!c5553a.m6923d(context)) {
            C1483z.m20581e(context, C7261l.m1857k("请先安装QQ,或者联系QQ:", str));
            return;
        }
        try {
            m7499o(context, C7261l.m1857k("mqqwpa://im/chat?chat_type=wpa&uin=", str));
        } catch (Exception e) {
            C1459g.f6860a.m20682b("jumpQQ", e.toString());
            C1483z.m20581e(context, "请检查是否安装QQ");
            C1482y.m20595c(str, context);
            C1483z.m20581e(context, "QQ已经复制到剪切板");
        }
    }

    /* renamed from: s */
    public static final void m7495s(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m7494t(context, str, true, true);
    }

    /* renamed from: t */
    public static final void m7494t(Context context, String str, boolean z, boolean z2) {
        boolean m2132z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7261l.m1865c(str);
        m2132z = C7122p.m2132z(str, "kumi", false, 2, null);
        if (m2132z) {
            m7492v(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putBoolean("need_top_pad", z);
        bundle.putBoolean("need_float_btn", z2);
        m7523O(context, GameWebViewActivity.class, bundle);
    }

    /* renamed from: u */
    public static final void m7493u(Context context) {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m7489y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, HotShortVideoActivity.class));
        }
    }

    /* renamed from: v */
    public static final void m7492v(Context context, String str) {
        CharSequence m2088r0;
        String obj;
        boolean m2145m;
        CharSequence m2088r02;
        String obj2;
        boolean m2145m2;
        CharSequence m2088r03;
        String obj3;
        boolean m2145m3;
        CharSequence m2088r04;
        String obj4;
        boolean m2145m4;
        CharSequence m2088r05;
        String obj5;
        boolean m2145m5;
        CharSequence m2088r06;
        String obj6;
        boolean m2145m6;
        CharSequence m2088r07;
        String obj7;
        boolean m2145m7;
        boolean m2145m8;
        CharSequence m2088r08;
        String str2 = null;
        if (str == null) {
            obj = null;
        } else {
            m2088r0 = C7123q.m2088r0(str);
            obj = m2088r0.toString();
        }
        m2145m = C7122p.m2145m("kumimi://mine/packetkumi", obj, true);
        if (m2145m) {
            m7518T((Activity) context, -1.0d);
            return;
        }
        if (str == null) {
            obj2 = null;
        } else {
            m2088r02 = C7123q.m2088r0(str);
            obj2 = m2088r02.toString();
        }
        m2145m2 = C7122p.m2145m("kumimi://mine/packetkumi/recharge", obj2, true);
        if (m2145m2) {
            m7520R(context);
            return;
        }
        if (str == null) {
            obj3 = null;
        } else {
            m2088r03 = C7123q.m2088r0(str);
            obj3 = m2088r03.toString();
        }
        m2145m3 = C7122p.m2145m("kumimi://mine/invite", obj3, true);
        if (m2145m3) {
            m7533E(context);
            return;
        }
        if (str == null) {
            obj4 = null;
        } else {
            m2088r04 = C7123q.m2088r0(str);
            obj4 = m2088r04.toString();
        }
        m2145m4 = C7122p.m2145m("kumimi://mine/history", obj4, true);
        if (m2145m4) {
            m7500n(context);
            return;
        }
        if (str == null) {
            obj5 = null;
        } else {
            m2088r05 = C7123q.m2088r0(str);
            obj5 = m2088r05.toString();
        }
        m2145m5 = C7122p.m2145m("kumimi://mine/thumb", obj5, true);
        if (m2145m5) {
            m7535C(context);
            return;
        }
        if (str == null) {
            obj6 = null;
        } else {
            m2088r06 = C7123q.m2088r0(str);
            obj6 = m2088r06.toString();
        }
        m2145m6 = C7122p.m2145m("kumimi://mine/favor", obj6, true);
        if (m2145m6) {
            m7532F(context);
            return;
        }
        if (str == null) {
            obj7 = null;
        } else {
            m2088r07 = C7123q.m2088r0(str);
            obj7 = m2088r07.toString();
        }
        m2145m7 = C7122p.m2145m("kumimi://mine/download", obj7, true);
        if (m2145m7) {
            m7498p(context);
            return;
        }
        if (str != null) {
            m2088r08 = C7123q.m2088r0(str);
            str2 = m2088r08.toString();
        }
        m2145m8 = C7122p.m2145m("kumimi://mine/vip", str2, true);
        if (!m2145m8) {
            return;
        }
        m7531G(context);
    }

    /* renamed from: w */
    public static final void m7491w(Activity activity) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: x */
    public static final void m7490x(Activity activity, int i) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: y */
    public static final void m7489y(Context context) {
        Intent intent = new Intent(context, LoginKmActivity.class);
        intent.addFlags(268435456);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: z */
    public static final void m7488z(Activity activity) {
        Intent intent = new Intent(activity, LoginKmSmsActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }
}
