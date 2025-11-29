package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.mipush.sdk.n */
/* loaded from: classes3.dex */
final class RunnableC16755n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String[] f52647a;

    /* renamed from: b */
    final /* synthetic */ Context f52648b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16755n(String[] strArr, Context context) {
        this.f52647a = strArr;
        this.f52648b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        PackageInfo packageInfo;
        try {
            for (String str : this.f52647a) {
                if (!TextUtils.isEmpty(str) && (packageInfo = this.f52648b.getPackageManager().getPackageInfo(str, 4)) != null) {
                    AbstractC16744j.m21616b(this.f52648b, packageInfo);
                }
            }
        } catch (Throwable th) {
            AbstractC16662c.m22020a(th);
        }
    }
}
