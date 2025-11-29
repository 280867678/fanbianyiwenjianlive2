package com.google.firebase.iid;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import c.c.a.a.d.c.a;
import c.c.a.a.d.c.f;
import com.google.android.gms.common.util.d0.b;
import com.google.android.gms.tasks.k;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class h {
    @GuardedBy("MessengerIpcClient.class")
    private static h e;

    /* renamed from: a  reason: collision with root package name */
    private final Context f7112a;

    /* renamed from: b  reason: collision with root package name */
    private final ScheduledExecutorService f7113b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    private j f7114c = new j(this, null);
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private int f7115d = 1;

    @VisibleForTesting
    private h(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f7113b = scheduledExecutorService;
        this.f7112a = context.getApplicationContext();
    }

    public static synchronized h a(Context context) {
        h hVar;
        synchronized (h.class) {
            if (e == null) {
                e = new h(context, a.a().a(1, new b("MessengerIpcClient"), f.f2715b));
            }
            hVar = e;
        }
        return hVar;
    }

    public final k<Bundle> b(int i, Bundle bundle) {
        return a(new q(a(), 1, bundle));
    }

    public final k<Void> a(int i, Bundle bundle) {
        return a(new p(a(), 2, bundle));
    }

    private final synchronized <T> k<T> a(o<T> oVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(oVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(valueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f7114c.a(oVar)) {
            this.f7114c = new j(this, null);
            this.f7114c.a(oVar);
        }
        return oVar.f7125b.a();
    }

    private final synchronized int a() {
        int i;
        i = this.f7115d;
        this.f7115d = i + 1;
        return i;
    }
}
