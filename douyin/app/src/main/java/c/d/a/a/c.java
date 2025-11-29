package c.d.a.a;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import com.huxq17.floatball.libarary.floatball.FloatBall;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;
import com.huxq17.floatball.libarary.floatball.StatusBarView;
import com.huxq17.floatball.libarary.menu.FloatMenu;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FloatBallManager.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public int f2738a;

    /* renamed from: b  reason: collision with root package name */
    public int f2739b;

    /* renamed from: c  reason: collision with root package name */
    private a f2740c;

    /* renamed from: d  reason: collision with root package name */
    private b f2741d;
    private WindowManager e;
    private Context f;
    private FloatBall g;
    private FloatMenu h;
    private StatusBarView i;
    public int j;
    public int k;
    private boolean l;
    private List<com.huxq17.floatball.libarary.menu.b> m;
    private Activity n;

    /* compiled from: FloatBallManager.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(Activity activity);

        boolean a();

        boolean a(Context context);
    }

    /* compiled from: FloatBallManager.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    public c(Context context, FloatBallCfg floatBallCfg) {
        this(context, floatBallCfg, (com.huxq17.floatball.libarary.menu.a) null);
    }

    private void l() {
        this.h.d();
        for (com.huxq17.floatball.libarary.menu.b bVar : this.m) {
            this.h.a(bVar);
        }
    }

    public void a() {
        l();
    }

    public void b() {
        this.h.a();
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 13) {
            Point point = new Point();
            this.e.getDefaultDisplay().getSize(point);
            this.f2738a = point.x;
            this.f2739b = point.y;
            return;
        }
        this.f2738a = this.e.getDefaultDisplay().getWidth();
        this.f2739b = this.e.getDefaultDisplay().getHeight();
    }

    public int d() {
        return this.g.getSize();
    }

    public int e() {
        List<com.huxq17.floatball.libarary.menu.b> list = this.m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int f() {
        return this.i.getStatusBarHeight();
    }

    public void g() {
        if (this.l) {
            this.l = false;
            this.g.b(this.e);
            this.h.b(this.e);
            this.i.b(this.e);
        }
    }

    public void h() {
        List<com.huxq17.floatball.libarary.menu.b> list = this.m;
        if (list == null || list.size() <= 0) {
            b bVar = this.f2741d;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        this.h.a(this.e);
    }

    public void i() {
        this.g.b();
    }

    public void j() {
        this.g.setVisibility(0);
        this.g.c();
        this.h.b(this.e);
    }

    public void k() {
        if (this.n == null) {
            a aVar = this.f2740c;
            if (aVar != null) {
                if (!aVar.a(this.f)) {
                    this.f2740c.a();
                    return;
                }
            } else {
                return;
            }
        }
        if (!this.l) {
            this.l = true;
            this.g.setVisibility(0);
            this.i.a(this.e);
            this.g.a(this.e);
            this.h.b(this.e);
        }
    }

    public c(Context context, FloatBallCfg floatBallCfg, com.huxq17.floatball.libarary.menu.a aVar) {
        this.l = false;
        this.m = new ArrayList();
        this.f = context.getApplicationContext();
        d.f2742a = false;
        this.e = (WindowManager) this.f.getSystemService("window");
        c();
        this.g = new FloatBall(this.f, this, floatBallCfg);
        this.h = new FloatMenu(this.f, this, aVar);
        this.i = new StatusBarView(this.f, this);
    }

    public c a(com.huxq17.floatball.libarary.menu.b bVar) {
        this.m.add(bVar);
        return this;
    }

    public c a(List<com.huxq17.floatball.libarary.menu.b> list) {
        this.m = list;
        return this;
    }

    public void a(Configuration configuration) {
        c();
        j();
    }

    public void a(a aVar) {
        this.f2740c = aVar;
    }

    public void a(b bVar) {
        this.f2741d = bVar;
    }

    public c(Activity activity, FloatBallCfg floatBallCfg) {
        this(activity, floatBallCfg, (com.huxq17.floatball.libarary.menu.a) null);
    }

    public c(Activity activity, FloatBallCfg floatBallCfg, com.huxq17.floatball.libarary.menu.a aVar) {
        this.l = false;
        this.m = new ArrayList();
        this.n = activity;
        d.f2742a = true;
        this.e = (WindowManager) this.n.getSystemService("window");
        c();
        this.g = new FloatBall(this.n, this, floatBallCfg);
        this.h = new FloatMenu(this.n, this, aVar);
        this.i = new StatusBarView(this.n, this);
    }
}
