package p067e.p130f.p131a.p136e.p138c;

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
import p067e.p130f.p131a.p136e.p138c.p139d.FloatMenuCfg;
import p067e.p130f.p131a.p136e.p138c.p139d.MenuItem;

/* renamed from: e.f.a.e.c.a */
/* loaded from: classes.dex */
public class FloatBallManager {

    /* renamed from: a */
    public int f13216a;

    /* renamed from: b */
    public int f13217b;

    /* renamed from: c */
    public AbstractC4329a f13218c;

    /* renamed from: d */
    public AbstractC4330b f13219d;

    /* renamed from: e */
    public WindowManager f13220e;

    /* renamed from: f */
    public Context f13221f;

    /* renamed from: g */
    public FloatBall f13222g;

    /* renamed from: h */
    public FloatMenu f13223h;

    /* renamed from: i */
    public StatusBarView f13224i;

    /* renamed from: j */
    public int f13225j;

    /* renamed from: k */
    public int f13226k;

    /* renamed from: l */
    public boolean f13227l = false;

    /* renamed from: m */
    public List<MenuItem> f13228m = new ArrayList();

    /* renamed from: n */
    public Activity f13229n;

    /* compiled from: FloatBallManager.java */
    /* renamed from: e.f.a.e.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4329a {
        /* renamed from: a */
        boolean m9046a();

        /* renamed from: a */
        boolean m9045a(Context context);
    }

    /* compiled from: FloatBallManager.java */
    /* renamed from: e.f.a.e.c.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC4330b {
        /* renamed from: a */
        void m9044a();
    }

    public FloatBallManager(Activity activity, FloatBallCfg floatBallCfg, FloatMenuCfg aVar) {
        this.f13229n = activity;
        this.f13220e = (WindowManager) this.f13229n.getSystemService("window");
        m9055c();
        this.f13222g = new FloatBall(this.f13229n, this, floatBallCfg);
        this.f13223h = new FloatMenu(this.f13229n, this, aVar);
        this.f13224i = new StatusBarView(this.f13229n, this);
    }

    /* renamed from: a */
    public void m9059a() {
        m9051g();
    }

    /* renamed from: b */
    public void m9056b() {
        this.f13223h.m20052a();
    }

    /* renamed from: c */
    public void m9055c() {
        if (Build.VERSION.SDK_INT >= 13) {
            Point point = new Point();
            this.f13220e.getDefaultDisplay().getSize(point);
            this.f13216a = point.x;
            this.f13217b = point.y;
            return;
        }
        this.f13216a = this.f13220e.getDefaultDisplay().getWidth();
        this.f13217b = this.f13220e.getDefaultDisplay().getHeight();
    }

    /* renamed from: d */
    public int m9054d() {
        return this.f13222g.getSize();
    }

    /* renamed from: e */
    public int m9053e() {
        return this.f13224i.getStatusBarHeight();
    }

    /* renamed from: f */
    public void m9052f() {
        if (this.f13227l) {
            this.f13227l = false;
            this.f13222g.m20068b(this.f13220e);
            this.f13223h.m20042b(this.f13220e);
            this.f13224i.m20053b(this.f13220e);
        }
    }

    /* renamed from: g */
    public final void m9051g() {
        this.f13223h.m20040c();
        for (MenuItem bVar : this.f13228m) {
            this.f13223h.m20046a(bVar);
        }
    }

    /* renamed from: h */
    public void m9050h() {
        List<MenuItem> list = this.f13228m;
        if (list == null || list.size() <= 0) {
            AbstractC4330b bVar = this.f13219d;
            if (bVar != null) {
                bVar.m9044a();
                return;
            }
            return;
        }
        this.f13223h.m20048a(this.f13220e);
    }

    /* renamed from: i */
    public void m9049i() {
        this.f13222g.m20066c();
    }

    /* renamed from: j */
    public void m9048j() {
        this.f13222g.setVisibility(0);
        this.f13222g.m20063d();
        this.f13223h.m20042b(this.f13220e);
    }

    /* renamed from: k */
    public void m9047k() {
        if (this.f13229n == null) {
            AbstractC4329a aVar = this.f13218c;
            if (aVar != null) {
                if (!aVar.m9045a(this.f13221f)) {
                    this.f13218c.m9046a();
                    return;
                }
            } else {
                return;
            }
        }
        if (!this.f13227l) {
            this.f13227l = true;
            this.f13222g.setVisibility(0);
            this.f13224i.m20055a(this.f13220e);
            this.f13222g.m20078a(this.f13220e);
            this.f13223h.m20042b(this.f13220e);
        }
    }

    public void setOnFloatBallClickListener(AbstractC4330b bVar) {
        this.f13219d = bVar;
    }

    /* renamed from: a */
    public FloatBallManager m9057a(MenuItem bVar) {
        this.f13228m.add(bVar);
        return this;
    }

    /* renamed from: a */
    public void m9058a(Configuration configuration) {
        m9055c();
        m9048j();
    }
}
