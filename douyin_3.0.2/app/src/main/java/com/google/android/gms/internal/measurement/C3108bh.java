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
public final class C3108bh implements AbstractC3103bc {
    @GuardedBy("GservicesLoader.class")

    /* renamed from: a */
    private static C3108bh f19983a;
    @Nullable

    /* renamed from: b */
    private final Context f19984b;
    @Nullable

    /* renamed from: c */
    private final ContentObserver f19985c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3108bh m18163a(Context context) {
        C3108bh bhVar;
        synchronized (C3108bh.class) {
            if (f19983a == null) {
                f19983a = PermissionChecker.m35947a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C3108bh(context) : new C3108bh();
            }
            bhVar = f19983a;
        }
        return bhVar;
    }

    private C3108bh(Context context) {
        this.f19984b = context;
        this.f19985c = new C3110bj(this, null);
        context.getContentResolver().registerContentObserver(C3096aw.f19949a, true, this.f19985c);
    }

    private C3108bh() {
        this.f19984b = null;
        this.f19985c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String mo18128a(final String str) {
        if (this.f19984b == null) {
            return null;
        }
        try {
            return (String) C3106bf.m18166a(new AbstractC3105be(this, str) { // from class: com.google.android.gms.internal.measurement.bg

                /* renamed from: a */
                private final C3108bh f19981a;

                /* renamed from: b */
                private final String f19982b;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19981a = this;
                    this.f19982b = str;
                }

                @Override // com.google.android.gms.internal.measurement.AbstractC3105be
                /* renamed from: a */
                public final Object mo18165a() {
                    return this.f19981a.m18162b(this.f19982b);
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
    public static synchronized void m18164a() {
        synchronized (C3108bh.class) {
            if (!(f19983a == null || f19983a.f19984b == null || f19983a.f19985c == null)) {
                f19983a.f19984b.getContentResolver().unregisterContentObserver(f19983a.f19985c);
            }
            f19983a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final /* synthetic */ String m18162b(String str) {
        return C3096aw.m18180a(this.f19984b.getContentResolver(), str, (String) null);
    }
}
