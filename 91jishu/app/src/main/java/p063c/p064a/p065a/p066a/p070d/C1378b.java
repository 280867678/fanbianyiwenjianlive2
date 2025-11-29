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
import p063c.p064a.p065a.p066a.p068b.C1371c;
import p063c.p064a.p065a.p066a.p069c.C1374a;
import p063c.p064a.p065a.p066a.p069c.C1375b;
import p063c.p064a.p065a.p066a.p069c.C1376c;
import p063c.p064a.p065a.p066a.p071e.C1384b;
import p063c.p064a.p065a.p066a.p072f.C1390b;
import p063c.p064a.p065a.p066a.p072f.C1393e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.a.a.d.b */
/* loaded from: classes.dex */
public final class C1378b {

    /* renamed from: a */
    static ILogger f6453a = new C1390b(ILogger.defaultTag);

    /* renamed from: b */
    private static volatile boolean f6454b = false;

    /* renamed from: c */
    private static volatile boolean f6455c = false;

    /* renamed from: d */
    private static volatile boolean f6456d = false;

    /* renamed from: e */
    private static volatile C1378b f6457e = null;

    /* renamed from: f */
    private static volatile boolean f6458f = false;

    /* renamed from: g */
    private static volatile ThreadPoolExecutor f6459g = C1384b.m20832a();

    /* renamed from: h */
    private static Handler f6460h;

    /* renamed from: i */
    private static Context f6461i;

    /* renamed from: j */
    private static InterceptorService f6462j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1379a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6463a;

