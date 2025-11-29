package com.alibaba.android.arouter.launcher;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.core.InstrumentationHook;
import com.alibaba.android.arouter.core.LogisticsCenter;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import com.alibaba.android.arouter.utils.DefaultLogger;
import com.alibaba.android.arouter.utils.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;

final class _ARouter {
    private static volatile boolean autoInject = false;
    private static volatile boolean debuggable = false;
    private static volatile ThreadPoolExecutor executor = DefaultPoolExecutor.getInstance();
    private static volatile boolean hasInit = false;
    private static volatile _ARouter instance = null;
    private static InterceptorService interceptorService;
    static ILogger logger = new DefaultLogger("ARouter::");
    private static Context mContext;
    private static Handler mHandler;
    private static volatile boolean monitorMode = false;

    /* renamed from: com.alibaba.android.arouter.launcher._ARouter$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = new int[RouteType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.alibaba.android.arouter.facade.enums.RouteType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = r0;
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.ACTIVITY;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.PROVIDER;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.BOARDCAST;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.CONTENT_PROVIDER;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.FRAGMENT;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.METHOD;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.SERVICE;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.launcher._ARouter.4.<clinit>():void");
        }
    }

    private _ARouter() {
    }

    protected static synchronized boolean init(Application application) {
        synchronized (_ARouter.class) {
            mContext = application;
            LogisticsCenter.init(mContext, executor);
            logger.info("ARouter::", "ARouter init success!");
            hasInit = true;
            mHandler = new Handler(Looper.getMainLooper());
        }
        return true;
    }

    static synchronized void destroy() {
        synchronized (_ARouter.class) {
            if (debuggable()) {
                hasInit = false;
                LogisticsCenter.suspend();
                logger.info("ARouter::", "ARouter destroy success!");
            } else {
                logger.error("ARouter::", "Destroy can be used in debug mode only!");
            }
        }
    }

    protected static _ARouter getInstance() {
        if (hasInit) {
            if (instance == null) {
                synchronized (_ARouter.class) {
                    if (instance == null) {
                        instance = new _ARouter();
                    }
                }
            }
            return instance;
        }
        throw new InitException("ARouterCore::Init::Invoke init(context) first!");
    }

    static synchronized void openDebug() {
        synchronized (_ARouter.class) {
            debuggable = true;
            logger.info("ARouter::", "ARouter openDebug");
        }
    }

    static synchronized void openLog() {
        synchronized (_ARouter.class) {
            logger.showLog(true);
            logger.info("ARouter::", "ARouter openLog");
        }
    }

    @Deprecated
    static synchronized void enableAutoInject() {
        synchronized (_ARouter.class) {
            autoInject = true;
        }
    }

    @Deprecated
    static boolean canAutoInject() {
        return autoInject;
    }

    @Deprecated
    static void attachBaseContext() {
        String str = "ARouter::";
        Log.i(str, "ARouter start attachBaseContext");
        try {
            Class cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(invoke, new InstrumentationHook());
            Log.i(str, "ARouter hook instrumentation success!");
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ARouter hook instrumentation failed! [");
            stringBuilder.append(e.getMessage());
            stringBuilder.append("]");
            Log.e(str, stringBuilder.toString());
        }
    }

    static synchronized void printStackTrace() {
        synchronized (_ARouter.class) {
            logger.showStackTrace(true);
            logger.info("ARouter::", "ARouter printStackTrace");
        }
    }

    static synchronized void setExecutor(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (_ARouter.class) {
            executor = threadPoolExecutor;
        }
    }

    static synchronized void monitorMode() {
        synchronized (_ARouter.class) {
            monitorMode = true;
            logger.info("ARouter::", "ARouter monitorMode on");
        }
    }

    static boolean isMonitorMode() {
        return monitorMode;
    }

    static boolean debuggable() {
        return debuggable;
    }

    static void setLogger(ILogger iLogger) {
        if (iLogger != null) {
            logger = iLogger;
        }
    }

    static void inject(Object obj) {
        AutowiredService autowiredService = (AutowiredService) ARouter.getInstance().build("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    protected Postcard build(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return build(str, extractGroup(str));
    }

    protected Postcard build(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            throw new HandlerException("ARouter::Parameter invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            uri = pathReplaceService.forUri(uri);
        }
        return new Postcard(uri.getPath(), extractGroup(uri.getPath()), uri, null);
    }

    protected Postcard build(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new HandlerException("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    private String extractGroup(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "/";
            if (str.startsWith(str2)) {
                try {
                    str = str.substring(1, str.indexOf(str2, 1));
                    if (!TextUtils.isEmpty(str)) {
                        return str;
                    }
                    throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
                } catch (String str3) {
                    ILogger iLogger = logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to extract default group! ");
                    stringBuilder.append(str3.getMessage());
                    iLogger.warning("ARouter::", stringBuilder.toString());
                    return null;
                }
            }
        }
        throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
    }

    static void afterInit() {
        interceptorService = (InterceptorService) ARouter.getInstance().build("/arouter/service/interceptor").navigation();
    }

    protected <T> T navigation(Class<? extends T> cls) {
        try {
            Postcard buildProvider = LogisticsCenter.buildProvider(cls.getName());
            if (buildProvider == null) {
                buildProvider = LogisticsCenter.buildProvider(cls.getSimpleName());
            }
            if (buildProvider == null) {
                return null;
            }
            LogisticsCenter.completion(buildProvider);
            return buildProvider.getProvider();
        } catch (Class<? extends T> cls2) {
            logger.warning("ARouter::", cls2.getMessage());
            return null;
        }
    }

    protected Object navigation(Context context, final Postcard postcard, int i, NavigationCallback navigationCallback) {
        try {
            LogisticsCenter.completion(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (postcard.isGreenChannel()) {
                return _navigation(context, postcard, i, navigationCallback);
            }
            final Context context2 = context;
            final int i2 = i;
            final NavigationCallback navigationCallback2 = navigationCallback;
            final Postcard postcard2 = postcard;
            interceptorService.doInterceptions(postcard, new InterceptorCallback() {
                public void onContinue(Postcard postcard) {
                    _ARouter.this._navigation(context2, postcard, i2, navigationCallback2);
                }

                public void onInterrupt(Throwable th) {
                    NavigationCallback navigationCallback = navigationCallback2;
                    if (navigationCallback != null) {
                        navigationCallback.onInterrupt(postcard2);
                    }
                    ILogger iLogger = _ARouter.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Navigation failed, termination by interceptor : ");
                    stringBuilder.append(th.getMessage());
                    iLogger.info("ARouter::", stringBuilder.toString());
                }
            });
            return null;
        } catch (int i3) {
            logger.warning("ARouter::", i3.getMessage());
            if (debuggable() != 0) {
                runInMainThread(new Runnable() {
                    public void run() {
                        Context access$000 = _ARouter.mContext;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("There's no route matched!\n Path = [");
                        stringBuilder.append(postcard.getPath());
                        stringBuilder.append("]\n Group = [");
                        stringBuilder.append(postcard.getGroup());
                        stringBuilder.append("]");
                        Toast.makeText(access$000, stringBuilder.toString(), 1).show();
                    }
                });
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) ARouter.getInstance().navigation(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    private Object _navigation(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        if (context == null) {
            context = mContext;
        }
        final Context context2 = context;
        context = AnonymousClass4.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[postcard.getType().ordinal()];
        if (context == 1) {
            final Intent intent = new Intent(context2, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            context = postcard.getFlags();
            if (-1 != context) {
                intent.setFlags(context);
            } else if ((context2 instanceof Activity) == null) {
                intent.setFlags(268435456);
            }
            context = postcard.getAction();
            if (!TextUtils.isEmpty(context)) {
                intent.setAction(context);
            }
            final int i2 = i;
            final Postcard postcard2 = postcard;
            final NavigationCallback navigationCallback2 = navigationCallback;
            runInMainThread(new Runnable() {
                public void run() {
                    _ARouter.this.startActivity(i2, context2, intent, postcard2, navigationCallback2);
                }
            });
            return null;
        } else if (context == 2) {
            return postcard.getProvider();
        } else {
            if (context != 3 && context != 4 && context != 5) {
                return null;
            }
            try {
                context = postcard.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
                if ((context instanceof Fragment) != 0) {
                    ((Fragment) context).setArguments(postcard.getExtras());
                } else if ((context instanceof androidx.fragment.app.Fragment) != 0) {
                    ((androidx.fragment.app.Fragment) context).setArguments(postcard.getExtras());
                }
                return context;
            } catch (Context context3) {
                postcard = logger;
                i = new StringBuilder();
                i.append("Fetch fragment instance error, ");
                i.append(TextUtils.formatStackTrace(context3.getStackTrace()));
                postcard.error("ARouter::", i.toString());
            }
        }
    }

    private void runInMainThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            mHandler.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void startActivity(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i, postcard.getOptionsBundle());
        } else {
            logger.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (!(-1 == postcard.getEnterAnim() || -1 == postcard.getExitAnim() || (context instanceof Activity) == 0)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }
}
