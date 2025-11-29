package com.google.firebase.iid;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.p213a.ThreadFactoryC3305b;
import com.google.android.gms.internal.p218c.C3416a;
import com.google.android.gms.internal.p218c.C3421f;
import com.google.android.gms.tasks.AbstractC4189k;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.firebase.iid.g */
/* loaded from: classes2.dex */
public final class C4486g {
    @GuardedBy("MessengerIpcClient.class")

    /* renamed from: a */
    private static C4486g f25219a;

    /* renamed from: b */
    private final Context f25220b;

    /* renamed from: c */
    private final ScheduledExecutorService f25221c;
    @GuardedBy("this")

    /* renamed from: d */
    private ServiceConnectionC4488i f25222d = new ServiceConnectionC4488i(this, null);
    @GuardedBy("this")

    /* renamed from: e */
    private int f25223e = 1;

    /* renamed from: a */
    public static synchronized C4486g m16535a(Context context) {
        C4486g gVar;
        synchronized (C4486g.class) {
            if (f25219a == null) {
                f25219a = new C4486g(context, C3416a.m20821a().mo20820a(1, new ThreadFactoryC3305b("MessengerIpcClient"), C3421f.f21926a));
            }
            gVar = f25219a;
        }
        return gVar;
    }

    @VisibleForTesting
    private C4486g(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f25221c = scheduledExecutorService;
        this.f25220b = context.getApplicationContext();
    }

    /* renamed from: a */
    public final AbstractC4189k<Void> m16536a(int i, Bundle bundle) {
        return m16533a(new C4494o(m16537a(), 2, bundle));
    }

    /* renamed from: b */
    public final AbstractC4189k<Bundle> m16532b(int i, Bundle bundle) {
        return m16533a(new C4495p(m16537a(), 1, bundle));
    }

    /* renamed from: a */
    private final synchronized <T> AbstractC4189k<T> m16533a(AbstractC4493n<T> nVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(nVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(valueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f25222d.m16526a(nVar)) {
            this.f25222d = new ServiceConnectionC4488i(this, null);
            this.f25222d.m16526a(nVar);
        }
        return nVar.f25238b.m18152a();
    }

    /* renamed from: a */
    private final synchronized int m16537a() {
        int i;
        i = this.f25223e;
        this.f25223e = i + 1;
        return i;
    }
}
