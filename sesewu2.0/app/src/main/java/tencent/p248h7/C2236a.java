package tencent.p248h7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import tencent.p186f7.ServiceConnectionC1873d0;
import tencent.p310j7.C2601b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.h7.a */
/* loaded from: classes.dex */
public class C2236a {

    /* renamed from: b */
    public static final Object f10147b = new Object();
    @Nullable

    /* renamed from: c */
    public static volatile C2236a f10148c;

    /* renamed from: a */
    public ConcurrentHashMap<ServiceConnection, ServiceConnection> f10149a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public static C2236a m8323b() {
        if (f10148c == null) {
            synchronized (f10147b) {
                if (f10148c == null) {
                    f10148c = new C2236a();
                }
            }
        }
        C2236a aVar = f10148c;
        Objects.requireNonNull(aVar, "null reference");
        return aVar;
    }

    /* renamed from: e */
    public static final boolean m8320e(Context context, Intent intent, ServiceConnection serviceConnection, int i, @Nullable Executor executor) {
        if (!(Build.VERSION.SDK_INT >= 29) || executor == null) {
            return context.bindService(intent, serviceConnection, i);
        }
        return context.bindService(intent, i, executor, serviceConnection);
    }

    /* renamed from: a */
    public boolean m8324a(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return m8321d(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    /* renamed from: c */
    public void m8322c(Context context, ServiceConnection serviceConnection) {
        if (!(!(serviceConnection instanceof ServiceConnectionC1873d0)) || !this.f10149a.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService(this.f10149a.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                this.f10149a.remove(serviceConnection);
            }
        }
    }

    /* renamed from: d */
    public final boolean m8321d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z, @Nullable Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C2601b.m7801a(context).m7804a(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(!(serviceConnection instanceof ServiceConnectionC1873d0))) {
            return m8320e(context, intent, serviceConnection, i, executor);
        }
        ServiceConnection putIfAbsent = this.f10149a.putIfAbsent(serviceConnection, serviceConnection);
        if (!(putIfAbsent == null || serviceConnection == putIfAbsent)) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean e = m8320e(context, intent, serviceConnection, i, executor);
            if (e) {
                return e;
            }
            return false;
        } finally {
            this.f10149a.remove(serviceConnection, serviceConnection);
        }
    }
}
