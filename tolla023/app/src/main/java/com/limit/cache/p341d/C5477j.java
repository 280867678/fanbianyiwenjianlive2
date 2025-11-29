package com.limit.cache.p341d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.basics.frame.bean.Advertisment;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.bean.chat.ChatUserBean;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p346h.C5655d0;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p348ui.fragment.mine.MyFootprintFragment;
import com.limit.cache.p348ui.page.chat.ChatConversationActivity;
import com.limit.cache.p348ui.page.chat.ChatUserActivity;
import com.limit.cache.p348ui.page.dialogAct.CustomerServiceDialogActivity;
import com.limit.cache.p348ui.page.dialogAct.HintDialog1BtnActivity;
import com.limit.cache.p348ui.page.dialogAct.OffSiteDialogActivity;
import com.limit.cache.p348ui.page.dialogAct.RestartAppDialogActivity;
import com.limit.cache.p348ui.page.like.MyLikeActivity;
import com.limit.cache.p348ui.page.login.LoginKmActivity;
import com.limit.cache.p348ui.page.login.LoginKmSmsActivity;
import com.limit.cache.p348ui.page.main.ClassifyActivity;
import com.limit.cache.p348ui.page.main.MainActivity;
import com.limit.cache.p348ui.page.main.ProductListActivity;
import com.limit.cache.p348ui.page.main.ScanActivity;
import com.limit.cache.p348ui.page.main.StarsActivity;
import com.limit.cache.p348ui.page.main.UserMangerActivity;
import com.limit.cache.p348ui.page.main.WelComeActivity;
import com.limit.cache.p348ui.page.mine.BrowseHistoryActivity;
import com.limit.cache.p348ui.page.mine.CacheActivity;
import com.limit.cache.p348ui.page.mine.FeedBackActivity;
import com.limit.cache.p348ui.page.mine.MyFollowActivity;
import com.limit.cache.p348ui.page.mine.MyShareActivity;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivityV2;
import com.limit.cache.p348ui.page.mine.user.AccountProofActivity;
import com.limit.cache.p348ui.page.mine.user.BindPhoneActivity;
import com.limit.cache.p348ui.page.search.SearchActivity;
import com.limit.cache.p348ui.page.shortVideo.HotShortVideoActivity;
import com.limit.cache.p348ui.page.shortVideo.MyPublishVideoActivity;
import com.limit.cache.p348ui.page.shortVideo.ShortVideoHomeActivity;
import com.limit.cache.p348ui.page.shortVideo.ShortVideoPublishActivity;
import com.limit.cache.p348ui.page.vip.MyBuyVideoActivity;
import com.limit.cache.p348ui.page.vip.MyVipActivity;
import com.limit.cache.p348ui.page.vip.RechargeActivity;
import com.limit.cache.p348ui.page.vip.RechargeHistoryActivity;
import com.limit.cache.p348ui.page.web.AppWebSportActivity;
import com.limit.cache.p348ui.page.web.AppWebViewActivity;
import com.limit.cache.p348ui.page.web.GameWebViewActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6889d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1485p;
import p063c.p089d.p090a.p093l.C1487q;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.j */
/* loaded from: classes.dex */
public final class C5477j {

    /* renamed from: a */
    public static final C5477j f23175a = new C5477j();

    private C5477j() {
    }

