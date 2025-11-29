package com.vivo.push.p420c;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.vivo.push.p424g.C4598s;
import java.util.List;
import java.util.Map;

/* compiled from: OnNotificationClickTask.java */
/* renamed from: com.vivo.push.c.ac */
/* loaded from: classes2.dex */
final class RunnableC4581ac implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f19091a;

    /* renamed from: b */
    final /* synthetic */ Map f19092b;

    /* renamed from: c */
    final /* synthetic */ OnNotificationClickTask f19093c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4581ac(OnNotificationClickTask abVar, Context context, Map map) {
        this.f19093c = abVar;
        this.f19091a = context;
        this.f19092b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String packageName = this.f19091a.getPackageName();
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.f19091a.getSystemService("activity")).getRunningTasks(100);
            if (runningTasks != null) {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                    ComponentName componentName = runningTaskInfo.topActivity;
                    if (componentName.getPackageName().equals(packageName)) {
                        C4598s.m5122d("OnNotificationClickTask", "topClassName=" + componentName.getClassName());
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        intent.setFlags(335544320);
                        OnNotificationClickTask.m5360b(intent, this.f19092b);
                        this.f19091a.startActivity(intent);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            C4598s.m5132a("OnNotificationClickTask", "start recentIntent is error", e);
        }
        Intent launchIntentForPackage = this.f19091a.getPackageManager().getLaunchIntentForPackage(this.f19091a.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(268435456);
            OnNotificationClickTask.m5360b(launchIntentForPackage, this.f19092b);
            this.f19091a.startActivity(launchIntentForPackage);
            return;
        }
        C4598s.m5133a("OnNotificationClickTask", "LaunchIntent is null");
    }
}
