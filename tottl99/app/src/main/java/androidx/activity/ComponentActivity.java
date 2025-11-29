package androidx.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.AbstractC0634v;
import androidx.lifecycle.C0611i;
import androidx.lifecycle.C0633u;
import androidx.lifecycle.FragmentC0620p;
import androidx.savedstate.AbstractC0769b;
import androidx.savedstate.C0768a;
import androidx.savedstate.SavedStateRegistry;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements AbstractC0610h, AbstractC0634v, AbstractC0769b, AbstractC0037c {

    /* renamed from: e */
    private C0633u f86e;

    /* renamed from: g */
    private int f88g;

    /* renamed from: c */
    private final C0611i f84c = new C0611i(this);

    /* renamed from: d */
    private final C0768a f85d = C0768a.m4477a(this);

    /* renamed from: f */
    private final OnBackPressedDispatcher f87f = new OnBackPressedDispatcher(new RunnableC0032a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.activity.ComponentActivity$a */
    /* loaded from: classes.dex */
    public class RunnableC0032a implements Runnable {
        RunnableC0032a() {
            ComponentActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    /* loaded from: classes.dex */
    public static final class C0033b {

        /* renamed from: a */
        Object f92a;

        /* renamed from: b */
        C0633u f93b;

        C0033b() {
        }
    }

    public ComponentActivity() {
        if (getLifecycle() != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 19) {
                getLifecycle().mo3578a(new AbstractC0608f() { // from class: androidx.activity.ComponentActivity.2
                    {
                        ComponentActivity.this = this;
                    }

                    @Override // androidx.lifecycle.AbstractC0608f
                    /* renamed from: c */
                    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
                        if (enumC0606a == AbstractC0605e.EnumC0606a.ON_STOP) {
                            Window window = ComponentActivity.this.getWindow();
                            View peekDecorView = window != null ? window.peekDecorView() : null;
                            if (peekDecorView == null) {
                                return;
                            }
                            peekDecorView.cancelPendingInputEvents();
                        }
                    }
                });
            }
            getLifecycle().mo3578a(new AbstractC0608f() { // from class: androidx.activity.ComponentActivity.3
                {
                    ComponentActivity.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0608f
                /* renamed from: c */
                public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
                    if (enumC0606a != AbstractC0605e.EnumC0606a.ON_DESTROY || ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().mo3619a();
                }
            });
            if (19 > i || i > 23) {
                return;
            }
            getLifecycle().mo3578a(new ImmLeaksCleaner(this));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @Deprecated
    /* renamed from: Y */
    public Object mo131Y() {
        return null;
    }

    @Override // androidx.activity.AbstractC0037c
    /* renamed from: d */
    public final OnBackPressedDispatcher mo132d() {
        return this.f87f;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.AbstractC0610h
    public AbstractC0605e getLifecycle() {
        return this.f84c;
    }

    @Override // androidx.savedstate.AbstractC0769b
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.f85d.mo4608b();
    }

    @Override // androidx.lifecycle.AbstractC0634v
    public C0633u getViewModelStore() {
        if (getApplication() != null) {
            if (this.f86e == null) {
                C0033b c0033b = (C0033b) getLastNonConfigurationInstance();
                if (c0033b != null) {
                    this.f86e = c0033b.f93b;
                }
                if (this.f86e == null) {
                    this.f86e = new C0633u();
                }
            }
            return this.f86e;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f87f.mo144c();
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f85d.mo4609c(bundle);
        FragmentC0620p.m3308f(this);
        int i = this.f88g;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0033b c0033b;
        Object mo131Y = mo131Y();
        C0633u c0633u = this.f86e;
        if (c0633u == null && (c0033b = (C0033b) getLastNonConfigurationInstance()) != null) {
            c0633u = c0033b.f93b;
        }
        if (c0633u == null && mo131Y == null) {
            return null;
        }
        C0033b c0033b2 = new C0033b();
        c0033b2.f92a = mo131Y;
        c0033b2.f93b = c0633u;
        return c0033b2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC0605e lifecycle = getLifecycle();
        if (lifecycle instanceof C0611i) {
            ((C0611i) lifecycle).mo3584p(AbstractC0605e.EnumC0607b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f85d.mo4610d(bundle);
    }
}
