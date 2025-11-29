package com.gg.ssp.net.x.d.f;

import android.text.TextUtils;
import com.facebook.common.util.UriUtil;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.d.b.h;
import com.gg.ssp.net.x.d.m;
import com.microsoft.appcenter.Constants;
import java.lang.reflect.Type;
import java.util.HashMap;

/* compiled from: UriRequestFactory */
public final class g {
    private static Class<? extends h> a;
    private static final HashMap<String, Class<? extends e>> b = new HashMap<>();

    public static e a(m mVar, Type type) {
        String str;
        String h = mVar.h();
        int indexOf = h.indexOf(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
        if (h.startsWith("/")) {
            str = "file";
        } else {
            str = indexOf > 0 ? h.substring(0, indexOf) : null;
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            Class<? extends e> cls = b.get(lowerCase);
            if (cls != null) {
                return (e) cls.getConstructor(m.class, Type.class).newInstance(mVar, type);
            } else if (lowerCase.startsWith("http")) {
                return new b(mVar, type);
            } else {
                if (lowerCase.equals("assets")) {
                    return new a(mVar, type);
                }
                if (lowerCase.equals("file")) {
                    return new c(mVar, type);
                }
                if (lowerCase.equals(UriUtil.LOCAL_RESOURCE_SCHEME)) {
                    return new d(mVar, type);
                }
                throw new IllegalArgumentException("The url not be support: " + h);
            }
        } else {
            throw new IllegalArgumentException("The url not be support: " + h);
        }
    }

    public static h a() {
        try {
            if (a == null) {
                return null;
            }
            return (h) a.newInstance();
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return null;
        }
    }
}
