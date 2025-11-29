package d.e.d.z0;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.b.h.k;
import d.e.d.h1.j;
import d.e.d.h1.m;
import d.e.d.o;
import d.e.d.u0.c;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MVFragment.java */
/* loaded from: classes.dex */
public class d extends j implements AdapterView.OnItemClickListener, View.OnClickListener {
    private f c1;

    /* compiled from: MVFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f9354a;

        a(r rVar) {
            this.f9354a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            c.a(this.f9354a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) d.this).H0.f3678b, "" + ((m) d.this).H0.f3679c);
            d.this.c1.d();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    public d() {
        this.I0 = true;
    }

    private f k(int i2) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null && qVar.f3678b == q.c.MVCategory) {
            return d.e.b.c.d(qVar, i2);
        }
        com.duoduo.data.model.q qVar2 = this.H0;
        if (qVar2 == null || qVar2.f3678b != q.c.MVAlbum) {
            return null;
        }
        return d.e.b.c.c(qVar2, i2);
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return k(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        L0().setAdapter((ListAdapter) this.c1);
        RootActivity.a(view);
    }

    public void g0() {
        d.super.g0();
        this.c1.f();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        d.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        return k(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        if (this.h0 && z) {
            this.c1.f();
        }
        super.m(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.duoduo.data.model.m item = this.c1.getItem(((Integer) view.getTag()).intValue());
        switch (view.getId()) {
            case R.id.list_action_download /* 2131296821 */:
                c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                return;
            case R.id.list_action_favorite /* 2131296822 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new a(item));
                return;
            case R.id.list_action_share /* 2131296825 */:
                FragmentActivity b2 = b();
                c.a((Activity) b2, (r) item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                return;
            case R.id.list_song_option /* 2131296867 */:
                if (view.getTag() != null) {
                    view.showContextMenu();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == h.UserLogin && this.i0) {
            if (xVar.f7871b == 1 && d.e.b.g.q.k().i()) {
                this.c1.e();
            } else if (xVar.f7871b == 2) {
                this.c1.g();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_mv;
    }

    public static d a(com.duoduo.data.model.q qVar) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        dVar.m(bundle);
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<com.duoduo.data.model.m> d2 = d(jSONObject);
        if (d2 != null) {
            this.z0 = true;
            this.c1.c(d2);
        }
    }

    public final void c(Bundle bundle) {
        d.super.c(bundle);
        this.H0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.c1 = new f(b());
        this.c1.a(this);
        this.f0 = this.H0.f3682f;
    }

    private List<com.duoduo.data.model.m> d(JSONObject jSONObject) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar == null || qVar.f3678b != q.c.MVAlbum) {
            return com.duoduo.data.model.m.c(jSONObject);
        }
        try {
            return d.e.b.h.j.a(jSONObject.getJSONArray("List").getJSONObject(0), "Songs", k.Network);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.m> d2 = d(jSONObject);
        if (d2 != null) {
            this.z0 = true;
            this.c1.a(d2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + d2.size());
        }
    }
}
