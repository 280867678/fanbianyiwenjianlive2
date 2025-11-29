package org.xutils.http.request;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.app.RequestTracker;

/* loaded from: classes.dex */
public final class UriRequestFactory {

    /* renamed from: a */
    private static Class<? extends RequestTracker> f67004a;

    /* renamed from: b */
    private static final HashMap<String, Class<? extends UriRequest>> f67005b = new HashMap<>();

    private UriRequestFactory() {
    }

    public static UriRequest getUriRequest(RequestParams requestParams, Type type) throws Throwable {
        String str;
        String uri = requestParams.getUri();
        int indexOf = uri.indexOf(C16737c.f52579I);
        if (indexOf > 0) {
            str = uri.substring(0, indexOf);
        } else {
            str = uri.startsWith("/") ? "file" : null;
        }
        if (!TextUtils.isEmpty(str)) {
            Class<? extends UriRequest> cls = f67005b.get(str);
            if (cls != null) {
                return cls.getConstructor(RequestParams.class, Class.class).newInstance(requestParams, type);
            }
            if (str.startsWith("http")) {
                return new HttpRequest(requestParams, type);
            }
            if (str.equals("assets")) {
                return new AssetsRequest(requestParams, type);
            }
            if (str.equals("file")) {
                return new LocalFileRequest(requestParams, type);
            }
            throw new IllegalArgumentException("The url not be support: " + uri);
        }
        throw new IllegalArgumentException("The url not be support: " + uri);
    }

    public static void registerDefaultTrackerClass(Class<? extends RequestTracker> cls) {
        f67004a = cls;
    }

    public static RequestTracker getDefaultTracker() {
        try {
            if (f67004a == null) {
                return null;
            }
            return f67004a.newInstance();
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
            return null;
        }
    }

    public static void registerRequestClass(String str, Class<? extends UriRequest> cls) {
        f67005b.put(str, cls);
    }
}
