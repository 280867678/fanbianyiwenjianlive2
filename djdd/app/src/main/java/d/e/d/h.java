package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.e.b.f.x;
import d.e.b.g.k;
import d.e.b.g.q;
import d.e.d.h1.m;
import i.b.a.j;
import i.b.a.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ConcernListFragment.java */
/* loaded from: classes.dex */
public class h extends m0 {
    private Button h1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConcernListFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f8608a;

        a(List list) {
            this.f8608a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i2 = 0; i2 < this.f8608a.size(); i2++) {
                h.this.l(((r) this.f8608a.get(i2)).f3690d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConcernListFragment.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* compiled from: ConcernListFragment.java */
        /* loaded from: classes.dex */
        class a implements q.g {
            a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.k().a((Activity) h.this.b(), (q.g) new a());
        }
    }

    private void N0() {
        this.X0 = 1;
        this.z0 = false;
        this.C0 = false;
        this.V0 = false;
        this.c1.a();
        if (this.O0 != null) {
            i(0);
            if (this.h1 == null) {
                f(this.y0);
            }
            this.h1.setVisibility(0);
            this.A0.setText(k0.b((int) R.string.concern_login_tips));
        }
    }

    private void f(View view) {
        this.h1 = (Button) view.findViewById(R.id.bt_tips_nocontent);
        this.h1.setText(k0.b((int) R.string.concern_login));
        this.h1.setOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i2) {
        k.a().d("FLW" + q.k().f8059c.f3717a, "" + i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void B0() {
        if (q.k().f8059c != null) {
            super.B0();
        }
    }

    @Override // d.e.d.m0, d.e.d.h1.m
    protected void b(int i2, JSONObject jSONObject) {
        this.Z0.setRefreshing(false);
        d(jSONObject);
        if (!m.b(jSONObject)) {
            List<r> b2 = r.b(jSONObject);
            if (b2 != null) {
                if (i2 == 1) {
                    a(b2);
                }
                this.z0 = true;
                this.c1.c(b2);
                this.d1 = e.x().l();
            } else {
                J0();
            }
            if (this.c1.getCount() == 0) {
                this.y0.setVisibility(0);
            }
        }
    }

    @Override // d.e.d.m0, d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> b2 = r.b(jSONObject);
        if (b2 != null) {
            a(b2);
            this.z0 = true;
            this.c1.a(b2);
        }
    }

    @Override // d.e.d.m0, d.e.d.h1.a, d.e.d.h1.m
    protected void d(View view) {
        super.d(view);
        h(8);
        i(8);
        view.findViewById(R.id.iv_tips_nocontent).setVisibility(8);
        f(this.y0);
        if (q.k().f8059c != null) {
            this.A0.setText(k0.b((int) R.string.concern_no_new));
            return;
        }
        this.y0.setVisibility(0);
        this.w0.setVisibility(8);
        this.h1.setVisibility(0);
        this.A0.setText(k0.b((int) R.string.concern_login_tips));
    }

    @Override // d.e.d.m0, d.e.d.h1.m, d.e.d.h1.c
    protected void m(boolean z) {
        super.m(z);
        if (z) {
            if (q.k().f8059c == null) {
                N0();
            } else if (!this.z0) {
                B0();
            }
        }
    }

    @Override // d.e.d.m0
    @j(threadMode = o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (!this.i0 || xVar.f7870a != d.e.b.f.h.UserLogin) {
            return;
        }
        if (xVar.f7871b == 1) {
            H0();
        } else {
            N0();
        }
    }

    public static h a(com.duoduo.data.model.q qVar) {
        qVar.f3683g = f0.a("Timestamp", "0");
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        hVar.m(bundle);
        return hVar;
    }

    private void a(List<r> list) {
        w.a(w.b.NORMAL, new a(list));
    }
}
