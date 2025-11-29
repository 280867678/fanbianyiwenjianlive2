package com.vivo.push.p420c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p419b.OnChangePushStatusReceiveCommand;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.PushPackageUtils;
import com.vivo.push.sdk.CommandWorker;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.n */
/* loaded from: classes2.dex */
public final class OnChangePushStatusReceiveTask extends PushClientTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OnChangePushStatusReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    /* renamed from: a */
    public static boolean m5351a(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (queryIntentServices == null || queryIntentServices.size() <= 0) {
            C4598s.m5133a("OnChangePushStatusTask", "enableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, queryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) != 1) {
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
            C4598s.m5122d("OnChangePushStatusTask", "enableService push service.");
            return true;
        }
        C4598s.m5122d("OnChangePushStatusTask", "push service has enabled");
        return false;
    }

    /* renamed from: b */
    public static boolean m5350b(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (queryIntentServices == null || queryIntentServices.size() <= 0) {
            C4598s.m5133a("OnChangePushStatusTask", "disableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, queryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) != 2) {
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
            C4598s.m5122d("OnChangePushStatusTask", "disableService push service.");
            return true;
        }
        C4598s.m5122d("OnChangePushStatusTask", "push service has disabled");
        return false;
    }

    /* renamed from: c */
    private static List<ResolveInfo> m5349c(Context context) {
        List<ResolveInfo> list;
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        try {
            list = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            list = null;
        }
        if (list != null && list.size() > 0) {
            return list;
        }
        Intent intent2 = new Intent("com.vivo.pushclient.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        try {
            return context.getPackageManager().queryBroadcastReceivers(intent2, 576);
        } catch (Exception unused2) {
            return list;
        }
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        if (!this.f19297b.getPackageName().equals(PushPackageUtils.m5112b(this.f19297b))) {
            OnChangePushStatusReceiveCommand hVar = (OnChangePushStatusReceiveCommand) mVar;
            int a = hVar.m5390a();
            int k_ = hVar.m5389k_();
            C4598s.m5122d("OnChangePushStatusTask", "OnChangePushStatusTask serviceStatus is " + a + " ; receiverStatus is " + k_);
            if (a == 2) {
                m5350b(this.f19297b);
            } else if (a == 1) {
                m5351a(this.f19297b);
            } else if (a == 0) {
                Context context = this.f19297b;
                Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
                if (queryIntentServices == null || queryIntentServices.size() <= 0) {
                    C4598s.m5133a("OnChangePushStatusTask", "defaultService error: can not find push service.");
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    ComponentName componentName = new ComponentName(context, queryIntentServices.get(0).serviceInfo.name);
                    if (packageManager.getComponentEnabledSetting(componentName) != 0) {
                        packageManager.setComponentEnabledSetting(componentName, 0, 1);
                        C4598s.m5122d("OnChangePushStatusTask", "defaultService push service.");
                    } else {
                        C4598s.m5122d("OnChangePushStatusTask", "push service has defaulted");
                    }
                }
            }
            if (k_ == 2) {
                Context context2 = this.f19297b;
                List<ResolveInfo> c = m5349c(context2);
                if (c == null || c.size() <= 0) {
                    C4598s.m5133a("OnChangePushStatusTask", "disableReceiver error: can not find push service.");
                } else {
                    String str = c.get(0).activityInfo.name;
                    if (TextUtils.isEmpty(str)) {
                        C4598s.m5122d("OnChangePushStatusTask", "disableReceiver error: className is null. ");
                    } else {
                        PackageManager packageManager2 = context2.getPackageManager();
                        ComponentName componentName2 = new ComponentName(context2, str);
                        if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                            packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                            C4598s.m5122d("OnChangePushStatusTask", "push service disableReceiver ");
                        } else {
                            C4598s.m5122d("OnChangePushStatusTask", "push service has disableReceiver ");
                        }
                    }
                }
                CommandWorker.m5043a().m5039b();
            } else if (k_ == 1) {
                Context context3 = this.f19297b;
                List<ResolveInfo> c2 = m5349c(context3);
                if (c2 == null || c2.size() <= 0) {
                    C4598s.m5133a("OnChangePushStatusTask", "enableReceiver error: can not find push service.");
                    return;
                }
                String str2 = c2.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str2)) {
                    C4598s.m5122d("OnChangePushStatusTask", "enableReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager3 = context3.getPackageManager();
                ComponentName componentName3 = new ComponentName(context3, str2);
                if (packageManager3.getComponentEnabledSetting(componentName3) != 1) {
                    packageManager3.setComponentEnabledSetting(componentName3, 1, 1);
                    C4598s.m5122d("OnChangePushStatusTask", "push service enableReceiver ");
                    return;
                }
                C4598s.m5122d("OnChangePushStatusTask", "push service has enableReceiver ");
            } else if (k_ == 0) {
                Context context4 = this.f19297b;
                List<ResolveInfo> c3 = m5349c(context4);
                if (c3 == null || c3.size() <= 0) {
                    C4598s.m5133a("OnChangePushStatusTask", "defaultReceiver error: can not find push service.");
                    return;
                }
                String str3 = c3.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str3)) {
                    C4598s.m5122d("OnChangePushStatusTask", "defaultReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager4 = context4.getPackageManager();
                ComponentName componentName4 = new ComponentName(context4, str3);
                if (packageManager4.getComponentEnabledSetting(componentName4) != 0) {
                    packageManager4.setComponentEnabledSetting(componentName4, 0, 1);
                    C4598s.m5122d("OnChangePushStatusTask", "push service defaultReceiver ");
                    return;
                }
                C4598s.m5122d("OnChangePushStatusTask", "push service has defaulted");
            }
        }
    }
}
