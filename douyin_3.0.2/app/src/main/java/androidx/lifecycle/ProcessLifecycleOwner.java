package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ReportFragment;

/* renamed from: androidx.lifecycle.s */
/* loaded from: classes.dex */
public class ProcessLifecycleOwner implements LifecycleOwner {
    @VisibleForTesting

    /* renamed from: a */
    static final long f5552a = 700;

    /* renamed from: j */
    private static final ProcessLifecycleOwner f5553j = new ProcessLifecycleOwner();

    /* renamed from: g */
    private Handler f5559g;

    /* renamed from: c */
    private int f5555c = 0;

    /* renamed from: d */
    private int f5556d = 0;

    /* renamed from: e */
    private boolean f5557e = true;

    /* renamed from: f */
    private boolean f5558f = true;

    /* renamed from: h */
    private final LifecycleRegistry f5560h = new LifecycleRegistry(this);

    /* renamed from: i */
    private Runnable f5561i = new Runnable() { // from class: androidx.lifecycle.s.1
        @Override // java.lang.Runnable
        public void run() {
            ProcessLifecycleOwner.this.m33436f();
            ProcessLifecycleOwner.this.m33435g();
        }
    };

    /* renamed from: b */
    ReportFragment.AbstractC0670a f5554b = new ReportFragment.AbstractC0670a() { // from class: androidx.lifecycle.s.2
        @Override // androidx.lifecycle.ReportFragment.AbstractC0670a
        /* renamed from: a */
        public void mo33434a() {
        }

        @Override // androidx.lifecycle.ReportFragment.AbstractC0670a
        /* renamed from: b */
        public void mo33433b() {
            ProcessLifecycleOwner.this.m33441b();
        }

        @Override // androidx.lifecycle.ReportFragment.AbstractC0670a
        /* renamed from: c */
        public void mo33432c() {
            ProcessLifecycleOwner.this.m33439c();
        }
    };

    /* renamed from: a */
    public static LifecycleOwner m33443a() {
        return f5553j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m33442a(Context context) {
        f5553j.m33440b(context);
    }

    /* renamed from: b */
    void m33441b() {
        this.f5555c++;
        if (this.f5555c == 1 && this.f5558f) {
            this.f5560h.m33477a(Lifecycle.Event.ON_START);
            this.f5558f = false;
        }
    }

    /* renamed from: c */
    void m33439c() {
        this.f5556d++;
        if (this.f5556d != 1) {
            return;
        }
        if (this.f5557e) {
            this.f5560h.m33477a(Lifecycle.Event.ON_RESUME);
            this.f5557e = false;
            return;
        }
        this.f5559g.removeCallbacks(this.f5561i);
    }

    /* renamed from: d */
    void m33438d() {
        this.f5556d--;
        if (this.f5556d == 0) {
            this.f5559g.postDelayed(this.f5561i, f5552a);
        }
    }

    /* renamed from: e */
    void m33437e() {
        this.f5555c--;
        m33435g();
    }

    /* renamed from: f */
    void m33436f() {
        if (this.f5556d == 0) {
            this.f5557e = true;
            this.f5560h.m33477a(Lifecycle.Event.ON_PAUSE);
        }
    }

    /* renamed from: g */
    void m33435g() {
        if (this.f5555c == 0 && this.f5557e) {
            this.f5560h.m33477a(Lifecycle.Event.ON_STOP);
            this.f5558f = true;
        }
    }

    private ProcessLifecycleOwner() {
    }

    /* renamed from: b */
    void m33440b(Context context) {
        this.f5559g = new Handler();
        this.f5560h.m33477a(Lifecycle.Event.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new EmptyActivityLifecycleCallbacks() { // from class: androidx.lifecycle.s.3
            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                ReportFragment.m33501b(activity).m33502a(ProcessLifecycleOwner.this.f5554b);
            }

            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                ProcessLifecycleOwner.this.m33438d();
            }

            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                ProcessLifecycleOwner.this.m33437e();
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f5560h;
    }
}
