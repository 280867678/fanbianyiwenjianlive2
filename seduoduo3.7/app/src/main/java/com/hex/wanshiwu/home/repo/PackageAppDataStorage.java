package com.hex.wanshiwu.home.repo;

import android.content.pm.ApplicationInfo;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.home.models.PackageAppData;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class PackageAppDataStorage {

    /* renamed from: a */
    public static final PackageAppDataStorage f28651a = new PackageAppDataStorage();

    /* renamed from: b */
    public final Map<String, PackageAppData> f28652b = new HashMap();

    /* renamed from: a */
    public static PackageAppDataStorage m14852a() {
        return f28651a;
    }

    /* renamed from: b */
    public final PackageAppData m14848b(String str) {
        InstalledAppInfo installedAppInfo = VirtualCore.get().getInstalledAppInfo(str, 0);
        if (installedAppInfo == null) {
            return null;
        }
        PackageAppData packageAppData = new PackageAppData(AbstractMovieApplication.getApp(), installedAppInfo);
        synchronized (this.f28652b) {
            this.f28652b.put(str, packageAppData);
        }
        return packageAppData;
    }

    /* renamed from: c */
    public void m14847c(String str) {
        this.f28652b.remove(str);
    }

    /* renamed from: a */
    public PackageAppData m14850a(String str) {
        PackageAppData packageAppData;
        synchronized (this.f28652b) {
            packageAppData = this.f28652b.get(str);
            if (packageAppData == null) {
                packageAppData = m14848b(str);
            }
        }
        return packageAppData;
    }

    /* renamed from: a */
    public PackageAppData m14851a(ApplicationInfo applicationInfo) {
        PackageAppData packageAppData;
        synchronized (this.f28652b) {
            packageAppData = this.f28652b.get(applicationInfo.packageName);
            if (packageAppData == null) {
                packageAppData = m14849b(applicationInfo);
            }
        }
        return packageAppData;
    }

    /* renamed from: b */
    public final PackageAppData m14849b(ApplicationInfo applicationInfo) {
        PackageAppData packageAppData = new PackageAppData(AbstractMovieApplication.getContext(), applicationInfo);
        synchronized (this.f28652b) {
            this.f28652b.put(applicationInfo.packageName, packageAppData);
        }
        return packageAppData;
    }
}
