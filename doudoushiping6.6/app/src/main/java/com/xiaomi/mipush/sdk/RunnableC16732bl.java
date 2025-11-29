package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bl */
/* loaded from: classes3.dex */
public final class RunnableC16732bl implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52563a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16732bl(Context context) {
        this.f52563a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageInfo packageInfo = this.f52563a.getPackageManager().getPackageInfo(this.f52563a.getPackageName(), 4612);
            C16765u.m21503c(this.f52563a);
            C16765u.m21501d(this.f52563a, packageInfo);
            C16765u.m21502c(this.f52563a, packageInfo);
        } catch (Throwable th) {
            Log.e("ManifestChecker", "", th);
        }
    }
}
