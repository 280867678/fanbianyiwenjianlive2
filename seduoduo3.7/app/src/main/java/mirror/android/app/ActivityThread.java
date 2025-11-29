package mirror.android.app;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import mirror.MethodParams;
import mirror.MethodReflectParams;
import mirror.RefClass;
import mirror.RefConstructor;
import mirror.RefMethod;
import mirror.RefObject;
import mirror.RefStaticInt;
import mirror.RefStaticMethod;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class ActivityThread {
    public static RefStaticMethod currentActivityThread;
    public static RefMethod<Binder> getApplicationThread;
    public static RefMethod<Handler> getHandler;
    public static RefMethod<String> getProcessName;
    public static RefMethod<Void> handleNewIntent;
    public static RefMethod<Object> installProvider;
    public static RefObject<Object> mBoundApplication;

    /* renamed from: mH */
    public static RefObject<Handler> f41037mH;
    public static RefObject<Application> mInitialApplication;
    public static RefObject<Instrumentation> mInstrumentation;
    public static RefObject<Map<String, WeakReference<?>>> mPackages;
    public static RefObject<Map> mProviderMap;
    @MethodParams({IBinder.class, List.class})
    public static RefMethod<Void> performNewIntents;
    public static RefStaticObject<IInterface> sPackageManager;
    @MethodParams({IBinder.class, String.class, int.class, int.class, Intent.class})
    public static RefMethod<Void> sendActivityResult;
    public static Class<?> TYPE = RefClass.load(ActivityThread.class, "android.app.ActivityThread");
    public static int STOP_ACTIVITY_SHOW = 103;
    public static int STOP_ACTIVITY_HIDE = 104;

    /* loaded from: classes.dex */
    public static class ActivityClientRecord {
        public static Class<?> TYPE = RefClass.load(ActivityClientRecord.class, "android.app.ActivityThread$ActivityClientRecord");
        public static RefObject<Activity> activity;
        public static RefObject<ActivityInfo> activityInfo;
        public static RefObject<Intent> intent;
        public static RefObject<?> packageInfo;
        public static RefObject<IBinder> token;
    }

    /* loaded from: classes.dex */
    public static class AppBindData {
        public static Class<?> TYPE = RefClass.load(AppBindData.class, "android.app.ActivityThread$AppBindData");
        public static RefObject<ApplicationInfo> appInfo;
        public static RefObject<Object> info;
        public static RefObject<ComponentName> instrumentationName;
        public static RefObject<String> processName;
        public static RefObject<List<ProviderInfo>> providers;
    }

    /* renamed from: mirror.android.app.ActivityThread$H */
    /* loaded from: classes.dex */
    public static class C5200H {
        public static RefStaticInt ACTIVITY_CONFIGURATION_CHANGED;
        public static RefStaticInt BIND_APPLICATION;
        public static RefStaticInt BIND_SERVICE;
        public static RefStaticInt CLEAN_UP_CONTEXT;
        public static RefStaticInt CONFIGURATION_CHANGED;
        public static RefStaticInt CREATE_BACKUP_AGENT;
        public static RefStaticInt CREATE_SERVICE;
        public static RefStaticInt DESTROY_ACTIVITY;
        public static RefStaticInt DESTROY_BACKUP_AGENT;
        public static RefStaticInt DISPATCH_PACKAGE_BROADCAST;
        public static RefStaticInt DUMP_SERVICE;
        public static RefStaticInt ENABLE_JIT;
        public static RefStaticInt EXECUTE_TRANSACTION;
        public static RefStaticInt EXIT_APPLICATION;
        public static RefStaticInt GC_WHEN_IDLE;
        public static RefStaticInt HIDE_WINDOW;
        public static RefStaticInt LAUNCH_ACTIVITY;
        public static RefStaticInt LOW_MEMORY;
        public static RefStaticInt NEW_INTENT;
        public static RefStaticInt PAUSE_ACTIVITY;
        public static RefStaticInt PAUSE_ACTIVITY_FINISHING;
        public static RefStaticInt PROFILER_CONTROL;
        public static RefStaticInt RECEIVER;
        public static RefStaticInt RELAUNCH_ACTIVITY;
        public static RefStaticInt REMOVE_PROVIDER;
        public static RefStaticInt REQUEST_THUMBNAIL;
        public static RefStaticInt RESUME_ACTIVITY;
        public static RefStaticInt SCHEDULE_CRASH;
        public static RefStaticInt SEND_RESULT;
        public static RefStaticInt SERVICE_ARGS;
        public static RefStaticInt SHOW_WINDOW;
        public static RefStaticInt STOP_ACTIVITY_HIDE;
        public static RefStaticInt STOP_ACTIVITY_SHOW;
        public static RefStaticInt STOP_SERVICE;
        public static RefStaticInt SUICIDE;
        public static Class<?> TYPE = RefClass.load(C5200H.class, "android.app.ActivityThread$H");
        public static RefStaticInt UNBIND_SERVICE;
    }

    /* loaded from: classes.dex */
    public static class ProviderClientRecord {
        public static Class<?> TYPE = RefClass.load(ProviderClientRecord.class, "android.app.ActivityThread$ProviderClientRecord");
        @MethodReflectParams({"android.app.ActivityThread", "java.lang.String", "android.content.IContentProvider", "android.content.ContentProvider"})
        public static RefConstructor<?> ctor;
        public static RefObject<String> mName;
        public static RefObject<IInterface> mProvider;
    }

    /* loaded from: classes.dex */
    public static class ProviderClientRecordJB {
        public static Class<?> TYPE = RefClass.load(ProviderClientRecordJB.class, "android.app.ActivityThread$ProviderClientRecord");
        public static RefObject<Object> mHolder;
        public static RefObject<IInterface> mProvider;
    }

    /* loaded from: classes.dex */
    public static class ProviderKeyJBMR1 {
        public static Class<?> TYPE = RefClass.load(ProviderKeyJBMR1.class, "android.app.ActivityThread$ProviderKey");
        @MethodParams({String.class, int.class})
        public static RefConstructor<?> ctor;
    }

    public static Object installProvider(Object obj, Context context, ProviderInfo providerInfo, Object obj2) {
        return Build.VERSION.SDK_INT <= 15 ? installProvider.call(obj, context, obj2, providerInfo, false, true) : installProvider.call(obj, context, obj2, providerInfo, false, true, true);
    }
}
