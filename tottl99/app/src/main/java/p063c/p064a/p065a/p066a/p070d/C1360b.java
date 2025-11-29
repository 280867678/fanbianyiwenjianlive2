package p063c.p064a.p065a.p066a.p070d;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.app.C0422a;
import androidx.core.content.C0453b;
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
import p063c.p064a.p065a.p066a.p068b.C1353c;
import p063c.p064a.p065a.p066a.p069c.C1356a;
import p063c.p064a.p065a.p066a.p069c.C1357b;
import p063c.p064a.p065a.p066a.p069c.C1358c;
import p063c.p064a.p065a.p066a.p071e.C1366b;
import p063c.p064a.p065a.p066a.p072f.C1372b;
import p063c.p064a.p065a.p066a.p072f.C1375e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.a.a.d.b */
/* loaded from: classes.dex */
public final class C1360b {

    /* renamed from: a */
    static ILogger f6447a = new C1372b(ILogger.defaultTag);

    /* renamed from: b */
    private static volatile boolean f6448b = false;

    /* renamed from: c */
    private static volatile boolean f6449c = false;

    /* renamed from: d */
    private static volatile boolean f6450d = false;

    /* renamed from: e */
    private static volatile C1360b f6451e = null;

    /* renamed from: f */
    private static volatile boolean f6452f = false;

    /* renamed from: g */
    private static volatile ThreadPoolExecutor f6453g = C1366b.m7198a();

    /* renamed from: h */
    private static Handler f6454h;

    /* renamed from: i */
    private static Context f6455i;

    /* renamed from: j */
    private static InterceptorService f6456j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1361a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6457a;

