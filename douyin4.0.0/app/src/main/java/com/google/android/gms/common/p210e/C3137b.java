package com.google.android.gms.common.p210e;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3335v;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.b */
/* loaded from: classes.dex */
public class C3137b {

    /* renamed from: a */
    private final Context f21351a;

    public C3137b(Context context) {
        this.f21351a = context;
    }

    @KeepForSdk
    /* renamed from: a */
    public ApplicationInfo m21762a(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f21351a.getPackageManager().getApplicationInfo(str, i);
    }

    @KeepForSdk
    /* renamed from: b */
    public PackageInfo m21758b(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f21351a.getPackageManager().getPackageInfo(str, i);
    }

    /* renamed from: a */
    public final PackageInfo m21761a(String str, int i, int i2) throws PackageManager.NameNotFoundException {
        return this.f21351a.getPackageManager().getPackageInfo(str, 64);
    }

    /* renamed from: a */
    public final String[] m21765a(int i) {
        return this.f21351a.getPackageManager().getPackagesForUid(i);
    }

    @TargetApi(19)
    /* renamed from: a */
    public final boolean m21764a(int i, String str) {
        if (C3335v.m20987h()) {
            try {
                ((AppOpsManager) this.f21351a.getSystemService("appops")).checkPackage(i, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        } else {
            String[] packagesForUid = this.f21351a.getPackageManager().getPackagesForUid(i);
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
    public int m21763a(String str) {
        return this.f21351a.checkCallingOrSelfPermission(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public int m21760a(String str, String str2) {
        return this.f21351a.getPackageManager().checkPermission(str, str2);
    }

    @KeepForSdk
    /* renamed from: b */
    public CharSequence m21759b(String str) throws PackageManager.NameNotFoundException {
        return this.f21351a.getPackageManager().getApplicationLabel(this.f21351a.getPackageManager().getApplicationInfo(str, 0));
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21766a() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return C3136a.m21767a(this.f21351a);
        }
        if (!C3335v.m20981n() || (nameForUid = this.f21351a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f21351a.getPackageManager().isInstantApp(nameForUid);
    }
}
