package com.hex.wanshiwu.sys;

import android.content.pm.PackageInfo;
import android.util.Log;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.abs.ui.VUiKit;
import com.hex.wanshiwu.home.models.AppData;
import com.hex.wanshiwu.home.models.AppInfoLite;
import com.hex.wanshiwu.home.models.MultiplePackageAppData;
import com.hex.wanshiwu.home.models.PackageAppData;
import com.hex.wanshiwu.home.repo.PackageAppDataStorage;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.helper.utils.DeviceUtil;
import com.lody.virtual.p369os.VUserManager;
import com.lody.virtual.remote.InstallResult;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.IOException;
import org.jdeferred.DoneCallback;
import org.jdeferred.FailCallback;

/* loaded from: classes2.dex */
public class Installd {

    /* renamed from: a */
    public static final String f28705a = "Installd";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.hex.wanshiwu.sys.Installd$1AddResult  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class C1AddResult {

        /* renamed from: a */
        public PackageAppData f28706a;

        /* renamed from: b */
        public int f28707b;

        /* renamed from: c */
        public boolean f28708c;
    }

    /* loaded from: classes2.dex */
    public interface UpdateListener {
        /* renamed from: a */
        void mo8877a(AppData appData);

        /* renamed from: a */
        void mo8873a(String str);
    }

