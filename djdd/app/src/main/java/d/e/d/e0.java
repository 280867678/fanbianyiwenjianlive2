package d.e.d;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.duoduo.data.model.p;
import com.duoduo.data.model.q;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.t;
import d.e.d.z0.a;
import java.util.List;
import org.json.JSONObject;

/* compiled from: RankListFragment.java */
/* loaded from: classes.dex */
public class e0 extends t implements AdapterView.OnItemClickListener {
    private ListView Z0;
    private d0 a1;

    public e0() {
        this.X0 = false;
    }

    public static e0 a(q qVar) {
        e0 e0Var = new e0();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        e0Var.m(bundle);
        return e0Var;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        if (this.W0.f3679c == q.c.MVAlbum) {
            return c.p();
        }
        return c.s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<p> b2 = p.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.a1.c(b2);
        }
    }

    public final void c(Bundle bundle) {
        e0.super.c(bundle);
        this.W0 = (q) g().getSerializable("request");
        if (this.W0.f3679c == q.c.MVAlbum) {
            this.a1 = new a(b());
        } else {
            this.a1 = new d0(b());
        }
    }

    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.Z0 = (ListView) this.v0;
        this.Z0.setAdapter((ListAdapter) this.a1);
        this.Z0.setOnItemClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        p item = this.a1.getItem(i2);
        if (item == null) {
            return;
        }
        if (this.W0.f3679c == q.c.MVAlbum) {
            o.a(b(), item);
        } else {
            o.b(b(), item.f3667a, item.f3668b);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_rank_list;
    }
}