    /* renamed from: A */
    public static final void m8342A(Context context, String str) {
        CharSequence m2212u0;
        String obj;
        boolean m2271m;
        CharSequence m2212u02;
        String obj2;
        boolean m2271m2;
        CharSequence m2212u03;
        String obj3;
        boolean m2271m3;
        CharSequence m2212u04;
        String obj4;
        boolean m2271m4;
        CharSequence m2212u05;
        String obj5;
        boolean m2271m5;
        CharSequence m2212u06;
        String obj6;
        boolean m2271m6;
        CharSequence m2212u07;
        String obj7;
        boolean m2271m7;
        CharSequence m2212u08;
        String obj8;
        boolean m2271m8;
        boolean m2271m9;
        CharSequence m2212u09;
        String str2 = null;
        if (str == null) {
            obj = null;
        } else {
            m2212u0 = C7465q.m2212u0(str);
            obj = m2212u0.toString();
        }
        m2271m = C7464p.m2271m("kumimi://mine/packetkumi/recharge", obj, true);
        if (m2271m) {
            m8318Y(context);
            return;
        }
        if (str == null) {
            obj2 = null;
        } else {
            m2212u02 = C7465q.m2212u0(str);
            obj2 = m2212u02.toString();
        }
        m2271m2 = C7464p.m2271m("kumimi://mine/packetoub", obj2, true);
        if (m2271m2) {
            m8315a0(context, -1.0d);
            return;
        }
        if (str == null) {
            obj3 = null;
        } else {
            m2212u03 = C7465q.m2212u0(str);
            obj3 = m2212u03.toString();
        }
        m2271m3 = C7464p.m2271m("kumimi://mine/invite", obj3, true);
        if (m2271m3) {
            m8333J(context);
            return;
        }
        if (str == null) {
            obj4 = null;
        } else {
            m2212u04 = C7465q.m2212u0(str);
            obj4 = m2212u04.toString();
        }
        m2271m4 = C7464p.m2271m("kumimi://mine/feedback", obj4, true);
        if (m2271m4) {
            m8290w(context);
            return;
        }
        if (str == null) {
            obj5 = null;
        } else {
            m2212u05 = C7465q.m2212u0(str);
            obj5 = m2212u05.toString();
        }
        m2271m5 = C7464p.m2271m("kumimi://mine/history", obj5, true);
        if (m2271m5) {
            m8295r(context);
            return;
        }
        if (str == null) {
            obj6 = null;
        } else {
            m2212u06 = C7465q.m2212u0(str);
            obj6 = m2212u06.toString();
        }
        m2271m6 = C7464p.m2271m("kumimi://mine/thumb", obj6, true);
        if (m2271m6) {
            m8335H(context);
            return;
        }
        if (str == null) {
            obj7 = null;
        } else {
            m2212u07 = C7465q.m2212u0(str);
            obj7 = m2212u07.toString();
        }
        m2271m7 = C7464p.m2271m("kumimi://mine/favor", obj7, true);
        if (m2271m7) {
            m8332K(context);
            return;
        }
        if (str == null) {
            obj8 = null;
        } else {
            m2212u08 = C7465q.m2212u0(str);
            obj8 = m2212u08.toString();
        }
        m2271m8 = C7464p.m2271m("kumimi://mine/download", obj8, true);
        if (m2271m8) {
            m8293t(context);
            return;
        }
        if (str != null) {
            m2212u09 = C7465q.m2212u0(str);
            str2 = m2212u09.toString();
        }
        m2271m9 = C7464p.m2271m("kumimi://mine/vip", str2, true);
        if (!m2271m9) {
            return;
        }
        m8330M(context);
    }

    /* renamed from: B */
    public static final void m8341B(Activity activity) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: C */
    public static final void m8340C(Activity activity, int i) {
        Intent intent = new Intent(activity, LoginKmActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, i);
    }

    /* renamed from: D */
    public static final void m8339D(Context context) {
        Intent intent = new Intent(context, LoginKmActivity.class);
        intent.addFlags(268435456);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: E */
    public static final void m8338E(Activity activity) {
        Intent intent = new Intent(activity, LoginKmSmsActivity.class);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: F */
    public static final void m8337F(Context context) {
        if (C5479l.m8256f() != null) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                m8339D(context);
            } else if (context == null) {
            } else {
                context.startActivity(new Intent(context, MyBuyVideoActivity.class));
            }
        }
    }

