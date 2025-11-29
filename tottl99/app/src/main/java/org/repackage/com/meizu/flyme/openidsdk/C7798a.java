package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.repackage.com.meizu.flyme.openidsdk.a */
/* loaded from: classes2.dex */
public final class C7798a extends BroadcastReceiver {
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
        C7799b.m32820a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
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
            C7799b m32819a = C7799b.m32819a();
            OpenId openId = "oaid".equals(stringExtra) ? m32819a.f28001b : "vaid".equals(stringExtra) ? m32819a.f28003d : "aaid".equals(stringExtra) ? m32819a.f28002c : "udid".equals(stringExtra) ? m32819a.f28000a : null;
            if (openId == null) {
                return;
            }
            openId.mo26496b();
        }
    }
}
