package com.huxq17.floatball.libarary;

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
import com.huxq17.floatball.libarary.menu.FloatMenuCfg;
import com.huxq17.floatball.libarary.menu.MenuItem;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huxq17.floatball.libarary.c */
/* loaded from: classes2.dex */
public class FloatBallManager {

    /* renamed from: a */
    public int f26576a;

    /* renamed from: b */
    public int f26577b;

    /* renamed from: c */
    public int f26578c;

    /* renamed from: d */
    public int f26579d;

    /* renamed from: e */
    private AbstractC4688a f26580e;

    /* renamed from: f */
    private AbstractC4689b f26581f;

    /* renamed from: g */
    private WindowManager f26582g;

    /* renamed from: h */
    private Context f26583h;

    /* renamed from: i */
    private FloatBall f26584i;

    /* renamed from: j */
    private FloatMenu f26585j;

    /* renamed from: k */
    private StatusBarView f26586k;

    /* renamed from: l */
    private boolean f26587l;

    /* renamed from: m */
    private List<MenuItem> f26588m;

    /* renamed from: n */
    private Activity f26589n;

    /* compiled from: FloatBallManager.java */
    /* renamed from: com.huxq17.floatball.libarary.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4688a {
        /* renamed from: a */
        void mo14722a(Activity activity);

        /* renamed from: a */
        boolean mo14723a();

        /* renamed from: a */
        boolean mo14721a(Context context);
    }

    /* compiled from: FloatBallManager.java */
    /* renamed from: com.huxq17.floatball.libarary.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4689b {
        /* renamed from: a */
        void m14787a();
    }

    public FloatBallManager(Context context, FloatBallCfg floatBallCfg) {
        this(context, floatBallCfg, (FloatMenuCfg) null);
    }

    public FloatBallManager(Context context, FloatBallCfg floatBallCfg, FloatMenuCfg aVar) {
        this.f26587l = false;
        this.f26588m = new ArrayList();
        this.f26583h = context.getApplicationContext();
        FloatBallUtil.f26604a = false;
        this.f26582g = (WindowManager) this.f26583h.getSystemService("window");
        m14804d();
        this.f26584i = new FloatBall(this.f26583h, this, floatBallCfg);
        this.f26585j = new FloatMenu(this.f26583h, this, aVar);
        this.f26586k = new StatusBarView(this.f26583h, this);
    }

    public FloatBallManager(Activity activity, FloatBallCfg floatBallCfg) {
        this(activity, floatBallCfg, (FloatMenuCfg) null);
    }

    public FloatBallManager(Activity activity, FloatBallCfg floatBallCfg, FloatMenuCfg aVar) {
        this.f26587l = false;
        this.f26588m = new ArrayList();
        this.f26589n = activity;
        FloatBallUtil.f26604a = true;
        this.f26582g = (WindowManager) this.f26589n.getSystemService("window");
        m14804d();
        this.f26584i = new FloatBall(this.f26589n, this, floatBallCfg);
        this.f26585j = new FloatMenu(this.f26589n, this, aVar);
        this.f26586k = new StatusBarView(this.f26589n, this);
    }

    /* renamed from: a */
    public void m14812a() {
        m14796l();
    }

    /* renamed from: a */
    public FloatBallManager m14808a(MenuItem bVar) {
        this.f26588m.add(bVar);
        return this;
    }

    /* renamed from: b */
    public int m14806b() {
        List<MenuItem> list = this.f26588m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: a */
    public FloatBallManager m14807a(List<MenuItem> list) {
        this.f26588m = list;
        return this;
    }

    /* renamed from: l */
    private void m14796l() {
        this.f26585j.m14672d();
        for (MenuItem bVar : this.f26588m) {
            this.f26585j.m14681a(bVar);
        }
    }

    /* renamed from: c */
    public int m14805c() {
        return this.f26584i.getSize();
    }

    /* renamed from: d */
    public void m14804d() {
        if (Build.VERSION.SDK_INT >= 13) {
            Point point = new Point();
            this.f26582g.getDefaultDisplay().getSize(point);
            this.f26576a = point.x;
            this.f26577b = point.y;
            return;
        }
        this.f26576a = this.f26582g.getDefaultDisplay().getWidth();
        this.f26577b = this.f26582g.getDefaultDisplay().getHeight();
    }

    /* renamed from: e */
    public int m14803e() {
        return this.f26586k.getStatusBarHeight();
    }

    /* renamed from: f */
    public void m14802f() {
        this.f26584i.m14720a();
    }

    /* renamed from: g */
    public void m14801g() {
        if (this.f26589n == null) {
            AbstractC4688a aVar = this.f26580e;
            if (aVar != null) {
                if (!aVar.mo14721a(this.f26583h)) {
                    this.f26580e.mo14723a();
                    return;
                }
            } else {
                return;
            }
        }
        if (!this.f26587l) {
            this.f26587l = true;
            this.f26584i.setVisibility(0);
            this.f26586k.m14691a(this.f26582g);
            this.f26584i.m14716a(this.f26582g);
            this.f26585j.m14677b(this.f26582g);
        }
    }

    /* renamed from: h */
    public void m14800h() {
        this.f26585j.m14688a();
    }

    /* renamed from: i */
    public void m14799i() {
        this.f26584i.setVisibility(0);
        this.f26584i.m14705c();
        this.f26585j.m14677b(this.f26582g);
    }

    /* renamed from: j */
    public void m14798j() {
        List<MenuItem> list = this.f26588m;
        if (list == null || list.size() <= 0) {
            AbstractC4689b bVar = this.f26581f;
            if (bVar != null) {
                bVar.m14787a();
                return;
            }
            return;
        }
        this.f26585j.m14683a(this.f26582g);
    }

    /* renamed from: k */
    public void m14797k() {
        if (this.f26587l) {
            this.f26587l = false;
            this.f26584i.m14707b(this.f26582g);
            this.f26585j.m14677b(this.f26582g);
            this.f26586k.m14689b(this.f26582g);
        }
    }

    /* renamed from: a */
    public void m14811a(Configuration configuration) {
        m14804d();
        m14799i();
    }

    /* renamed from: a */
    public void m14810a(AbstractC4688a aVar) {
        this.f26580e = aVar;
    }

    /* renamed from: a */
    public void m14809a(AbstractC4689b bVar) {
        this.f26581f = bVar;
    }
}
