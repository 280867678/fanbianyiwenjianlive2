package com.kwai.sodler.lib.kwai.b;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.kwai.sodler.lib.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4002a = "com.kwai.sodler.lib.kwai.b.a";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<C0342a> f4003b = new ThreadLocal<>();
    private static final List<String> c = new ArrayList();
    private static Map<Context, Context> d = new WeakHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwai.sodler.lib.kwai.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0342a {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<Context> f4006a;

        /* renamed from: b  reason: collision with root package name */
        private int f4007b;
        private StackTraceElement[] c;
        private int d;
        private long e;

        private C0342a() {
            this.f4006a = new WeakReference<>(null);
            this.f4007b = 0;
            this.c = null;
            this.d = 0;
        }

        /* synthetic */ C0342a(byte b2) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f4006a = new WeakReference<>(null);
            this.f4007b = 0;
            this.c = null;
            this.d = 0;
            this.e = 0L;
        }

        static /* synthetic */ int c(C0342a c0342a) {
            int i = c0342a.f4007b;
            c0342a.f4007b = i + 1;
            return i;
        }

        static /* synthetic */ int g(C0342a c0342a) {
            int i = c0342a.d;
            c0342a.d = i + 1;
            return i;
        }
    }

    public static Context a(Context context, String str) {
        com.kwai.sodler.lib.kwai.a a2 = a(str);
        if (a2 != null && a2.d()) {
            if (context == null) {
                return null;
            }
            if (!(context instanceof b) && !d(context)) {
                Context context2 = d.get(context);
                if (context instanceof ContextThemeWrapper) {
                    if (context2 == null) {
                        context2 = new c((ContextThemeWrapper) context, str);
                        a(context, context2);
                    }
                    return context2;
                } else if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
                    if (context2 == null) {
                        context2 = new d((androidx.appcompat.view.ContextThemeWrapper) context, str);
                        a(context, context2);
                    }
                    return context2;
                } else if (context instanceof ContextWrapper) {
                    if (context2 == null) {
                        context2 = new e(context, str);
                        a(context, context2);
                    }
                    return context2;
                } else {
                    if (context2 == null) {
                        context2 = new e(context, str);
                        a(context, context2);
                    }
                    return context2;
                }
            }
        }
        return context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Resources.Theme a(Resources.Theme theme, Resources.Theme theme2, int i, String str) {
        Resources b2;
        com.kwai.sodler.lib.kwai.a a2 = a(str);
        if (a2 == null || !a2.d() || (b2 = a2.b()) == null) {
            return theme;
        }
        if (theme2 != null) {
            return theme2;
        }
        Resources.Theme newTheme = b2.newTheme();
        newTheme.applyStyle(i, true);
        return newTheme;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Resources a(Resources resources, String str) {
        com.kwai.sodler.lib.kwai.a a2 = a(str);
        if (a2 == null || !a2.d()) {
            StringBuilder sb = new StringBuilder("replaceExternalResources pluginId: ");
            sb.append(str);
            sb.append(" , plugin: ");
            sb.append(a2);
            sb.append(", isLoaded(): false");
            return resources;
        }
        Resources b2 = a2.b();
        StringBuilder sb2 = new StringBuilder("replaceExternalResources pluginId: ");
        sb2.append(str);
        sb2.append(", wrappedResources: ");
        sb2.append(b2);
        return b2 != null ? b2 : resources;
    }

    public static LayoutInflater a(LayoutInflater layoutInflater, String str) {
        com.kwai.sodler.lib.kwai.a a2 = a(str);
        if (a2 == null || !a2.d()) {
            return layoutInflater;
        }
        Context context = layoutInflater.getContext();
        if (context instanceof b) {
            return layoutInflater;
        }
        Context a3 = a(context, str);
        return a3 instanceof b ? layoutInflater.cloneInContext(a3) : layoutInflater;
    }

    private static com.kwai.sodler.lib.kwai.a a(String str) {
        com.kwai.sodler.lib.a.a a2 = i.a().d().a(str);
        if (a2 == null || !a2.d() || !(a2 instanceof com.kwai.sodler.lib.kwai.a)) {
            return null;
        }
        return (com.kwai.sodler.lib.kwai.a) a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ClassLoader a(ClassLoader classLoader, String str) {
        com.kwai.sodler.lib.kwai.kwai.b a2;
        com.kwai.sodler.lib.kwai.a a3 = a(str);
        return (a3 == null || !a3.d() || (a2 = a3.a()) == null) ? classLoader : a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(Object obj, String str, Context context) {
        if (!"layout_inflater".equals(str) || !(obj instanceof LayoutInflater)) {
            return obj;
        }
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        return layoutInflater.getContext() instanceof b ? layoutInflater : layoutInflater.cloneInContext(context);
    }

    private static List<String> a() {
        List<String> list = c;
        if (list.isEmpty()) {
            list.add("com.sensorsdata.analytics.android.sdk");
        }
        return list;
    }

    public static void a(Context context) {
        d.remove(context);
    }

    private static void a(final Context context, Context context2) {
        final Application c2;
        d.put(context, context2);
        if (!(context instanceof Activity) || (c2 = c(context)) == null) {
            return;
        }
        c2.registerActivityLifecycleCallbacks(new com.kwad.sdk.core.kwai.a() { // from class: com.kwai.sodler.lib.kwai.b.a.1
            @Override // com.kwad.sdk.core.kwai.a, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                if (activity == context) {
                    c2.unregisterActivityLifecycleCallbacks(this);
                    a.a(context);
                }
            }
        });
    }

    private static boolean a(Context context, C0342a c0342a) {
        String str;
        Context context2 = d.get(context);
        String name = context2 != null ? context2.getClass().getName() : "";
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (!Arrays.equals(stackTrace, c0342a.c)) {
            if (c0342a.c != null) {
                c0342a.a();
                return false;
            }
            c0342a.c = stackTrace;
            int i = 0;
            int i2 = 0;
            while (i < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                String className = stackTraceElement.getClassName();
                for (String str2 : a()) {
                    if (className.contains(str2)) {
                        str = "needAutoUnWrap true 命中白名单";
                    }
                }
                String methodName = stackTraceElement.getMethodName();
                i++;
                if (i < stackTrace.length && f4002a.equals(className) && "wrapContextIfNeed".equals(methodName)) {
                    StackTraceElement stackTraceElement2 = stackTrace[i];
                    if (TextUtils.equals(name, stackTraceElement2.getClassName()) && "getBaseContext".equals(stackTraceElement2.getMethodName()) && (i2 = i2 + 1) >= 5) {
                        return true;
                    }
                }
            }
            return false;
        }
        C0342a.g(c0342a);
        c0342a.c = stackTrace;
        if (c0342a.d < 5) {
            return false;
        }
        str = "needAutoUnWrap true 连续相同堆栈";
        Log.d("Solder.PluginWrapper", str);
        return true;
    }

    public static Context b(Context context) {
        b bVar = context instanceof b ? (b) context : null;
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            if (context2 instanceof Activity) {
                return context2;
            }
            if (context2 instanceof b) {
                bVar = (b) context2;
                context2 = bVar.a();
            } else {
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
        }
        return bVar != null ? bVar.a() : context;
    }

    private static Application c(Context context) {
        Context b2 = b(context);
        for (int i = 0; i < 15; i++) {
            b2 = b2.getApplicationContext();
            if (b2 instanceof b) {
                b2 = ((b) b2).a();
            }
            if (b2 instanceof Application) {
                return (Application) b2;
            }
        }
        return null;
    }

    private static boolean d(Context context) {
        ThreadLocal<C0342a> threadLocal = f4003b;
        C0342a c0342a = threadLocal.get();
        if (c0342a == null) {
            threadLocal.set(new C0342a((byte) 0));
        } else if (c0342a.f4006a.get() != context || Math.abs(System.currentTimeMillis() - c0342a.e) >= 150) {
            c0342a.a();
            c0342a.f4006a = new WeakReference(context);
            c0342a.e = System.currentTimeMillis();
        } else {
            C0342a.c(c0342a);
            if (c0342a.f4007b >= (context instanceof Application ? 15 : 5) && a(context, c0342a)) {
                c0342a.a();
                return true;
            }
        }
        return false;
    }
}
