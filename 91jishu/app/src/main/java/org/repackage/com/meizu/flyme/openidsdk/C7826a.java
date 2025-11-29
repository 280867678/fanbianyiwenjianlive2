package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.repackage.com.meizu.flyme.openidsdk.a */
/* loaded from: classes2.dex */
public final class C7826a extends BroadcastReceiver {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
        if (r0 == 0) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (android.text.TextUtils.equals(r6.getStringExtra("openIdPackage"), r5.getPackageName()) != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
        r1 = true;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        boolean z = false;
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        C7827b.m72a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra != 1) {
            if (intExtra == 2) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
                if (stringArrayListExtra != null) {
                    z = stringArrayListExtra.contains(context.getPackageName());
                }
            }
            if (!z) {
                return;
            }
            String stringExtra = intent.getStringExtra("openIdType");
            C7827b m78a = C7827b.m78a();
            OpenId openId = "oaid".equals(stringExtra) ? m78a.f30850b : "vaid".equals(stringExtra) ? m78a.f30852d : "aaid".equals(stringExtra) ? m78a.f30851c : "udid".equals(stringExtra) ? m78a.f30849a : null;
            if (openId == null) {
                return;
            }
            openId.m90b();
        }
    }
}
