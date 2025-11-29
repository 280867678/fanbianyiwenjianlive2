package c.c.a.a.f;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.e;
import com.google.android.gms.common.g;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.i;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final e f2724a = e.a();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f2725b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static Method f2726c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final String f2727d = "GmsCore_OpenSSL";

    /* renamed from: c.c.a.a.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0095a {
        void a();

        void a(int i, Intent intent);
    }

    public static void a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        a0.a(context, "Context must not be null");
        f2724a.d(context, 11925000);
        Context b2 = b(context);
        if (b2 == null) {
            b2 = c(context);
        }
        if (b2 != null) {
            synchronized (f2725b) {
                try {
                    try {
                        if (f2726c == null) {
                            f2726c = b2.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("insertProvider", Context.class);
                        }
                        f2726c.invoke(null, b2);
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
                        i.a(context, e);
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
    private static Context b(Context context) {
        try {
            return DynamiteModule.a(context, DynamiteModule.l, "providerinstaller").a();
        } catch (DynamiteModule.LoadingException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load providerinstaller module: ".concat(valueOf) : new String("Failed to load providerinstaller module: "));
            return null;
        }
    }

    @Nullable
    private static Context c(Context context) {
        try {
            return g.d(context);
        } catch (Resources.NotFoundException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("ProviderInstaller", valueOf.length() != 0 ? "Failed to load GMS Core context for providerinstaller: ".concat(valueOf) : new String("Failed to load GMS Core context for providerinstaller: "));
            i.a(context, e);
            return null;
        }
    }

    public static void a(Context context, AbstractC0095a aVar) {
        a0.a(context, "Context must not be null");
        a0.a(aVar, "Listener must not be null");
        a0.a("Must be called on the UI thread");
        new b(context, aVar).execute(new Void[0]);
    }
}
