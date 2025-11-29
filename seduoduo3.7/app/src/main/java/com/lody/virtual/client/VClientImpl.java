package com.lody.virtual.client;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.lody.virtual.client.IVClient;
import com.lody.virtual.client.core.CrashHandler;
import com.lody.virtual.client.core.InvocationStubManager;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.SpecialComponentList;
import com.lody.virtual.client.env.VirtualRuntime;
import com.lody.virtual.client.fixer.ContextFixer;
import com.lody.virtual.client.hook.delegate.AppInstrumentation;
import com.lody.virtual.client.hook.providers.ProviderHook;
import com.lody.virtual.client.hook.proxies.p367am.HCallbackStub;
import com.lody.virtual.client.hook.secondary.ProxyServiceFactory;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.client.ipc.VDeviceManager;
import com.lody.virtual.client.ipc.VPackageManager;
import com.lody.virtual.client.ipc.VirtualStorageManager;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.helper.compat.BuildCompat;
import com.lody.virtual.helper.compat.StorageManagerCompat;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VEnvironment;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.PendingResultData;
import com.lody.virtual.remote.VDeviceInfo;
import com.lody.virtual.sandxposed.SandXposed;
import com.lody.virtual.server.interfaces.IUiCallback;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import mirror.RefMethod;
import mirror.RefStaticMethod;
import mirror.android.app.ActivityThread;
import mirror.android.app.ActivityThreadNMR1;
import mirror.android.app.ContextImpl;
import mirror.android.app.ContextImplKitkat;
import mirror.android.app.IActivityManager;
import mirror.android.app.LoadedApk;
import mirror.android.app.LoadedApkICS;
import mirror.android.app.LoadedApkKitkat;
import mirror.android.content.ContentProviderHolderOreo;
import mirror.android.content.res.CompatibilityInfo;
import mirror.android.p389os.Build;
import mirror.android.providers.Settings;
import mirror.android.renderscript.RenderScriptCacheDir;
import mirror.android.view.CompatibilityInfoHolder;
import mirror.android.view.DisplayAdjustments;
import mirror.android.view.HardwareRenderer;
import mirror.android.view.RenderScript;
import mirror.android.view.ThreadedRenderer;
import mirror.com.android.internal.content.ReferrerIntent;
import mirror.dalvik.system.VMRuntime;
import mirror.java.lang.ThreadGroup;
import mirror.java.lang.ThreadGroupN;

/* loaded from: classes2.dex */
public final class VClientImpl extends IVClient.Stub {
    public static final int NEW_INTENT = 11;
    public static final int RECEIVER = 12;
    public static final String TAG = "VClientImpl";
    @SuppressLint({"StaticFieldLeak"})
    public static final VClientImpl gClient = new VClientImpl();
    public CrashHandler crashHandler;
    public VDeviceInfo deviceInfo;
    public AppBindData mBoundApplication;
    public Application mInitialApplication;
    public ConditionVariable mTempLock;
    public IUiCallback mUiCallback;
    public IBinder token;
    public int vuid;

