package com.google.android.gms.p215e;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.C3322i;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* renamed from: com.google.android.gms.e.a */
/* loaded from: classes.dex */
public class C3383a {

    /* renamed from: a */
    public static final String f21880a = "GmsCore_OpenSSL";

    /* renamed from: b */
    private static final C3135e f21881b = C3135e.m21778b();

    /* renamed from: c */
    private static final Object f21882c = new Object();

    /* renamed from: d */
    private static Method f21883d = null;

    /* renamed from: com.google.android.gms.e.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3384a {
        /* renamed from: a */
        void m20862a();

        /* renamed from: a */
        void m20861a(int i, Intent intent);
    }

    /* renamed from: a */
    public static void m20866a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        C3156aa.m21634a(context, "Context must not be null");
        f21881b.m21772c(context, 11925000);
        Context b = m20864b(context);
        if (b == null) {
            b = m20863c(context);
        }
        if (b != null) {
            synchronized (f21882c) {
                try {
                    try {
                        if (f21883d == null) {
                            f21883d = b.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("insertProvider", Context.class);
                        }
                        f21883d.invoke(null, b);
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
                        C3322i.m21035a(context, e);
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
    public static void m20865a(Context context, AbstractC3384a aVar) {
        C3156aa.m21634a(context, "Context must not be null");
        C3156aa.m21634a(aVar, "Listener must not be null");
        C3156aa.m21628b("Must be called on the UI thread");
        new AsyncTaskC3385b(context, aVar).execute(new Void[0]);
    }

    @Nullable
    /* renamed from: b */
    private static Context m20864b(Context context) {
        try {
            return DynamiteModule.m20889a(context, DynamiteModule.f21863d, "providerinstaller").m20891a();
        } catch (DynamiteModule.LoadingException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load providerinstaller module: ".concat(valueOf) : new String("Failed to load providerinstaller module: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    private static Context m20863c(Context context) {
        try {
            return C3140g.m21725h(context);
        } catch (Resources.NotFoundException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load GMS Core context for providerinstaller: ".concat(valueOf) : new String("Failed to load GMS Core context for providerinstaller: "));
            C3322i.m21035a(context, e);
            return null;
        }
    }
}
