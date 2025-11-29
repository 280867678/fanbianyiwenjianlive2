package e.k.a;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;

/* compiled from: ImmersionDelegate.java */
/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public g f11431b;

    /* renamed from: c  reason: collision with root package name */
    public c f11432c;

    /* renamed from: d  reason: collision with root package name */
    public m f11433d;

    /* renamed from: e  reason: collision with root package name */
    public int f11434e;

    public i(Object obj) {
        if (obj instanceof Activity) {
            if (this.f11431b == null) {
                this.f11431b = new g((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.f11431b != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.f11431b = new g((DialogFragment) obj);
            } else {
                this.f11431b = new g((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.f11431b == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f11431b = new g((android.app.DialogFragment) obj);
            } else {
                this.f11431b = new g((android.app.Fragment) obj);
            }
        }
    }

    public g a() {
        return this.f11431b;
    }

    public void b(Configuration configuration) {
        a(configuration);
    }

    public void c() {
        g gVar = this.f11431b;
        if (gVar != null) {
            gVar.B();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f11431b;
        if (gVar != null && gVar.m() != null) {
            Activity m = this.f11431b.m();
            a aVar = new a(m);
            this.f11432c.e(aVar.d());
            this.f11432c.c(aVar.e());
            this.f11432c.b(aVar.b());
            this.f11432c.c(aVar.c());
            this.f11432c.a(aVar.a());
            boolean d2 = k.d(m);
            this.f11432c.d(d2);
            if (d2 && this.f11434e == 0) {
                this.f11434e = k.b(m);
                this.f11432c.d(this.f11434e);
            }
            this.f11433d.a(this.f11432c);
        }
    }

    public final void a(Configuration configuration) {
        g gVar = this.f11431b;
        if (gVar != null && gVar.y() && Build.VERSION.SDK_INT >= 19) {
            this.f11433d = this.f11431b.o().O;
            if (this.f11433d != null) {
                Activity m = this.f11431b.m();
                if (this.f11432c == null) {
                    this.f11432c = new c();
                }
                this.f11432c.e(configuration.orientation == 1);
                int rotation = m.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation == 1) {
                    this.f11432c.a(true);
                    this.f11432c.b(false);
                } else if (rotation == 3) {
                    this.f11432c.a(false);
                    this.f11432c.b(true);
                } else {
                    this.f11432c.a(false);
                    this.f11432c.b(false);
                }
                m.getWindow().getDecorView().post(this);
            }
        }
    }

    public void b() {
        this.f11432c = null;
        g gVar = this.f11431b;
        if (gVar != null) {
            gVar.A();
            this.f11431b = null;
        }
    }

    public void c(Configuration configuration) {
        g gVar = this.f11431b;
        if (gVar != null) {
            gVar.a(configuration);
            a(configuration);
        }
    }
}
