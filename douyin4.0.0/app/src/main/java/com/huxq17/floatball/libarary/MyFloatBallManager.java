package com.huxq17.floatball.libarary;

import android.app.Activity;
import android.content.Context;
import com.alipay.sdk.widget.C1721d;
import com.huxq17.floatball.libarary.FloatBallManager;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;
import com.huxq17.floatball.libarary.menu.FloatMenuCfg;
import com.huxq17.floatball.libarary.menu.MenuItem;
import com.huxq17.floatball.libarary.p264a.FloatPermissionManager;
import com.huxq17.floatball.libarary.p267c.BackGroudSeletor;
import com.huxq17.floatball.libarary.p267c.DensityUtil;

/* renamed from: com.huxq17.floatball.libarary.f */
/* loaded from: classes2.dex */
public class MyFloatBallManager {

    /* renamed from: a */
    private static final MyFloatBallManager f26605a = new MyFloatBallManager();

    /* renamed from: b */
    private FloatBallManager f26606b;

    /* renamed from: c */
    private FloatPermissionManager f26607c;

    /* renamed from: d */
    private ActivityLifeCycleListener f26608d;

    /* renamed from: e */
    private Activity f26609e;

    /* renamed from: f */
    private AbstractC4696a f26610f;

    /* renamed from: g */
    private String[] f26611g;

    /* compiled from: MyFloatBallManager.java */
    /* renamed from: com.huxq17.floatball.libarary.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4696a {
        /* renamed from: a */
        void mo11411a(String str);
    }

    /* renamed from: a */
    public static MyFloatBallManager m14735a() {
        MyFloatBallManager fVar = f26605a;
        return fVar == null ? new MyFloatBallManager() : fVar;
    }

    /* renamed from: a */
    public void m14731a(boolean z, Activity activity) {
        FloatBallCfg floatBallCfg = new FloatBallCfg(DensityUtil.m14784a(activity, 45.0f), BackGroudSeletor.m14790b("ic_floatball", activity), FloatBallCfg.Gravity.RIGHT_CENTER);
        floatBallCfg.m14692a(false);
        if (z) {
            this.f26606b = new FloatBallManager(activity, floatBallCfg, new FloatMenuCfg(DensityUtil.m14784a(activity, 180.0f), DensityUtil.m14784a(activity, 40.0f)));
            m14734a(activity);
            return;
        }
        this.f26606b = new FloatBallManager(activity, floatBallCfg);
    }

    /* renamed from: b */
    public void m14727b(boolean z, Activity activity) {
        this.f26609e = activity;
        FloatBallCfg floatBallCfg = new FloatBallCfg(DensityUtil.m14784a(activity, 45.0f), BackGroudSeletor.m14790b("ic_floatball", activity), FloatBallCfg.Gravity.RIGHT_CENTER);
        floatBallCfg.m14692a(false);
        if (z) {
            this.f26606b = new FloatBallManager(activity.getApplicationContext(), floatBallCfg, new FloatMenuCfg(DensityUtil.m14784a(activity, 180.0f), DensityUtil.m14784a(activity, 40.0f)));
            m14734a(activity);
        } else {
            this.f26606b = new FloatBallManager(activity.getApplicationContext(), floatBallCfg);
        }
        m14729b(activity);
    }

    /* renamed from: a */
    private void m14734a(Activity activity) {
        MenuItem bVar = new MenuItem(BackGroudSeletor.m14790b("game_charge", activity)) { // from class: com.huxq17.floatball.libarary.f.1
            @Override // com.huxq17.floatball.libarary.menu.MenuItem
            /* renamed from: a */
            public void mo6661a() {
                if (MyFloatBallManager.this.f26610f != null) {
                    MyFloatBallManager.this.f26610f.mo11411a("charge");
                }
                MyFloatBallManager.this.f26606b.m14800h();
            }
        };
        MenuItem bVar2 = new MenuItem(BackGroudSeletor.m14790b("game_reload", activity)) { // from class: com.huxq17.floatball.libarary.f.2
            @Override // com.huxq17.floatball.libarary.menu.MenuItem
            /* renamed from: a */
            public void mo6661a() {
                if (MyFloatBallManager.this.f26610f != null) {
                    MyFloatBallManager.this.f26610f.mo11411a("reload");
                }
                MyFloatBallManager.this.f26606b.m14800h();
            }
        };
        this.f26606b.m14808a(bVar).m14808a(bVar2).m14808a(new MenuItem(BackGroudSeletor.m14790b("game_exit", activity)) { // from class: com.huxq17.floatball.libarary.f.3
            @Override // com.huxq17.floatball.libarary.menu.MenuItem
            /* renamed from: a */
            public void mo6661a() {
                if (MyFloatBallManager.this.f26610f != null) {
                    MyFloatBallManager.this.f26610f.mo11411a(C1721d.f11593q);
                }
                MyFloatBallManager.this.f26606b.m14800h();
            }
        }).m14812a();
    }

    /* renamed from: b */
    private void m14729b(final Activity activity) {
        this.f26607c = new FloatPermissionManager();
        this.f26608d = new ActivityLifeCycleListener(this.f26606b);
        this.f26606b.m14810a(new FloatBallManager.AbstractC4688a() { // from class: com.huxq17.floatball.libarary.f.4
            @Override // com.huxq17.floatball.libarary.FloatBallManager.AbstractC4688a
            /* renamed from: a */
            public boolean mo14723a() {
                mo14722a(activity);
                return true;
            }

            @Override // com.huxq17.floatball.libarary.FloatBallManager.AbstractC4688a
            /* renamed from: a */
            public boolean mo14721a(Context context) {
                return MyFloatBallManager.this.f26607c.m14861b(context);
            }

            @Override // com.huxq17.floatball.libarary.FloatBallManager.AbstractC4688a
            /* renamed from: a */
            public void mo14722a(Activity activity2) {
                MyFloatBallManager.this.f26607c.m14860c(activity2);
            }
        });
    }

    /* renamed from: b */
    public void m14730b() {
        FloatBallManager cVar = this.f26606b;
        if (cVar != null) {
            cVar.m14801g();
        }
    }

    /* renamed from: c */
    public void m14726c() {
        FloatBallManager cVar = this.f26606b;
        if (cVar != null) {
            cVar.m14797k();
        }
    }

    /* renamed from: a */
    public void m14733a(AbstractC4696a aVar) {
        this.f26610f = aVar;
    }

    /* renamed from: d */
    public void m14724d() {
        Activity activity = this.f26609e;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this.f26608d);
            this.f26609e = null;
        }
    }
}
