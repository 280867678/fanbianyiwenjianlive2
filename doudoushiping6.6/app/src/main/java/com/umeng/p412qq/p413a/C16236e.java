package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.Iterator;

/* renamed from: com.umeng.qq.a.e */
/* loaded from: classes5.dex */
public class C16236e {

    /* renamed from: a */
    private C16227a f50536a;

    /* renamed from: b */
    private C16239h f50537b;

    private C16236e(String str) {
        this.f50537b = new C16239h(str);
        this.f50536a = new C16227a(this.f50537b);
    }

    /* renamed from: a */
    public static C16236e m23516a(String str, Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 0);
            packageManager.getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 0);
            return new C16236e(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public C16239h m23519a() {
        return this.f50537b;
    }

    /* renamed from: a */
    public int m23518a(Activity activity, String str, AbstractC16235d dVar) {
        return m23517a(activity, str, dVar, "");
    }

    /* renamed from: a */
    private int m23517a(Activity activity, String str, AbstractC16235d dVar, String str2) {
        String packageName = activity.getApplicationContext().getPackageName();
        Iterator<ApplicationInfo> it2 = activity.getPackageManager().getInstalledApplications(128).iterator();
        while (it2.hasNext() && !packageName.equals(it2.next().packageName)) {
        }
        C16233b.f50527f = false;
        return this.f50536a.m23532a(activity, str, dVar, false);
    }
}