        RunnableC1379a(Postcard postcard) {
            this.f6463a = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = C1378b.f6461i;
            Toast.makeText(context, "There's no route matched!\n Path = [" + this.f6463a.getPath() + "]\n Group = [" + this.f6463a.getGroup() + "]", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$b */
    /* loaded from: classes.dex */
    public class C1380b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ Context f6465a;

        /* renamed from: b */
        final /* synthetic */ int f6466b;

        /* renamed from: c */
        final /* synthetic */ NavigationCallback f6467c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6468d;

        C1380b(Context context, int i, NavigationCallback navigationCallback, Postcard postcard) {
            this.f6465a = context;
            this.f6466b = i;
            this.f6467c = navigationCallback;
            this.f6468d = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            C1378b.this.m20848a(this.f6465a, postcard, this.f6466b, this.f6467c);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            NavigationCallback navigationCallback = this.f6467c;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f6468d);
            }
            ILogger iLogger = C1378b.f6453a;
            iLogger.info(ILogger.defaultTag, "Navigation failed, termination by interceptor : " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1381c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f6470a;

        /* renamed from: b */
        final /* synthetic */ Context f6471b;

        /* renamed from: c */
        final /* synthetic */ Intent f6472c;

        /* renamed from: d */
        final /* synthetic */ Postcard f6473d;

        /* renamed from: e */
        final /* synthetic */ NavigationCallback f6474e;

        RunnableC1381c(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.f6470a = i;
            this.f6471b = context;
            this.f6472c = intent;
            this.f6473d = postcard;
            this.f6474e = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1378b.this.m20834o(this.f6470a, this.f6471b, this.f6472c, this.f6473d, this.f6474e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.d.b$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1382d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6476a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f6476a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6476a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6476a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6476a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6476a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6476a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6476a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private C1378b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m20848a(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        String action;
        if (context == null) {
            context = f6461i;
        }
        Context context2 = context;
        int i2 = C1382d.f6476a[postcard.getType().ordinal()];
        if (i2 == 1) {
            Intent intent = new Intent(context2, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            int flags = postcard.getFlags();
            if (-1 == flags) {
                if (!(context2 instanceof Activity)) {
                    flags = 268435456;
                }
                action = postcard.getAction();
                if (!C1393e.m20818b(action)) {
                    intent.setAction(action);
                }
                m20835n(new RunnableC1381c(i, context2, intent, postcard, navigationCallback));
                return null;
            }
            intent.setFlags(flags);
            action = postcard.getAction();
            if (!C1393e.m20818b(action)) {
            }
            m20835n(new RunnableC1381c(i, context2, intent, postcard, navigationCallback));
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
                    ILogger iLogger = f6453a;
                    iLogger.error(ILogger.defaultTag, "Fetch fragment instance error, " + C1393e.m20819a(e.getStackTrace()));
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m20844e() {
        f6462j = (InterceptorService) C1377a.m20852c().m20854a("/arouter/service/interceptor").navigation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static boolean m20841h() {
        return f6455c;
    }

    /* renamed from: i */
    private String m20840i(String str) {
        if (C1393e.m20818b(str) || !str.startsWith("/")) {
            throw new C1374a("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
        }
        try {
            String substring = str.substring(1, str.indexOf("/", 1));
            if (!C1393e.m20818b(substring)) {
                return substring;
            }
            throw new C1374a("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
        } catch (Exception e) {
            ILogger iLogger = f6453a;
            iLogger.warning(ILogger.defaultTag, "Failed to extract default group! " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public static C1378b m20839j() {
        if (f6458f) {
            if (f6457e == null) {
                synchronized (C1378b.class) {
                    if (f6457e == null) {
                        f6457e = new C1378b();
                    }
                }
            }
            return f6457e;
        }
        throw new C1375b("ARouterCore::Init::Invoke init(context) first!");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public static synchronized boolean m20838k(Application application) {
        synchronized (C1378b.class) {
            f6461i = application;
            C1371c.m20857c(application, f6459g);
            f6453a.info(ILogger.defaultTag, "ARouter init success!");
            f6458f = true;
            f6460h = new Handler(Looper.getMainLooper());
        }
        return true;
    }

    /* renamed from: n */
    private void m20835n(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f6460h.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m20834o(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i < 0) {
            C0464b.m24639j(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            C0433a.m24727p((Activity) context, intent, i, postcard.getOptionsBundle());
        } else {
            f6453a.warning(ILogger.defaultTag, "Must use [navigation(activity, ...)] to support [startActivityForResult]");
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
    public Postcard m20843f(String str) {
        if (!C1393e.m20818b(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) C1377a.m20852c().m20849f(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return m20842g(str, m20840i(str), Boolean.TRUE);
        }
        throw new C1374a("ARouter::Parameter is invalid!");
    }

    /* renamed from: g */
    protected Postcard m20842g(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (C1393e.m20818b(str) || C1393e.m20818b(str2)) {
            throw new C1374a("ARouter::Parameter is invalid!");
        }
        if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) C1377a.m20852c().m20849f(PathReplaceService.class)) != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public Object m20837l(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) C1377a.m20852c().m20849f(PretreatmentService.class);
        if (pretreatmentService == null || pretreatmentService.onPretreatment(context, postcard)) {
            try {
                C1371c.m20858b(postcard);
                if (navigationCallback != null) {
                    navigationCallback.onFound(postcard);
                }
                if (postcard.isGreenChannel()) {
                    return m20848a(context, postcard, i, navigationCallback);
                }
                f6462j.doInterceptions(postcard, new C1380b(context, i, navigationCallback, postcard));
                return null;
            } catch (C1376c e) {
                f6453a.warning(ILogger.defaultTag, e.getMessage());
                if (m20841h()) {
                    m20835n(new RunnableC1379a(postcard));
                }
                if (navigationCallback != null) {
                    navigationCallback.onLost(postcard);
                } else {
                    DegradeService degradeService = (DegradeService) C1377a.m20852c().m20849f(DegradeService.class);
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
    public <T> T m20836m(Class<? extends T> cls) {
        try {
            Postcard m20859a = C1371c.m20859a(cls.getName());
            if (m20859a == null) {
                m20859a = C1371c.m20859a(cls.getSimpleName());
            }
            if (m20859a == null) {
                return null;
            }
            C1371c.m20858b(m20859a);
            return (T) m20859a.getProvider();
        } catch (C1376c e) {
            f6453a.warning(ILogger.defaultTag, e.getMessage());
            return null;
        }
    }
}
