package com.huawei.hms.p321f;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.f.g */
/* loaded from: classes.dex */
public class AutoInitRunnable implements Runnable {

    /* renamed from: a */
    private Context f15638a;

    public AutoInitRunnable(Context context) {
        this.f15638a = context;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007d -> B:17:0x008d). Please submit an issue!!! */
    @Override // java.lang.Runnable
    public void run() {
        try {
            String a = HmsInstanceId.m9328a(this.f15638a).m9327a(C3419n.m8225a(this.f15638a), "HCM");
            if (!TextUtils.isEmpty(a)) {
                HMSLog.m7977b("AutoInit", "Push init succeed");
                try {
                    ApplicationInfo applicationInfo = this.f15638a.getPackageManager().getApplicationInfo(this.f15638a.getPackageName(), 128);
                    if (applicationInfo.metaData == null || applicationInfo.metaData.getString("com.huawei.hms.client.service.name:push") == null) {
                        HMSLog.m7977b("AutoInit", "push kit sdk not exists");
                    } else {
                        Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                        intent.setPackage(this.f15638a.getPackageName());
                        Bundle bundle = new Bundle();
                        bundle.putString("message_type", "new_token");
                        bundle.putString("device_token", a);
                        if (!new RemoteService().m8995a(this.f15638a, bundle, intent)) {
                            HMSLog.m7975d("AutoInit", "start service failed");
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    HMSLog.m7977b("AutoInit", "push kit sdk not exists");
                }
            }
        } catch (Exception e) {
            HMSLog.m7978a("AutoInit", "Push init failed", e);
        }
    }
}
