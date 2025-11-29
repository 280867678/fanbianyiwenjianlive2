package d.e.d.e1;

import a.b.a.h0;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.duoduo.data.model.q;
import com.duoduo.data.model.s;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.o;
import d.e.d.v0.a.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: HSongMenuListFragment.java */
/* loaded from: classes.dex */
public class e extends r {
    private f d1;

    /* compiled from: HSongMenuListFragment.java */
    /* loaded from: classes.dex */
    class a implements b.c {
        a() {
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            o.a(e.this.b(), ((m) e.this).H0, e.this.d1.f(i2));
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return c.d(0);
    }

    public void c(@h0 Bundle bundle) {
        e.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (q) g2.getSerializable("request");
        }
        this.d1 = new f(b());
        this.d1.a(new a());
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    protected void d(View view) {
        super.d(view);
        this.S0.setLayoutManager(new GridLayoutManager(i(), 3));
        this.S0.setAdapter(this.d1);
    }

    @Override // d.e.d.h1.r
    protected f j(int i2) {
        return c.d(i2);
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_song_menu_list;
    }

    public static e a(q qVar) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        eVar.m(bundle);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        this.a1.setRefreshing(false);
        List<s> b2 = s.b(jSONObject);
        if (b2 != null) {
            this.d1.b(b2);
            this.z0 = true;
        }
    }

    @Override // d.e.d.h1.r
    protected void a(JSONObject jSONObject, int i2) {
        super.a(jSONObject, i2);
        this.a1.setRefreshing(false);
        List<s> b2 = s.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.d1.a(b2);
        }
    }
}
