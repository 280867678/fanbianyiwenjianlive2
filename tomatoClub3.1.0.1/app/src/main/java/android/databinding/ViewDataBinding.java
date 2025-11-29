package android.databinding;

import android.annotation.TargetApi;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.k;
import android.databinding.c;
import android.os.Build;
import android.os.Handler;
import android.view.Choreographer;
import android.view.View;
import com.android.databinding.library.R$id;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class ViewDataBinding extends android.databinding.a {
    static int l = Build.VERSION.SDK_INT;
    private static final boolean m;
    private final Runnable b;
    private boolean c;
    private boolean d;
    private android.databinding.c<h, ViewDataBinding, Void> e;
    private boolean f;
    private Choreographer g;
    private final Choreographer.FrameCallback h;
    private Handler i;
    private ViewDataBinding j;
    private android.arch.lifecycle.d k;

    /* loaded from: classes.dex */
    static class OnStartListener implements android.arch.lifecycle.c {
        final WeakReference<ViewDataBinding> a;

        @k(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.a.get();
            if (viewDataBinding != null) {
                viewDataBinding.b();
            }
        }
    }

    /* loaded from: classes.dex */
    static class a implements g {
        a() {
        }
    }

    /* loaded from: classes.dex */
    static class b implements g {
        b() {
        }
    }

    /* loaded from: classes.dex */
    static class c implements g {
        c() {
        }
    }

    /* loaded from: classes.dex */
    static class d implements g {
        d() {
        }
    }

    /* loaded from: classes.dex */
    static class e extends c.a<h, ViewDataBinding, Void> {
        e() {
        }

        public void a(h hVar, ViewDataBinding viewDataBinding, int i, Void r4) {
            if (i != 1) {
                if (i == 2) {
                    hVar.b(viewDataBinding);
                } else if (i == 3) {
                    hVar.a(viewDataBinding);
                }
            } else if (!hVar.c(viewDataBinding)) {
                viewDataBinding.d = true;
            }
        }
    }

    /* loaded from: classes.dex */
    static class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.a(view).b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes.dex */
    private interface g {
    }

    static {
        m = l >= 16;
        new a();
        new b();
        new c();
        new d();
        new e();
        new ReferenceQueue();
        if (Build.VERSION.SDK_INT >= 19) {
            new f();
        }
    }

    private void e() {
        if (this.f) {
            d();
        } else if (c()) {
            this.f = true;
            this.d = false;
            android.databinding.c<h, ViewDataBinding, Void> cVar = this.e;
            if (cVar != null) {
                cVar.a(this, 1, null);
                if (this.d) {
                    this.e.a(this, 2, null);
                }
            }
            if (!this.d) {
                a();
                android.databinding.c<h, ViewDataBinding, Void> cVar2 = this.e;
                if (cVar2 != null) {
                    cVar2.a(this, 3, null);
                }
            }
            this.f = false;
        }
    }

    protected abstract void a();

    public void b() {
        ViewDataBinding viewDataBinding = this.j;
        if (viewDataBinding == null) {
            e();
        } else {
            viewDataBinding.b();
        }
    }

    public abstract boolean c();

    protected void d() {
        ViewDataBinding viewDataBinding = this.j;
        if (viewDataBinding != null) {
            viewDataBinding.d();
            return;
        }
        android.arch.lifecycle.d dVar = this.k;
        if (dVar == null || dVar.getLifecycle().a().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                if (!this.c) {
                    this.c = true;
                    if (m) {
                        this.g.postFrameCallback(this.h);
                    } else {
                        this.i.post(this.b);
                    }
                }
            }
        }
    }

    static ViewDataBinding a(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R$id.dataBinding);
        }
        return null;
    }
}
