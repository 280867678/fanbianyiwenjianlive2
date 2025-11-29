package com.kwad.sdk.core.network;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;
import java.net.URLEncoder;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static String f3349a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f3350b = "";

    public static String a() {
        if (!TextUtils.isEmpty(f3349a)) {
            return f3349a;
        }
        String property = System.getProperty("http.agent");
        f3349a = property;
        if (TextUtils.isEmpty(property)) {
            return f3349a;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = f3349a.length();
        for (int i = 0; i < length; i++) {
            char charAt = f3349a.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                stringBuffer.append(charAt);
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        f3349a = stringBuffer2;
        return stringBuffer2;
    }

    public static String b() {
        return a() + "-ksad-android-3.3.24";
    }

    public static String c() {
        return ((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).h();
    }

    public static String d() {
        String e;
        if (!TextUtils.isEmpty(f3350b)) {
            return f3350b;
        }
        Context a2 = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a();
        if (a2 == null) {
            return "";
        }
        try {
            e = as.e(a2);
            f3350b = e;
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(e)) {
            return f3350b;
        }
        f3350b = Build.VERSION.SDK_INT >= 17 ? WebSettings.getDefaultUserAgent(a2) : System.getProperty("http.agent");
        String encode = URLEncoder.encode(f3350b, "UTF-8");
        f3350b = encode;
        as.l(a2, encode);
        return f3350b;
    }
}
