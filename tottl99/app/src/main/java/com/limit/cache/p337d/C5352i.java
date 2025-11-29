package com.limit.cache.p337d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.basics.frame.bean.Advertisment;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p341h.C5504h;
import com.limit.cache.p341h.C5526y;
import com.limit.cache.p343ui.fragment.mine.MyFootprintFragment;
import com.limit.cache.p343ui.page.dialogAct.CustomerServiceDialogActivity;
import com.limit.cache.p343ui.page.dialogAct.HintDialog1BtnActivity;
import com.limit.cache.p343ui.page.dialogAct.OffSiteDialogActivity;
import com.limit.cache.p343ui.page.dialogAct.RestartAppDialogActivity;
import com.limit.cache.p343ui.page.like.MyLikeActivity;
import com.limit.cache.p343ui.page.login.LoginKmActivity;
import com.limit.cache.p343ui.page.login.LoginKmSmsActivity;
import com.limit.cache.p343ui.page.main.ClassifyActivity;
import com.limit.cache.p343ui.page.main.MainActivity;
import com.limit.cache.p343ui.page.main.ProductListActivity;
import com.limit.cache.p343ui.page.main.ScanActivity;
import com.limit.cache.p343ui.page.main.StarsActivity;
import com.limit.cache.p343ui.page.main.UserMangerActivity;
import com.limit.cache.p343ui.page.main.WelComeActivity;
import com.limit.cache.p343ui.page.mine.BrowseHistoryActivity;
import com.limit.cache.p343ui.page.mine.CacheActivity;
import com.limit.cache.p343ui.page.mine.MyFollowActivity;
import com.limit.cache.p343ui.page.mine.MyShareActivity;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivityV2;
import com.limit.cache.p343ui.page.mine.user.AccountProofActivity;
import com.limit.cache.p343ui.page.mine.user.BindPhoneActivity;
import com.limit.cache.p343ui.page.mine.wallet.WalletKmActivity;
import com.limit.cache.p343ui.page.search.SearchActivity;
import com.limit.cache.p343ui.page.shortVideo.HotShortVideoActivity;
import com.limit.cache.p343ui.page.shortVideo.ShortVideoHomeActivity;
import com.limit.cache.p343ui.page.vip.MyBuyVideoActivity;
import com.limit.cache.p343ui.page.vip.MyVipActivity;
import com.limit.cache.p343ui.page.vip.RechargeActivity;
import com.limit.cache.p343ui.page.vip.RechargeHistoryActivity;
import com.limit.cache.p343ui.page.web.AppWebSportActivity;
import com.limit.cache.p343ui.page.web.AppWebViewActivity;
import com.limit.cache.p343ui.page.web.GameWebViewActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6520d;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1451o;
import p063c.p089d.p090a.p093l.C1453p;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.i */
/* loaded from: classes.dex */
public final class C5352i {

    /* renamed from: a */
    public static final C5352i f20742a = new C5352i();

    private C5352i() {
    }

