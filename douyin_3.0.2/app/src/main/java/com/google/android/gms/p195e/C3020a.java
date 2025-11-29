package com.google.android.gms.p195e;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.C2959i;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* renamed from: com.google.android.gms.e.a */
/* loaded from: classes.dex */
public class C3020a {

    /* renamed from: a */
    public static final String f19854a = "GmsCore_OpenSSL";

    /* renamed from: b */
    private static final C2772e f19855b = C2772e.m19193b();

    /* renamed from: c */
    private static final Object f19856c = new Object();

    /* renamed from: d */
    private static Method f19857d = null;

    /* renamed from: com.google.android.gms.e.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3021a {
        /* renamed from: a */
        void m18277a();

        /* renamed from: a */
        void m18276a(int i, Intent intent);
    }

    /* renamed from: a */
    public static void m18281a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        C2793aa.m19049a(context, "Context must not be null");
        f19855b.m19187c(context, 11925000);
        Context b = m18279b(context);
        if (b == null) {
            b = m18278c(context);
        }
        if (b != null) {
            synchronized (f19856c) {
                try {
                    try {
                        if (f19857d == null) {
                            f19857d = b.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("insertProvider", Context.class);
                        }
                        f19857d.invoke(null, b);
                    } catch (Exception e) {
                        e = e;
                        Throwable cause = e.getCause();
                        if (Log.isLoggable("ProviderInstaller", 6)) {
                            String valueOf = String.valueOf(cause == null ? e.getMessage() : cause.getMessage());
                            Log.e("ProviderInstaller", valueOf.length() != 0 ? "Failed to install provider: ".concat(valueOf) : new String("Failed to install provider: "));
                        }
                        if (cause != null) {
                            e = cause;
                        }
                        C2959i.m18450a(context, e);
                        throw new GooglePlayServicesNotAvailableException(8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        Log.e("ProviderInstaller", "Failed to get remote context");
        throw new GooglePlayServicesNotAvailableException(8);
    }

    /* renamed from: a */
    public static void m18280a(Context context, AbstractC3021a aVar) {
        C2793aa.m19049a(context, "Context must not be null");
        C2793aa.m19049a(aVar, "Listener must not be null");
        C2793aa.m19043b("Must be called on the UI thread");
        new AsyncTaskC3022b(context, aVar).execute(new Void[0]);
    }

    @Nullable
    /* renamed from: b */
    private static Context m18279b(Context context) {
        try {
            return DynamiteModule.m18304a(context, DynamiteModule.f19837d, "providerinstaller").m18306a();
        } catch (DynamiteModule.LoadingException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load providerinstaller module: ".concat(valueOf) : new String("Failed to load providerinstaller module: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    private static Context m18278c(Context context) {
        try {
            return C2777g.m19140h(context);
        } catch (Resources.NotFoundException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load GMS Core context for providerinstaller: ".concat(valueOf) : new String("Failed to load GMS Core context for providerinstaller: "));
            C2959i.m18450a(context, e);
            return null;
        }
    }
}
