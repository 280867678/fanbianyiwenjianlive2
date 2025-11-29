package androidx.activity;

import a.h.b.h;
import a.n.d;
import a.n.e;
import a.n.g;
import a.n.o;
import a.n.s;
import a.n.t;
import a.s.c;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class ComponentActivity extends h implements g, t, c, a.a.c {

    /* renamed from: c  reason: collision with root package name */
    public final a.n.h f1540c;

    /* renamed from: e  reason: collision with root package name */
    public s f1542e;

    /* renamed from: d  reason: collision with root package name */
    public final a.s.b f1541d = new a.s.b(this);

    /* renamed from: f  reason: collision with root package name */
    public final OnBackPressedDispatcher f1543f = new OnBackPressedDispatcher(new a());

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public s f1547a;
    }

    public ComponentActivity() {
        a.n.h hVar = new a.n.h(this);
        this.f1540c = hVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            hVar.a(new e() { // from class: androidx.activity.ComponentActivity.2
                @Override // a.n.e
                public void d(g gVar, d.a aVar) {
                    if (aVar == d.a.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View peekDecorView = window != null ? window.peekDecorView() : null;
                        if (peekDecorView != null) {
                            peekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
        }
        hVar.a(new e() { // from class: androidx.activity.ComponentActivity.3
            @Override // a.n.e
            public void d(g gVar, d.a aVar) {
                if (aVar == d.a.ON_DESTROY && !ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.h().a();
                }
            }
        });
        if (19 <= i && i <= 23) {
            hVar.a(new ImmLeaksCleaner(this));
        }
    }

    @Override // a.n.g
    public d a() {
        return this.f1540c;
    }

    @Override // a.a.c
    public final OnBackPressedDispatcher c() {
        return this.f1543f;
    }

    @Override // a.s.c
    public final a.s.a d() {
        return this.f1541d.f1370b;
    }

    @Override // a.n.t
    public s h() {
        if (getApplication() != null) {
            if (this.f1542e == null) {
                b bVar = (b) getLastNonConfigurationInstance();
                if (bVar != null) {
                    this.f1542e = bVar.f1547a;
                }
                if (this.f1542e == null) {
                    this.f1542e = new s();
                }
            }
            return this.f1542e;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f1543f.b();
    }

    @Override // a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1541d.a(bundle);
        o.b(this);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        b bVar;
        s sVar = this.f1542e;
        if (sVar == null && (bVar = (b) getLastNonConfigurationInstance()) != null) {
            sVar = bVar.f1547a;
        }
        if (sVar == null) {
            return null;
        }
        b bVar2 = new b();
        bVar2.f1547a = sVar;
        return bVar2;
    }

    @Override // a.h.b.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        a.n.h hVar = this.f1540c;
        if (hVar instanceof a.n.h) {
            hVar.f(d.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f1541d.b(bundle);
    }
}
