package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ProviderInstaller {

    /* renamed from: a */
    public static final GoogleApiAvailabilityLight f22038a = GoogleApiAvailabilityLight.m24985a();

    /* renamed from: b */
    public static final Object f22039b = new Object();

    /* renamed from: c */
    public static Method f22040c = null;

    /* loaded from: classes.dex */
    public interface ProviderInstallListener {
        /* renamed from: a */
        void m21894a();

        /* renamed from: a */
        void m21893a(int i, Intent intent);
    }

    /* renamed from: a */
    public static void m21897a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        Preconditions.m24857a(context, "Context must not be null");
        f22038a.m24979b(context, 11925000);
        Context b = m21896b(context);
        if (b == null) {
            b = m21895c(context);
        }
        if (b != null) {
            synchronized (f22039b) {
                try {
                    try {
                        if (f22040c == null) {
                            f22040c = b.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("insertProvider", Context.class);
                        }
                        f22040c.invoke(null, b);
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
                        CrashUtils.m24759a(context, e);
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

    @Nullable
    /* renamed from: b */
    public static Context m21896b(Context context) {
        try {
            return DynamiteModule.m24666a(context, DynamiteModule.f20151k, "providerinstaller").m24668a();
        } catch (DynamiteModule.LoadingException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load providerinstaller module: ".concat(valueOf) : new String("Failed to load providerinstaller module: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    public static Context m21895c(Context context) {
        try {
            return GooglePlayServicesUtilLight.m24972b(context);
        } catch (Resources.NotFoundException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load GMS Core context for providerinstaller: ".concat(valueOf) : new String("Failed to load GMS Core context for providerinstaller: "));
            CrashUtils.m24759a(context, e);
            return null;
        }
    }
}