        RunnableC1361a(Postcard postcard) {
            this.f6457a = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = C1360b.f6455i;
            Toast.makeText(context, "There's no route matched!\n Path = [" + this.f6457a.getPath() + "]\n Group = [" + this.f6457a.getGroup() + "]", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$b */
    /* loaded from: classes.dex */
    public class C1362b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ Context f6459a;

        /* renamed from: b */
        final /* synthetic */ int f6460b;

        /* renamed from: c */
        final /* synthetic */ NavigationCallback f6461c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6462d;

        C1362b(Context context, int i, NavigationCallback navigationCallback, Postcard postcard) {
            this.f6459a = context;
            this.f6460b = i;
            this.f6461c = navigationCallback;
            this.f6462d = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            C1360b.this.m7182a(this.f6459a, postcard, this.f6460b, this.f6461c);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            NavigationCallback navigationCallback = this.f6461c;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f6462d);
            }
            ILogger iLogger = C1360b.f6447a;
            iLogger.info(ILogger.defaultTag, "Navigation failed, termination by interceptor : " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1363c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f6464a;

        /* renamed from: b */
        final /* synthetic */ Context f6465b;

        /* renamed from: c */
        final /* synthetic */ Intent f6466c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6467d;

        /* renamed from: e */
        final /* synthetic */ NavigationCallback f6468e;

        RunnableC1363c(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.f6464a = i;
            this.f6465b = context;
            this.f6466c = intent;
            this.f6467d = postcard;
            this.f6468e = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1360b.this.m7192o(this.f6464a, this.f6465b, this.f6466c, this.f6467d, this.f6468e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1364d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6470a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f6470a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6470a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6470a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6470a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6470a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6470a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6470a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private C1360b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m7182a(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        String action;
        if (context == null) {
            context = f6455i;
        }
        Context context2 = context;
        int i2 = C1364d.f6470a[postcard.getType().ordinal()];
        if (i2 == 1) {
            Intent intent = new Intent(context2, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (-1 == flags) {
                if (!(context2 instanceof Activity)) {
                    flags = 268435456;
                }
                action = postcard.getAction();
                if (!C1375e.m7212b(action)) {
                    intent.setAction(action);
                }
                m7191n(new RunnableC1363c(i, context2, intent, postcard, navigationCallback));
                return null;
            }
            intent.setFlags(flags);
            action = postcard.getAction();
            if (!C1375e.m7212b(action)) {
            }
            m7191n(new RunnableC1363c(i, context2, intent, postcard, navigationCallback));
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
                    ILogger iLogger = f6447a;
                    iLogger.error(ILogger.defaultTag, "Fetch fragment instance error, " + C1375e.m7211a(e.getStackTrace()));
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m7186e() {
        f6456j = (InterceptorService) C1359a.m7177c().mo6679a("/arouter/service/interceptor").navigation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static boolean m7187h() {
        return f6449c;
    }

    /* renamed from: i */
    private String m7188i(String str) {
        if (C1375e.m7212b(str) || !str.startsWith("/")) {
            throw new C1356a("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String substring = str.substring(1, str.indexOf("/", 1));
            if (!C1375e.m7212b(substring)) {
                return substring;
            }
            throw new C1356a("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
        } catch (Exception e) {
            ILogger iLogger = f6447a;
            iLogger.warning(ILogger.defaultTag, "Failed to extract default group! " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public static C1360b m7189j() {
        if (f6452f) {
            if (f6451e == null) {
                synchronized (C1360b.class) {
                    if (f6451e == null) {
                        f6451e = new C1360b();
                    }
                }
            }
            return f6451e;
        }
        throw new C1357b("ARouterCore::Init::Invoke init(context) first!");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public static synchronized boolean m7190k(Application application) {
        synchronized (C1360b.class) {
            f6455i = application;
            C1353c.m7173c(application, f6453g);
            f6447a.info(ILogger.defaultTag, "ARouter init success!");
            f6452f = true;
            f6454h = new Handler(Looper.getMainLooper());
        }
        return true;
    }

    /* renamed from: n */
    private void m7191n(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f6454h.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m7192o(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i < 0) {
            C0453b.m2474j(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            C0422a.m2383p((Activity) context, intent, i, postcard.getOptionsBundle());
        } else {
            f6447a.warning(ILogger.defaultTag, "Must use [navigation(activity, ...)] to support [startActivityForResult]");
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
    public Postcard mo6682f(String str) {
        if (!C1375e.m7212b(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) C1359a.m7177c().mo6681f(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return mo6683g(str, m7188i(str), Boolean.TRUE);
        }
        throw new C1356a("ARouter::Parameter is invalid!");
    }

    /* renamed from: g */
    protected Postcard mo6683g(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (C1375e.m7212b(str) || C1375e.m7212b(str2)) {
            throw new C1356a("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) C1359a.m7177c().mo6681f(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public Object mo6684l(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) C1359a.m7177c().mo6681f(PretreatmentService.class);
        if (pretreatmentService == null || pretreatmentService.onPretreatment(context, postcard)) {
            try {
                C1353c.m7172b(postcard);
                if (navigationCallback != null) {
                    navigationCallback.onFound(postcard);
                }
                if (postcard.isGreenChannel()) {
                    return m7182a(context, postcard, i, navigationCallback);
                }
                f6456j.doInterceptions(postcard, new C1362b(context, i, navigationCallback, postcard));
                return null;
            } catch (C1358c e) {
                f6447a.warning(ILogger.defaultTag, e.getMessage());
                if (m7187h()) {
                    m7191n(new RunnableC1361a(postcard));
                }
                if (navigationCallback != null) {
                    navigationCallback.onLost(postcard);
                } else {
                    DegradeService degradeService = (DegradeService) C1359a.m7177c().mo6681f(DegradeService.class);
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
    public <T> T mo6685m(Class<? extends T> cls) {
        try {
            Postcard m7171a = C1353c.m7171a(cls.getName());
            if (m7171a == null) {
                m7171a = C1353c.m7171a(cls.getSimpleName());
            }
            if (m7171a == null) {
                return null;
            }
            C1353c.m7172b(m7171a);
            return (T) m7171a.getProvider();
        } catch (C1358c e) {
            f6447a.warning(ILogger.defaultTag, e.getMessage());
            return null;
        }
    }
}
