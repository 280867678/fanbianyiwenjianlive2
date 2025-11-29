package com.kwad.components.core.l;

import android.content.Context;
import android.content.IntentFilter;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicBoolean f2612a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private static volatile g f2613b;
    private Context c;
    private a d;

    private g(Context context) {
        this.c = context.getApplicationContext();
    }

    public static g a(Context context) {
        if (f2613b == null) {
            synchronized (g.class) {
                if (f2613b == null) {
                    f2613b = new g(context);
                }
            }
        }
        return f2613b;
    }

    private void c() {
        Context context;
        AtomicBoolean atomicBoolean = f2612a;
        if (!atomicBoolean.get() || (context = this.c) == null) {
            return;
        }
        context.unregisterReceiver(this.d);
        atomicBoolean.set(false);
    }

    public final void a() {
        if (this.c != null) {
            AtomicBoolean atomicBoolean = f2612a;
            if (atomicBoolean.get()) {
                return;
            }
            if (this.d == null) {
                this.d = new a();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            this.c.registerReceiver(this.d, intentFilter);
            atomicBoolean.set(true);
        }
    }

    public final void b() {
        c();
    }
}
