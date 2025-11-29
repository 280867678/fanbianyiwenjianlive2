package com.lody.virtual.client.hook.proxies.p367am;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.interfaces.IInjector;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.helper.utils.ComponentUtils;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.remote.StubActivityRecord;
import java.util.List;
import mirror.RefMethod;
import mirror.RefStaticInt;
import mirror.android.app.ActivityManagerNative;
import mirror.android.app.ActivityThread;
import mirror.android.app.IActivityManager;

/* renamed from: com.lody.virtual.client.hook.proxies.am.HCallbackStub */
/* loaded from: classes2.dex */
public class HCallbackStub implements Handler.Callback, IInjector {
    public static final int CREATE_SERVICE;
    public static int EXECUTE_TRANSACTION = 159;
    public static int LAUNCH_ACTIVITY = 100;
    public static final int SCHEDULE_CRASH;
    public static final String TAG;
    public static final HCallbackStub sCallback;
    public boolean mCalling = false;
    public Handler.Callback otherCallback;

    static {
        try {
            if (ActivityThread.C5200H.LAUNCH_ACTIVITY != null) {
                LAUNCH_ACTIVITY = ActivityThread.C5200H.LAUNCH_ACTIVITY.get();
            }
            if (ActivityThread.C5200H.EXECUTE_TRANSACTION != null) {
                EXECUTE_TRANSACTION = ActivityThread.C5200H.EXECUTE_TRANSACTION.get();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        CREATE_SERVICE = ActivityThread.C5200H.CREATE_SERVICE.get();
        RefStaticInt refStaticInt = ActivityThread.C5200H.SCHEDULE_CRASH;
        SCHEDULE_CRASH = refStaticInt != null ? refStaticInt.get() : -1;
        TAG = HCallbackStub.class.getSimpleName();
        sCallback = new HCallbackStub();
    }

    public static HCallbackStub getDefault() {
        return sCallback;
    }

    public static Handler getH() {
        return ActivityThread.f41037mH.get(VirtualCore.mainThread());
    }

    public static Handler.Callback getHCallback() {
        try {
            return mirror.android.p389os.Handler.mCallback.get(getH());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private boolean handleExecuteTransaction(Message message) {
        List<Object> list = (List) Reflect.m8619on(message.obj).call("getCallbacks").get();
        if (list != null && list.size() > 0) {
            for (Object obj : list) {
                try {
                    if (obj.getClass().getName().contains("LaunchActivityItem")) {
                        return handleLaunchActivity2(message);
                    }
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return true;
    }

    private boolean handleLaunchActivity(Message message) {
        Object obj = message.obj;
        StubActivityRecord stubActivityRecord = new StubActivityRecord(ActivityThread.ActivityClientRecord.intent.get(obj));
        Intent intent = stubActivityRecord.intent;
        if (intent == null) {
            return true;
        }
        ComponentName componentName = stubActivityRecord.caller;
        IBinder iBinder = ActivityThread.ActivityClientRecord.token.get(obj);
        ActivityInfo activityInfo = stubActivityRecord.info;
        if (VClientImpl.get().getToken() == null) {
            if (VirtualCore.get().getInstalledAppInfo(activityInfo.packageName, 0) == null) {
                return true;
            }
            VActivityManager.get().processRestarted(activityInfo.packageName, activityInfo.processName, stubActivityRecord.userId);
            getH().sendMessageAtFrontOfQueue(Message.obtain(message));
            return false;
        } else if (!VClientImpl.get().isBound()) {
            VClientImpl.get().bindApplication(activityInfo.packageName, activityInfo.processName);
            getH().sendMessageAtFrontOfQueue(Message.obtain(message));
            return false;
        } else {
            VActivityManager.get().onActivityCreate(ComponentUtils.toComponentName(activityInfo), componentName, iBinder, activityInfo, intent, ComponentUtils.getTaskAffinity(activityInfo), IActivityManager.getTaskForActivity.call(ActivityManagerNative.getDefault.call(new Object[0]), iBinder, false).intValue(), activityInfo.launchMode, activityInfo.flags);
            intent.setExtrasClassLoader(VClientImpl.get().getClassLoader(activityInfo.applicationInfo));
            ActivityThread.ActivityClientRecord.intent.set(obj, intent);
            ActivityThread.ActivityClientRecord.activityInfo.set(obj, activityInfo);
            return true;
        }
    }

    private boolean handleLaunchActivity2(Message message) {
        Object obj = message.obj;
        List list = (List) Reflect.m8619on(obj).call("getCallbacks").get();
        boolean z = true;
        if (list == null || list.size() <= 0) {
            return true;
        }
        for (Object obj2 : list) {
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (obj2.getClass().getName().contains("LaunchActivityItem")) {
                Intent intent = (Intent) Reflect.m8619on(obj2).field("mIntent").get();
                StubActivityRecord stubActivityRecord = new StubActivityRecord(intent);
                if (stubActivityRecord.intent == null) {
                    return z;
                }
                Intent intent2 = stubActivityRecord.intent;
                ComponentName componentName = stubActivityRecord.caller;
                IBinder iBinder = (IBinder) Reflect.m8619on(obj).call("getActivityToken").get();
                ActivityInfo activityInfo = stubActivityRecord.info;
                if (VClientImpl.get().getToken() == null) {
                    if (VirtualCore.get().getInstalledAppInfo(activityInfo.packageName, 0) == null) {
                        return z;
                    }
                    VActivityManager.get().processRestarted(activityInfo.packageName, activityInfo.processName, stubActivityRecord.userId);
                    getH().sendMessageAtFrontOfQueue(Message.obtain(message));
                    return false;
                } else if (!VClientImpl.get().isBound()) {
                    VClientImpl.get().bindApplication(activityInfo.packageName, activityInfo.processName);
                    getH().sendMessageAtFrontOfQueue(Message.obtain(message));
                    return false;
                } else {
                    RefMethod<Integer> refMethod = IActivityManager.getTaskForActivity;
                    IInterface call = ActivityManagerNative.getDefault.call(new Object[0]);
                    Object[] objArr = new Object[2];
                    objArr[0] = iBinder;
                    char c = z ? 1 : 0;
                    char c2 = z ? 1 : 0;
                    objArr[c] = false;
                    VActivityManager.get().onActivityCreate(ComponentUtils.toComponentName(activityInfo), componentName, iBinder, activityInfo, intent2, ComponentUtils.getTaskAffinity(activityInfo), refMethod.call(call, objArr).intValue(), activityInfo.launchMode, activityInfo.flags);
                    intent.setExtrasClassLoader(VClientImpl.get().getClassLoader(activityInfo.applicationInfo));
                    ComponentName componentName2 = (ComponentName) Reflect.m8619on(obj2).field("mIntent").field("mComponent").get();
                    Reflect.m8619on(obj2).set("mIntent", stubActivityRecord.intent);
                    Reflect.m8619on(obj2).set("mInfo", stubActivityRecord.info);
                    return true;
                }
            } else {
                z = true;
            }
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (!this.mCalling) {
            this.mCalling = true;
            try {
                if (LAUNCH_ACTIVITY == message.what) {
                    if (!handleLaunchActivity(message)) {
                        return true;
                    }
                } else if (message.what == EXECUTE_TRANSACTION) {
                    if (!handleExecuteTransaction(message)) {
                        return true;
                    }
                } else if (CREATE_SERVICE == message.what) {
                    if (!VClientImpl.get().isBound()) {
                        ServiceInfo serviceInfo = (ServiceInfo) Reflect.m8619on(message.obj).get("info");
                        VClientImpl.get().bindApplication(serviceInfo.packageName, serviceInfo.processName);
                    }
                } else if (SCHEDULE_CRASH == message.what) {
                    return true;
                }
                if (this.otherCallback != null) {
                    boolean handleMessage = this.otherCallback.handleMessage(message);
                    this.mCalling = false;
                    return handleMessage;
                }
                this.mCalling = false;
            } finally {
                this.mCalling = false;
            }
        }
        return false;
    }

    @Override // com.lody.virtual.client.interfaces.IInjector
    public void inject() throws Throwable {
        this.otherCallback = getHCallback();
        mirror.android.p389os.Handler.mCallback.set(getH(), this);
    }

    @Override // com.lody.virtual.client.interfaces.IInjector
    public boolean isEnvBad() {
        Handler.Callback hCallback = getHCallback();
        boolean z = hCallback != this;
        if (hCallback != null && z) {
            String str = TAG;
            VLog.m8614d(str, "HCallback has bad, other callback = " + hCallback, new Object[0]);
        }
        return z;
    }
}
