package com.tencent.qmsp.sdk.p046g.p051e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.tencent.qmsp.sdk.g.e.a */
/* loaded from: classes2.dex */
public class C3606a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context != null && intent != null) {
            boolean z = false;
            int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
            C3608c.m12039b("shouldUpdateId, notifyFlag : " + intExtra);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
                    if (stringArrayListExtra != null) {
                        boolean contains = stringArrayListExtra.contains(context.getPackageName());
                        if (contains) {
                            C3607b a = C3608c.m12045a().m12040a(intent.getStringExtra("openIdType"));
                            if (a != null) {
                                a.m12046b();
                                return;
                            }
                            return;
                        }
                        z = contains;
                    } else {
                        return;
                    }
                } else {
                    z = true;
                }
                if (intExtra == 0 && z) {
                    C3607b a2 = C3608c.m12045a().m12040a(intent.getStringExtra("openIdType"));
                    if (a2 != null) {
                        a2.m12046b();
                        return;
                    }
                    return;
                }
            } else if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                z = true;
            }
            if (z) {
                C3607b a3 = C3608c.m12045a().m12040a(intent.getStringExtra("openIdType"));
                if (a3 != null) {
                    a3.m12046b();
                }
            }
        }
    }
}
