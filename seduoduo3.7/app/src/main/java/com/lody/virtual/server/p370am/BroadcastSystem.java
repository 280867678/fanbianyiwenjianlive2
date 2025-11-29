package com.lody.virtual.server.p370am;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.SpecialComponentList;
import com.lody.virtual.helper.collection.ArrayMap;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.PendingResultData;
import com.lody.virtual.server.p371pm.PackageSetting;
import com.lody.virtual.server.p371pm.VAppManagerService;
import com.lody.virtual.server.p371pm.parser.VPackage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mirror.RefObject;
import mirror.android.app.ContextImpl;
import mirror.android.app.LoadedApkHuaWei;
import mirror.android.rms.resource.ReceiverResourceLP;
import mirror.android.rms.resource.ReceiverResourceM;
import mirror.android.rms.resource.ReceiverResourceN;

/* renamed from: com.lody.virtual.server.am.BroadcastSystem */
/* loaded from: classes2.dex */
public class BroadcastSystem {
    public static final int BROADCAST_TIME_OUT = 8500;
    public static final String TAG = "BroadcastSystem";
    public static BroadcastSystem gDefault;
    public final VActivityManagerService mAMS;
    public final VAppManagerService mApp;
    public final Context mContext;
    public final StaticScheduler mScheduler;
    public final TimeoutHandler mTimeoutHandler;
    public final ArrayMap<String, List<BroadcastReceiver>> mReceivers = new ArrayMap<>();
    public final Map<IBinder, BroadcastRecord> mBroadcastRecords = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.BroadcastSystem$BroadcastRecord */
    /* loaded from: classes2.dex */
    public static final class BroadcastRecord {
        public PendingResultData pendingResult;
        public ActivityInfo receiverInfo;
        public int vuid;

        public BroadcastRecord(int i, ActivityInfo activityInfo, PendingResultData pendingResultData) {
            this.vuid = i;
            this.receiverInfo = activityInfo;
            this.pendingResult = pendingResultData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.BroadcastSystem$StaticBroadcastReceiver */
    /* loaded from: classes2.dex */
    public final class StaticBroadcastReceiver extends BroadcastReceiver {
        public int appId;
        public IntentFilter filter;
        public ActivityInfo info;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!BroadcastSystem.this.mApp.isBooting() && (intent.getFlags() & InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE) == 0 && !isInitialStickyBroadcast()) {
                String stringExtra = intent.getStringExtra("_VA_|_privilege_pkg_");
                if (stringExtra == null || this.info.packageName.equals(stringExtra)) {
                    BroadcastReceiver.PendingResult goAsync = goAsync();
                    if (!BroadcastSystem.this.mAMS.handleStaticBroadcast(this.appId, this.info, intent, new PendingResultData(goAsync))) {
                        goAsync.finish();
                    }
                }
            }
        }

