package androidx.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.AbstractC0647v;
import androidx.lifecycle.C0624i;
import androidx.lifecycle.C0646u;
import androidx.lifecycle.FragmentC0633p;
import androidx.savedstate.AbstractC0793b;
import androidx.savedstate.C0792a;
import androidx.savedstate.SavedStateRegistry;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements AbstractC0623h, AbstractC0647v, AbstractC0793b, AbstractC0047c {

    /* renamed from: e */
    private C0646u f86e;

    /* renamed from: g */
    private int f88g;

    /* renamed from: c */
    private final C0624i f84c = new C0624i(this);

    /* renamed from: d */
    private final C0792a f85d = C0792a.m24040a(this);

    /* renamed from: f */
    private final OnBackPressedDispatcher f87f = new OnBackPressedDispatcher(new RunnableC0041a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.activity.ComponentActivity$a */
    /* loaded from: classes.dex */
    public class RunnableC0041a implements Runnable {
        RunnableC0041a() {
            ComponentActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    /* loaded from: classes.dex */
    public static final class C0042b {

        /* renamed from: a */
        Object f92a;

        /* renamed from: b */
        C0646u f93b;

        C0042b() {
        }
    }

    public ComponentActivity() {
        if (getLifecycle() != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 19) {
                getLifecycle().mo24997a(new AbstractC0621f() { // from class: androidx.activity.ComponentActivity.2
                    {
                        ComponentActivity.this = this;
                    }

                    @Override // androidx.lifecycle.AbstractC0621f
                    /* renamed from: c */
                    public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_STOP) {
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
            getLifecycle().mo24997a(new AbstractC0621f() { // from class: androidx.activity.ComponentActivity.3
                {
                    ComponentActivity.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                    if (enumC0619a != AbstractC0618e.EnumC0619a.ON_DESTROY || ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().m24949a();
                }
            });
            if (19 > i || i > 23) {
                return;
            }
            getLifecycle().mo24997a(new ImmLeaksCleaner(this));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @Override // androidx.activity.AbstractC0047c
    /* renamed from: d */
    public final OnBackPressedDispatcher mo25360d() {
        return this.f87f;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.AbstractC0623h
    public AbstractC0618e getLifecycle() {
        return this.f84c;
    }

    @Override // androidx.savedstate.AbstractC0793b
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.f85d.m24039b();
    }

    @Override // androidx.lifecycle.AbstractC0647v
    public C0646u getViewModelStore() {
        if (getApplication() != null) {
            if (this.f86e == null) {
                C0042b c0042b = (C0042b) getLastNonConfigurationInstance();
                if (c0042b != null) {
                    this.f86e = c0042b.f93b;
                }
                if (this.f86e == null) {
                    this.f86e = new C0646u();
                }
            }
            return this.f86e;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Deprecated
    /* renamed from: i0 */
    public Object m27524i0() {
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f87f.m27520c();
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f85d.m24038c(bundle);
        FragmentC0633p.m24964f(this);
        int i = this.f88g;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0042b c0042b;
        Object m27524i0 = m27524i0();
        C0646u c0646u = this.f86e;
        if (c0646u == null && (c0042b = (C0042b) getLastNonConfigurationInstance()) != null) {
            c0646u = c0042b.f93b;
        }
        if (c0646u == null && m27524i0 == null) {
            return null;
        }
        C0042b c0042b2 = new C0042b();
        c0042b2.f92a = m27524i0;
        c0042b2.f93b = c0646u;
        return c0042b2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC0618e lifecycle = getLifecycle();
        if (lifecycle instanceof C0624i) {
            ((C0624i) lifecycle).m24982p(AbstractC0618e.EnumC0620b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f85d.m24037d(bundle);
    }
}
