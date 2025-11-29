package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bh */
/* loaded from: classes.dex */
public final class C3471bh implements AbstractC3466bc {
    @GuardedBy("GservicesLoader.class")

    /* renamed from: a */
    private static C3471bh f22009a;
    @Nullable

    /* renamed from: b */
    private final Context f22010b;
    @Nullable

    /* renamed from: c */
    private final ContentObserver f22011c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3471bh m20748a(Context context) {
        C3471bh bhVar;
        synchronized (C3471bh.class) {
            if (f22009a == null) {
                f22009a = PermissionChecker.m39744a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C3471bh(context) : new C3471bh();
            }
            bhVar = f22009a;
        }
        return bhVar;
    }

    private C3471bh(Context context) {
        this.f22010b = context;
        this.f22011c = new C3473bj(this, null);
        context.getContentResolver().registerContentObserver(C3459aw.f21975a, true, this.f22011c);
    }

    private C3471bh() {
        this.f22010b = null;
        this.f22011c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String mo20713a(final String str) {
        if (this.f22010b == null) {
            return null;
        }
        try {
            return (String) C3469bf.m20751a(new AbstractC3468be(this, str) { // from class: com.google.android.gms.internal.measurement.bg

                /* renamed from: a */
                private final C3471bh f22007a;

                /* renamed from: b */
                private final String f22008b;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22007a = this;
                    this.f22008b = str;
                }

                @Override // com.google.android.gms.internal.measurement.AbstractC3468be
                /* renamed from: a */
                public final Object mo20750a() {
                    return this.f22007a.m20747b(this.f22008b);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String valueOf = String.valueOf(str);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m20749a() {
        synchronized (C3471bh.class) {
            if (!(f22009a == null || f22009a.f22010b == null || f22009a.f22011c == null)) {
                f22009a.f22010b.getContentResolver().unregisterContentObserver(f22009a.f22011c);
            }
            f22009a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final /* synthetic */ String m20747b(String str) {
        return C3459aw.m20765a(this.f22010b.getContentResolver(), str, (String) null);
    }
}
