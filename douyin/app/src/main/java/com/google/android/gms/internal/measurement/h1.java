package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class h1 implements c1 {
    @GuardedBy("GservicesLoader.class")

    /* renamed from: c  reason: collision with root package name */
    private static h1 f6220c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Context f6221a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final ContentObserver f6222b;

    private h1(Context context) {
        this.f6221a = context;
        this.f6222b = new j1(this, null);
        context.getContentResolver().registerContentObserver(w0.f6352a, true, this.f6222b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h1 a(Context context) {
        h1 h1Var;
        synchronized (h1.class) {
            if (f6220c == null) {
                f6220c = PermissionChecker.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new h1(context) : new h1();
            }
            h1Var = f6220c;
        }
        return h1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String a(final String str) {
        if (this.f6221a == null) {
            return null;
        }
        try {
            return (String) f1.a(new e1(this, str) { // from class: com.google.android.gms.internal.measurement.g1

                /* renamed from: a  reason: collision with root package name */
                private final h1 f6211a;

                /* renamed from: b  reason: collision with root package name */
                private final String f6212b;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6211a = this;
                    this.f6212b = str;
                }

                @Override // com.google.android.gms.internal.measurement.e1
                public final Object zza() {
                    return this.f6211a.b(this.f6212b);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String valueOf = String.valueOf(str);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String b(String str) {
        return w0.a(this.f6221a.getContentResolver(), str, (String) null);
    }

    private h1() {
        this.f6221a = null;
        this.f6222b = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a() {
        synchronized (h1.class) {
            if (!(f6220c == null || f6220c.f6221a == null || f6220c.f6222b == null)) {
                f6220c.f6221a.getContentResolver().unregisterContentObserver(f6220c.f6222b);
            }
            f6220c = null;
        }
    }
}
