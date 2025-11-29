package com.slzhibo.library.utils.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.utils.router.callbacks.InterceptorCallback;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Router {
    private static final Router _router = new Router();
    private final Map<String, RouterParams> _cachedRoutes = new HashMap();
    private Context _context;
    private String _rootUrl = null;
    private final Map<String, RouterOptions> _routes = new HashMap();
    private IInterceptor iInterceptor;

    public static class ContextNotProvided extends RuntimeException {
        private static final long serialVersionUID = -1381427067387547157L;

        public ContextNotProvided(String str) {
            super(str);
        }
    }

    public class RouteContext {
        Context _context;
        Bundle _extras;
        Map<String, String> _params;

        public RouteContext(Map<String, String> map, Bundle bundle, Context context) {
            this._params = map;
            this._extras = bundle;
            this._context = context;
        }

        public Map<String, String> getParams() {
            return this._params;
        }

        public Bundle getExtras() {
            return this._extras;
        }

        public Context getContext() {
            return this._context;
        }
    }

    public static class RouteNotFoundException extends RuntimeException {
        private static final long serialVersionUID = -2278644339983544651L;

        public RouteNotFoundException(String str) {
            super(str);
        }
    }

    public static abstract class RouterCallback {
        public abstract void run(RouteContext routeContext);
    }

    public static class RouterOptions {
        RouterCallback _callback;
        Map<String, String> _defaultParams;
        Class<? extends Activity> _klass;

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RouterOptions{_klass=");
            stringBuilder.append(this._klass);
            stringBuilder.append(", _callback=");
            stringBuilder.append(this._callback);
            stringBuilder.append(", _defaultParams=");
            stringBuilder.append(this._defaultParams);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }

        public RouterOptions(Class<? extends Activity> cls) {
            setOpenClass(cls);
        }

        public RouterOptions(Map<String, String> map) {
            setDefaultParams(map);
        }

        public RouterOptions(Map<String, String> map, Class<? extends Activity> cls) {
            setDefaultParams(map);
            setOpenClass(cls);
        }

        public void setOpenClass(Class<? extends Activity> cls) {
            this._klass = cls;
        }

        public Class<? extends Activity> getOpenClass() {
            return this._klass;
        }

        public RouterCallback getCallback() {
            return this._callback;
        }

        public void setCallback(RouterCallback routerCallback) {
            this._callback = routerCallback;
        }

        public void setDefaultParams(Map<String, String> map) {
            this._defaultParams = map;
        }

        public Map<String, String> getDefaultParams() {
            return this._defaultParams;
        }
    }

    private static class RouterParams {
        public Map<String, String> openParams;
        public RouterOptions routerOptions;

        private RouterParams() {
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RouterParams{routerOptions=");
            stringBuilder.append(this.routerOptions);
            stringBuilder.append(", openParams=");
            stringBuilder.append(this.openParams);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static Router sharedRouter() {
        return _router;
    }

    private Router() {
    }

    private Router(Context context) {
        setContext(context);
    }

    public void setContext(Context context) {
        this._context = context;
    }

    public IInterceptor getInterceptor() {
        return this.iInterceptor;
    }

    public void setInterceptor(IInterceptor iInterceptor) {
        this.iInterceptor = iInterceptor;
    }

    public Context getContext() {
        return this._context;
    }

    public void map(String str, RouterCallback routerCallback) {
        RouterOptions routerOptions = new RouterOptions();
        routerOptions.setCallback(routerCallback);
        map(str, null, routerOptions);
    }

    public void map(String str, Class<? extends Activity> cls) {
        map(str, cls, null);
    }

    public void map(String str, Class<? extends Activity> cls, RouterOptions routerOptions) {
        if (routerOptions == null) {
            routerOptions = new RouterOptions();
        }
        routerOptions.setOpenClass(cls);
        this._routes.put(str, routerOptions);
        str = new StringBuilder();
        str.append("_routes = ");
        str.append(this._routes);
        Log.i("meme", str.toString());
    }

    public void setRootUrl(String str) {
        this._rootUrl = str;
    }

    public String getRootUrl() {
        return this._rootUrl;
    }

    public void openExternal(String str) {
        openExternal(str, this._context);
    }

    public void openExternal(String str, Context context) {
        openExternal(str, null, context);
    }

    public void openExternal(String str, Bundle bundle) {
        openExternal(str, bundle, this._context);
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
        bundle = new StringBuilder();
        bundle.append("You need to supply a context for Router ");
        bundle.append(toString());
        throw new ContextNotProvided(bundle.toString());
    }

    public void open(String str) {
        open(str, this._context);
    }

    public void open(String str, Bundle bundle) {
        open(str, bundle, this._context);
    }

    public void open(String str, Context context) {
        open(str, null, context);
    }

    public void open(String str, Bundle bundle, final Context context) {
        if (context != null) {
            RouterParams paramsForUrl = paramsForUrl(str);
            if (paramsForUrl != null) {
                RouterOptions routerOptions = paramsForUrl.routerOptions;
                if (routerOptions.getCallback() != null) {
                    routerOptions.getCallback().run(new RouteContext(paramsForUrl.openParams, bundle, context));
                    return;
                }
                Intent intentFor = intentFor(context, paramsForUrl);
                if (intentFor != null) {
                    if (bundle != null) {
                        intentFor.putExtras(bundle);
                    }
                    bundle = this.iInterceptor;
                    if (bundle != null) {
                        bundle.process(str, intentFor, context, new InterceptorCallback() {
                            public void onInterrupt(Throwable th) {
                            }

                            public void onContinue(Intent intent) {
                                context.startActivity(intent);
                            }
                        });
                    } else {
                        context.startActivity(intentFor);
                    }
                    return;
                }
                return;
            }
            return;
        }
        bundle = new StringBuilder();
        bundle.append("You need to supply a context for Router ");
        bundle.append(toString());
        throw new ContextNotProvided(bundle.toString());
    }

    private void addFlagsToIntent(Intent intent, Context context) {
        if (context == this._context) {
            intent.addFlags(268435456);
        }
    }

    public Intent intentFor(String str) {
        return intentFor(paramsForUrl(str));
    }

    private Intent intentFor(RouterParams routerParams) {
        if (routerParams == null) {
            return null;
        }
        RouterOptions routerOptions = routerParams.routerOptions;
        Intent intent = new Intent();
        if (routerOptions.getDefaultParams() != null) {
            for (Entry entry : routerOptions.getDefaultParams().entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Entry entry2 : routerParams.openParams.entrySet()) {
            intent.putExtra((String) entry2.getKey(), (String) entry2.getValue());
        }
        return intent;
    }

    public boolean isCallbackUrl(String str) {
        str = paramsForUrl(str);
        boolean z = false;
        if (str == null) {
            return false;
        }
        if (str.routerOptions.getCallback() != null) {
            z = true;
        }
        return z;
    }

    public Intent intentFor(Context context, String str) {
        return intentFor(context, paramsForUrl(str));
    }

    private Intent intentFor(Context context, RouterParams routerParams) {
        if (routerParams == null) {
            return null;
        }
        RouterOptions routerOptions = routerParams.routerOptions;
        if (routerOptions.getCallback() != null) {
            return null;
        }
        routerParams = intentFor(routerParams);
        routerParams.setClass(context, routerOptions.getOpenClass());
        addFlagsToIntent(routerParams, context);
        return routerParams;
    }

    private RouterParams paramsForUrl(String str) {
        String cleanUrl = cleanUrl(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("http://tempuri.org/");
        stringBuilder.append(cleanUrl);
        String substring = URI.create(stringBuilder.toString()).getPath().substring(1);
        if (this._cachedRoutes.get(cleanUrl) != null) {
            return (RouterParams) this._cachedRoutes.get(cleanUrl);
        }
        RouterParams routerParams;
        String str2 = "/";
        String[] split = substring.split(str2);
        for (String str3 : split) {
        }
        for (Entry entry : this._routes.entrySet()) {
            String cleanUrl2 = cleanUrl((String) entry.getKey());
            RouterOptions routerOptions = (RouterOptions) entry.getValue();
            String[] split2 = cleanUrl2.split(str2);
            for (String str4 : split2) {
            }
            if (split2.length == split.length) {
                Map urlToParamsMap = urlToParamsMap(split, split2);
                if (urlToParamsMap != null) {
                    routerParams = new RouterParams();
                    routerParams.openParams = urlToParamsMap;
                    routerParams.routerOptions = routerOptions;
                    break;
                }
            }
        }
        routerParams = null;
        if (routerParams == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("No route found for url ");
            stringBuilder2.append(str);
            ToastUtils.showShort(stringBuilder2.toString());
            return null;
        }
        this._cachedRoutes.put(cleanUrl, routerParams);
        return routerParams;
    }

    private Map<String, String> urlToParamsMap(String[] strArr, String[] strArr2) {
        Map<String, String> hashMap = new HashMap();
        for (int i = 0; i < strArr2.length; i++) {
            String str = strArr2[i];
            Object obj = strArr[i];
            if (str.charAt(0) == ':') {
                hashMap.put(str.substring(1), obj);
            } else if (!str.equals(obj)) {
                return null;
            }
        }
        return hashMap;
    }

    private String cleanUrl(String str) {
        return str.startsWith("/") ? str.substring(1) : str;
    }
}
