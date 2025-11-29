package com.limit.cache.p340h;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.p336d.C5379k;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6547d;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import p063c.p089d.p090a.p093l.C1461h;
import p063c.p089d.p090a.p093l.C1466l;
import p063c.p089d.p090a.p093l.C1469o;
import p063c.p089d.p090a.p093l.C1472q;
import p421f.C7135j;
import p421f.C7145r;
import p421f.p424c0.C7106d;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.k */
/* loaded from: classes.dex */
public final class C5534k {
    /* renamed from: a */
    public static final ViewPager.AbstractC0828j m6990a(ViewPager viewPager, AbstractC7236l<? super C5523b0, C7145r> abstractC7236l) {
        C7261l.m1863e(viewPager, "<this>");
        C7261l.m1863e(abstractC7236l, "init");
        C5523b0 c5523b0 = new C5523b0();
        abstractC7236l.mo336a(c5523b0);
        viewPager.m22871c(c5523b0);
        return c5523b0;
    }

    /* renamed from: b */
    public static final TextWatcher m6989b(EditText editText, AbstractC7236l<? super C5554z, C7145r> abstractC7236l) {
        C7261l.m1863e(editText, "<this>");
        C7261l.m1863e(abstractC7236l, "init");
        C5554z c5554z = new C5554z();
        abstractC7236l.mo336a(c5554z);
        editText.addTextChangedListener(c5554z);
        return c5554z;
    }

    /* renamed from: c */
    public static final String m6988c(String str) {
        C7261l.m1863e(str, "param");
        byte[] decode = Base64.decode(str, 0);
        C7261l.m1864d(decode, "decode(param, Base64.DEFAULT)");
        return new String(decode, C7106d.f29104a);
    }

    /* renamed from: d */
    public static final String m6987d(String str) {
        C7261l.m1863e(str, "param");
        Charset charset = C7106d.f29104a;
        byte[] bytes = str.getBytes(charset);
        C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] encode = Base64.encode(bytes, 0);
        C7261l.m1864d(encode, "encode(param.toByteArray(), Base64.DEFAULT)");
        return new String(encode, charset);
    }

    /* renamed from: e */
    public static final String m6986e(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        C7261l.m1863e(str, "content");
        return "<b><tt>" + str + "</tt></b>";
    }

    /* renamed from: f */
    public static final int m6985f(Context context, int i) {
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
    public static final Map<String, String> m6984g() {
        HashMap hashMap = new HashMap();
        Auth m14607b = ApplicationC5344b.f22811h.m14607b();
        String str = "";
        String user_id = m14607b == null ? str : m14607b.getUser_id();
        if (m14607b != null) {
            str = m14607b.getToken();
        }
        C7261l.m1864d(user_id, "userId");
        hashMap.put("userid", user_id);
        C7261l.m1864d(str, "token");
        hashMap.put("token", str);
        hashMap.put("deviceid", C1466l.m20651a());
        String m14606c = ApplicationC5344b.f22811h.m14606c();
        C7261l.m1864d(m14606c, "appContext.channel");
        hashMap.put("channelid", m14606c);
        hashMap.put("Referer", String.valueOf(C5379k.m7462h()));
        hashMap.put(C6475am.f26167ai, "A");
        hashMap.put("app_version", C1461h.m20674f(ApplicationC5344b.f22811h));
        hashMap.put("allowCrossProtocolRedirects", "true");
        String m6934e = C5551x.m6934e(C5551x.m6928k());
        C7261l.m1864d(m6934e, "en(SpLogUtils.getSignTime())");
        int length = m6934e.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C7261l.m1861g(m6934e.charAt(!z ? i : length), 32) <= 0;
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
        hashMap.put("x-request-data", m6934e.subSequence(i, length + 1).toString());
        return hashMap;
    }

    /* renamed from: h */
    public static final String m6983h(String str) {
        C7261l.m1863e(str, "time");
        String m20651a = C1466l.m20651a();
        String m20637d = C1472q.m20637d("uAP5v&Q$Ut&5%9fPMoNtbVo2v" + m20651a + str);
        C7261l.m1864d(m20637d, "encrypt32(key + deviceId + time)");
        return m20637d;
    }

    /* renamed from: i */
    public static final String m6982i() {
        return String.valueOf(System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX));
    }

    /* renamed from: j */
    public static final Drawable m6981j(Context context, int i, int i2) {
        C7261l.m1863e(context, C6547d.f26461R);
        Drawable m24645d = C0464b.m24645d(context, i);
        C7261l.m1865c(m24645d);
        C7261l.m1864d(m24645d, "getDrawable(context, drawableRes)!!");
        return m6980k(m24645d, C0464b.m24647b(context, i2));
    }

    /* renamed from: k */
    public static final Drawable m6980k(Drawable drawable, int i) {
        C7261l.m1863e(drawable, "drawable");
        Drawable m24537r = C0485a.m24537r(drawable.mutate());
        C0485a.m24540o(m24537r, ColorStateList.valueOf(i));
        C7261l.m1864d(m24537r, "wrappedDrawable");
        return m24537r;
    }

    /* renamed from: l */
    public static final Spanned m6979l(String str) {
        Spanned fromHtml;
        String str2;
        C7261l.m1863e(str, "<this>");
        if (Build.VERSION.SDK_INT >= 24) {
            fromHtml = Html.fromHtml(str, 63);
            str2 = "{\n        Html.fromHtml(this, Html.FROM_HTML_MODE_COMPACT)\n    }";
        } else {
            fromHtml = Html.fromHtml(str);
            str2 = "{\n        Html.fromHtml(this)\n    }";
        }
        C7261l.m1864d(fromHtml, str2);
        return fromHtml;
    }

    /* renamed from: m */
    public static final void m6978m(Context context, Fragment fragment, int i, C7135j<String, ? extends Object> c7135j, View view) {
        C7261l.m1863e(context, "<this>");
        C7261l.m1863e(fragment, "fragment");
        C1469o.f6868a.m20646b(context, fragment, i, c7135j, view);
    }

    /* renamed from: n */
    public static /* synthetic */ void m6977n(Context context, Fragment fragment, int i, C7135j c7135j, View view, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            c7135j = null;
        }
        if ((i2 & 8) != 0) {
            view = null;
        }
        m6978m(context, fragment, i, c7135j, view);
    }
}
