package e.t.a.i.j0;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;

/* compiled from: ImmersionDelegate.java */
/* loaded from: classes2.dex */
public class h implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public ImmersionBar f13927b;

    /* renamed from: c  reason: collision with root package name */
    public c f13928c;

    /* renamed from: d  reason: collision with root package name */
    public l f13929d;

    /* renamed from: e  reason: collision with root package name */
    public int f13930e;

    public h(Object obj) {
        if (obj instanceof Activity) {
            if (this.f13927b == null) {
                this.f13927b = new ImmersionBar((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.f13927b != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.f13927b = new ImmersionBar((DialogFragment) obj);
            } else {
                this.f13927b = new ImmersionBar((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.f13927b == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f13927b = new ImmersionBar((android.app.DialogFragment) obj);
            } else {
                this.f13927b = new ImmersionBar((android.app.Fragment) obj);
            }
        }
    }

    public ImmersionBar a() {
        return this.f13927b;
    }

    public void b(Configuration configuration) {
        a(configuration);
    }

    public void c() {
        ImmersionBar immersionBar = this.f13927b;
        if (immersionBar != null) {
            immersionBar.onResume();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ImmersionBar immersionBar = this.f13927b;
        if (immersionBar != null && immersionBar.getActivity() != null) {
            Activity activity = this.f13927b.getActivity();
            a aVar = new a(activity);
            this.f13928c.e(aVar.d());
            this.f13928c.c(aVar.e());
            this.f13928c.b(aVar.b());
            this.f13928c.c(aVar.c());
            this.f13928c.a(aVar.a());
            boolean d2 = j.d(activity);
            this.f13928c.d(d2);
            if (d2 && this.f13930e == 0) {
                this.f13930e = j.b(activity);
                this.f13928c.d(this.f13930e);
            }
            this.f13929d.a(this.f13928c);
        }
    }

    public final void a(Configuration configuration) {
        ImmersionBar immersionBar = this.f13927b;
        if (immersionBar != null && immersionBar.initialized() && Build.VERSION.SDK_INT >= 19) {
            this.f13929d = this.f13927b.getBarParams().O;
            if (this.f13929d != null) {
                Activity activity = this.f13927b.getActivity();
                if (this.f13928c == null) {
                    this.f13928c = new c();
                }
                this.f13928c.e(configuration.orientation == 1);
                int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation == 1) {
                    this.f13928c.a(true);
                    this.f13928c.b(false);
                } else if (rotation == 3) {
                    this.f13928c.a(false);
                    this.f13928c.b(true);
                } else {
                    this.f13928c.a(false);
                    this.f13928c.b(false);
                }
                activity.getWindow().getDecorView().post(this);
            }
        }
    }

    public void b() {
        this.f13928c = null;
        ImmersionBar immersionBar = this.f13927b;
        if (immersionBar != null) {
            immersionBar.onDestroy();
            this.f13927b = null;
        }
    }

    public void c(Configuration configuration) {
        ImmersionBar immersionBar = this.f13927b;
        if (immersionBar != null) {
            immersionBar.onConfigurationChanged(configuration);
            a(configuration);
        }
    }

    public h(Activity activity, Dialog dialog) {
        if (this.f13927b == null) {
            this.f13927b = new ImmersionBar(activity, dialog);
        }
    }
}