    /* renamed from: mH */
    public final HandlerC4385H f32523mH = new HandlerC4385H();
    public Instrumentation mInstrumentation = AppInstrumentation.getDefault();
    public List<ProviderInfo> o0ooo0o0o0 = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class AppBindData {
        public ApplicationInfo appInfo;
        public Object info;
        public String processName;
        public List<ProviderInfo> providers;

        public AppBindData() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.client.VClientImpl$H */
    /* loaded from: classes2.dex */
    public class HandlerC4385H extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 11) {
                VClientImpl.this.handleNewIntent((NewIntentData) message.obj);
            } else if (i == 12) {
                VClientImpl.this.handleReceiver((ReceiverData) message.obj);
            }
        }

        public HandlerC4385H() {
            super(Looper.getMainLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class NewIntentData {
        public String creator;
        public Intent intent;
        public IBinder token;

        public NewIntentData() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class ReceiverData {
        public ComponentName component;
        public Intent intent;
        public String processName;
        public PendingResultData resultData;

        public ReceiverData() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class RootThreadGroup extends ThreadGroup {
        public RootThreadGroup(ThreadGroup threadGroup) {
            super(threadGroup, "VA-Root");
        }

        @Override // java.lang.ThreadGroup, java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            CrashHandler crashHandler = VClientImpl.gClient.crashHandler;
            if (crashHandler != null) {
                crashHandler.handleUncaughtException(thread, th);
            } else {
                VLog.m8612e("uncaught", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void bindApplicationNoCheck(String str, String str2, ConditionVariable conditionVariable) {
        File file;
        RefStaticMethod<Void> refStaticMethod;
        VDeviceInfo deviceInfo = getDeviceInfo();
        if (str2 == null) {
            str2 = str;
        }
        this.mTempLock = conditionVariable;
        try {
            setupUncaughtHandler();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            fixInstalledProviders();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        AppBindData appBindData = new AppBindData();
        if (VirtualCore.get().getInstalledAppInfo(str, 0) == null) {
            new Exception("App not exist!").printStackTrace();
            Process.killProcess(0);
            System.exit(0);
        }
        Build.SERIAL.set(deviceInfo.serial);
        Build.DEVICE.set(android.os.Build.DEVICE.replace(" ", "_"));
        ActivityThread.mInitialApplication.set(VirtualCore.mainThread(), null);
        String[] strArr = {"armeabi-v7a"};
        appBindData.appInfo = VPackageManager.get().getApplicationInfo(str, 0, VUserHandle.getUserId(this.vuid));
        appBindData.processName = str2;
        appBindData.providers = VPackageManager.get().queryContentProviders(str2, getVUid(), 128);
        String str3 = TAG;
        Log.i(str3, "Binding application " + appBindData.appInfo.packageName + " (" + appBindData.processName + ")");
        this.mBoundApplication = appBindData;
        try {
            if (android.os.Build.SUPPORTED_ABIS.length > 0 && android.os.Build.SUPPORTED_ABIS[0].equals("arm64-v8a")) {
                Build.SUPPORTED_ABIS.set(strArr);
            }
        } catch (Exception e) {
            String str4 = TAG;
            Log.i(str4, "Binding application Error-" + e.getMessage());
        }
        NativeEngine.init(true);
        VirtualRuntime.setupRuntime(appBindData.processName, appBindData.appInfo);
        int i = appBindData.appInfo.targetSdkVersion;
        if (i < 9) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        }
        if (Build.VERSION.SDK_INT >= 21 && i < 21) {
            mirror.android.p389os.Message.updateCheckRecycle.call(Integer.valueOf(i));
        }
        NativeEngine.launchEngine();
        Object mainThread = VirtualCore.mainThread();
        NativeEngine.startDexOverride();
        Context createPackageContext = createPackageContext(appBindData.appInfo.packageName);
        System.setProperty("java.io.tmpdir", createPackageContext.getCacheDir().getAbsolutePath());
        if (Build.VERSION.SDK_INT >= 23) {
            file = createPackageContext.getCodeCacheDir();
        } else {
            file = createPackageContext.getCacheDir();
        }
        if (Build.VERSION.SDK_INT < 24) {
            RefStaticMethod<Void> refStaticMethod2 = HardwareRenderer.setupDiskCache;
            if (refStaticMethod2 != null) {
                refStaticMethod2.call(file);
            }
        } else {
            RefStaticMethod<Void> refStaticMethod3 = ThreadedRenderer.setupDiskCache;
            if (refStaticMethod3 != null) {
                refStaticMethod3.call(file);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            RefStaticMethod<Void> refStaticMethod4 = RenderScriptCacheDir.setupDiskCache;
            if (refStaticMethod4 != null) {
                refStaticMethod4.call(file);
            }
        } else if (i2 >= 16 && (refStaticMethod = RenderScript.setupDiskCache) != null) {
            refStaticMethod.call(file);
        }
        Object fixBoundApp = fixBoundApp(this.mBoundApplication);
        this.mBoundApplication.info = ContextImpl.mPackageInfo.get(createPackageContext);
        ActivityThread.AppBindData.info.set(fixBoundApp, appBindData.info);
        VMRuntime.setTargetSdkVersion.call(VMRuntime.getRuntime.call(new Object[0]), Integer.valueOf(appBindData.appInfo.targetSdkVersion));
        Configuration configuration = createPackageContext.getResources().getConfiguration();
        Object newInstance = CompatibilityInfo.ctor.newInstance(appBindData.appInfo, Integer.valueOf(configuration.screenLayout), Integer.valueOf(configuration.smallestScreenWidthDp), false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 19) {
            if (i3 < 24) {
                DisplayAdjustments.setCompatibilityInfo.call(ContextImplKitkat.mDisplayAdjustments.get(createPackageContext), newInstance);
            }
            DisplayAdjustments.setCompatibilityInfo.call(LoadedApkKitkat.mDisplayAdjustments.get(this.mBoundApplication.info), newInstance);
        } else {
            CompatibilityInfoHolder.set.call(LoadedApkICS.mCompatibilityInfo.get(this.mBoundApplication.info), newInstance);
        }
        boolean isConflictingInstrumentation = SpecialComponentList.isConflictingInstrumentation(str);
        if (!isConflictingInstrumentation) {
            InvocationStubManager.getInstance().checkEnv(AppInstrumentation.class);
        }
        try {
            SandXposed.injectXposedModule(createPackageContext, str, str2);
            this.mInitialApplication = LoadedApk.makeApplication.call(appBindData.info, false, null);
            ActivityThread.mInitialApplication.set(mainThread, this.mInitialApplication);
            ContextFixer.fixContext(this.mInitialApplication);
            if (Build.VERSION.SDK_INT >= 24 && "com.tencent.mm:recovery".equals(str2)) {
                fixWeChatRecovery(this.mInitialApplication);
            }
            if (!(appBindData.providers == null || this.mInitialApplication == null || this.mInitialApplication.getPackageName() == null)) {
                installContentProviders(this.mInitialApplication, appBindData.providers);
            }
            if (conditionVariable != null) {
                conditionVariable.open();
                this.mTempLock = null;
            }
            VirtualCore.get().getComponentDelegate().beforeApplicationCreate(this.mInitialApplication);
            this.mInstrumentation.callApplicationOnCreate(this.mInitialApplication);
            InvocationStubManager.getInstance().checkEnv(HCallbackStub.class);
            if (isConflictingInstrumentation) {
                InvocationStubManager.getInstance().checkEnv(AppInstrumentation.class);
            }
            Application application = ActivityThread.mInitialApplication.get(mainThread);
            if (application != null) {
                this.mInitialApplication = application;
            }
        } catch (Exception e2) {
            this.mInstrumentation.onException(this.mInitialApplication, e2);
        }
        VActivityManager.get().appDoneExecuting();
        VirtualCore.get().getComponentDelegate().afterApplicationCreate(this.mInitialApplication);
    }

    public static void clearContentProvider(Object obj) {
        if (BuildCompat.isOreo()) {
            Object obj2 = Settings.NameValueCacheOreo.mProviderHolder.get(obj);
            if (obj2 != null) {
                Settings.ContentProviderHolder.mContentProvider.set(obj2, null);
                return;
            }
            return;
        }
        Settings.NameValueCache.mContentProvider.set(obj, null);
    }

    private void clearSettingProvider() {
        Object obj;
        Object obj2 = Settings.System.sNameValueCache.get();
        if (obj2 != null) {
            clearContentProvider(obj2);
        }
        Object obj3 = Settings.Secure.sNameValueCache.get();
        if (obj3 != null) {
            clearContentProvider(obj3);
        }
        if (Build.VERSION.SDK_INT >= 17 && Settings.Global.TYPE != null && (obj = Settings.Global.sNameValueCache.get()) != null) {
            clearContentProvider(obj);
        }
    }

    private Context createPackageContext(String str) {
        try {
            return VirtualCore.get().getContext().createPackageContext(str, 3);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            VirtualRuntime.crash(new RemoteException());
            throw new RuntimeException();
        }
    }

    private Object fixBoundApp(AppBindData appBindData) {
        Object obj = ActivityThread.mBoundApplication.get(VirtualCore.mainThread());
        ActivityThread.AppBindData.appInfo.set(obj, appBindData.appInfo);
        ActivityThread.AppBindData.processName.set(obj, appBindData.processName);
        ActivityThread.AppBindData.instrumentationName.set(obj, new ComponentName(appBindData.appInfo.packageName, Instrumentation.class.getName()));
        ActivityThread.AppBindData.providers.set(obj, appBindData.providers);
        return obj;
    }

    private void fixInstalledProviders() {
        clearSettingProvider();
        for (Object obj : ActivityThread.mProviderMap.get(VirtualCore.mainThread()).values()) {
            if (BuildCompat.isOreo()) {
                IInterface iInterface = ActivityThread.ProviderClientRecordJB.mProvider.get(obj);
                Object obj2 = ActivityThread.ProviderClientRecordJB.mHolder.get(obj);
                if (obj2 != null) {
                    ProviderInfo providerInfo = ContentProviderHolderOreo.info.get(obj2);
                    if (!providerInfo.authority.startsWith(VASettings.STUB_CP_AUTHORITY)) {
                        IInterface createProxy = ProviderHook.createProxy(true, providerInfo.authority, iInterface);
                        ActivityThread.ProviderClientRecordJB.mProvider.set(obj, createProxy);
                        ContentProviderHolderOreo.provider.set(obj2, createProxy);
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 16) {
                IInterface iInterface2 = ActivityThread.ProviderClientRecordJB.mProvider.get(obj);
                Object obj3 = ActivityThread.ProviderClientRecordJB.mHolder.get(obj);
                if (obj3 != null) {
                    ProviderInfo providerInfo2 = IActivityManager.ContentProviderHolder.info.get(obj3);
                    if (!providerInfo2.authority.startsWith(VASettings.STUB_CP_AUTHORITY)) {
                        IInterface createProxy2 = ProviderHook.createProxy(true, providerInfo2.authority, iInterface2);
                        ActivityThread.ProviderClientRecordJB.mProvider.set(obj, createProxy2);
                        IActivityManager.ContentProviderHolder.provider.set(obj3, createProxy2);
                    }
                }
            } else {
                String str = ActivityThread.ProviderClientRecord.mName.get(obj);
                IInterface iInterface3 = ActivityThread.ProviderClientRecord.mProvider.get(obj);
                if (iInterface3 != null && !str.startsWith(VASettings.STUB_CP_AUTHORITY)) {
                    ActivityThread.ProviderClientRecord.mProvider.set(obj, ProviderHook.createProxy(true, str, iInterface3));
                }
            }
        }
    }

    private void fixWeChatRecovery(Application application) {
        try {
            Field field = application.getClassLoader().loadClass("com.tencent.recovery.Recovery").getField("context");
            field.setAccessible(true);
            if (field.get(null) == null) {
                field.set(null, application.getBaseContext());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static VClientImpl get() {
        return gClient;
    }

    @SuppressLint({"SdCardPath"})
    private HashSet<String> getMountPoints() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("/mnt/sdcard/");
        hashSet.add("/sdcard/");
        try {
            hashSet.add(Environment.getExternalStorageDirectory().getAbsolutePath());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String[] allPoints = StorageManagerCompat.getAllPoints(VirtualCore.get().getContext());
        if (allPoints != null) {
            Collections.addAll(hashSet, allPoints);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNewIntent(NewIntentData newIntentData) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 22) {
            intent = ReferrerIntent.ctor.newInstance(newIntentData.intent, newIntentData.creator);
        } else {
            intent = newIntentData.intent;
        }
        RefMethod<Void> refMethod = ActivityThread.performNewIntents;
        if (refMethod != null) {
            refMethod.call(VirtualCore.mainThread(), newIntentData.token, Collections.singletonList(intent));
        } else if (BuildCompat.isQ()) {
            ActivityThread.handleNewIntent.call(VirtualCore.mainThread(), newIntentData.token, Collections.singletonList(intent));
        } else {
            ActivityThreadNMR1.performNewIntents.call(VirtualCore.mainThread(), newIntentData.token, Collections.singletonList(intent), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceiver(ReceiverData receiverData) {
        BroadcastReceiver.PendingResult build = receiverData.resultData.build();
        try {
            if (!isBound()) {
                bindApplication(receiverData.component.getPackageName(), receiverData.processName);
            }
            Context baseContext = this.mInitialApplication.getBaseContext();
            Context call = ContextImpl.getReceiverRestrictedContext.call(baseContext, new Object[0]);
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) baseContext.getClassLoader().loadClass(receiverData.component.getClassName()).newInstance();
            mirror.android.content.BroadcastReceiver.setPendingResult.call(broadcastReceiver, build);
            receiverData.intent.setExtrasClassLoader(baseContext.getClassLoader());
            if (receiverData.intent.getComponent() == null) {
                receiverData.intent.setComponent(receiverData.component);
            }
            broadcastReceiver.onReceive(call, receiverData.intent);
            if (mirror.android.content.BroadcastReceiver.getPendingResult.call(broadcastReceiver, new Object[0]) != null) {
                build.finish();
            }
            VActivityManager.get().broadcastFinish(receiverData.resultData);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to start receiver " + receiverData.component + ": " + e.toString(), e);
        }
    }

    private void installContentProviders(Context context, List<ProviderInfo> list) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        Object mainThread = VirtualCore.mainThread();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    ActivityThread.installProvider(mainThread, context, providerInfo, null);
                } catch (SecurityException e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private void oO00oO00oO0o0ooo0(String str) {
        try {
            Object invokeStaticMethod = oo0o0o0o0o00o0o00o.invokeStaticMethod("android.app.ActivityThread", "currentActivityThread", new Class[0], new Object[0]);
            Object fieldOjbect = oo0o0o0o0o00o0o00o.getFieldOjbect(invokeStaticMethod.getClass().getName(), invokeStaticMethod, "mBoundApplication");
            this.o0ooo0o0o0 = (List) oo0o0o0o0o00o0o00o.getFieldOjbect(fieldOjbect.getClass().getName(), fieldOjbect, "providers");
            if (this.o0ooo0o0o0 != null) {
                for (ProviderInfo providerInfo : this.o0ooo0o0o0) {
                    providerInfo.applicationInfo.className = str;
                }
            }
            oo0o0o0o0o00o0o00o.setFieldOjbect(fieldOjbect.getClass().getName(), "providers", fieldOjbect, null);
            Object fieldOjbect2 = oo0o0o0o0o00o0o00o.getFieldOjbect(invokeStaticMethod.getClass().getName(), invokeStaticMethod, "mH");
            ((Handler) fieldOjbect2).sendEmptyMessageAtTime(((Integer) oo0o0o0o0o00o0o00o.getFieldOjbect(fieldOjbect2.getClass().getName(), fieldOjbect2, "ENABLE_JIT")).intValue(), 10000L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void oo0o0o0o0000() {
        try {
            Object invokeStaticMethod = oo0o0o0o0o00o0o00o.invokeStaticMethod("android.app.ActivityThread", "currentActivityThread", new Class[0], new Object[0]);
            Object fieldOjbect = oo0o0o0o0o00o0o00o.getFieldOjbect(invokeStaticMethod.getClass().getName(), invokeStaticMethod, "mBoundApplication");
            oo0o0o0o0o00o0o00o.setFieldOjbect(fieldOjbect.getClass().getName(), "providers", fieldOjbect, this.o0ooo0o0o0);
            this.o0ooo0o0o0 = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void oo0o0o0o0o0o0() {
        try {
            Object invokeStaticMethod = oo0o0o0o0o00o0o00o.invokeStaticMethod("android.app.ActivityThread", "currentActivityThread", new Class[0], new Object[0]);
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("installProvider", Context.class, Class.forName("android.app.ContentProviderHolder"), ProviderInfo.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            ArrayList arrayList = new ArrayList();
            for (ProviderInfo providerInfo : this.o0ooo0o0o0) {
                try {
                    Object invoke = declaredMethod.invoke(invokeStaticMethod, this.mInitialApplication, null, providerInfo, false, true, true);
                    if (invoke != null) {
                        arrayList.add(invoke);
                    }
                } catch (Throwable unused) {
                }
            }
            Object invoke2 = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = invokeStaticMethod.getClass().getDeclaredField("mAppThread");
            declaredField.setAccessible(true);
            invoke2.getClass().getDeclaredMethod("publishContentProviders", Object.class, List.class).invoke(invoke2, declaredField.get(invokeStaticMethod), arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void sendMessage(int i, Object obj) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        this.f32523mH.sendMessage(obtain);
    }

    private void setupUncaughtHandler() {
        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
        while (threadGroup.getParent() != null) {
            threadGroup = threadGroup.getParent();
        }
        RootThreadGroup rootThreadGroup = new RootThreadGroup(threadGroup);
        if (Build.VERSION.SDK_INT < 24) {
            List<ThreadGroup> list = ThreadGroup.groups.get(threadGroup);
            synchronized (list) {
                ArrayList<ThreadGroup> arrayList = new ArrayList(list);
                arrayList.remove(rootThreadGroup);
                ThreadGroup.groups.set(rootThreadGroup, arrayList);
                list.clear();
                list.add(rootThreadGroup);
                ThreadGroup.groups.set(threadGroup, list);
                for (ThreadGroup threadGroup2 : arrayList) {
                    if (threadGroup2 != rootThreadGroup) {
                        ThreadGroup.parent.set(threadGroup2, rootThreadGroup);
                    }
                }
            }
            return;
        }
        ThreadGroup[] threadGroupArr = ThreadGroupN.groups.get(threadGroup);
        synchronized (threadGroupArr) {
            ThreadGroup[] threadGroupArr2 = (ThreadGroup[]) threadGroupArr.clone();
            ThreadGroupN.groups.set(rootThreadGroup, threadGroupArr2);
            ThreadGroupN.groups.set(threadGroup, new ThreadGroup[]{rootThreadGroup});
            for (ThreadGroup threadGroup3 : threadGroupArr2) {
                if (threadGroup3 != rootThreadGroup) {
                    ThreadGroupN.parent.set(threadGroup3, rootThreadGroup);
                }
            }
            ThreadGroupN.ngroups.set(threadGroup, 1);
        }
    }

    @SuppressLint({"SdCardPath"})
    private void startIOUniformer(boolean z) {
        ApplicationInfo applicationInfo = this.mBoundApplication.appInfo;
        int myUserId = VUserHandle.myUserId();
        String path = this.deviceInfo.getWifiFile(myUserId).getPath();
        NativeEngine.redirectDirectory("/sys/class/net/wlan0/address", path);
        NativeEngine.redirectDirectory("/sys/class/net/eth0/address", path);
        NativeEngine.redirectDirectory("/sys/class/net/wifi/address", path);
        LinuxCompat.forgeProcDriver(false);
        NativeEngine.redirectDirectory("/data/data/" + applicationInfo.packageName, applicationInfo.dataDir);
        NativeEngine.redirectDirectory("/data/user/0/" + applicationInfo.packageName, applicationInfo.dataDir);
        if (Build.VERSION.SDK_INT >= 24) {
            NativeEngine.redirectDirectory("/data/user_de/0/" + applicationInfo.packageName, applicationInfo.dataDir);
        }
        String absolutePath = VEnvironment.getAppLibDirectory(applicationInfo.packageName).getAbsolutePath();
        File userSystemDirectory = VEnvironment.getUserSystemDirectory(myUserId);
        NativeEngine.redirectDirectory(new File(userSystemDirectory, applicationInfo.packageName + "/lib").getAbsolutePath(), absolutePath);
        NativeEngine.redirectDirectory("/data/data/" + applicationInfo.packageName + "/lib/", absolutePath);
        NativeEngine.redirectDirectory("/data/user/0/" + applicationInfo.packageName + "/lib/", absolutePath);
        VirtualStorageManager virtualStorageManager = VirtualStorageManager.get();
        String virtualStorage = virtualStorageManager.getVirtualStorage(applicationInfo.packageName, myUserId);
        if (virtualStorageManager.isVirtualStorageEnable(applicationInfo.packageName, myUserId) && virtualStorage != null) {
            File file = new File(virtualStorage);
            if (file.exists() || file.mkdirs()) {
                Iterator<String> it = getMountPoints().iterator();
                while (it.hasNext()) {
                    NativeEngine.redirectDirectory(it.next(), virtualStorage);
                }
            }
        }
        NativeEngine.enableIORedirect(z);
    }

    @Override // com.lody.virtual.client.IVClient
    public IBinder acquireProviderClient(ProviderInfo providerInfo) {
        ContentProviderClient contentProviderClient;
        IInterface iInterface;
        ConditionVariable conditionVariable = this.mTempLock;
        if (conditionVariable != null) {
            conditionVariable.block();
        }
        if (!isBound()) {
            get().bindApplication(providerInfo.packageName, providerInfo.processName);
        }
        String[] split = providerInfo.authority.split(";");
        String str = split.length == 0 ? providerInfo.authority : split[0];
        ContentResolver contentResolver = VirtualCore.get().getContext().getContentResolver();
        try {
            if (Build.VERSION.SDK_INT >= 16) {
                contentProviderClient = contentResolver.acquireUnstableContentProviderClient(str);
            } else {
                contentProviderClient = contentResolver.acquireContentProviderClient(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            contentProviderClient = null;
        }
        if (contentProviderClient != null) {
            iInterface = mirror.android.content.ContentProviderClient.mContentProvider.get(contentProviderClient);
            contentProviderClient.release();
        } else {
            iInterface = null;
        }
        if (iInterface != null) {
            return iInterface.asBinder();
        }
        return null;
    }

    public void bindApplication(final String str, final String str2) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            bindApplicationNoCheck(str, str2, new ConditionVariable());
            return;
        }
        final ConditionVariable conditionVariable = new ConditionVariable();
        VirtualRuntime.getUIHandler().post(new Runnable() { // from class: com.lody.virtual.client.VClientImpl.1
            @Override // java.lang.Runnable
            public void run() {
                VClientImpl.this.bindApplicationNoCheck(str, str2, conditionVariable);
                conditionVariable.open();
            }
        });
        conditionVariable.block();
    }

    public void bindApplicationForActivity(String str, String str2, Intent intent) {
        this.mUiCallback = VirtualCore.getUiCallback(intent);
        bindApplication(str, str2);
    }

    @Override // com.lody.virtual.client.IVClient
    public IBinder createProxyService(ComponentName componentName, IBinder iBinder) {
        return ProxyServiceFactory.getProxyService(getCurrentApplication(), componentName, iBinder);
    }

    @Override // com.lody.virtual.client.IVClient
    public void finishActivity(IBinder iBinder) {
        VActivityManager.get().finishActivity(iBinder);
    }

    @Override // com.lody.virtual.client.IVClient
    public IBinder getAppThread() {
        return ActivityThread.getApplicationThread.call(VirtualCore.mainThread(), new Object[0]);
    }

    public int getBaseVUid() {
        return VUserHandle.getAppId(this.vuid);
    }

    public ClassLoader getClassLoader(ApplicationInfo applicationInfo) {
        return createPackageContext(applicationInfo.packageName).getClassLoader();
    }

    public CrashHandler getCrashHandler() {
        return this.crashHandler;
    }

    public Application getCurrentApplication() {
        return this.mInitialApplication;
    }

    public ApplicationInfo getCurrentApplicationInfo() {
        AppBindData appBindData = this.mBoundApplication;
        if (appBindData != null) {
            return appBindData.appInfo;
        }
        return null;
    }

    public String getCurrentPackage() {
        AppBindData appBindData = this.mBoundApplication;
        return appBindData != null ? appBindData.appInfo.packageName : VPackageManager.get().getNameForUid(getVUid());
    }

    @Override // com.lody.virtual.client.IVClient
    public String getDebugInfo() {
        return "process : " + VirtualRuntime.getProcessName() + "\ninitialPkg : " + VirtualRuntime.getInitialPackageName() + "\nvuid : " + this.vuid;
    }

    public VDeviceInfo getDeviceInfo() {
        if (this.deviceInfo == null) {
            synchronized (this) {
                if (this.deviceInfo == null) {
                    this.deviceInfo = VDeviceManager.get().getDeviceInfo(VUserHandle.getUserId(this.vuid));
                }
            }
        }
        return this.deviceInfo;
    }

    @Override // com.lody.virtual.client.IVClient
    public IBinder getToken() {
        return this.token;
    }

    public int getVUid() {
        return this.vuid;
    }

    public void initProcess(IBinder iBinder, int i) {
        this.token = iBinder;
        this.vuid = i;
    }

    public boolean isBound() {
        return this.mBoundApplication != null;
    }

    @Override // com.lody.virtual.client.IVClient
    public void scheduleNewIntent(String str, IBinder iBinder, Intent intent) {
        NewIntentData newIntentData = new NewIntentData();
        newIntentData.creator = str;
        newIntentData.token = iBinder;
        newIntentData.intent = intent;
        sendMessage(11, newIntentData);
    }

    @Override // com.lody.virtual.client.IVClient
    public void scheduleReceiver(String str, ComponentName componentName, Intent intent, PendingResultData pendingResultData) {
        ReceiverData receiverData = new ReceiverData();
        receiverData.resultData = pendingResultData;
        receiverData.intent = intent;
        receiverData.component = componentName;
        receiverData.processName = str;
        sendMessage(12, receiverData);
    }

    public void setCrashHandler(CrashHandler crashHandler) {
        this.crashHandler = crashHandler;
    }
}
