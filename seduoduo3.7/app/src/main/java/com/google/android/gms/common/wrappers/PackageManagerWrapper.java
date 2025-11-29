package com.google.android.gms.common.wrappers;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

@KeepForSdk
/* loaded from: classes.dex */
public class PackageManagerWrapper {

    /* renamed from: a */
    public final Context f20115a;

    public PackageManagerWrapper(Context context) {
        this.f20115a = context;
    }

    @KeepForSdk
    /* renamed from: a */
    public ApplicationInfo m24717a(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f20115a.getPackageManager().getApplicationInfo(str, i);
    }

    @KeepForSdk
    /* renamed from: b */
    public PackageInfo m24715b(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f20115a.getPackageManager().getPackageInfo(str, i);
    }

    /* renamed from: a */
    public final PackageInfo m24716a(String str, int i, int i2) throws PackageManager.NameNotFoundException {
        return this.f20115a.getPackageManager().getPackageInfo(str, 64);
    }

    /* renamed from: a */
    public final String[] m24720a(int i) {
        return this.f20115a.getPackageManager().getPackagesForUid(i);
    }

    @TargetApi(19)
    /* renamed from: a */
    public final boolean m24719a(int i, String str) {
        if (PlatformVersion.m24743c()) {
            try {
                ((AppOpsManager) this.f20115a.getSystemService("appops")).checkPackage(i, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        } else {
            String[] packagesForUid = this.f20115a.getPackageManager().getPackagesForUid(i);
            if (!(str == null || packagesForUid == null)) {
                for (String str2 : packagesForUid) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public int m24718a(String str) {
        return this.f20115a.checkCallingOrSelfPermission(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m24721a() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return InstantApps.m24722a(this.f20115a);
        }
        if (!PlatformVersion.m24739g() || (nameForUid = this.f20115a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f20115a.getPackageManager().isInstantApp(nameForUid);
    }
}
