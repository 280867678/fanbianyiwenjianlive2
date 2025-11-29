package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.KsAdSdkDynamicApi;
import com.kwad.sdk.api.loader.l;
import com.kwad.sdk.api.proxy.IComponentProxy;
import com.umeng.analytics.pro.am;
import java.io.File;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class Loader {

    /* renamed from: a */
    static final /* synthetic */ boolean f3047a = true;

    /* renamed from: b */
    private volatile Context f3048b;
    private IKsAdSDK c;
    private k d;
    private AtomicBoolean e;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private static final Loader f3049a = new Loader((byte) 0);
    }

    private Loader() {
        this.c = null;
        this.d = null;
        this.e = new AtomicBoolean(false);
    }

    /* synthetic */ Loader(byte b2) {
        this();
    }

    public static synchronized IKsAdSDK a(ClassLoader classLoader) {
        IKsAdSDK iKsAdSDK;
        synchronized (Loader.class) {
            try {
                KsAdSdkDynamicApi ksAdSdkDynamicApi = (KsAdSdkDynamicApi) IKsAdSDK.class.getAnnotation(KsAdSdkDynamicApi.class);
                if (!f3047a && ksAdSdkDynamicApi == null) {
                    throw new AssertionError();
                }
                Object invoke = Class.forName(ksAdSdkDynamicApi.value(), true, classLoader).getDeclaredMethod("get", new Class[0]).invoke(null, new Object[0]);
                if (invoke == null) {
                    throw new RuntimeException("Can not get sdk form ".concat(String.valueOf(classLoader)));
                }
                iKsAdSDK = (IKsAdSDK) invoke;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return iKsAdSDK;
    }

    public static String a(Context context) {
        return g.a(context, g.f3072b);
    }

    public static Loader get() {
        return a.f3049a;
    }

    public void checkAutoRevert() {
        k kVar;
        int intValue;
        if (this.f3048b == null || (kVar = this.d) == null) {
            return;
        }
        try {
            IKsAdSDK iKsAdSDK = kVar.c;
            Object dM = iKsAdSDK.dM("autoRT", new Object[0]);
            if (!(dM instanceof Integer) || (intValue = ((Integer) dM).intValue()) <= 0) {
                return;
            }
            d a2 = d.a(this.f3048b);
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != a2) {
                a2.c = defaultUncaughtExceptionHandler;
            }
            Thread.setDefaultUncaughtExceptionHandler(d.a(this.f3048b));
            d a3 = d.a(this.f3048b);
            a3.f = System.currentTimeMillis();
            a3.d = intValue;
            if (a3.f3064a) {
                Log.d("test.chen", "startCheck:");
            }
            d.a(this.f3048b).f3065b = iKsAdSDK;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void checkUpdate(IKsAdSDK iKsAdSDK) {
        Context context = this.f3048b;
        if (Math.abs(System.currentTimeMillis() - r.c(context, "lastUpdateTime")) >= r.c(context, am.aU) * 1000) {
            String str = "https://open.e.kuaishou.com/rest/e/v3/open/sdk2";
            Object dM = iKsAdSDK.dM("TRANSFORM_API_HOST", str);
            if (dM != null) {
                str = dM.toString();
            }
            Context context2 = get().getContext();
            new l.e(new l.g(new l.d(new l.h(new l.b(str, iKsAdSDK), context2), context2), context2), context2).a(new l.c<Boolean>() { // from class: com.kwad.sdk.api.loader.s.1
                @Override // com.kwad.sdk.api.loader.l.c
                public final /* synthetic */ void a(Boolean bool) {
                    Log.d("Updater", "checkAndUpdate result: ".concat(String.valueOf(bool)));
                }
            });
        }
    }

    public Context getContext() {
        return this.f3048b;
    }

    public ClassLoader getExternalClassLoader() {
        k kVar = this.d;
        if (kVar != null) {
            return kVar.f3083b;
        }
        return null;
    }

    public Resources getExternalResource() {
        k kVar = this.d;
        if (kVar != null) {
            return kVar.f3082a;
        }
        return null;
    }

    public IKsAdSDK getKsAdSDKImpl() {
        k kVar = this.d;
        if (kVar != null) {
            IKsAdSDK iKsAdSDK = kVar.c;
            iKsAdSDK.setIsExternal(true);
            return iKsAdSDK;
        }
        if (this.c == null) {
            this.c = a(this.f3048b != null ? this.f3048b.getClassLoader() : getClass().getClassLoader());
        }
        this.c.setIsExternal(false);
        return this.c;
    }

    public ClassLoader getRealClassLoader() {
        k kVar = this.d;
        return kVar != null ? kVar.f3083b : getClass().getClassLoader();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
        if (android.text.TextUtils.isEmpty(r0) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init(final Context context) {
        if (this.e.get()) {
            return;
        }
        boolean z = true;
        this.e.set(true);
        this.f3048b = context.getApplicationContext();
        Context context2 = this.f3048b;
        String a2 = g.a(context2);
        boolean b2 = r.b(context2, g.d);
        if (TextUtils.isEmpty(a2) || !a2.equals(BuildConfig.VERSION_NAME) || b2) {
            String a3 = g.a(context2, g.f3072b);
            g.a(context2, g.f3072b, "");
            g.a(context2, g.f3071a, "");
            r.a(context2, g.d, false);
            try {
                h.a(h.b(context2, a3));
            } catch (Exception unused) {
            }
            g.b(context2, BuildConfig.VERSION_NAME);
        }
        final String a4 = g.a(context, g.f3072b);
        String a5 = g.a(context, g.f3071a);
        if (!TextUtils.isEmpty(a4) || !TextUtils.isEmpty(a5)) {
            if (!TextUtils.isEmpty(a5) && g.a(a5, a4)) {
                g.a(context, g.f3072b, a5);
                if (!TextUtils.isEmpty(a4)) {
                    j.a(new Runnable() { // from class: com.kwad.sdk.api.loader.h.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                File[] listFiles = h.b(context, a4).getParentFile().listFiles();
                                if (listFiles == null || listFiles.length <= 0) {
                                    return;
                                }
                                for (File file : listFiles) {
                                    if (g.a(a4, file.getName().substring(file.getName().indexOf("-") + 1))) {
                                        h.a(file);
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    });
                }
                g.a(context, g.f3071a, "");
                a4 = a5;
            }
        }
        z = false;
        if (z) {
            this.d = k.a(this.f3048b, g.a(context, g.f3072b));
        }
        if (this.d != null) {
            return;
        }
        this.c = a(getClass().getClassLoader());
    }

    public boolean isExternalLoaded() {
        return this.d != null;
    }

    public <T extends IComponentProxy> T newComponentProxy(Context context, Class<?> cls, Object obj) {
        if (!this.e.get()) {
            KsAdSDK.init(context, SdkConfig.create(r.a(context, "sdkconfig")));
        }
        return (T) getKsAdSDKImpl().newComponentProxy(cls, obj);
    }

    public <T extends IComponentProxy> T newComponentProxyNewProcess(Context context, Class<?> cls, Object obj) {
        if (!this.e.get()) {
            KsAdSDK.init(context, SdkConfig.create(r.a(context, "sdkconfig")));
        }
        return (T) getKsAdSDKImpl().newComponentProxy(cls, obj);
    }

    public <T> T newInstance(Class<T> cls) {
        return (T) getKsAdSDKImpl().newInstance(cls);
    }
}