    /* renamed from: a */
    public static void m14750a(final AppInfoLite appInfoLite, final UpdateListener updateListener) {
        final C1AddResult r0 = new C1AddResult();
        VUiKit.m14977a().m347b(new Runnable() { // from class: c.c.a.e.d
            @Override // java.lang.Runnable
            public final void run() {
                Installd.m14751a(AppInfoLite.this, r0, updateListener);
            }
        }).mo329a(new DoneCallback() { // from class: c.c.a.e.b
            @Override // org.jdeferred.DoneCallback
            /* renamed from: a */
            public final void mo314a(Object obj) {
                Installd.m14749a(Installd.C1AddResult.this, appInfoLite, (Void) obj);
            }
        }).mo326b(new DoneCallback() { // from class: c.c.a.e.c
            @Override // org.jdeferred.DoneCallback
            /* renamed from: a */
            public final void mo314a(Object obj) {
                Installd.m14748a(Installd.C1AddResult.this, updateListener, appInfoLite, (Void) obj);
            }
        }).mo328a(new FailCallback() { // from class: c.c.a.e.e
            @Override // org.jdeferred.FailCallback
            /* renamed from: a */
            public final void mo312a(Object obj) {
                Installd.m14747a(Installd.UpdateListener.this, (Throwable) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m14751a(AppInfoLite appInfoLite, C1AddResult r6, UpdateListener updateListener) {
        Log.d(f28705a, "开始安装 VApp");
        int i = 0;
        InstalledAppInfo installedAppInfo = VirtualCore.get().getInstalledAppInfo(appInfoLite.f28631a, 0);
        r6.f28708c = installedAppInfo != null;
        if (appInfoLite.f28634d) {
            r6.f28708c = false;
        }
        if (r6.f28708c) {
            int[] installedUsers = installedAppInfo.getInstalledUsers();
            int length = installedUsers.length;
            while (true) {
                if (i >= installedUsers.length) {
                    break;
                } else if (installedUsers[i] != i) {
                    length = i;
                    break;
                } else {
                    i++;
                }
            }
            r6.f28707b = length;
            if (VUserManager.get().getUserInfo(length) == null) {
                if (VUserManager.get().createUser("Space " + (length + 1), 2) == null) {
                    throw new IllegalStateException();
                }
            }
            if (!VirtualCore.get().installPackageAsUser(length, appInfoLite.f28631a)) {
                Log.e(f28705a, "安装 VApp失败");
                throw new IllegalStateException();
            }
            return;
        }
        PackageInfo packageInfo = null;
        try {
            packageInfo = AbstractMovieApplication.getApp().getPackageManager().getPackageArchiveInfo(appInfoLite.f28632b, 0);
            packageInfo.applicationInfo.sourceDir = appInfoLite.f28632b;
            packageInfo.applicationInfo.publicSourceDir = appInfoLite.f28632b;
        } catch (Exception unused) {
        }
        if (packageInfo != null) {
            PackageAppData a = PackageAppDataStorage.m14852a().m14851a(packageInfo.applicationInfo);
            r6.f28706a = a;
            a.f28650h = true;
            a.f28648f = false;
            if (updateListener != null) {
                updateListener.mo8877a(a);
            }
        }
        InstallResult a2 = m14752a(appInfoLite);
        if (!a2.isSuccess) {
            PackageAppData unused2 = r6.f28706a;
            throw new IllegalStateException(a2.error);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m14749a(C1AddResult r0, AppInfoLite appInfoLite, Void r2) {
        if (r0.f28706a == null) {
            r0.f28706a = PackageAppDataStorage.m14852a().m14850a(appInfoLite.f28631a);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m14748a(C1AddResult r3, UpdateListener updateListener, AppInfoLite appInfoLite, Void r6) {
        Log.d(f28705a, "安装 VApp完成,开始执行 opt");
        if (!(r3.f28708c && r3.f28707b != 0)) {
            PackageAppData packageAppData = r3.f28706a;
            packageAppData.f28650h = false;
            packageAppData.f28649g = true;
            if (updateListener != null) {
                updateListener.mo8877a(packageAppData);
            }
            m14753a((AppData) packageAppData, appInfoLite.f28631a, true, updateListener);
            return;
        }
        MultiplePackageAppData multiplePackageAppData = new MultiplePackageAppData(r3.f28706a, r3.f28707b);
        multiplePackageAppData.f28642h = false;
        multiplePackageAppData.f28638d = true;
        if (updateListener != null) {
            updateListener.mo8877a(multiplePackageAppData);
        }
        m14753a((AppData) multiplePackageAppData, appInfoLite.f28631a, false, updateListener);
    }

    /* renamed from: a */
    public static /* synthetic */ void m14747a(UpdateListener updateListener, Throwable th) {
        if (updateListener != null) {
            updateListener.mo8873a(th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m14753a(final AppData appData, final String str, final boolean z, final UpdateListener updateListener) {
        VUiKit.m14977a().m347b(new Runnable() { // from class: c.c.a.e.a
            @Override // java.lang.Runnable
            public final void run() {
                Installd.m14746a(z, str);
            }
        }).mo326b(new DoneCallback() { // from class: c.c.a.e.f
            @Override // org.jdeferred.DoneCallback
            /* renamed from: a */
            public final void mo314a(Object obj) {
                Installd.m14754a(AppData.this, updateListener, (Void) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m14746a(boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z) {
            try {
                VirtualCore.get().preOpt(str);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 < 1000) {
            try {
                Thread.sleep(1000 - currentTimeMillis2);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m14754a(AppData appData, UpdateListener updateListener, Void r4) {
        if (appData instanceof PackageAppData) {
            PackageAppData packageAppData = (PackageAppData) appData;
            packageAppData.f28649g = false;
            packageAppData.f28648f = true;
        } else if (appData instanceof MultiplePackageAppData) {
            MultiplePackageAppData multiplePackageAppData = (MultiplePackageAppData) appData;
            multiplePackageAppData.f28638d = false;
            multiplePackageAppData.f28637c = true;
        }
        Log.d(f28705a, "opt 结束,安装完成");
        if (updateListener != null) {
            updateListener.mo8877a(appData);
        }
    }

    /* renamed from: a */
    public static InstallResult m14752a(AppInfoLite appInfoLite) {
        appInfoLite.f28633c = false;
        if (DeviceUtil.isMeizuBelowN()) {
            appInfoLite.f28633c = true;
        }
        int i = appInfoLite.f28633c ? 104 : 72;
        if (appInfoLite.f28634d) {
            i |= 4;
        }
        return VirtualCore.get().installPackage(appInfoLite.f28632b, i);
    }
}
