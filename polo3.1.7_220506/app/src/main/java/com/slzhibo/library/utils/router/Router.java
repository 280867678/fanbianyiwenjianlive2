package com.slzhibo.library.utils.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.alibaba.fastjson.asm.Label;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p067e.blankj.utilcode.util.ToastUtils;
import p067e.slzhibo.library.utils.router.IInterceptor;
import p067e.slzhibo.library.utils.router.callbacks.InterceptorCallback;

/* loaded from: classes2.dex */
public class Router {
    public static final Router _router = new Router();
    public Context _context;
    public IInterceptor iInterceptor;
    public final Map<String, C3230d> _routes = new HashMap();
    public String _rootUrl = null;
    public final Map<String, C3231e> _cachedRoutes = new HashMap();

    /* loaded from: classes2.dex */
    public static class ContextNotProvided extends RuntimeException {
        public static final long serialVersionUID = -1381427067387547157L;

        public ContextNotProvided(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public static class RouteNotFoundException extends RuntimeException {
        public static final long serialVersionUID = -2278644339983544651L;

        public RouteNotFoundException(String str) {
            super(str);
        }
    }

    /* renamed from: com.slzhibo.library.utils.router.Router$a */
    /* loaded from: classes2.dex */
    public class C3227a implements InterceptorCallback {
        public C3227a(Router router, Context context) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.router.Router$b */
    /* loaded from: classes2.dex */
    public class C3228b {
        public C3228b(Router router, Map<String, String> map, Bundle bundle, Context context) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.router.Router$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3229c {
        /* renamed from: a */
        public abstract void m13093a(C3228b bVar);
    }

    /* renamed from: com.slzhibo.library.utils.router.Router$d */
    /* loaded from: classes2.dex */
    public static class C3230d {

        /* renamed from: a */
        public Class<? extends Activity> f9778a;

        /* renamed from: b */
        public AbstractC3229c f9779b;

        /* renamed from: c */
        public Map<String, String> f9780c;

        /* renamed from: a */
        public void m13090a(Class<? extends Activity> cls) {
            this.f9778a = cls;
        }

        /* renamed from: b */
        public Map<String, String> m13089b() {
            return this.f9780c;
        }

        /* renamed from: c */
        public Class<? extends Activity> m13088c() {
            return this.f9778a;
        }

        public String toString() {
            return "RouterOptions{_klass=" + this.f9778a + ", _callback=" + this.f9779b + ", _defaultParams=" + this.f9780c + '}';
        }

        /* renamed from: a */
        public AbstractC3229c m13092a() {
            return this.f9779b;
        }

        /* renamed from: a */
        public void m13091a(AbstractC3229c cVar) {
            this.f9779b = cVar;
        }
    }

    /* renamed from: com.slzhibo.library.utils.router.Router$e */
    /* loaded from: classes2.dex */
    public static class C3231e {

        /* renamed from: a */
        public C3230d f9781a;

        /* renamed from: b */
        public Map<String, String> f9782b;

        public C3231e() {
        }

        public String toString() {
            return "RouterParams{routerOptions=" + this.f9781a + ", openParams=" + this.f9782b + '}';
        }

        public /* synthetic */ C3231e(C3227a aVar) {
            this();
        }
    }

    public Router() {
    }

    private void addFlagsToIntent(Intent intent, Context context) {
        if (context == this._context) {
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        }
    }

    private String cleanUrl(String str) {
        return str.startsWith("/") ? str.substring(1, str.length()) : str;
    }

    private C3231e paramsForUrl(String str) {
        C3231e eVar;
        Map<String, String> urlToParamsMap;
        String cleanUrl = cleanUrl(str);
        String substring = URI.create("http://tempuri.org/" + cleanUrl).getPath().substring(1);
        if (this._cachedRoutes.get(cleanUrl) != null) {
            return this._cachedRoutes.get(cleanUrl);
        }
        String[] split = substring.split("/");
        for (String str2 : split) {
        }
        Iterator<Map.Entry<String, C3230d>> it = this._routes.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                eVar = null;
                break;
            }
            Map.Entry<String, C3230d> next = it.next();
            String cleanUrl2 = cleanUrl(next.getKey());
            C3230d value = next.getValue();
            String[] split2 = cleanUrl2.split("/");
            for (String str3 : split2) {
            }
            if (split2.length == split.length && (urlToParamsMap = urlToParamsMap(split, split2)) != null) {
                eVar = new C3231e(null);
                eVar.f9782b = urlToParamsMap;
                eVar.f9781a = value;
                break;
            }
        }
        if (eVar == null) {
            ToastUtils.m10208a("No route found for url " + str);
            return null;
        }
        this._cachedRoutes.put(cleanUrl, eVar);
        return eVar;
    }

    public static Router sharedRouter() {
        return _router;
    }

    private Map<String, String> urlToParamsMap(String[] strArr, String[] strArr2) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < strArr2.length; i++) {
            String str = strArr2[i];
            String str2 = strArr[i];
            if (str.charAt(0) == ':') {
                hashMap.put(str.substring(1, str.length()), str2);
            } else if (!str.equals(str2)) {
                return null;
            }
        }
        return hashMap;
    }

