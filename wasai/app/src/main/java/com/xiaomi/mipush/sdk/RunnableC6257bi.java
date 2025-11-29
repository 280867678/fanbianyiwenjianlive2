package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bi */
/* loaded from: classes2.dex */
public final class RunnableC6257bi implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f23896a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6257bi(Context context) {
        this.f23896a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageInfo packageInfo = this.f23896a.getPackageManager().getPackageInfo(this.f23896a.getPackageName(), 4612);
            C6254bh.m2881c(this.f23896a);
            C6254bh.m2879d(this.f23896a, packageInfo);
            C6254bh.m2880c(this.f23896a, packageInfo);
        } catch (Throwable th) {
            Log.e("ManifestChecker", "", th);
        }
    }
}
