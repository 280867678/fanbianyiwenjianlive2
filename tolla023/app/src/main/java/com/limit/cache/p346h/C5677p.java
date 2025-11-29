package com.limit.cache.p346h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Auth;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p341d.C5479l;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6889d;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import p063c.p089d.p090a.p093l.C1476h;
import p063c.p089d.p090a.p093l.C1482m;
import p063c.p089d.p090a.p093l.C1485p;
import p063c.p089d.p090a.p093l.C1488r;
import p426f.C7477j;
import p426f.C7487r;
import p426f.p429c0.C7448d;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.p */
/* loaded from: classes.dex */
public final class C5677p {
    /* renamed from: a */
    public static final ViewPager.AbstractC0835j m7645a(ViewPager viewPager, AbstractC7578l<? super C5665h0, C7487r> abstractC7578l) {
        C7603l.m1980e(viewPager, "<this>");
        C7603l.m1980e(abstractC7578l, "init");
        C5665h0 c5665h0 = new C5665h0();
        abstractC7578l.mo368a(c5665h0);
        viewPager.addOnPageChangeListener(c5665h0);
        return c5665h0;
    }

    /* renamed from: b */
    public static final TextWatcher m7644b(EditText editText, AbstractC7578l<? super C5658e0, C7487r> abstractC7578l) {
        C7603l.m1980e(editText, "<this>");
        C7603l.m1980e(abstractC7578l, "init");
        C5658e0 c5658e0 = new C5658e0();
        abstractC7578l.mo368a(c5658e0);
        editText.addTextChangedListener(c5658e0);
        return c5658e0;
    }

    /* renamed from: c */
    public static final String m7643c(String str) {
        C7603l.m1980e(str, "param");
        byte[] decode = Base64.decode(str, 0);
        C7603l.m1981d(decode, "decode(param, Base64.DEFAULT)");
        return new String(decode, C7448d.f29862a);
    }

    /* renamed from: d */
    public static final String m7642d(String str) {
        C7603l.m1980e(str, "param");
        Charset charset = C7448d.f29862a;
        byte[] bytes = str.getBytes(charset);
        C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] encode = Base64.encode(bytes, 0);
        C7603l.m1981d(encode, "encode(param.toByteArray(), Base64.DEFAULT)");
        return new String(encode, charset);
    }

    /* renamed from: e */
    public static final String m7641e(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        C7603l.m1980e(str, "content");
        return "<b><tt>" + str + "</tt></b>";
    }

    /* renamed from: f */
    public static final int m7640f(Context context, int i) {
        if (context == null) {
            return 0;
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            int color = i2 >= 23 ? context.getResources().getColor(i, null) : context.getResources().getColor(i);
            if (color > 0) {
                return color;
            }
            return i2 >= 23 ? context.getColor(i) : context.getResources().getColor(i);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: g */
    public static final Map<String, String> m7639g() {
        HashMap hashMap = new HashMap();
        Auth m15544b = ApplicationC5437b.f23061h.m15544b();
        String str = "";
        String user_id = m15544b == null ? str : m15544b.getUser_id();
        if (m15544b != null) {
            str = m15544b.getToken();
        }
        C7603l.m1981d(user_id, "userId");
        hashMap.put("userid", user_id);
        C7603l.m1981d(str, "token");
        hashMap.put("token", str);
        hashMap.put("deviceid", C1482m.m21668a());
        String m15543c = ApplicationC5437b.f23061h.m15543c();
        C7603l.m1981d(m15543c, "appContext.channel");
        hashMap.put("channelid", m15543c);
        hashMap.put("Referer", String.valueOf(C5479l.m8254h()));
        hashMap.put(C6817am.f26925ai, "A");
        hashMap.put("app_version", C1476h.m21695f(ApplicationC5437b.f23061h));
        hashMap.put("allowCrossProtocolRedirects", "true");
        String m7688e = C5653c0.m7688e(C5653c0.m7682k());
        C7603l.m1981d(m7688e, "en(SpLogUtils.getSignTime())");
        int length = m7688e.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C7603l.m1978g(m7688e.charAt(!z ? i : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        hashMap.put("x-request-data", m7688e.subSequence(i, length + 1).toString());
        return hashMap;
    }

    /* renamed from: h */
    public static final String m7638h(String str) {
        C7603l.m1980e(str, "time");
        String m21668a = C1482m.m21668a();
        String m21651d = C1488r.m21651d("uAP5v&Q$Ut&5%9fPMoNtbVo2v" + m21668a + str);
        C7603l.m1981d(m21651d, "encrypt32(key + deviceId + time)");
        return m21651d;
    }

    /* renamed from: i */
    public static final String m7637i() {
        return String.valueOf(System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX));
    }

    /* renamed from: j */
    public static final Drawable m7636j(Context context, int i, int i2) {
        C7603l.m1980e(context, C6889d.f27219R);
        Drawable m25680d = C0464b.m25680d(context, i);
        C7603l.m1982c(m25680d);
        C7603l.m1981d(m25680d, "getDrawable(context, drawableRes)!!");
        return m7635k(m25680d, C0464b.m25682b(context, i2));
    }

    /* renamed from: k */
    public static final Drawable m7635k(Drawable drawable, int i) {
        C7603l.m1980e(drawable, "drawable");
        Drawable m25572r = C0485a.m25572r(drawable.mutate());
        C0485a.m25575o(m25572r, ColorStateList.valueOf(i));
        C7603l.m1981d(m25572r, "wrappedDrawable");
        return m25572r;
    }

    /* renamed from: l */
    public static final Spanned m7634l(String str) {
        Spanned fromHtml;
        String str2;
        C7603l.m1980e(str, "<this>");
        if (Build.VERSION.SDK_INT >= 24) {
            fromHtml = Html.fromHtml(str, 63);
            str2 = "{\n        Html.fromHtml(this, Html.FROM_HTML_MODE_COMPACT)\n    }";
        } else {
            fromHtml = Html.fromHtml(str);
            str2 = "{\n        Html.fromHtml(this)\n    }";
        }
        C7603l.m1981d(fromHtml, str2);
        return fromHtml;
    }

    /* renamed from: m */
    public static final void m7633m(Context context, Fragment fragment, int i, C7477j<String, ? extends Object> c7477j, View view) {
        C7603l.m1980e(context, "<this>");
        C7603l.m1980e(fragment, "fragment");
        C1485p.f6875a.m21660b(context, fragment, i, c7477j, view);
    }

    /* renamed from: n */
    public static /* synthetic */ void m7632n(Context context, Fragment fragment, int i, C7477j c7477j, View view, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            c7477j = null;
        }
        if ((i2 & 8) != 0) {
            view = null;
        }
        m7633m(context, fragment, i, c7477j, view);
    }
}