    public Context getContext() {
        return this._context;
    }

    public IInterceptor getInterceptor() {
        return this.iInterceptor;
    }

    public String getRootUrl() {
        return this._rootUrl;
    }

    public Intent intentFor(String str) {
        return intentFor(paramsForUrl(str));
    }

    public boolean isCallbackUrl(String str) {
        C3231e paramsForUrl = paramsForUrl(str);
        return (paramsForUrl == null || paramsForUrl.f9781a.m13092a() == null) ? false : true;
    }

    public void map(String str, AbstractC3229c cVar) {
        C3230d dVar = new C3230d();
        dVar.m13091a(cVar);
        map(str, null, dVar);
    }

    public void open(String str) {
        open(str, this._context);
    }

    public void openExternal(String str) {
        openExternal(str, this._context);
    }

    public void setContext(Context context) {
        this._context = context;
    }

    public void setInterceptor(IInterceptor aVar) {
        this.iInterceptor = aVar;
    }

    public void setRootUrl(String str) {
        this._rootUrl = str;
    }

    public void open(String str, Bundle bundle) {
        open(str, bundle, this._context);
    }

    public void openExternal(String str, Context context) {
        openExternal(str, null, context);
    }

    private Intent intentFor(C3231e eVar) {
        if (eVar == null) {
            return null;
        }
        C3230d dVar = eVar.f9781a;
        Intent intent = new Intent();
        if (dVar.m13089b() != null) {
            for (Map.Entry<String, String> entry : dVar.m13089b().entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : eVar.f9782b.entrySet()) {
            intent.putExtra(entry2.getKey(), entry2.getValue());
        }
        return intent;
    }

    public void open(String str, Context context) {
        open(str, null, context);
    }

    public void openExternal(String str, Bundle bundle) {
        openExternal(str, bundle, this._context);
    }

    public void map(String str, Class<? extends Activity> cls) {
        map(str, cls, null);
    }

    public void open(String str, Bundle bundle, Context context) {
        if (context != null) {
            C3231e paramsForUrl = paramsForUrl(str);
            if (paramsForUrl != null) {
                C3230d dVar = paramsForUrl.f9781a;
                if (dVar.m13092a() != null) {
                    dVar.m13092a().m13093a(new C3228b(this, paramsForUrl.f9782b, bundle, context));
                    return;
                }
                Intent intentFor = intentFor(context, paramsForUrl);
                if (intentFor != null) {
                    if (bundle != null) {
                        intentFor.putExtras(bundle);
                    }
                    IInterceptor aVar = this.iInterceptor;
                    if (aVar != null) {
                        aVar.m1184a(str, intentFor, context, new C3227a(this, context));
                    } else {
                        context.startActivity(intentFor);
                    }
                }
            }
        } else {
            throw new ContextNotProvided("You need to supply a context for Router " + toString());
        }
    }

    public void openExternal(String str, Bundle bundle, Context context) {
        if (context != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            addFlagsToIntent(intent, context);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            context.startActivity(intent);
            return;
        }
        throw new ContextNotProvided("You need to supply a context for Router " + toString());
    }

    public Router(Context context) {
        setContext(context);
    }

    public void map(String str, Class<? extends Activity> cls, C3230d dVar) {
        if (dVar == null) {
            dVar = new C3230d();
        }
        dVar.m13090a(cls);
        this._routes.put(str, dVar);
        Log.i("meme", "_routes = " + this._routes);
    }

    public Intent intentFor(Context context, String str) {
        return intentFor(context, paramsForUrl(str));
    }

    private Intent intentFor(Context context, C3231e eVar) {
        if (eVar == null) {
            return null;
        }
        C3230d dVar = eVar.f9781a;
        if (dVar.m13092a() != null) {
            return null;
        }
        Intent intentFor = intentFor(eVar);
        intentFor.setClass(context, dVar.m13088c());
        addFlagsToIntent(intentFor, context);
        return intentFor;
    }
}
