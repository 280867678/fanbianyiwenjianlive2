package com.huawei.updatesdk.service.p374d;

import android.content.ContextWrapper;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.p353a.p363b.p367c.C3512b;
import com.huawei.updatesdk.service.p373c.C3535c;
import com.huawei.updatesdk.service.p374d.C3539c;
import com.huawei.updatesdk.service.p374d.C3542d;
import com.huawei.updatesdk.service.p377f.C3554c;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.huawei.updatesdk.service.d.g */
/* loaded from: classes.dex */
public class C3546g {

    /* renamed from: a */
    protected static final C3542d f16586a = new C3542d();

    /* renamed from: b */
    private static final ExecutorService f16587b = Executors.newFixedThreadPool(1);

    /* renamed from: com.huawei.updatesdk.service.d.g$a */
    /* loaded from: classes.dex */
    public static final class AsyncTaskC3547a extends AsyncTask<Void, Void, Boolean> {

        /* renamed from: a */
        private final String f16588a;

        /* renamed from: b */
        private final int f16589b;

        /* renamed from: c */
        private boolean f16590c;

        /* renamed from: d */
        private C3538b f16591d;

        private AsyncTaskC3547a(String str, int i, boolean z) {
            this.f16590c = false;
            this.f16588a = str;
            this.f16589b = i;
            this.f16590c = z;
        }

        /* renamed from: a */
        private void m7495a() {
            if (!TextUtils.isEmpty(this.f16591d.m7509d())) {
                File file = new File(this.f16591d.m7509d());
                if (file.exists() && !file.delete()) {
                    C3484a.m7777d("PackageService", "file delete error.");
                }
            }
        }

        /* renamed from: a */
        public static void m7492a(String str, int i) {
            new AsyncTaskC3547a(str, i, false).execute(new Void[0]);
        }

        /* renamed from: a */
        public static void m7491a(String str, int i, boolean z) {
            new AsyncTaskC3547a(str, i, z).execute(new Void[0]);
        }

        /* renamed from: a */
        private void m7490a(String str, File file) {
            String str2 = str + File.separator + file.getName();
            File file2 = new File(str);
            if (!file2.exists() && !file2.mkdirs()) {
                C3484a.m7777d("PackageService", "getbackFile mkdirs failed!");
            }
            File file3 = new File(str2);
            if (C3545f.m7504a(file, file3)) {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.setExecutable(true, false);
                }
                file3.setReadable(true, false);
                this.f16591d.m7511b(str2);
                Thread thread = new Thread(new RunnableC3544e(C3504a.m7692a().m7690b(), this.f16591d));
                thread.setName("install|pkg:" + this.f16591d.m7510c() + "|path:" + this.f16591d.m7509d());
                thread.start();
            } else if (!m7488b()) {
                C3546g.m7501a(5, 0);
            } else {
                this.f16590c = false;
            }
        }

        /* renamed from: a */
        private boolean m7493a(String str) {
            String str2;
            String str3;
            this.f16591d = C3546g.m7497b(str);
            C3538b bVar = this.f16591d;
            if (bVar == null) {
                return false;
            }
            if (1 == this.f16589b) {
                if (!TextUtils.isEmpty(bVar.m7509d())) {
                    C3546g.f16586a.remove(C3539c.EnumC3541b.INSTALL);
                    return C3554c.m7467a(this.f16591d.m7509d());
                }
            } else if (this.f16590c) {
                bVar.m7512b(bVar.m7507f() + 1);
                if (this.f16591d.m7507f() >= C3548h.m7487a().length) {
                    str2 = "PackageService";
                    str3 = "getRetryBackupPaths large,can not change file path to retry install";
                } else {
                    String str4 = C3548h.m7487a()[this.f16591d.m7507f()];
                    File file = new File(this.f16591d.m7509d());
                    if (!file.exists()) {
                        str2 = "PackageService";
                        str3 = "file do not exist,can not change file path to retry install";
                    } else {
                        m7490a(str4, file);
                    }
                }
                C3484a.m7777d(str2, str3);
                this.f16590c = false;
                return false;
            } else {
                m7495a();
            }
            return false;
        }

        /* renamed from: b */
        private boolean m7488b() {
            return Build.VERSION.SDK_INT < 23 || -1 != new ContextWrapper(C3504a.m7692a().m7690b()).checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(Void... voidArr) {
            boolean a = m7493a(this.f16588a);
            if (this.f16591d != null && C3539c.EnumC3541b.INSTALL == this.f16591d.m7508e() && 1 != this.f16589b && !this.f16590c && this.f16591d.m7507f() > -1) {
                m7495a();
            }
            return Boolean.valueOf(a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
        }
    }

    /* renamed from: a */
    private static C3538b m7499a(String str, C3542d.EnumC3543a aVar) {
        C3538b a = f16586a.m7505a(str, aVar);
        if (a != null) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static void m7501a(int i, int i2) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("INSTALL_STATE", i);
        bundle.putInt("INSTALL_TYPE", i2);
        intent.putExtras(bundle);
        C3535c.m7531a().m7527c(C3512b.m7666a(intent));
    }

    /* renamed from: a */
    public static void m7498a(String str, String str2) {
        m7496b(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C3538b m7497b(String str) {
        return m7499a(str, C3542d.EnumC3543a.INSTALL_TYPE);
    }

    /* renamed from: b */
    private static synchronized void m7496b(String str, String str2) {
        synchronized (C3546g.class) {
            C3484a.m7781a("PackageService", "process:processType=install,path=" + str + ",packageName:" + str2 + ",isNow=false");
            if (TextUtils.isEmpty(str)) {
                C3484a.m7777d("PackageService", "install failed!!!path is empty!!!!");
                return;
            }
            C3538b bVar = new C3538b(str2, str);
            bVar.m7517a(C3539c.EnumC3540a.WAIT_INSTALL);
            bVar.m7514a(false);
            f16586a.put(str2, bVar);
            bVar.m7516a(C3539c.EnumC3541b.INSTALL);
            Thread thread = new Thread(new RunnableC3544e(C3504a.m7692a().m7690b(), bVar));
            thread.setName("install|pkg:" + bVar.m7510c() + "|path:" + bVar.m7509d());
            thread.start();
        }
    }
}
