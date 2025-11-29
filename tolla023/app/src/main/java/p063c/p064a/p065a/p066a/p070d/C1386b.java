package p063c.p064a.p065a.p066a.p070d;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.app.C0433a;
import androidx.core.content.C0464b;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.concurrent.ThreadPoolExecutor;
import p063c.p064a.p065a.p066a.p068b.C1379c;
import p063c.p064a.p065a.p066a.p069c.C1382a;
import p063c.p064a.p065a.p066a.p069c.C1383b;
import p063c.p064a.p065a.p066a.p069c.C1384c;
import p063c.p064a.p065a.p066a.p071e.C1392b;
import p063c.p064a.p065a.p066a.p072f.C1398b;
import p063c.p064a.p065a.p066a.p072f.C1401e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.a.a.d.b */
/* loaded from: classes.dex */
public final class C1386b {

    /* renamed from: a */
    static ILogger f6440a = new C1398b(ILogger.defaultTag);

    /* renamed from: b */
    private static volatile boolean f6441b = false;

    /* renamed from: c */
    private static volatile boolean f6442c = false;

    /* renamed from: d */
    private static volatile boolean f6443d = false;

    /* renamed from: e */
    private static volatile C1386b f6444e = null;

    /* renamed from: f */
    private static volatile boolean f6445f = false;

    /* renamed from: g */
    private static volatile ThreadPoolExecutor f6446g = C1392b.m21877a();

    /* renamed from: h */
    private static Handler f6447h;

    /* renamed from: i */
    private static Context f6448i;

    /* renamed from: j */
    private static InterceptorService f6449j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1387a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6450a;

