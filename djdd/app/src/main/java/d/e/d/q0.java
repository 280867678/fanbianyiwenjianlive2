package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MenuItem;
import android.view.View;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.media.j;
import com.duoduo.util.a0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.f.w;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.s0;
import d.e.d.u0.c;
import d.e.d.v0.a.b;
import i.b.a.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserDetailSongFra.java */
/* loaded from: classes.dex */
public class q0 extends r {
    private static final String h1 = "UserFragment";
    private v d1;
    private d.e.d.v0.a.e.b e1;
    private s0 f1;
    private b.c g1 = new b();

    /* compiled from: UserDetailSongFra.java */
    /* loaded from: classes.dex */
    class a implements s0.b {

        /* compiled from: UserDetailSongFra.java */
        /* renamed from: d.e.d.q0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0252a implements a0.f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.duoduo.data.model.r f9032a;

            C0252a(com.duoduo.data.model.r rVar) {
                this.f9032a = rVar;
            }

            @Override // com.duoduo.util.a0.f
            public void a(int i2) {
                q0.this.a(this.f9032a);
            }
        }

        a() {
        }

        @Override // d.e.d.s0.b
        public void a(MenuItem menuItem, int i2) {
            com.duoduo.data.model.r f2 = q0.this.f1.f(i2);
            if (f2 != null) {
                a0.a(q0.this.b(), String.format(k0.b((int) R.string.ugc_song_offline_tips), f2.f3688b), new C0252a(f2), null);
            }
        }
    }

    /* compiled from: UserDetailSongFra.java */
    /* loaded from: classes.dex */
    class b implements b.c {
        b() {
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            FragmentActivity b2 = q0.this.b();
            d.e.d.u0.c.a((Activity) b2, ((m) q0.this).H0.c(), q0.this.f1.f(), i2, "" + ((m) q0.this).H0.f3678b, "" + ((m) q0.this).H0.f3679c);
            o.a(q0.this.b(), q0.this.f1.f(i2), "UserDetail");
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* compiled from: UserDetailSongFra.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9035a = new int[j.values().length];

        static {
            try {
                f9035a[j.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9035a[j.TRACK_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public q0() {
        this.f0 = k0.b((int) R.string.app_name);
        this.g0 = k0.b((int) R.string.ugc_user_detail);
    }

    private void M0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            q qVar = this.H0;
            q.c cVar = q.c.User;
            qVar.f3678b = cVar;
            qVar.f3679c = cVar;
            this.d1 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        if (this.H0 == null) {
            return null;
        }
        return d.e.b.c.b(this.d1.f3717a, d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(8);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.G0.setVisibility(8);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
    }

    @Override // d.e.d.h1.m
    protected void G0() {
    }

    public void g0() {
        q0.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        q0.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // d.e.d.h1.r
    protected f j(int i2) {
        return d.e.b.c.i(this.H0.f3681e, i2);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = c.f9035a[fVar.f7831b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            com.duoduo.util.v0.a.c(h1, "Play Event: PLAYING");
            H0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_user_sub_detail;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        if (!m.b(jSONObject)) {
            v a2 = v.a(jSONObject);
            if (a2 != null) {
                i.b.a.c.e().c(new w(a2));
            }
            List<com.duoduo.data.model.r> b2 = com.duoduo.data.model.r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.f1.b(b2);
                this.e1.d();
            } else {
                K0();
            }
            if (b2 == null || b2.size() == 0) {
                i(0);
            }
        }
    }

    public final void c(Bundle bundle) {
        q0.super.c(bundle);
        M0();
        this.f1 = new s0(b(), this.d1.f3717a);
        this.e1 = new d.e.d.v0.a.e.b(this.f1);
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setHasFixedSize(true);
        this.S0.removeAllViews();
        this.e1.e();
        this.e1.a(this.T0);
        this.S0.setLayoutManager(new LinearLayoutManager(i()));
        this.S0.setAdapter(this.e1);
        this.f1.a(this.g1);
        this.f1.a(new a());
    }

    public static q0 a(q qVar) {
        q0 q0Var = new q0();
        q0Var.m(a(qVar.f3682f, qVar.f3681e));
        return q0Var;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.r rVar) {
        d.e.d.u0.c.a(rVar, (c.n0) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.r
    public void a(JSONObject jSONObject, int i2) {
        if (!m.b(jSONObject)) {
            List<com.duoduo.data.model.r> b2 = com.duoduo.data.model.r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.f1.a(b2);
                com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + b2.size());
                return;
            }
            K0();
        }
    }
}
