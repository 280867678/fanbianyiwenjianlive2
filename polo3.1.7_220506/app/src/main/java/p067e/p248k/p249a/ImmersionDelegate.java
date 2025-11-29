package p067e.p248k.p249a;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.support.p001v4.app.DialogFragment;
import android.support.p001v4.app.Fragment;

/* renamed from: e.k.a.i */
/* loaded from: classes.dex */
public class ImmersionDelegate implements Runnable {

    /* renamed from: b */
    public ImmersionBar f17127b;

    /* renamed from: c */
    public BarProperties f17128c;

    /* renamed from: d */
    public OnBarListener f17129d;

    /* renamed from: e */
    public int f17130e;

    public ImmersionDelegate(Object obj) {
        if (obj instanceof Activity) {
            if (this.f17127b == null) {
                this.f17127b = new ImmersionBar((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.f17127b != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.f17127b = new ImmersionBar((DialogFragment) obj);
            } else {
                this.f17127b = new ImmersionBar((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.f17127b == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f17127b = new ImmersionBar((android.app.DialogFragment) obj);
            } else {
                this.f17127b = new ImmersionBar((android.app.Fragment) obj);
            }
        }
    }

    /* renamed from: a */
    public ImmersionBar m5041a() {
        return this.f17127b;
    }

    /* renamed from: b */
    public void m5038b(Configuration configuration) {
        m5040a(configuration);
    }

    /* renamed from: c */
    public void m5037c() {
        ImmersionBar gVar = this.f17127b;
        if (gVar != null) {
            gVar.m5107B();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ImmersionBar gVar = this.f17127b;
        if (gVar != null && gVar.m5055m() != null) {
            Activity m = this.f17127b.m5055m();
            BarConfig aVar = new BarConfig(m);
            this.f17128c.m5118e(aVar.m5129d());
            this.f17128c.m5121c(aVar.m5128e());
            this.f17128c.m5124b(aVar.m5134b());
            this.f17128c.m5122c(aVar.m5131c());
            this.f17128c.m5126a(aVar.m5138a());
            boolean d = NotchUtils.m5025d(m);
            this.f17128c.m5119d(d);
            if (d && this.f17130e == 0) {
                this.f17130e = NotchUtils.m5029b(m);
                this.f17128c.m5120d(this.f17130e);
            }
            this.f17129d.m5008a(this.f17128c);
        }
    }

    /* renamed from: a */
    public final void m5040a(Configuration configuration) {
        ImmersionBar gVar = this.f17127b;
        if (gVar != null && gVar.m5043y() && Build.VERSION.SDK_INT >= 19) {
            this.f17129d = this.f17127b.m5053o().f17054O;
            if (this.f17129d != null) {
                Activity m = this.f17127b.m5055m();
                if (this.f17128c == null) {
                    this.f17128c = new BarProperties();
                }
                this.f17128c.m5117e(configuration.orientation == 1);
                int rotation = m.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation == 1) {
                    this.f17128c.m5125a(true);
                    this.f17128c.m5123b(false);
                } else if (rotation == 3) {
                    this.f17128c.m5125a(false);
                    this.f17128c.m5123b(true);
                } else {
                    this.f17128c.m5125a(false);
                    this.f17128c.m5123b(false);
                }
                m.getWindow().getDecorView().post(this);
            }
        }
    }

    /* renamed from: b */
    public void m5039b() {
        this.f17128c = null;
        ImmersionBar gVar = this.f17127b;
        if (gVar != null) {
            gVar.m5108A();
            this.f17127b = null;
        }
    }

    /* renamed from: c */
    public void m5036c(Configuration configuration) {
        ImmersionBar gVar = this.f17127b;
        if (gVar != null) {
            gVar.m5088a(configuration);
            m5040a(configuration);
        }
    }
}