        public StaticBroadcastReceiver(int i, ActivityInfo activityInfo, IntentFilter intentFilter) {
            this.appId = i;
            this.info = activityInfo;
            this.filter = intentFilter;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.BroadcastSystem$StaticScheduler */
    /* loaded from: classes2.dex */
    public static final class StaticScheduler extends Handler {
        public StaticScheduler(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.BroadcastSystem$TimeoutHandler */
    /* loaded from: classes2.dex */
    public final class TimeoutHandler extends Handler {
        public TimeoutHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BroadcastRecord broadcastRecord = (BroadcastRecord) BroadcastSystem.this.mBroadcastRecords.remove((IBinder) message.obj);
            if (broadcastRecord != null) {
                VLog.m8609w(BroadcastSystem.TAG, "Broadcast timeout, cancel to dispatch it.", new Object[0]);
                broadcastRecord.pendingResult.finish();
            }
        }
    }

    public BroadcastSystem(Context context, VActivityManagerService vActivityManagerService, VAppManagerService vAppManagerService) {
        this.mContext = context;
        this.mApp = vAppManagerService;
        this.mAMS = vActivityManagerService;
        HandlerThread handlerThread = new HandlerThread("BroadcastThread");
        HandlerThread handlerThread2 = new HandlerThread("BroadcastAnrThread");
        handlerThread.start();
        handlerThread2.start();
        this.mScheduler = new StaticScheduler(handlerThread.getLooper());
        this.mTimeoutHandler = new TimeoutHandler(handlerThread2.getLooper());
        fuckHuaWeiVerifier();
    }

    public static void attach(VActivityManagerService vActivityManagerService, VAppManagerService vAppManagerService) {
        if (gDefault != null) {
            VLog.m8611i(TAG, "Restart All Apps.", new Object[0]);
        }
        gDefault = new BroadcastSystem(VirtualCore.get().getContext(), vActivityManagerService, vAppManagerService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fuckHuaWeiVerifier() {
        Object obj;
        Object obj2;
        if (LoadedApkHuaWei.mReceiverResource != null && (obj = ContextImpl.mPackageInfo.get(this.mContext)) != null && (obj2 = LoadedApkHuaWei.mReceiverResource.get(obj)) != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                Map map = (Map) Reflect.m8619on(obj2).get("mWhiteListMap");
                List list = (List) map.get(0);
                if (list == null) {
                    list = new ArrayList();
                    map.put(0, list);
                }
                list.add(this.mContext.getPackageName());
            } else if (i >= 24) {
                RefObject<List<String>> refObject = ReceiverResourceN.mWhiteList;
                if (refObject != null) {
                    List<String> list2 = refObject.get(obj2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.mContext.getPackageName());
                    if (list2 != null) {
                        arrayList.addAll(list2);
                    }
                    ReceiverResourceN.mWhiteList.set(obj2, arrayList);
                }
            } else {
                RefObject<String[]> refObject2 = ReceiverResourceM.mWhiteList;
                if (refObject2 != null) {
                    LinkedList linkedList = new LinkedList();
                    Collections.addAll(linkedList, refObject2.get(obj2));
                    linkedList.add(this.mContext.getPackageName());
                    ReceiverResourceM.mWhiteList.set(obj2, linkedList.toArray(new String[linkedList.size()]));
                    return;
                }
                RefObject<Object> refObject3 = ReceiverResourceLP.mResourceConfig;
                if (refObject3 != null) {
                    refObject3.set(obj2, null);
                }
            }
        }
    }

    public static BroadcastSystem get() {
        return gDefault;
    }

    public void broadcastFinish(PendingResultData pendingResultData) {
        synchronized (this.mBroadcastRecords) {
            if (this.mBroadcastRecords.remove(pendingResultData.mToken) == null) {
                String str = TAG;
                VLog.m8613e(str, "Unable to find the BroadcastRecord by token: " + pendingResultData.mToken, new Object[0]);
            }
        }
        this.mTimeoutHandler.removeMessages(0, pendingResultData.mToken);
        pendingResultData.finish();
    }

    public void broadcastSent(int i, ActivityInfo activityInfo, PendingResultData pendingResultData) {
        BroadcastRecord broadcastRecord = new BroadcastRecord(i, activityInfo, pendingResultData);
        synchronized (this.mBroadcastRecords) {
            this.mBroadcastRecords.put(pendingResultData.mToken, broadcastRecord);
        }
        Message message = new Message();
        message.obj = pendingResultData.mToken;
        this.mTimeoutHandler.sendMessageDelayed(message, 8500L);
    }

    public void startApp(VPackage vPackage) {
        PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
        Iterator<VPackage.ActivityComponent> it = vPackage.receivers.iterator();
        while (it.hasNext()) {
            VPackage.ActivityComponent next = it.next();
            ActivityInfo activityInfo = next.info;
            List<BroadcastReceiver> list = this.mReceivers.get(vPackage.packageName);
            if (list == null) {
                list = new ArrayList<>();
                this.mReceivers.put(vPackage.packageName, list);
            }
            List<BroadcastReceiver> list2 = list;
            IntentFilter intentFilter = new IntentFilter(String.format("_VA_%s_%s", activityInfo.packageName, activityInfo.name));
            StaticBroadcastReceiver staticBroadcastReceiver = new StaticBroadcastReceiver(packageSetting.appId, activityInfo, intentFilter);
            this.mContext.registerReceiver(staticBroadcastReceiver, intentFilter, null, this.mScheduler);
            list2.add(staticBroadcastReceiver);
            Iterator it2 = next.intents.iterator();
            while (it2.hasNext()) {
                IntentFilter intentFilter2 = new IntentFilter(((VPackage.ActivityIntentInfo) it2.next()).filter);
                SpecialComponentList.protectIntentFilter(intentFilter2);
                StaticBroadcastReceiver staticBroadcastReceiver2 = new StaticBroadcastReceiver(packageSetting.appId, activityInfo, intentFilter2);
                this.mContext.registerReceiver(staticBroadcastReceiver2, intentFilter2, null, this.mScheduler);
                list2.add(staticBroadcastReceiver2);
            }
        }
    }

    public void stopApp(String str) {
        synchronized (this.mBroadcastRecords) {
            Iterator<Map.Entry<IBinder, BroadcastRecord>> it = this.mBroadcastRecords.entrySet().iterator();
            while (it.hasNext()) {
                BroadcastRecord value = it.next().getValue();
                if (value.receiverInfo.packageName.equals(str)) {
                    value.pendingResult.finish();
                    it.remove();
                }
            }
        }
        synchronized (this.mReceivers) {
            List<BroadcastReceiver> list = this.mReceivers.get(str);
            if (list != null) {
                for (BroadcastReceiver broadcastReceiver : list) {
                    this.mContext.unregisterReceiver(broadcastReceiver);
                }
            }
            this.mReceivers.remove(str);
        }
    }
}
