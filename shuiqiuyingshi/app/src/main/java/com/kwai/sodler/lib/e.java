package com.kwai.sodler.lib;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.utils.o;
import com.kwad.sdk.utils.z;
import com.kwai.sodler.lib.a.g;
import com.kwai.sodler.lib.ext.PluginError;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class e implements com.kwai.sodler.lib.a.g {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3984a;

    /* renamed from: b  reason: collision with root package name */
    private g.a f3985b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context) {
        this.f3984a = context.getApplicationContext();
    }

    private void a(int i, com.kwai.sodler.lib.a.f fVar) {
        if (i == 0) {
            com.kwai.sodler.lib.c.b a2 = f.a(fVar);
            if (a2 != null) {
                StringBuilder sb = new StringBuilder("Download new plugin, version = ");
                sb.append(a2.f3979b);
                sb.append(", url = ");
                sb.append(a2.c);
                fVar.a(3);
                fVar.f(a2.c);
                fVar.a(a2.d);
                fVar.e(a2.f);
                fVar.a(a2.f3979b);
                return;
            }
        } else if (i != -1) {
            return;
        }
        fVar.a(-3);
    }

    private void a(com.kwai.sodler.lib.a.f fVar, PluginError.UpdateError updateError) {
        new StringBuilder("onError state = ").append(fVar.c());
        fVar.a(-4);
        fVar.a(updateError);
        fVar.t();
        d(fVar);
    }

    private void a(com.kwai.sodler.lib.a.f fVar, File file) {
        long currentTimeMillis = System.currentTimeMillis();
        Log.v("Sodler.update", "start download:" + fVar.i());
        g.a aVar = this.f3985b;
        if (aVar != null) {
            aVar.a(fVar, file);
            Log.v("Sodler.update", "finish download:" + fVar.i() + " cost:" + (System.currentTimeMillis() - currentTimeMillis));
            return;
        }
        throw new PluginError.UpdateError("update ", (int) PluginError.ERROR_UPD_NO_DOWNLOADER);
    }

    private static void b(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("onPreUpdate state = ").append(fVar.c());
        fVar.b().h().b(fVar);
    }

    private static void c(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("onCanceled state = ").append(fVar.c());
        fVar.a(-7);
        fVar.b().h().a(fVar);
    }

    private static void d(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("onPostUpdate state = ").append(fVar.c());
        fVar.b().h().c(fVar);
    }

    private com.kwai.sodler.lib.a.f e(com.kwai.sodler.lib.a.f fVar) {
        if (fVar.j()) {
            fVar.b().f().a(fVar.i());
        }
        try {
            if (fVar.r() == null) {
                fVar.b().g().a(fVar);
            }
        } catch (Exception e) {
            a.b("Sodler.update", "Request remote plugin info fail, error = " + e.toString());
            a.a("Sodler.update", e);
            fVar.a(-2);
            fVar.a(new PluginError.UpdateError(e, (int) PluginError.ERROR_UPD_REQUEST));
        }
        if (TextUtils.isEmpty(fVar.i())) {
            a(-1, fVar);
            return fVar;
        }
        a(0, fVar);
        return fVar;
    }

    @Override // com.kwai.sodler.lib.a.g
    public final com.kwai.sodler.lib.a.f a(com.kwai.sodler.lib.a.f fVar) {
        new StringBuilder("Start update, id = ").append(fVar.i());
        fVar.b("Update");
        b(fVar);
        e(fVar);
        if (fVar.f()) {
            c(fVar);
            return fVar;
        } else if (fVar.c() == 2) {
            try {
                fVar.b().f().a();
                try {
                    File a2 = fVar.b().f().a(fVar.p(), false);
                    if (fVar.f()) {
                        c(fVar);
                        return fVar;
                    }
                    try {
                        o.a(this.f3984a, (String) null, a2);
                        fVar.c(a2.getAbsolutePath());
                        fVar.a(1);
                        d(fVar);
                        return fVar;
                    } catch (Throwable th) {
                        a.a("Sodler.update", th);
                        a(fVar, new PluginError.UpdateError(th, (int) PluginError.ERROR_UPD_EXTRACT));
                        return fVar;
                    }
                } catch (Throwable th2) {
                    new StringBuilder("Can not get temp file, error = ").append(th2.getLocalizedMessage());
                    a.a("Sodler.update", th2);
                    a(fVar, new PluginError.UpdateError(th2, 2003));
                    return fVar;
                }
            } catch (Throwable th3) {
                a.a("Sodler.update", th3);
                a(fVar, new PluginError.UpdateError(th3, (int) PluginError.ERROR_UPD_CAPACITY));
                return fVar;
            }
        } else if (fVar.c() != 3) {
            d(fVar);
            return fVar;
        } else {
            try {
                fVar.b().f().a();
                try {
                    File a3 = fVar.b().f().a(fVar.p(), fVar.b().c().i());
                    if (fVar.o() != null && a3.exists() && TextUtils.equals(z.a(a3), fVar.o())) {
                        fVar.c(a3.getAbsolutePath());
                        fVar.a(1);
                        d(fVar);
                        return fVar;
                    }
                    try {
                        a(fVar, a3);
                        fVar.c(a3.getAbsolutePath());
                        fVar.a(1);
                        d(fVar);
                        return fVar;
                    } catch (PluginError.CancelError unused) {
                        c(fVar);
                        return fVar;
                    } catch (PluginError.UpdateError e) {
                        new StringBuilder("Download plugin fail, error = ").append(e.getLocalizedMessage());
                        a.a("Sodler.update", e);
                        fVar.a(e);
                        a(fVar, e);
                        return fVar;
                    }
                } catch (Throwable th4) {
                    new StringBuilder("Can not get temp file, error = ").append(th4.getLocalizedMessage());
                    a.a("Sodler.update", th4);
                    a(fVar, new PluginError.UpdateError(th4, 2003));
                    return fVar;
                }
            } catch (Throwable th5) {
                a.a("Sodler.update", th5);
                a(fVar, new PluginError.UpdateError(th5, (int) PluginError.ERROR_UPD_CAPACITY));
                return fVar;
            }
        }
    }

    @Override // com.kwai.sodler.lib.a.g
    public final com.kwai.sodler.lib.a.g a(g.a aVar) {
        this.f3985b = aVar;
        return this;
    }
}
