package io.fabric.sdk.android.services.p463c;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.C17558d;
import java.io.File;

/* renamed from: io.fabric.sdk.android.services.c.b */
/* loaded from: classes.dex */
public class C17600b implements AbstractC17599a {

    /* renamed from: a */
    private final Context f55837a;

    /* renamed from: b */
    private final String f55838b;

    /* renamed from: c */
    private final String f55839c;

    public C17600b(AbstractC17568i iVar) {
        if (iVar.m18028u() != null) {
            this.f55837a = iVar.m18028u();
            this.f55838b = iVar.m18026w();
            this.f55839c = "Android/" + this.f55837a.getPackageName();
            return;
        }
        throw new IllegalStateException("Cannot get directory before context has been set. Call Fabric.with() first");
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17599a
    /* renamed from: a */
    public File mo17936a() {
        return m17935a(this.f55837a.getCacheDir());
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17599a
    /* renamed from: b */
    public File mo17934b() {
        File file;
        if (!m17931e()) {
            file = null;
        } else if (Build.VERSION.SDK_INT >= 8) {
            file = this.f55837a.getExternalCacheDir();
        } else {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            file = new File(externalStorageDirectory, this.f55839c + "/cache/" + this.f55838b);
        }
        return m17935a(file);
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17599a
    /* renamed from: c */
    public File mo17933c() {
        return m17935a(this.f55837a.getFilesDir());
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17599a
    @TargetApi(8)
    /* renamed from: d */
    public File mo17932d() {
        File file = null;
        if (m17931e()) {
            if (Build.VERSION.SDK_INT >= 8) {
                file = this.f55837a.getExternalFilesDir(null);
            } else {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                file = new File(externalStorageDirectory, this.f55839c + "/files/" + this.f55838b);
            }
        }
        return m17935a(file);
    }

    /* renamed from: a */
    File m17935a(File file) {
        if (file == null) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Null File");
            return null;
        } else if (file.exists() || file.mkdirs()) {
            return file;
        } else {
            C17558d.m18063i().mo17995d(C17558d.f55732a, "Couldn't create file");
            return null;
        }
    }

    /* renamed from: e */
    boolean m17931e() {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            return true;
        }
        C17558d.m18063i().mo17995d(C17558d.f55732a, "External Storage is not mounted and/or writable\nHave you declared android.permission.WRITE_EXTERNAL_STORAGE in the manifest?");
        return false;
    }
}