    /* renamed from: A */
    public static final void m23799A(Context context) {
        if (C5354k.m23866f() != null) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                m23847y(context);
            } else if (context == null) {
            } else {
                context.startActivity(new Intent(context, MyBuyVideoActivity.class));
            }
        }
    }

    /* renamed from: B */
    public static final void m23800B(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            C1451o.f6862a.mo6775b(context, MyFootprintFragment.f21506c.mo21380a(), (r12 & 2) != 0 ? 1 : 0, (r12 & 4) != 0 ? null : null, (r12 & 8) != 0 ? null : null);
        }
    }

    /* renamed from: C */
    public static final void m23801C(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyLikeActivity.class));
        }
    }

    /* renamed from: D */
    public static final void m23802D(Context context, int i) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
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
    public static final void m23803E(Context context) {
        Intent intent = new Intent(context, MyShareActivity.class);
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(intent);
        }
    }

    /* renamed from: F */
    public static final void m23804F(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MySheetFolderActivityV2.class));
        }
    }

    /* renamed from: G */
    public static final void m23805G(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyVipActivity.class));
        }
    }

    /* renamed from: H */
    public static final void m23806H(Fragment fragment) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(fragment == null ? null : fragment.getContext());
        } else if (fragment == null) {
        } else {
            fragment.startActivityForResult(new Intent(fragment.getContext(), MyVipActivity.class), 1);
        }
    }

    /* renamed from: I */
    public static final void m23807I(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23837o(context, str);
    }

    /* renamed from: J */
    public static final void m23808J(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, RechargeHistoryActivity.class));
        }
    }

    /* renamed from: K */
    public static final void m23809K(Context context) {
        m23812N((Activity) context, ScanActivity.class);
    }

    /* renamed from: L */
    public static final void m23810L(Activity activity, String str, ListEntity<KeyWords> listEntity, ListEntity<VideoTag> listEntity2) {
        C7234l.m30617e(activity, "activity");
        Intent intent = new Intent(activity, SearchActivity.class);
        intent.putExtra("strTag", str);
        intent.putExtra("mHistoryList", listEntity);
        intent.putExtra("mHotKeyList", listEntity2);
        activity.startActivityForResult(intent, 1);
        activity.overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    /* renamed from: M */
    public static final void m23811M(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        C7234l.m30617e(str, "userId");
        context.startActivity(new Intent(context, ShortVideoHomeActivity.class).putExtra("userId", str));
    }

    /* renamed from: N */
    public static final void m23812N(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: O */
    public static final void m23813O(Context context, Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(context, cls);
        C7234l.m30615c(bundle);
        intent.putExtras(bundle);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: P */
    public static final void m23814P(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (!C5504h.m24442b() || context == null) {
        } else {
            context.startActivity(new Intent(context, MyFollowActivity.class));
        }
    }

    /* renamed from: Q */
    public static final void m23815Q(Fragment fragment, int i) {
        C7234l.m30617e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), ProductListActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: R */
    public static final void m23816R(Context context) {
        Intent intent = new Intent(context, RechargeActivity.class);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: S */
    public static final void m23817S(Fragment fragment, int i) {
        C7234l.m30617e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), StarsActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: T */
    public static final void m23818T(Activity activity, double d) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23845w(activity);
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
    public static final void m23819U(Context context) {
        if (context == null) {
            return;
        }
        m23816R(context);
    }

    /* renamed from: V */
    public static final void m23820V(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else {
            m23812N((Activity) context, UserMangerActivity.class);
        }
    }

    /* renamed from: W */
    public static final void m23821W(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        if (TextUtils.isEmpty(str)) {
            C1453p.m7403a("url muse is not empty");
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, "分享"));
    }

    /* renamed from: X */
    public static final void m23822X(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, 1);
    }

    /* renamed from: a */
    public static final void m23823a(Activity activity, Advertisment advertisment) {
        if (advertisment != null) {
            m23834l(activity, advertisment.getUrl(), advertisment.getTitle(), true);
            C5446d.f20950a.mo21078a(activity, advertisment.getId());
        }
    }

    /* renamed from: b */
    public static final void m23824b(String str, String str2) {
        Intent intent = new Intent(ApplicationC5319b.f20658h.getBaseContext(), HintDialog1BtnActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString("hint", str2);
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5319b.f20658h.getBaseContext().startActivity(intent);
    }

    /* renamed from: c */
    public static final void m23825c(Context context) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static final void m23826d(String str) {
        C7234l.m30617e(str, "msg");
        Intent intent = new Intent(ApplicationC5319b.f20658h.getBaseContext(), OffSiteDialogActivity.class);
        intent.putExtra("msg", str);
        intent.setFlags(335544320);
        ApplicationC5319b.f20658h.getBaseContext().startActivity(intent);
    }

    /* renamed from: e */
    public static final void m23827e() {
        Intent intent = new Intent(ApplicationC5319b.f20658h.getBaseContext(), RestartAppDialogActivity.class);
        Bundle bundle = new Bundle();
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5319b.f20658h.getBaseContext().startActivity(intent);
    }

    /* renamed from: f */
    public static final void m23828f(Context context) {
        Intent intent = new Intent(context, WelComeActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: g */
    public static final void m23829g(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, AccountProofActivity.class));
        }
    }

    /* renamed from: h */
    public static final void m23830h(Fragment fragment, Class<?> cls) {
        C7234l.m30617e(fragment, "fragment");
        fragment.startActivityForResult(new Intent(fragment.getContext(), cls), 1);
    }

    /* renamed from: i */
    public static final void m23831i(Fragment fragment, Class<?> cls, Bundle bundle) {
        C7234l.m30617e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), cls);
        C7234l.m30615c(bundle);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: j */
    public static final void m23832j(Context context) {
        m23812N((Activity) context, AppWebSportActivity.class);
    }

    /* renamed from: k */
    public static final void m23833k(Context context, String str, String str2) {
        C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23834l(context, str, str2, true);
    }

    /* renamed from: l */
    public static final void m23834l(Context context, String str, String str2, boolean z) {
        boolean m30328z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7234l.m30615c(str);
        m30328z = C7095p.m30328z(str, "kumi", false, 2, null);
        if (m30328z) {
            m23844v(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putString("title", str2);
        bundle.putBoolean("need_float_btn", z);
        m23813O(context, AppWebViewActivity.class, bundle);
    }

    /* renamed from: m */
    public static final void m23835m(Context context, int i) {
        C7234l.m30617e(context, C6520d.f24300R);
        context.startActivity(new Intent(context, BindPhoneActivity.class).putExtra("type", i));
    }

    /* renamed from: n */
    public static final void m23836n(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, BrowseHistoryActivity.class));
        }
    }

    /* renamed from: o */
    public static final void m23837o(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C1453p.m7403a("url muse is not empty");
            return;
        }
        try {
            C1441g.f6854a.mo6766b("跳转默认浏览器", str);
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
    public static final void m23838p(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, CacheActivity.class));
        }
    }

    /* renamed from: q */
    public static final void m23839q(Context context, String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("category_id", str);
        bundle.putInt("type_id", i);
        m23813O(context, ClassifyActivity.class, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0021, code lost:
        if (r2 == true) goto L9;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m23840r(Context context, String str) {
        boolean m30328z;
        C1463x.f6874a.mo6790g("online_service");
        if (TextUtils.isEmpty(str)) {
            C1453p.m7403a("qq muse is not empty");
            return;
        }
        boolean z = true;
        if (str != null) {
            m30328z = C7095p.m30328z(str, "http", false, 2, null);
        }
        z = false;
        if (z) {
            if (context == null) {
                return;
            }
            context.startActivity(new Intent(context, CustomerServiceDialogActivity.class).putExtra(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str).putExtra("title", "客服"));
            return;
        }
        C5526y.C5527a c5527a = C5526y.f21069a;
        C7234l.m30615c(context);
        if (!c5527a.mo21179d(context)) {
            C1465z.m7463e(context, C7234l.m30623k("请先安装QQ,或者联系QQ:", str));
            return;
        }
        try {
            m23837o(context, C7234l.m30623k("mqqwpa://im/chat?chat_type=wpa&uin=", str));
        } catch (Exception e) {
            C1441g.f6854a.mo6766b("jumpQQ", e.toString());
            C1465z.m7463e(context, "请检查是否安装QQ");
            C1464y.m7450c(str, context);
            C1465z.m7463e(context, "QQ已经复制到剪切板");
        }
    }

    /* renamed from: s */
    public static final void m23841s(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23842t(context, str, true, true);
    }

    /* renamed from: t */
    public static final void m23842t(Context context, String str, boolean z, boolean z2) {
        boolean m30328z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7234l.m30615c(str);
        m30328z = C7095p.m30328z(str, "kumi", false, 2, null);
        if (m30328z) {
            m23844v(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putBoolean("need_top_pad", z);
        bundle.putBoolean("need_float_btn", z2);
        m23813O(context, GameWebViewActivity.class, bundle);
    }

    /* renamed from: u */
    public static final void m23843u(Context context) {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m23847y(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, HotShortVideoActivity.class));
        }
    }

    /* renamed from: v */
    public static final void m23844v(Context context, String str) {
        CharSequence m30372r0;
        String obj;
        boolean m30315m;
        CharSequence m30372r02;
        String obj2;
        boolean m30315m2;
        CharSequence m30372r03;
        String obj3;
        boolean m30315m3;
        CharSequence m30372r04;
        String obj4;
        boolean m30315m4;
        CharSequence m30372r05;
        String obj5;
        boolean m30315m5;
        CharSequence m30372r06;
        String obj6;
        boolean m30315m6;
        CharSequence m30372r07;
        String obj7;
        boolean m30315m7;
        boolean m30315m8;
        CharSequence m30372r08;
        String str2 = null;
        if (str == null) {
            obj = null;
        } else {
            m30372r0 = C7096q.m30372r0(str);
            obj = m30372r0.toString();
        }
        m30315m = C7095p.m30315m("kumimi://mine/packetkumi", obj, true);
        if (m30315m) {
            m23818T((Activity) context, -1.0d);
            return;
        }
        if (str == null) {
            obj2 = null;
        } else {
            m30372r02 = C7096q.m30372r0(str);
            obj2 = m30372r02.toString();
        }
        m30315m2 = C7095p.m30315m("kumimi://mine/packetkumi/recharge", obj2, true);
        if (m30315m2) {
            m23816R(context);
            return;
        }
        if (str == null) {
            obj3 = null;
        } else {
            m30372r03 = C7096q.m30372r0(str);
            obj3 = m30372r03.toString();
        }
        m30315m3 = C7095p.m30315m("kumimi://mine/invite", obj3, true);
        if (m30315m3) {
            m23803E(context);
            return;
        }
        if (str == null) {
            obj4 = null;
        } else {
            m30372r04 = C7096q.m30372r0(str);
            obj4 = m30372r04.toString();
        }
        m30315m4 = C7095p.m30315m("kumimi://mine/history", obj4, true);
        if (m30315m4) {
            m23836n(context);
            return;
        }
        if (str == null) {
            obj5 = null;
        } else {
            m30372r05 = C7096q.m30372r0(str);
            obj5 = m30372r05.toString();
        }
        m30315m5 = C7095p.m30315m("kumimi://mine/thumb", obj5, true);
        if (m30315m5) {
            m23801C(context);
            return;
        }
        if (str == null) {
            obj6 = null;
        } else {
            m30372r06 = C7096q.m30372r0(str);
            obj6 = m30372r06.toString();
        }
        m30315m6 = C7095p.m30315m("kumimi://mine/favor", obj6, true);
        if (m30315m6) {
            m23804F(context);
            return;
        }
        if (str == null) {
            obj7 = null;
        } else {
            m30372r07 = C7096q.m30372r0(str);
            obj7 = m30372r07.toString();
        }
        m30315m7 = C7095p.m30315m("kumimi://mine/download", obj7, true);
        if (m30315m7) {
            m23838p(context);
            return;
        }
        if (str != null) {
            m30372r08 = C7096q.m30372r0(str);
            str2 = m30372r08.toString();
        }
        m30315m8 = C7095p.m30315m("kumimi://mine/vip", str2, true);
        if (!m30315m8) {
            return;
        }
        m23805G(context);
    }

    /* renamed from: w */
    public static final void m23845w(Activity activity) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: x */
    public static final void m23846x(Activity activity, int i) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: y */
    public static final void m23847y(Context context) {
        Intent intent = new Intent(context, LoginKmActivity.class);
        intent.addFlags(268435456);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: z */
    public static final void m23848z(Activity activity) {
        Intent intent = new Intent(activity, LoginKmSmsActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }
}
