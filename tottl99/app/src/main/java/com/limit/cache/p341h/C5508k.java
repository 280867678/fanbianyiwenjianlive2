package com.limit.cache.p341h;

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
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Auth;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.p337d.C5354k;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6520d;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import p063c.p089d.p090a.p093l.C1443h;
import p063c.p089d.p090a.p093l.C1448l;
import p063c.p089d.p090a.p093l.C1451o;
import p063c.p089d.p090a.p093l.C1454q;
import p423f.C7108j;
import p423f.C7118r;
import p423f.p426c0.C7079d;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.k */
/* loaded from: classes.dex */
public final class C5508k {
    /* renamed from: a */
    public static final ViewPager.AbstractC0811j m24451a(ViewPager viewPager, AbstractC7209l<? super C5497b0, C7118r> abstractC7209l) {
        C7234l.m30617e(viewPager, "<this>");
        C7234l.m30617e(abstractC7209l, "init");
        C5497b0 c5497b0 = new C5497b0();
        abstractC7209l.mo21298a(c5497b0);
        viewPager.mo4866c(c5497b0);
        return c5497b0;
    }

    /* renamed from: b */
    public static final TextWatcher m24452b(EditText editText, AbstractC7209l<? super C5528z, C7118r> abstractC7209l) {
        C7234l.m30617e(editText, "<this>");
        C7234l.m30617e(abstractC7209l, "init");
        C5528z c5528z = new C5528z();
        abstractC7209l.mo21298a(c5528z);
        editText.addTextChangedListener(c5528z);
        return c5528z;
    }

    /* renamed from: c */
    public static final String m24453c(String str) {
        C7234l.m30617e(str, "param");
        byte[] decode = Base64.decode(str, 0);
        C7234l.m30616d(decode, "decode(param, Base64.DEFAULT)");
        return new String(decode, C7079d.f26255a);
    }

    /* renamed from: d */
    public static final String m24454d(String str) {
        C7234l.m30617e(str, "param");
        Charset charset = C7079d.f26255a;
        byte[] bytes = str.getBytes(charset);
        C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] encode = Base64.encode(bytes, 0);
        C7234l.m30616d(encode, "encode(param.toByteArray(), Base64.DEFAULT)");
        return new String(encode, charset);
    }

    /* renamed from: e */
    public static final String m24455e(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        C7234l.m30617e(str, "content");
        return "<b><tt>" + str + "</tt></b>";
    }

    /* renamed from: f */
    public static final int m24456f(Context context, int i) {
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
    public static final Map<String, String> m24457g() {
        HashMap hashMap = new HashMap();
        Auth mo12199b = ApplicationC5319b.f20658h.mo12199b();
        String str = "";
        String user_id = mo12199b == null ? str : mo12199b.getUser_id();
        if (mo12199b != null) {
            str = mo12199b.getToken();
        }
        C7234l.m30616d(user_id, "userId");
        hashMap.put("userid", user_id);
        C7234l.m30616d(str, "token");
        hashMap.put("token", str);
        hashMap.put("deviceid", C1448l.m7389a());
        String mo12200c = ApplicationC5319b.f20658h.mo12200c();
        C7234l.m30616d(mo12200c, "appContext.channel");
        hashMap.put("channelid", mo12200c);
        hashMap.put("Referer", String.valueOf(C5354k.m23868h()));
        hashMap.put(C6448am.f24006ai, "A");
        hashMap.put("app_version", C1443h.m7366f(ApplicationC5319b.f20658h));
        hashMap.put("allowCrossProtocolRedirects", "true");
        String m24508e = C5525x.m24508e(C5525x.m24512k());
        C7234l.m30616d(m24508e, "en(SpLogUtils.getSignTime())");
        int length = m24508e.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C7234l.m30619g(m24508e.charAt(!z ? i : length), 32) <= 0;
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
        hashMap.put("x-request-data", m24508e.subSequence(i, length + 1).toString());
        return hashMap;
    }

    /* renamed from: h */
    public static final String m24458h(String str) {
        C7234l.m30617e(str, "time");
        String m7389a = C1448l.m7389a();
        String m7408d = C1454q.m7408d("uAP5v&Q$Ut&5%9fPMoNtbVo2v" + m7389a + str);
        C7234l.m30616d(m7408d, "encrypt32(key + deviceId + time)");
        return m7408d;
    }

    /* renamed from: i */
    public static final String m24459i() {
        return String.valueOf(System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX));
    }

    /* renamed from: j */
    public static final Drawable m24460j(Context context, int i, int i2) {
        C7234l.m30617e(context, C6520d.f24300R);
        Drawable m2468d = C0453b.m2468d(context, i);
        C7234l.m30615c(m2468d);
        C7234l.m30616d(m2468d, "getDrawable(context, drawableRes)!!");
        return m24461k(m2468d, C0453b.m2466b(context, i2));
    }

    /* renamed from: k */
    public static final Drawable m24461k(Drawable drawable, int i) {
        C7234l.m30617e(drawable, "drawable");
        Drawable m2578r = C0474a.m2578r(drawable.mutate());
        C0474a.m2575o(m2578r, ColorStateList.valueOf(i));
        C7234l.m30616d(m2578r, "wrappedDrawable");
        return m2578r;
    }

    /* renamed from: l */
    public static final Spanned m24462l(String str) {
        Spanned fromHtml;
        String str2;
        C7234l.m30617e(str, "<this>");
        if (Build.VERSION.SDK_INT >= 24) {
            fromHtml = Html.fromHtml(str, 63);
            str2 = "{\n        Html.fromHtml(this, Html.FROM_HTML_MODE_COMPACT)\n    }";
        } else {
            fromHtml = Html.fromHtml(str);
            str2 = "{\n        Html.fromHtml(this)\n    }";
        }
        C7234l.m30616d(fromHtml, str2);
        return fromHtml;
    }

    /* renamed from: m */
    public static final void m24463m(Context context, Fragment fragment, int i, C7108j<String, ? extends Object> c7108j, View view) {
        C7234l.m30617e(context, "<this>");
        C7234l.m30617e(fragment, "fragment");
        C1451o.f6862a.mo6775b(context, fragment, i, c7108j, view);
    }

    /* renamed from: n */
    public static /* synthetic */ void m24464n(Context context, Fragment fragment, int i, C7108j c7108j, View view, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            c7108j = null;
        }
        if ((i2 & 8) != 0) {
            view = null;
        }
        m24463m(context, fragment, i, c7108j, view);
    }
}
