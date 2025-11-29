package e.f.a.e.c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import com.comod.baselib.view.floatball.floatball.FloatBall;
import com.comod.baselib.view.floatball.floatball.FloatBallCfg;
import com.comod.baselib.view.floatball.floatball.StatusBarView;
import com.comod.baselib.view.floatball.menu.FloatMenu;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FloatBallManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f8742a;

    /* renamed from: b  reason: collision with root package name */
    public int f8743b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractC0087a f8744c;

    /* renamed from: d  reason: collision with root package name */
    public b f8745d;

    /* renamed from: e  reason: collision with root package name */
    public WindowManager f8746e;

    /* renamed from: f  reason: collision with root package name */
    public Context f8747f;

    /* renamed from: g  reason: collision with root package name */
    public FloatBall f8748g;

    /* renamed from: h  reason: collision with root package name */
    public FloatMenu f8749h;

    /* renamed from: i  reason: collision with root package name */
    public StatusBarView f8750i;
    public int j;
    public int k;
    public boolean l = false;
    public List<e.f.a.e.c.d.b> m = new ArrayList();
    public Activity n;

    /* compiled from: FloatBallManager.java */
    /* renamed from: e.f.a.e.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0087a {
        boolean a();

        boolean a(Context context);
    }

    /* compiled from: FloatBallManager.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public a(Activity activity, FloatBallCfg floatBallCfg, e.f.a.e.c.d.a aVar) {
        this.n = activity;
        this.f8746e = (WindowManager) this.n.getSystemService("window");
        c();
        this.f8748g = new FloatBall(this.n, this, floatBallCfg);
        this.f8749h = new FloatMenu(this.n, this, aVar);
        this.f8750i = new StatusBarView(this.n, this);
    }

    public void a() {
        g();
    }

    public void b() {
        this.f8749h.a();
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 13) {
            Point point = new Point();
            this.f8746e.getDefaultDisplay().getSize(point);
            this.f8742a = point.x;
            this.f8743b = point.y;
            return;
        }
        this.f8742a = this.f8746e.getDefaultDisplay().getWidth();
        this.f8743b = this.f8746e.getDefaultDisplay().getHeight();
    }

    public int d() {
        return this.f8748g.getSize();
    }

    public int e() {
        return this.f8750i.getStatusBarHeight();
    }

    public void f() {
        if (this.l) {
            this.l = false;
            this.f8748g.b(this.f8746e);
            this.f8749h.b(this.f8746e);
            this.f8750i.b(this.f8746e);
        }
    }

    public final void g() {
        this.f8749h.c();
        for (e.f.a.e.c.d.b bVar : this.m) {
            this.f8749h.a(bVar);
        }
    }

    public void h() {
        List<e.f.a.e.c.d.b> list = this.m;
        if (list == null || list.size() <= 0) {
            b bVar = this.f8745d;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        this.f8749h.a(this.f8746e);
    }

    public void i() {
        this.f8748g.c();
    }

    public void j() {
        this.f8748g.setVisibility(0);
        this.f8748g.d();
        this.f8749h.b(this.f8746e);
    }

    public void k() {
        if (this.n == null) {
            AbstractC0087a aVar = this.f8744c;
            if (aVar != null) {
                if (!aVar.a(this.f8747f)) {
                    this.f8744c.a();
                    return;
                }
            } else {
                return;
            }
        }
        if (!this.l) {
            this.l = true;
            this.f8748g.setVisibility(0);
            this.f8750i.a(this.f8746e);
            this.f8748g.a(this.f8746e);
            this.f8749h.b(this.f8746e);
        }
    }

    public void setOnFloatBallClickListener(b bVar) {
        this.f8745d = bVar;
    }

    public a a(e.f.a.e.c.d.b bVar) {
        this.m.add(bVar);
        return this;
    }

    public void a(Configuration configuration) {
        c();
        j();
    }
}
