package com.lody.virtual.server.p370am;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.VirtualRuntime;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.helper.utils.ArrayUtils;
import com.lody.virtual.helper.utils.ClassUtils;
import com.lody.virtual.helper.utils.ComponentUtils;
import com.lody.virtual.remote.AppTaskInfo;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.StubActivityRecord;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import mirror.android.app.ActivityManagerNative;
import mirror.android.app.ActivityThread;
import mirror.android.app.IActivityManager;
import mirror.android.app.IApplicationThread;

/* renamed from: com.lody.virtual.server.am.ActivityStack */
/* loaded from: classes2.dex */
public class ActivityStack {
    public final VActivityManagerService mService;
    public final SparseArray<TaskRecord> mHistory = new SparseArray<>();
    public final ActivityManager mAM = (ActivityManager) VirtualCore.get().getContext().getSystemService(ServiceManagerNative.ACTIVITY);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lody.virtual.server.am.ActivityStack$2 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C45582 {
        public static final /* synthetic */ int[] $SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget;
        public static final /* synthetic */ int[] $SwitchMap$com$lody$virtual$server$am$ActivityStack$ReuseTarget = new int[ReuseTarget.values().length];

        static {
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ReuseTarget[ReuseTarget.AFFINITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ReuseTarget[ReuseTarget.DOCUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ReuseTarget[ReuseTarget.CURRENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget = new int[ClearTarget.values().length];
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget[ClearTarget.TASK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget[ClearTarget.SPEC_ACTIVITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget[ClearTarget.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.ActivityStack$ClearTarget */
    /* loaded from: classes2.dex */
    public enum ClearTarget {
        NOTHING,
        SPEC_ACTIVITY,
        TASK(true),
        TOP(true);
        
        public boolean deliverIntent;

        ClearTarget() {
            this(false);
        }

        ClearTarget(boolean z) {
            this.deliverIntent = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.ActivityStack$ReuseTarget */
    /* loaded from: classes2.dex */
    public enum ReuseTarget {
        CURRENT,
        AFFINITY,
        DOCUMENT,
        MULTIPLE
    }

    public ActivityStack(VActivityManagerService vActivityManagerService) {
        this.mService = vActivityManagerService;
    }

    public static boolean containFlags(Intent intent, int i) {
        return (intent.getFlags() & i) != 0;
    }

    private void deliverNewIntentLocked(ActivityRecord activityRecord, ActivityRecord activityRecord2, Intent intent) {
        if (activityRecord2 != null) {
            try {
                activityRecord2.process.client.scheduleNewIntent(activityRecord != null ? activityRecord.component.getPackageName() : "android", activityRecord2.token, intent);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (NullPointerException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String fetchStubActivity(int r10, android.content.pm.ActivityInfo r11) {
        /*
            r9 = this;
            r0 = 0
            mirror.RefStaticObject<int[]> r1 = mirror.com.android.internal.R_Hide.styleable.Window     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L7a
            int[] r1 = (int[]) r1     // Catch: java.lang.Throwable -> L7a
            mirror.RefStaticInt r2 = mirror.com.android.internal.R_Hide.styleable.Window_windowIsTranslucent     // Catch: java.lang.Throwable -> L7a
            int r2 = r2.get()     // Catch: java.lang.Throwable -> L7a
            mirror.RefStaticInt r3 = mirror.com.android.internal.R_Hide.styleable.Window_windowIsFloating     // Catch: java.lang.Throwable -> L7a
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L7a
            mirror.RefStaticInt r4 = mirror.com.android.internal.R_Hide.styleable.Window_windowShowWallpaper     // Catch: java.lang.Throwable -> L7a
            int r4 = r4.get()     // Catch: java.lang.Throwable -> L7a
            com.lody.virtual.server.am.AttributeCache r5 = com.lody.virtual.server.p370am.AttributeCache.instance()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r6 = r11.packageName     // Catch: java.lang.Throwable -> L7a
            int r7 = r11.theme     // Catch: java.lang.Throwable -> L7a
            com.lody.virtual.server.am.AttributeCache$Entry r5 = r5.get(r6, r7, r1)     // Catch: java.lang.Throwable -> L7a
            if (r5 == 0) goto L47
            android.content.res.TypedArray r6 = r5.array     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L47
            android.content.res.TypedArray r11 = r5.array     // Catch: java.lang.Throwable -> L7a
            boolean r11 = r11.getBoolean(r4, r0)     // Catch: java.lang.Throwable -> L7a
            android.content.res.TypedArray r1 = r5.array     // Catch: java.lang.Throwable -> L45
            boolean r1 = r1.getBoolean(r2, r0)     // Catch: java.lang.Throwable -> L45
            android.content.res.TypedArray r2 = r5.array     // Catch: java.lang.Throwable -> L43
            boolean r2 = r2.getBoolean(r3, r0)     // Catch: java.lang.Throwable -> L43
            r8 = r2
            r2 = r11
            r11 = r8
            goto L82
        L43:
            r2 = move-exception
            goto L7d
        L45:
            r2 = move-exception
            goto L7c
        L47:
            com.lody.virtual.client.core.VirtualCore r5 = com.lody.virtual.client.core.VirtualCore.get()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r6 = r11.packageName     // Catch: java.lang.Throwable -> L7a
            android.content.res.Resources r5 = r5.getResources(r6)     // Catch: java.lang.Throwable -> L7a
            android.content.res.Resources$Theme r5 = r5.newTheme()     // Catch: java.lang.Throwable -> L7a
            int r11 = r11.theme     // Catch: java.lang.Throwable -> L7a
            android.content.res.TypedArray r11 = r5.obtainStyledAttributes(r11, r1)     // Catch: java.lang.Throwable -> L7a
            if (r11 == 0) goto L76
            boolean r1 = r11.getBoolean(r4, r0)     // Catch: java.lang.Throwable -> L7a
            boolean r2 = r11.getBoolean(r2, r0)     // Catch: java.lang.Throwable -> L73
            boolean r11 = r11.getBoolean(r3, r0)     // Catch: java.lang.Throwable -> L6d
            r8 = r2
            r2 = r1
            r1 = r8
            goto L82
        L6d:
            r11 = move-exception
            r8 = r2
            r2 = r11
            r11 = r1
            r1 = r8
            goto L7d
        L73:
            r2 = move-exception
            r11 = r1
            goto L7c
        L76:
            r11 = 0
            r1 = 0
            r2 = 0
            goto L82
        L7a:
            r2 = move-exception
            r11 = 0
        L7c:
            r1 = 0
        L7d:
            r2.printStackTrace()
            r2 = r11
            r11 = 0
        L82:
            if (r11 != 0) goto L88
            if (r1 != 0) goto L88
            if (r2 == 0) goto L89
        L88:
            r0 = 1
        L89:
            if (r0 == 0) goto L90
            java.lang.String r10 = com.lody.virtual.client.stub.VASettings.getStubDialogName(r10)
            return r10
        L90:
            java.lang.String r10 = com.lody.virtual.client.stub.VASettings.getStubActivityName(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.server.p370am.ActivityStack.fetchStubActivity(int, android.content.pm.ActivityInfo):java.lang.String");
    }

    private ActivityRecord findActivityByToken(int i, IBinder iBinder) {
        ActivityRecord activityRecord = null;
        if (iBinder != null) {
            for (int i2 = 0; i2 < this.mHistory.size(); i2++) {
                TaskRecord valueAt = this.mHistory.valueAt(i2);
                if (valueAt.userId == i) {
                    synchronized (valueAt.activities) {
                        for (ActivityRecord activityRecord2 : valueAt.activities) {
                            if (activityRecord2.token == iBinder) {
                                activityRecord = activityRecord2;
                            }
                        }
                    }
                }
            }
        }
        return activityRecord;
    }

    private TaskRecord findTaskByAffinityLocked(int i, String str) {
        for (int i2 = 0; i2 < this.mHistory.size(); i2++) {
            TaskRecord valueAt = this.mHistory.valueAt(i2);
            if (i == valueAt.userId && str.equals(valueAt.affinity)) {
                return valueAt;
            }
        }
        return null;
    }

    private TaskRecord findTaskByIntentLocked(int i, Intent intent) {
        for (int i2 = 0; i2 < this.mHistory.size(); i2++) {
            TaskRecord valueAt = this.mHistory.valueAt(i2);
            if (intent.getComponent() != null && i == valueAt.userId && valueAt.taskRoot != null && intent.getComponent().equals(valueAt.taskRoot.getComponent())) {
                return valueAt;
            }
        }
        return null;
    }

    private boolean markTaskByClearTarget(TaskRecord taskRecord, ClearTarget clearTarget, ComponentName componentName) {
        boolean z;
        int i;
        synchronized (taskRecord.activities) {
            int i2 = C45582.$SwitchMap$com$lody$virtual$server$am$ActivityStack$ClearTarget[clearTarget.ordinal()];
            z = false;
            if (i2 == 1) {
                for (ActivityRecord activityRecord : taskRecord.activities) {
                    activityRecord.marked = true;
                    z = true;
                }
            } else if (i2 == 2) {
                for (ActivityRecord activityRecord2 : taskRecord.activities) {
                    if (activityRecord2.component.equals(componentName)) {
                        activityRecord2.marked = true;
                        z = true;
                    }
                }
            } else if (i2 == 3) {
                int size = taskRecord.activities.size();
                while (true) {
                    i = size - 1;
                    if (size <= 0) {
                        break;
                    } else if (taskRecord.activities.get(i).component.equals(componentName)) {
                        z = true;
                        break;
                    } else {
                        size = i;
                    }
                }
                if (z) {
                    while (true) {
                        int i3 = i + 1;
                        if (i >= taskRecord.activities.size() - 1) {
                            break;
                        }
                        taskRecord.activities.get(i3).marked = true;
                        i = i3;
                    }
                }
            }
        }
        return z;
    }

    private void optimizeTasksLocked() {
        ArrayList arrayList = new ArrayList(this.mAM.getRecentTasks(Integer.MAX_VALUE, 3));
        int size = this.mHistory.size();
        while (true) {
            int i = size - 1;
            if (size > 0) {
                TaskRecord valueAt = this.mHistory.valueAt(i);
                ListIterator listIterator = arrayList.listIterator();
                boolean z = false;
                while (true) {
                    if (listIterator.hasNext()) {
                        if (((ActivityManager.RecentTaskInfo) listIterator.next()).id == valueAt.taskId) {
                            z = true;
                            listIterator.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z) {
                    this.mHistory.removeAt(i);
                }
                size = i;
            } else {
                return;
            }
        }
    }

    private void realStartActivitiesLocked(IBinder iBinder, Intent[] intentArr, String[] strArr, Bundle bundle) {
        Class<?>[] paramList = IActivityManager.startActivities.paramList();
        Object[] objArr = new Object[paramList.length];
        if (paramList[0] == IApplicationThread.TYPE) {
            objArr[0] = ActivityThread.getApplicationThread.call(VirtualCore.mainThread(), new Object[0]);
        }
        int protoIndexOf = ArrayUtils.protoIndexOf(paramList, String.class);
        int protoIndexOf2 = ArrayUtils.protoIndexOf(paramList, Intent[].class);
        int protoIndexOf3 = ArrayUtils.protoIndexOf(paramList, IBinder.class, 2);
        int protoIndexOf4 = ArrayUtils.protoIndexOf(paramList, Bundle.class);
        int i = protoIndexOf2 + 1;
        if (protoIndexOf != -1) {
            objArr[protoIndexOf] = VirtualCore.get().getHostPkg();
        }
        objArr[protoIndexOf2] = intentArr;
        objArr[protoIndexOf3] = iBinder;
        objArr[i] = strArr;
        objArr[protoIndexOf4] = bundle;
        ClassUtils.fixArgs(paramList, objArr);
        IActivityManager.startActivities.call(ActivityManagerNative.getDefault.call(new Object[0]), objArr);
    }

    private void realStartActivityLocked(IBinder iBinder, Intent intent, String str, int i, Bundle bundle) {
        Class<?>[] paramList = IActivityManager.startActivity.paramList();
        Object[] objArr = new Object[paramList.length];
        if (paramList[0] == IApplicationThread.TYPE) {
            objArr[0] = ActivityThread.getApplicationThread.call(VirtualCore.mainThread(), new Object[0]);
        }
        int protoIndexOf = ArrayUtils.protoIndexOf(paramList, Intent.class);
        int protoIndexOf2 = ArrayUtils.protoIndexOf(paramList, IBinder.class, 2);
        int protoIndexOf3 = ArrayUtils.protoIndexOf(paramList, Bundle.class);
        int i2 = protoIndexOf + 1;
        objArr[protoIndexOf] = intent;
        objArr[protoIndexOf2] = iBinder;
        objArr[protoIndexOf2 + 1] = str;
        objArr[protoIndexOf2 + 2] = Integer.valueOf(i);
        if (protoIndexOf3 != -1) {
            objArr[protoIndexOf3] = bundle;
        }
        objArr[i2] = intent.getType();
        if (Build.VERSION.SDK_INT >= 18) {
            objArr[protoIndexOf - 1] = VirtualCore.get().getHostPkg();
        }
        ClassUtils.fixArgs(paramList, objArr);
        IActivityManager.startActivity.call(ActivityManagerNative.getDefault.call(new Object[0]), objArr);
    }

    public static void removeFlags(Intent intent, int i) {
        intent.setFlags((~i) & intent.getFlags());
    }

    private void scheduleFinishMarkedActivityLocked() {
        int size = this.mHistory.size();
        while (true) {
            int i = size - 1;
            if (size > 0) {
                for (final ActivityRecord activityRecord : this.mHistory.valueAt(i).activities) {
                    if (activityRecord.marked) {
                        VirtualRuntime.getUIHandler().post(new Runnable() { // from class: com.lody.virtual.server.am.ActivityStack.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    activityRecord.process.client.finishActivity(activityRecord.token);
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                }
                size = i;
            } else {
                return;
            }
        }
    }

    private Intent[] startActivitiesProcess(int i, Intent[] intentArr, ActivityInfo[] activityInfoArr, ActivityRecord activityRecord) {
        Intent[] intentArr2 = new Intent[intentArr.length];
        for (int i2 = 0; i2 < intentArr.length; i2++) {
            intentArr2[i2] = startActivityProcess(i, activityRecord, intentArr[i2], activityInfoArr[i2]);
        }
        return intentArr2;
    }

    private void startActivityFromSourceTask(TaskRecord taskRecord, Intent intent, ActivityInfo activityInfo, String str, int i, Bundle bundle) {
        ActivityRecord activityRecord;
        if (taskRecord.activities.isEmpty()) {
            activityRecord = null;
        } else {
            List<ActivityRecord> list = taskRecord.activities;
            activityRecord = list.get(list.size() - 1);
        }
        if (activityRecord != null && startActivityProcess(taskRecord.userId, activityRecord, intent, activityInfo) != null) {
            realStartActivityLocked(activityRecord.token, intent, str, i, bundle);
        }
    }

    private void startActivityInNewTaskLocked(int i, Intent intent, ActivityInfo activityInfo, Bundle bundle) {
        Intent startActivityProcess = startActivityProcess(i, null, intent, activityInfo);
        if (startActivityProcess != null) {
            startActivityProcess.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            startActivityProcess.addFlags(134217728);
            startActivityProcess.addFlags(2097152);
            if (Build.VERSION.SDK_INT < 21) {
                startActivityProcess.addFlags(SKWinNTUtils.MEM_RESET);
            } else {
                startActivityProcess.addFlags(SKWinNTUtils.MEM_RESET);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                VirtualCore.get().getContext().startActivity(startActivityProcess, bundle);
            } else {
                VirtualCore.get().getContext().startActivity(startActivityProcess);
            }
        }
    }

    private Intent startActivityProcess(int i, ActivityRecord activityRecord, Intent intent, ActivityInfo activityInfo) {
        Intent intent2 = new Intent(intent);
        ProcessRecord startProcessIfNeedLocked = this.mService.startProcessIfNeedLocked(activityInfo.processName, i, activityInfo.packageName);
        ComponentName componentName = null;
        if (startProcessIfNeedLocked == null) {
            return null;
        }
        Intent intent3 = new Intent();
        intent3.setClassName(VirtualCore.get().getHostPkg(), fetchStubActivity(startProcessIfNeedLocked.vpid, activityInfo));
        ComponentName component = intent2.getComponent();
        if (component == null) {
            component = ComponentUtils.toComponentName(activityInfo);
        }
        intent3.setType(component.flattenToString());
        if (activityRecord != null) {
            componentName = activityRecord.component;
        }
        new StubActivityRecord(intent2, activityInfo, componentName, i).saveToIntent(intent3);
        return intent3;
    }

    public static ActivityRecord topActivityInTask(TaskRecord taskRecord) {
        synchronized (taskRecord.activities) {
            for (int size = taskRecord.activities.size() - 1; size >= 0; size--) {
                ActivityRecord activityRecord = taskRecord.activities.get(size);
                if (!activityRecord.marked) {
                    return activityRecord;
                }
            }
            return null;
        }
    }

    public ComponentName getActivityClassForToken(int i, IBinder iBinder) {
        synchronized (this.mHistory) {
            ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken == null) {
                return null;
            }
            return findActivityByToken.component;
        }
    }

    public ComponentName getCallingActivity(int i, IBinder iBinder) {
        synchronized (this.mHistory) {
            ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken == null) {
                return null;
            }
            return findActivityByToken.caller != null ? findActivityByToken.caller : findActivityByToken.component;
        }
    }

    public String getCallingPackage(int i, IBinder iBinder) {
        synchronized (this.mHistory) {
            ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken == null) {
                return "android";
            }
            return findActivityByToken.caller != null ? findActivityByToken.caller.getPackageName() : "android";
        }
    }

    public String getPackageForToken(int i, IBinder iBinder) {
        synchronized (this.mHistory) {
            ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken == null) {
                return null;
            }
            return findActivityByToken.component.getPackageName();
        }
    }

    public AppTaskInfo getTaskInfo(int i) {
        synchronized (this.mHistory) {
            TaskRecord taskRecord = this.mHistory.get(i);
            if (taskRecord == null) {
                return null;
            }
            return taskRecord.getAppTaskInfo();
        }
    }

    public void onActivityCreated(ProcessRecord processRecord, ComponentName componentName, ComponentName componentName2, IBinder iBinder, Intent intent, String str, int i, int i2, int i3) {
        synchronized (this.mHistory) {
            optimizeTasksLocked();
            TaskRecord taskRecord = this.mHistory.get(i);
            if (taskRecord == null) {
                taskRecord = new TaskRecord(i, processRecord.userId, str, intent);
                this.mHistory.put(i, taskRecord);
            }
            TaskRecord taskRecord2 = taskRecord;
            ActivityRecord activityRecord = new ActivityRecord(taskRecord2, componentName, componentName2, iBinder, processRecord.userId, processRecord, i2, i3, str);
            synchronized (taskRecord2.activities) {
                taskRecord2.activities.add(activityRecord);
            }
        }
    }

    public ActivityRecord onActivityDestroyed(int i, IBinder iBinder) {
        ActivityRecord findActivityByToken;
        synchronized (this.mHistory) {
            optimizeTasksLocked();
            findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken != null) {
                synchronized (findActivityByToken.task.activities) {
                    findActivityByToken.task.activities.remove(findActivityByToken);
                }
            }
        }
        return findActivityByToken;
    }

    public void onActivityResumed(int i, IBinder iBinder) {
        synchronized (this.mHistory) {
            optimizeTasksLocked();
            ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
            if (findActivityByToken != null) {
                synchronized (findActivityByToken.task.activities) {
                    findActivityByToken.task.activities.remove(findActivityByToken);
                    findActivityByToken.task.activities.add(findActivityByToken);
                }
            }
        }
    }

    public void processDied(ProcessRecord processRecord) {
        synchronized (this.mHistory) {
            optimizeTasksLocked();
            int size = this.mHistory.size();
            while (true) {
                int i = size - 1;
                if (size > 0) {
                    TaskRecord valueAt = this.mHistory.valueAt(i);
                    synchronized (valueAt.activities) {
                        Iterator<ActivityRecord> it = valueAt.activities.iterator();
                        while (it.hasNext()) {
                            if (it.next().process.pid == processRecord.pid) {
                                it.remove();
                                if (valueAt.activities.isEmpty()) {
                                    this.mHistory.remove(valueAt.taskId);
                                }
                            }
                        }
                    }
                    size = i;
                }
            }
        }
    }

    public int startActivitiesLocked(int i, Intent[] intentArr, ActivityInfo[] activityInfoArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        TaskRecord taskRecord;
        optimizeTasksLocked();
        ReuseTarget reuseTarget = ReuseTarget.CURRENT;
        Intent intent = intentArr[0];
        ActivityInfo activityInfo = activityInfoArr[0];
        ActivityRecord findActivityByToken = findActivityByToken(i, iBinder);
        if (findActivityByToken != null && findActivityByToken.launchMode == 3) {
            intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        }
        if (containFlags(intent, 67108864)) {
            removeFlags(intent, VParceledListSlice.MAX_FIRST_IPC_SIZE);
        }
        if (containFlags(intent, SKWinNTUtils.MEM_RELEASE) && !containFlags(intent, InstalledAppInfo.FLAG_XPOSED_MODULE)) {
            removeFlags(intent, SKWinNTUtils.MEM_RELEASE);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            int i2 = activityInfo.documentLaunchMode;
            if (i2 == 1) {
                reuseTarget = ReuseTarget.DOCUMENT;
            } else if (i2 == 2) {
                reuseTarget = ReuseTarget.MULTIPLE;
            }
        }
        if (containFlags(intent, InstalledAppInfo.FLAG_XPOSED_MODULE)) {
            reuseTarget = containFlags(intent, 134217728) ? ReuseTarget.MULTIPLE : ReuseTarget.AFFINITY;
        } else if (activityInfo.launchMode == 2) {
            reuseTarget = containFlags(intent, 134217728) ? ReuseTarget.MULTIPLE : ReuseTarget.AFFINITY;
        }
        if (findActivityByToken == null && reuseTarget == ReuseTarget.CURRENT) {
            reuseTarget = ReuseTarget.AFFINITY;
        }
        String taskAffinity = ComponentUtils.getTaskAffinity(activityInfo);
        if (reuseTarget == ReuseTarget.AFFINITY) {
            taskRecord = findTaskByAffinityLocked(i, taskAffinity);
        } else if (reuseTarget == ReuseTarget.CURRENT) {
            taskRecord = findActivityByToken.task;
        } else {
            taskRecord = reuseTarget == ReuseTarget.DOCUMENT ? findTaskByIntentLocked(i, intent) : null;
        }
        Intent[] startActivitiesProcess = startActivitiesProcess(i, intentArr, activityInfoArr, findActivityByToken);
        if (taskRecord == null) {
            realStartActivitiesLocked(null, startActivitiesProcess, strArr, bundle);
        } else {
            ActivityRecord activityRecord = topActivityInTask(taskRecord);
            if (activityRecord != null) {
                realStartActivitiesLocked(activityRecord.token, startActivitiesProcess, strArr, bundle);
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
        if (containFlags(r19, 536870912) != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int startActivityLocked(int r18, android.content.Intent r19, android.content.pm.ActivityInfo r20, android.os.IBinder r21, android.os.Bundle r22, java.lang.String r23, int r24) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.server.p370am.ActivityStack.startActivityLocked(int, android.content.Intent, android.content.pm.ActivityInfo, android.os.IBinder, android.os.Bundle, java.lang.String, int):int");
    }
}
