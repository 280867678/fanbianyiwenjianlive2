package com.kwad.sdk.core.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.kwad.sdk.api.core.KSLifecycleListener;
import com.kwad.sdk.api.core.KSLifecycleObserver;
import com.kwad.sdk.utils.bf;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public class a implements b {

    /* renamed from: a */
    private static volatile a f3305a;
    private static final List<b> c = new CopyOnWriteArrayList();

    /* renamed from: b */
    private Application f3306b;
    private boolean d = false;

    private a() {
    }

    public static void a(b bVar) {
        c.add(bVar);
    }

    public static <T> void a(com.kwad.sdk.d.a<b> aVar) {
        for (b bVar : c) {
            if (bVar != null) {
                aVar.a(bVar);
            }
        }
    }

    public static void b(b bVar) {
        c.remove(bVar);
    }

    public static a c() {
        if (f3305a == null) {
            synchronized (a.class) {
                if (f3305a == null) {
                    f3305a = new a();
                }
            }
        }
        return f3305a;
    }

    public static boolean d() {
        try {
            return KSLifecycleObserver.getInstance().isAppOnForeground();
        } catch (Throwable unused) {
            return KSLifecycleOld.a().isAppOnForeground();
        }
    }

    public static Activity e() {
        try {
            return KSLifecycleObserver.getInstance().getCurrentActivity();
        } catch (Throwable unused) {
            return KSLifecycleOld.a().getCurrentActivity();
        }
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void a() {
        com.kwad.sdk.core.d.b.c("LifecycleHolder", "onBackToForeground old method");
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.6
            {
                a.this = this;
            }

            /* renamed from: a */
            private static void a2(b bVar) {
                bVar.a();
            }

            @Override // com.kwad.sdk.d.a
            public final /* bridge */ /* synthetic */ void a(b bVar) {
                a2(bVar);
            }
        });
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void a(final Activity activity) {
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.3
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.d.a
            public void a(b bVar) {
                bVar.a(activity);
            }
        });
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void a(final Activity activity, final Bundle bundle) {
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.2
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.d.a
            public void a(b bVar) {
                bVar.a(activity, bundle);
            }
        });
    }

    public final void a(Context context) {
        try {
            if (!this.d && context != null) {
                this.d = true;
                this.f3306b = KSLifecycleObserver.getInstance().getApplication();
                KSLifecycleObserver.getInstance().registerLifecycleListener(new KSLifecycleListener() { // from class: com.kwad.sdk.core.lifecycle.a.1
                    {
                        a.this = this;
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.1
                            {
                                AnonymousClass1.this = this;
                            }

                            @Override // com.kwad.sdk.d.a
                            public void a(b bVar) {
                                bVar.a(activity, bundle);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityDestroyed(final Activity activity) {
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.4
                            {
                                AnonymousClass1.this = this;
                            }

                            @Override // com.kwad.sdk.d.a
                            public void a(b bVar) {
                                bVar.c(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityPaused(final Activity activity) {
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.3
                            {
                                AnonymousClass1.this = this;
                            }

                            @Override // com.kwad.sdk.d.a
                            public void a(b bVar) {
                                bVar.b(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onActivityResumed(final Activity activity) {
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.2
                            {
                                AnonymousClass1.this = this;
                            }

                            @Override // com.kwad.sdk.d.a
                            public void a(b bVar) {
                                bVar.a(activity);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onBackToBackground() {
                        com.kwad.sdk.core.d.b.c("LifecycleHolder", "onBackToBackground");
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.6
                            {
                                AnonymousClass1.this = this;
                            }

                            /* renamed from: a */
                            private static void a2(b bVar) {
                                bVar.b();
                            }

                            @Override // com.kwad.sdk.d.a
                            public final /* bridge */ /* synthetic */ void a(b bVar) {
                                a2(bVar);
                            }
                        });
                    }

                    @Override // com.kwad.sdk.api.core.KSLifecycleListener
                    public final void onBackToForeground() {
                        com.kwad.sdk.core.d.b.c("LifecycleHolder", "onBackToForeground");
                        a aVar = a.this;
                        a.a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.1.5
                            {
                                AnonymousClass1.this = this;
                            }

                            /* renamed from: a */
                            private static void a2(b bVar) {
                                bVar.a();
                            }

                            @Override // com.kwad.sdk.d.a
                            public final /* bridge */ /* synthetic */ void a(b bVar) {
                                a2(bVar);
                            }
                        });
                    }
                });
            }
        } catch (Throwable unused) {
            Context a2 = bf.a(context);
            com.kwad.sdk.core.d.b.a("LifecycleHolder", "init KSLifecycleOld");
            if (!(a2 instanceof Application)) {
                return;
            }
            this.f3306b = (Application) a2;
            KSLifecycleOld.a().a(this.f3306b);
            KSLifecycleOld.a().registerLifecycleListener(this);
        }
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void b() {
        com.kwad.sdk.core.d.b.c("LifecycleHolder", "onBackToBackground old method");
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.7
            {
                a.this = this;
            }

            /* renamed from: a */
            private static void a2(b bVar) {
                bVar.b();
            }

            @Override // com.kwad.sdk.d.a
            public final /* bridge */ /* synthetic */ void a(b bVar) {
                a2(bVar);
            }
        });
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void b(final Activity activity) {
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.4
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.d.a
            public void a(b bVar) {
                bVar.b(activity);
            }
        });
    }

    @Override // com.kwad.sdk.core.lifecycle.b
    public final void c(final Activity activity) {
        a(new com.kwad.sdk.d.a<b>() { // from class: com.kwad.sdk.core.lifecycle.a.5
            {
                a.this = this;
            }

            @Override // com.kwad.sdk.d.a
            public void a(b bVar) {
                bVar.c(activity);
            }
        });
    }
}
