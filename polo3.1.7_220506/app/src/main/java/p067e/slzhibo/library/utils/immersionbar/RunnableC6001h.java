package p067e.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.support.p001v4.app.DialogFragment;
import android.support.p001v4.app.Fragment;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;

/* compiled from: ImmersionDelegate.java */
/* renamed from: e.t.a.i.j0.h */
/* loaded from: classes2.dex */
public class RunnableC6001h implements Runnable {

    /* renamed from: b */
    public ImmersionBar f20164b;

    /* renamed from: c */
    public C5994c f20165c;

    /* renamed from: d */
    public AbstractC6007l f20166d;

    /* renamed from: e */
    public int f20167e;

    public RunnableC6001h(Object obj) {
        if (obj instanceof Activity) {
            if (this.f20164b == null) {
                this.f20164b = new ImmersionBar((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.f20164b != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.f20164b = new ImmersionBar((DialogFragment) obj);
            } else {
                this.f20164b = new ImmersionBar((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.f20164b == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f20164b = new ImmersionBar((android.app.DialogFragment) obj);
            } else {
                this.f20164b = new ImmersionBar((android.app.Fragment) obj);
            }
        }
    }

    /* renamed from: a */
    public ImmersionBar m1438a() {
        return this.f20164b;
    }

    /* renamed from: b */
    public void m1435b(Configuration configuration) {
        m1437a(configuration);
    }

    /* renamed from: c */
    public void m1434c() {
        ImmersionBar immersionBar = this.f20164b;
        if (immersionBar != null) {
            immersionBar.onResume();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ImmersionBar immersionBar = this.f20164b;
        if (immersionBar != null && immersionBar.getActivity() != null) {
            Activity activity = this.f20164b.getActivity();
            C5992a aVar = new C5992a(activity);
            this.f20165c.m1448e(aVar.m1459d());
            this.f20165c.m1451c(aVar.m1458e());
            this.f20165c.m1454b(aVar.m1464b());
            this.f20165c.m1452c(aVar.m1461c());
            this.f20165c.m1456a(aVar.m1468a());
            boolean d = C6005j.m1419d(activity);
            this.f20165c.m1449d(d);
            if (d && this.f20167e == 0) {
                this.f20167e = C6005j.m1425b(activity);
                this.f20165c.m1450d(this.f20167e);
            }
            this.f20166d.m1402a(this.f20165c);
        }
    }

    /* renamed from: a */
    public final void m1437a(Configuration configuration) {
        ImmersionBar immersionBar = this.f20164b;
        if (immersionBar != null && immersionBar.initialized() && Build.VERSION.SDK_INT >= 19) {
            this.f20166d = this.f20164b.getBarParams().f20121O;
            if (this.f20166d != null) {
                Activity activity = this.f20164b.getActivity();
                if (this.f20165c == null) {
                    this.f20165c = new C5994c();
                }
                this.f20165c.m1447e(configuration.orientation == 1);
                int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation == 1) {
                    this.f20165c.m1455a(true);
                    this.f20165c.m1453b(false);
                } else if (rotation == 3) {
                    this.f20165c.m1455a(false);
                    this.f20165c.m1453b(true);
                } else {
                    this.f20165c.m1455a(false);
                    this.f20165c.m1453b(false);
                }
                activity.getWindow().getDecorView().post(this);
            }
        }
    }

    /* renamed from: b */
    public void m1436b() {
        this.f20165c = null;
        ImmersionBar immersionBar = this.f20164b;
        if (immersionBar != null) {
            immersionBar.onDestroy();
            this.f20164b = null;
        }
    }

    /* renamed from: c */
    public void m1433c(Configuration configuration) {
        ImmersionBar immersionBar = this.f20164b;
        if (immersionBar != null) {
            immersionBar.onConfigurationChanged(configuration);
            m1437a(configuration);
        }
    }

    public RunnableC6001h(Activity activity, Dialog dialog) {
        if (this.f20164b == null) {
            this.f20164b = new ImmersionBar(activity, dialog);
        }
    }
}
