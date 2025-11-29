package com.kwai.sodler.lib;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.o;
import com.kwad.sdk.utils.z;
import com.kwai.sodler.lib.ext.PluginError;
import java.io.File;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class c implements com.kwai.sodler.lib.a.c {

    /* renamed from: a  reason: collision with root package name */
    private final File f3974a;

    /* renamed from: b  reason: collision with root package name */
    private final File f3975b;
    private final Context c;
    private final com.kwai.sodler.lib.ext.c d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, com.kwai.sodler.lib.ext.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.d = cVar;
        this.f3974a = applicationContext.getDir(cVar.b(), 0);
        this.f3975b = applicationContext.getCacheDir();
    }

    private static boolean a(String str, com.kwai.sodler.lib.a.a aVar) {
        if (!o.c(str)) {
            a.b("Sodler.installer", "Plugin not found, path = " + str);
            return false;
        } else if (aVar != null && !TextUtils.isEmpty(aVar.g()) && !TextUtils.equals(z.a(new File(str)), aVar.g())) {
            return false;
        } else {
            new StringBuilder("Check plugin's signatures success, path = ").append(str);
            return true;
        }
    }

    private boolean a(String str, com.kwai.sodler.lib.a.a aVar, boolean z) {
        if (a(str, aVar)) {
            return true;
        }
        c(str);
        return false;
    }

    private boolean a(String str, String str2, boolean z) {
        if (a(b(str, str2), (com.kwai.sodler.lib.a.a) null)) {
            return true;
        }
        d(str, str2);
        return false;
    }

    private String b() {
        return this.f3974a.getAbsolutePath();
    }

    private String b(com.kwai.sodler.lib.a.a aVar) {
        return b(aVar.e(), aVar.c());
    }

    private static void c(String str) {
        o.d(str);
    }

    private void d(String str, String str2) {
        o.d(b(str, str2));
    }

    private String e(String str, String str2) {
        return b() + File.separator + str + File.separator + str2;
    }

    @Override // com.kwai.sodler.lib.a.c
    public final File a(String str, boolean z) {
        String a2;
        if (str == null || (a2 = com.kwai.sodler.lib.d.b.a(str)) == null) {
            return null;
        }
        if (!z) {
            return File.createTempFile(a2 + System.currentTimeMillis(), this.d.f(), this.f3975b);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a2);
        if (this.d.f() != null) {
            sb.append(this.d.f());
        }
        File file = new File(this.f3975b, sb.toString());
        if (!file.exists() && !file.createNewFile()) {
            return null;
        }
        return file;
    }

    @Override // com.kwai.sodler.lib.a.c
    public final String a(com.kwai.sodler.lib.a.a aVar) {
        String b2 = b(aVar);
        if (!TextUtils.isEmpty(b2)) {
            new StringBuilder("Install path = ").append(b2);
            File file = new File(b2);
            if (file.exists() && !this.d.h() && a(file.getAbsolutePath(), aVar, true)) {
                return b2;
            }
            String f = aVar.f();
            new StringBuilder("Install plugin, path = ").append(f);
            File file2 = new File(f);
            if (!file2.exists()) {
                a.b("Sodler.installer", "Plugin path not exist");
                throw new PluginError.InstallError("Plugin file not exist.", 3001);
            } else if (!a(f, aVar, true)) {
                a.b("Sodler.installer", "Check plugin's signatures fail.");
                throw new PluginError.InstallError("Check plugin's signatures fail.", 3003);
            } else {
                StringBuilder sb = new StringBuilder("Install plugin, from = ");
                sb.append(f);
                sb.append(", to = ");
                sb.append(b2);
                if (file2.renameTo(file)) {
                    return b2;
                }
                try {
                    a();
                    try {
                        o.a(file2, file);
                        o.d(file2);
                        return b2;
                    } catch (Throwable th) {
                        a.a("Sodler.installer", th);
                        throw new PluginError.InstallError(th, 3004);
                    }
                } catch (Throwable th2) {
                    a.a("Sodler.installer", th2);
                    throw new PluginError.InstallError(th2, 3005);
                }
            }
        }
        throw new PluginError.InstallError("Can not get install path.", (int) PluginError.ERROR_INS_INSTALL_PATH);
    }

    @Override // com.kwai.sodler.lib.a.c
    public final void a() {
        if (this.f3974a.getFreeSpace() >= 10000000) {
            return;
        }
        throw new IOException("No enough capacity.");
    }

    @Override // com.kwai.sodler.lib.a.c
    public final void a(String str) {
        File file = new File(b(str));
        if (!file.exists()) {
            return;
        }
        o.d(file);
    }

    @Override // com.kwai.sodler.lib.a.c
    public final void a(String str, String str2) {
        File file = new File(e(str, str2));
        if (!file.exists()) {
            return;
        }
        o.d(file);
    }

    @Override // com.kwai.sodler.lib.a.c
    public final String b(String str) {
        return b() + File.separator + str;
    }

    @Override // com.kwai.sodler.lib.a.c
    public final String b(String str, String str2) {
        return b() + File.separator + str + File.separator + str2 + File.separator + this.d.g();
    }

    @Override // com.kwai.sodler.lib.a.c
    public final boolean c(String str, String str2) {
        if (this.d.h()) {
            return false;
        }
        return a(str, str2, true);
    }
}
