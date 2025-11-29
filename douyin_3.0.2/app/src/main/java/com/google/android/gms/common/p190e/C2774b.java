package com.google.android.gms.common.p190e;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2972v;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.b */
/* loaded from: classes.dex */
public class C2774b {

    /* renamed from: a */
    private final Context f19325a;

    public C2774b(Context context) {
        this.f19325a = context;
    }

    @KeepForSdk
    /* renamed from: a */
    public ApplicationInfo m19177a(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f19325a.getPackageManager().getApplicationInfo(str, i);
    }

    @KeepForSdk
    /* renamed from: b */
    public PackageInfo m19173b(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f19325a.getPackageManager().getPackageInfo(str, i);
    }

    /* renamed from: a */
    public final PackageInfo m19176a(String str, int i, int i2) throws PackageManager.NameNotFoundException {
        return this.f19325a.getPackageManager().getPackageInfo(str, 64);
    }

    /* renamed from: a */
    public final String[] m19180a(int i) {
        return this.f19325a.getPackageManager().getPackagesForUid(i);
    }

    @TargetApi(19)
    /* renamed from: a */
    public final boolean m19179a(int i, String str) {
        if (C2972v.m18402h()) {
            try {
                ((AppOpsManager) this.f19325a.getSystemService("appops")).checkPackage(i, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        } else {
            String[] packagesForUid = this.f19325a.getPackageManager().getPackagesForUid(i);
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
    public int m19178a(String str) {
        return this.f19325a.checkCallingOrSelfPermission(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public int m19175a(String str, String str2) {
        return this.f19325a.getPackageManager().checkPermission(str, str2);
    }

    @KeepForSdk
    /* renamed from: b */
    public CharSequence m19174b(String str) throws PackageManager.NameNotFoundException {
        return this.f19325a.getPackageManager().getApplicationLabel(this.f19325a.getPackageManager().getApplicationInfo(str, 0));
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m19181a() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return C2773a.m19182a(this.f19325a);
        }
        if (!C2972v.m18396n() || (nameForUid = this.f19325a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f19325a.getPackageManager().isInstantApp(nameForUid);
    }
}