        RunnableC1387a(Postcard postcard) {
            this.f6450a = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = C1386b.f6448i;
            Toast.makeText(context, "There's no route matched!\n Path = [" + this.f6450a.getPath() + "]\n Group = [" + this.f6450a.getGroup() + "]", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$b */
    /* loaded from: classes.dex */
    public class C1388b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ Context f6452a;

        /* renamed from: b */
        final /* synthetic */ int f6453b;

        /* renamed from: c */
        final /* synthetic */ NavigationCallback f6454c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6455d;

        C1388b(Context context, int i, NavigationCallback navigationCallback, Postcard postcard) {
            this.f6452a = context;
            this.f6453b = i;
            this.f6454c = navigationCallback;
            this.f6455d = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            C1386b.this.m21893a(this.f6452a, postcard, this.f6453b, this.f6454c);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            NavigationCallback navigationCallback = this.f6454c;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f6455d);
            }
            ILogger iLogger = C1386b.f6440a;
            iLogger.info(ILogger.defaultTag, "Navigation failed, termination by interceptor : " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1389c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f6457a;

        /* renamed from: b */
        final /* synthetic */ Context f6458b;

        /* renamed from: c */
        final /* synthetic */ Intent f6459c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6460d;

        /* renamed from: e */
        final /* synthetic */ NavigationCallback f6461e;

        RunnableC1389c(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.f6457a = i;
            this.f6458b = context;
            this.f6459c = intent;
            this.f6460d = postcard;
            this.f6461e = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1386b.this.m21879o(this.f6457a, this.f6458b, this.f6459c, this.f6460d, this.f6461e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1390d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6463a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f6463a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6463a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6463a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6463a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6463a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6463a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6463a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private C1386b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m21893a(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        String action;
        if (context == null) {
            context = f6448i;
        }
        Context context2 = context;
        int i2 = C1390d.f6463a[postcard.getType().ordinal()];
        if (i2 == 1) {
            Intent intent = new Intent(context2, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (-1 == flags) {
                if (!(context2 instanceof Activity)) {
                    flags = 268435456;
                }
                action = postcard.getAction();
                if (!C1401e.m21863b(action)) {
                    intent.setAction(action);
                }
                m21880n(new RunnableC1389c(i, context2, intent, postcard, navigationCallback));
                return null;
            }
            intent.setFlags(flags);
            action = postcard.getAction();
            if (!C1401e.m21863b(action)) {
            }
            m21880n(new RunnableC1389c(i, context2, intent, postcard, navigationCallback));
            return null;
        } else if (i2 == 2) {
            return postcard.getProvider();
        } else {
            if (i2 == 3 || i2 == 4 || i2 == 5) {
                try {
                    Object newInstance = postcard.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (newInstance instanceof Fragment) {
                        ((Fragment) newInstance).setArguments(postcard.getExtras());
                    } else if (newInstance instanceof androidx.fragment.app.Fragment) {
                        ((androidx.fragment.app.Fragment) newInstance).setArguments(postcard.getExtras());
                    }
                    return newInstance;
                } catch (Exception e) {
                    ILogger iLogger = f6440a;
                    iLogger.error(ILogger.defaultTag, "Fetch fragment instance error, " + C1401e.m21864a(e.getStackTrace()));
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m21889e() {
        f6449j = (InterceptorService) C1385a.m21897c().m21899a("/arouter/service/interceptor").navigation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static boolean m21886h() {
        return f6442c;
    }

    /* renamed from: i */
    private String m21885i(String str) {
        if (C1401e.m21863b(str) || !str.startsWith("/")) {
            throw new C1382a("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String substring = str.substring(1, str.indexOf("/", 1));
            if (!C1401e.m21863b(substring)) {
                return substring;
            }
            throw new C1382a("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
        } catch (Exception e) {
            ILogger iLogger = f6440a;
            iLogger.warning(ILogger.defaultTag, "Failed to extract default group! " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public static C1386b m21884j() {
        if (f6445f) {
            if (f6444e == null) {
                synchronized (C1386b.class) {
                    if (f6444e == null) {
                        f6444e = new C1386b();
                    }
                }
            }
            return f6444e;
        }
        throw new C1383b("ARouterCore::Init::Invoke init(context) first!");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public static synchronized boolean m21883k(Application application) {
        synchronized (C1386b.class) {
            f6448i = application;
            C1379c.m21902c(application, f6446g);
            f6440a.info(ILogger.defaultTag, "ARouter init success!");
            f6445f = true;
            f6447h = new Handler(Looper.getMainLooper());
        }
        return true;
    }

    /* renamed from: n */
    private void m21880n(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f6447h.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m21879o(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i < 0) {
            C0464b.m25674j(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            C0433a.m25762p((Activity) context, intent, i, postcard.getOptionsBundle());
        } else {
            f6440a.warning(ILogger.defaultTag, "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (-1 != postcard.getEnterAnim() && -1 != postcard.getExitAnim() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public Postcard m21888f(String str) {
        if (!C1401e.m21863b(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) C1385a.m21897c().m21894f(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return m21887g(str, m21885i(str), Boolean.TRUE);
        }
        throw new C1382a("ARouter::Parameter is invalid!");
    }

    /* renamed from: g */
    protected Postcard m21887g(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (C1401e.m21863b(str) || C1401e.m21863b(str2)) {
            throw new C1382a("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) C1385a.m21897c().m21894f(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public Object m21882l(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) C1385a.m21897c().m21894f(PretreatmentService.class);
        if (pretreatmentService == null || pretreatmentService.onPretreatment(context, postcard)) {
            try {
                C1379c.m21903b(postcard);
                if (navigationCallback != null) {
                    navigationCallback.onFound(postcard);
                }
                if (postcard.isGreenChannel()) {
                    return m21893a(context, postcard, i, navigationCallback);
                }
                f6449j.doInterceptions(postcard, new C1388b(context, i, navigationCallback, postcard));
                return null;
            } catch (C1384c e) {
                f6440a.warning(ILogger.defaultTag, e.getMessage());
                if (m21886h()) {
                    m21880n(new RunnableC1387a(postcard));
                }
                if (navigationCallback != null) {
                    navigationCallback.onLost(postcard);
                } else {
                    DegradeService degradeService = (DegradeService) C1385a.m21897c().m21894f(DegradeService.class);
                    if (degradeService != null) {
                        degradeService.onLost(context, postcard);
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public <T> T m21881m(Class<? extends T> cls) {
        try {
            Postcard m21904a = C1379c.m21904a(cls.getName());
            if (m21904a == null) {
                m21904a = C1379c.m21904a(cls.getSimpleName());
            }
            if (m21904a == null) {
                return null;
            }
            C1379c.m21903b(m21904a);
            return (T) m21904a.getProvider();
        } catch (C1384c e) {
            f6440a.warning(ILogger.defaultTag, e.getMessage());
            return null;
        }
    }
}