    /* renamed from: G */
    public static final void m8336G(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            C1485p.f6875a.m21660b(context, MyFootprintFragment.f24145c.m6904a(), (r12 & 2) != 0 ? 1 : 0, (r12 & 4) != 0 ? null : null, (r12 & 8) != 0 ? null : null);
        }
    }

    /* renamed from: H */
    public static final void m8335H(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyLikeActivity.class));
        }
    }

    /* renamed from: I */
    public static final void m8334I(Context context, int i) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
            return;
        }
        Intent intent = new Intent(context, MyLikeActivity.class);
        intent.putExtra("index", i);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: J */
    public static final void m8333J(Context context) {
        Intent intent = new Intent(context, MyShareActivity.class);
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(intent);
        }
    }

    /* renamed from: K */
    public static final void m8332K(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MySheetFolderActivityV2.class));
        }
    }

    /* renamed from: L */
    public static final void m8331L(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyPublishVideoActivity.class));
        }
    }

    /* renamed from: M */
    public static final void m8330M(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, MyVipActivity.class));
        }
    }

    /* renamed from: N */
    public static final void m8329N(Fragment fragment) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(fragment == null ? null : fragment.getContext());
        } else if (fragment == null) {
        } else {
            fragment.startActivityForResult(new Intent(fragment.getContext(), MyVipActivity.class), 1);
        }
    }

    /* renamed from: O */
    public static final void m8328O(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m8294s(context, str);
    }

    /* renamed from: P */
    public static final void m8327P(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, RechargeHistoryActivity.class));
        }
    }

    /* renamed from: Q */
    public static final void m8326Q(Context context) {
        m8322U((Activity) context, ScanActivity.class);
    }

    /* renamed from: R */
    public static final void m8325R(Activity activity, String str, ListEntity<KeyWords> listEntity, ListEntity<VideoTag> listEntity2) {
        C7603l.m1980e(activity, "activity");
        Intent intent = new Intent(activity, SearchActivity.class);
        intent.putExtra("strTag", str);
        intent.putExtra("mHistoryList", listEntity);
        intent.putExtra("mHotKeyList", listEntity2);
        activity.startActivityForResult(intent, 1);
        activity.overridePendingTransition(R.anim.abc_fade_in, R.anim.abc_fade_out);
    }

    /* renamed from: S */
    public static final void m8324S(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        C7603l.m1980e(str, "userId");
        context.startActivity(new Intent(context, ShortVideoHomeActivity.class).putExtra("userId", str));
    }

    /* renamed from: T */
    public static final void m8323T(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, ShortVideoPublishActivity.class));
        }
    }

    /* renamed from: U */
    public static final void m8322U(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* renamed from: V */
    public static final void m8321V(Context context, Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(context, cls);
        C7603l.m1982c(bundle);
        intent.putExtras(bundle);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: W */
    public static final void m8320W(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (!C5671m.m7667b() || context == null) {
        } else {
            context.startActivity(new Intent(context, MyFollowActivity.class));
        }
    }

    /* renamed from: X */
    public static final void m8319X(Fragment fragment, int i) {
        C7603l.m1980e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), ProductListActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: Y */
    public static final void m8318Y(Context context) {
        Intent intent = new Intent(context, RechargeActivity.class);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: Z */
    public static final void m8317Z(Fragment fragment, int i) {
        C7603l.m1980e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), StarsActivity.class);
        intent.putExtra("currentTab", i);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: a */
    public static final void m8316a(Activity activity, Advertisment advertisment) {
        if (advertisment != null) {
            m8297p(activity, advertisment.getUrl(), advertisment.getTitle(), true);
            C5584d.f23406a.m7850a(activity, advertisment.getId());
        }
    }

    /* renamed from: a0 */
    public static final void m8315a0(Context context, double d) {
        if (context == null) {
            return;
        }
        m8318Y(context);
    }

    /* renamed from: b */
    public static final void m8314b(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (!C5671m.m7667b()) {
        } else {
            context.startActivity(new Intent(context, ChatConversationActivity.class));
        }
    }

    /* renamed from: b0 */
    public static final void m8313b0(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else {
            m8322U((Activity) context, UserMangerActivity.class);
        }
    }

    /* renamed from: c0 */
    public static final void m8311c0(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        if (TextUtils.isEmpty(str)) {
            C1487q.m21656a("url muse is not empty");
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, "分享"));
    }

    /* renamed from: d */
    public static final void m8310d(Context context, ReceiptItemBean receiptItemBean) {
        C7603l.m1980e(context, C6889d.f27219R);
        if (receiptItemBean != null) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                m8339D(context);
            } else if (C7603l.m1984a(String.valueOf(receiptItemBean.getFrom_id()), ApplicationC5437b.f23061h.m15538h().getUserId())) {
            } else {
                Intent intent = new Intent(context, ChatUserActivity.class);
                intent.putExtra("bean", receiptItemBean);
                if (!C5671m.m7667b()) {
                    return;
                }
                context.startActivity(intent);
            }
        }
    }

    /* renamed from: d0 */
    public static final void m8309d0(Activity activity, Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        if (activity == null) {
            return;
        }
        activity.startActivityForResult(intent, 1);
    }

    /* renamed from: e */
    public static final void m8308e(Context context, ReceiptUInfoBean receiptUInfoBean) {
        C7603l.m1980e(context, C6889d.f27219R);
        if (receiptUInfoBean != null) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                m8339D(context);
                return;
            }
            ReceiptItemBean receiptItemBean = new ReceiptItemBean();
            receiptItemBean.setFrom_id(receiptUInfoBean.getId());
            receiptItemBean.setFrom_avatar(receiptUInfoBean.getAvatar());
            receiptItemBean.setSex(receiptUInfoBean.getSex());
            String nick_name = receiptUInfoBean.getNick_name();
            if (nick_name == null) {
                nick_name = "";
            }
            receiptItemBean.setFrom_name(nick_name);
            m8310d(context, receiptItemBean);
        }
    }

    /* renamed from: f */
    public static final void m8307f(String str, String str2) {
        Intent intent = new Intent(ApplicationC5437b.f23061h.getBaseContext(), HintDialog1BtnActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString("hint", str2);
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5437b.f23061h.getBaseContext().startActivity(intent);
    }

    /* renamed from: g */
    public static final void m8306g(Context context) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: h */
    public static final void m8305h(String str) {
        C7603l.m1980e(str, "msg");
        Intent intent = new Intent(ApplicationC5437b.f23061h.getBaseContext(), OffSiteDialogActivity.class);
        intent.putExtra("msg", str);
        intent.setFlags(335544320);
        ApplicationC5437b.f23061h.getBaseContext().startActivity(intent);
    }

    /* renamed from: i */
    public static final void m8304i() {
        Intent intent = new Intent(ApplicationC5437b.f23061h.getBaseContext(), RestartAppDialogActivity.class);
        Bundle bundle = new Bundle();
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        ApplicationC5437b.f23061h.getBaseContext().startActivity(intent);
    }

    /* renamed from: j */
    public static final void m8303j(Context context) {
        Intent intent = new Intent(context, WelComeActivity.class);
        intent.setFlags(335544320);
        if (context == null) {
            return;
        }
        context.startActivity(intent);
    }

    /* renamed from: k */
    public static final void m8302k(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, AccountProofActivity.class));
        }
    }

    /* renamed from: l */
    public static final void m8301l(Fragment fragment, Class<?> cls) {
        C7603l.m1980e(fragment, "fragment");
        fragment.startActivityForResult(new Intent(fragment.getContext(), cls), 1);
    }

    /* renamed from: m */
    public static final void m8300m(Fragment fragment, Class<?> cls, Bundle bundle) {
        C7603l.m1980e(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), cls);
        C7603l.m1982c(bundle);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, 1);
    }

    /* renamed from: n */
    public static final void m8299n(Context context) {
        m8322U((Activity) context, AppWebSportActivity.class);
    }

    /* renamed from: o */
    public static final void m8298o(Context context, String str, String str2) {
        C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m8297p(context, str, str2, true);
    }

    /* renamed from: p */
    public static final void m8297p(Context context, String str, String str2, boolean z) {
        boolean m2274A;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7603l.m1982c(str);
        m2274A = C7464p.m2274A(str, "kumi", false, 2, null);
        if (m2274A) {
            m8342A(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putString("title", str2);
        bundle.putBoolean("need_float_btn", z);
        m8321V(context, AppWebViewActivity.class, bundle);
    }

    /* renamed from: q */
    public static final void m8296q(Context context, int i) {
        C7603l.m1980e(context, C6889d.f27219R);
        context.startActivity(new Intent(context, BindPhoneActivity.class).putExtra("type", i));
    }

    /* renamed from: r */
    public static final void m8295r(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, BrowseHistoryActivity.class));
        }
    }

    /* renamed from: s */
    public static final void m8294s(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C1487q.m21656a("url muse is not empty");
            return;
        }
        try {
            C1474g.f6864a.m21703b("跳转默认浏览器", str);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (context == null) {
                return;
            }
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public static final void m8293t(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, CacheActivity.class));
        }
    }

    /* renamed from: u */
    public static final void m8292u(Context context, String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("category_id", str);
        bundle.putInt("type_id", i);
        m8321V(context, ClassifyActivity.class, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0021, code lost:
        if (r2 == true) goto L9;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8291v(Context context, String str) {
        boolean m2274A;
        C1498z.f6887a.m21614g("online_service");
        if (TextUtils.isEmpty(str)) {
            C1487q.m21656a("qq muse is not empty");
            return;
        }
        boolean z = true;
        if (str != null) {
            m2274A = C7464p.m2274A(str, "http", false, 2, null);
        }
        z = false;
        if (z) {
            if (context == null) {
                return;
            }
            context.startActivity(new Intent(context, CustomerServiceDialogActivity.class).putExtra(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str).putExtra("title", "客服"));
            return;
        }
        C5655d0.C5656a c5656a = C5655d0.f23505a;
        C7603l.m1982c(context);
        if (!c5656a.m7677d(context)) {
            C1467b0.m21713e(context, C7603l.m1974k("请先安装QQ,或者联系QQ:", str));
            return;
        }
        try {
            m8294s(context, C7603l.m1974k("mqqwpa://im/chat?chat_type=wpa&uin=", str));
        } catch (Exception e) {
            C1474g.f6864a.m21703b("jumpQQ", e.toString());
            C1467b0.m21713e(context, "请检查是否安装QQ");
            C1465a0.m21728c(str, context);
            C1467b0.m21713e(context, "QQ已经复制到剪切板");
        }
    }

    /* renamed from: w */
    public static final void m8290w(Context context) {
        if (context == null) {
            return;
        }
        context.startActivity(new Intent(context, FeedBackActivity.class));
    }

    /* renamed from: x */
    public static final void m8289x(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m8288y(context, str, true, true);
    }

    /* renamed from: y */
    public static final void m8288y(Context context, String str, boolean z, boolean z2) {
        boolean m2274A;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7603l.m1982c(str);
        m2274A = C7464p.m2274A(str, "kumi", false, 2, null);
        if (m2274A) {
            m8342A(context, str);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
        bundle.putBoolean("need_top_pad", z);
        bundle.putBoolean("need_float_btn", z2);
        m8321V(context, GameWebViewActivity.class, bundle);
    }

    /* renamed from: z */
    public static final void m8287z(Context context) {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m8339D(context);
        } else if (context == null) {
        } else {
            context.startActivity(new Intent(context, HotShortVideoActivity.class));
        }
    }

    /* renamed from: c */
    public final void m8312c(Context context, ChatUserBean chatUserBean) {
        C7603l.m1980e(context, C6889d.f27219R);
        if (chatUserBean != null) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                m8339D(context);
                return;
            }
            ReceiptItemBean receiptItemBean = new ReceiptItemBean();
            receiptItemBean.setFrom_id(chatUserBean.getUser_id());
            receiptItemBean.setFrom_avatar(chatUserBean.getAvatar());
            receiptItemBean.setSex(chatUserBean.getSex());
            String nick_name = chatUserBean.getNick_name();
            if (nick_name == null) {
                nick_name = "";
            }
            receiptItemBean.setFrom_name(nick_name);
            m8310d(context, receiptItemBean);
        }
    }
}
