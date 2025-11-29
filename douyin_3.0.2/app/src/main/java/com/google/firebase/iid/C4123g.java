package com.google.firebase.iid;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.p193a.ThreadFactoryC2942b;
import com.google.android.gms.internal.p198c.C3053a;
import com.google.android.gms.internal.p198c.C3058f;
import com.google.android.gms.tasks.AbstractC3826k;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.firebase.iid.g */
/* loaded from: classes.dex */
public final class C4123g {
    @GuardedBy("MessengerIpcClient.class")

    /* renamed from: a */
    private static C4123g f23193a;

    /* renamed from: b */
    private final Context f23194b;

    /* renamed from: c */
    private final ScheduledExecutorService f23195c;
    @GuardedBy("this")

    /* renamed from: d */
    private ServiceConnectionC4125i f23196d = new ServiceConnectionC4125i(this, null);
    @GuardedBy("this")

    /* renamed from: e */
    private int f23197e = 1;

    /* renamed from: a */
    public static synchronized C4123g m13950a(Context context) {
        C4123g gVar;
        synchronized (C4123g.class) {
            if (f23193a == null) {
                f23193a = new C4123g(context, C3053a.m18236a().mo18235a(1, new ThreadFactoryC2942b("MessengerIpcClient"), C3058f.f19900a));
            }
            gVar = f23193a;
        }
        return gVar;
    }

    @VisibleForTesting
    private C4123g(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f23195c = scheduledExecutorService;
        this.f23194b = context.getApplicationContext();
    }

    /* renamed from: a */
    public final AbstractC3826k<Void> m13951a(int i, Bundle bundle) {
        return m13948a(new C4131o(m13952a(), 2, bundle));
    }

    /* renamed from: b */
    public final AbstractC3826k<Bundle> m13947b(int i, Bundle bundle) {
        return m13948a(new C4132p(m13952a(), 1, bundle));
    }

    /* renamed from: a */
    private final synchronized <T> AbstractC3826k<T> m13948a(AbstractC4130n<T> nVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(nVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(valueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f23196d.m13941a(nVar)) {
            this.f23196d = new ServiceConnectionC4125i(this, null);
            this.f23196d.m13941a(nVar);
        }
        return nVar.f23212b.m15567a();
    }

    /* renamed from: a */
    private final synchronized int m13952a() {
        int i;
        i = this.f23197e;
        this.f23197e = i + 1;
        return i;
    }
}
