package d.e.d;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MenuItem;
import android.view.View;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.ui.video.p;
import com.duoduo.util.a0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.u0.c;
import d.e.d.v0.a.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserDetailVideoFra.java */
/* loaded from: classes.dex */
public class r0 extends r {
    private static final String h1 = "UserFragment";
    private static final int i1 = 0;
    private v d1;
    private d.e.d.v0.a.e.b e1;
    private p f1;
    private b.c g1 = new b();

    /* compiled from: UserDetailVideoFra.java */
    /* loaded from: classes.dex */
    class a implements p.b {

        /* compiled from: UserDetailVideoFra.java */
        /* renamed from: d.e.d.r0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0253a implements a0.f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Video f9042a;

            C0253a(Video video) {
                this.f9042a = video;
            }

            @Override // com.duoduo.util.a0.f
            public void a(int i2) {
                r0.this.a(this.f9042a);
            }
        }

        a() {
        }

        @Override // com.duoduo.ui.video.p.b
        public void a(MenuItem menuItem, int i2) {
            Video f2 = r0.this.f1.f(i2);
            if (f2 != null) {
                a0.a(r0.this.b(), String.format(k0.b((int) R.string.vd_offline_tips), f2.s), new C0253a(f2), null);
            }
        }
    }

    /* compiled from: UserDetailVideoFra.java */
    /* loaded from: classes.dex */
    class b implements b.c {
        b() {
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            o.a(r0.this.b(), (ArrayList) r0.this.f1.f(), r0.this.f1.f(i2), ((m) r0.this).H0, ((r) r0.this).Y0, "UserDetail");
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    public r0() {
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
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.User;
            this.d1 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        if (this.H0 == null) {
            return null;
        }
        return c.c(this.d1.f3717a, d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0, 0);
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

    @Override // d.e.d.h1.r, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setHasFixedSize(true);
        this.S0.removeAllViews();
        this.e1.e();
        this.e1.a(this.T0);
        this.S0.setLayoutManager(new GridLayoutManager(i(), 3));
        this.S0.setAdapter(this.e1);
        this.f1.a(this.g1);
        this.f1.a(new a());
    }

    @Override // d.e.d.h1.r
    protected f j(int i2) {
        return c.j(this.H0.f3681e, i2);
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_user_sub_detail;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        if (!m.b(jSONObject)) {
            List<Video> b2 = Video.b(jSONObject);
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
        r0.super.c(bundle);
        M0();
        this.f1 = new p(b(), this.d1.f3717a);
        this.e1 = new d.e.d.v0.a.e.b(this.f1);
    }

    public static r0 a(q qVar) {
        r0 r0Var = new r0();
        r0Var.m(a(qVar.f3682f, qVar.f3681e));
        return r0Var;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Video video) {
        d.e.d.u0.c.a(video, (c.n0) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.r
    public void a(JSONObject jSONObject, int i2) {
        if (!m.b(jSONObject)) {
            List<Video> b2 = Video.b(jSONObject);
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
