package d.e.d;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.duoduo.data.model.d;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.GridViewWithHeaderAndFooter;
import com.duoduo.util.w0.f;
import com.jg.bh.BH;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.s;
import d.e.d.h1.t;
import java.util.List;
import org.json.JSONObject;

/* compiled from: CategoryListFragment.java */
/* loaded from: classes.dex */
public class g extends t implements AdapterView.OnItemClickListener {
    private GridViewWithHeaderAndFooter Z0;
    private BaseAdapter a1;

    /* compiled from: CategoryListFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.tv_create_channel) {
                g.this.b().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(d.e.b.a.l() + "/upload/create_channel.php")));
            }
        }
    }

    public g() {
        this.X0 = false;
    }

    private void I0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.W0 = (q) g2.getSerializable("request");
        }
    }

    public static g a(q qVar) {
        g gVar = new g();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        gVar.m(bundle);
        return gVar;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        q qVar = this.W0;
        if (qVar != null) {
            return c.a(qVar.f3681e, qVar);
        }
        return c.a(0, qVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        if (this.W0.f3678b == q.c.ChannelList) {
            List<d> a2 = d.a(jSONObject);
            if (a2 != null) {
                this.z0 = true;
                ((d.e.d.g1.a) this.a1).c(a2);
                return;
            }
            return;
        }
        List<com.duoduo.data.model.c> a3 = com.duoduo.data.model.c.a(jSONObject);
        if (a3 != null) {
            this.z0 = true;
            ((f) this.a1).c(a3);
        }
    }

    public final void c(Bundle bundle) {
        g.super.c(bundle);
        I0();
        q qVar = this.W0;
        if (qVar == null || qVar.f3678b != q.c.ChannelList) {
            this.a1 = new f(b());
        } else {
            this.a1 = new d.e.d.g1.a(b());
        }
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.Z0 = (GridViewWithHeaderAndFooter) this.v0;
        q qVar = this.W0;
        if (qVar != null && qVar.f3678b == q.c.ChannelList) {
            int a2 = s.a(15.0f);
            this.Z0.setHorizontalSpacing(a2);
            this.Z0.setVerticalSpacing(a2);
            this.Z0.setPadding(a2, a2, a2, a2);
            if (d.e.b.g.f.b().b("UGC", "OpenUserCreateChannel", "0").equals(BH.BH_TAG)) {
                View inflate = View.inflate(App.d(), R.layout.sub_fragment_create_channel, null);
                inflate.findViewById(R.id.tv_create_channel).setOnClickListener(new a());
                this.Z0.a(inflate);
            }
        }
        this.Z0.setAdapter((ListAdapter) this.a1);
        this.Z0.setOnItemClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        Object item = this.a1.getItem(i2);
        if (item != null) {
            q.c cVar = this.W0.f3678b;
            if (cVar == q.c.Category) {
                o.a(b(), (com.duoduo.data.model.c) item);
            } else if (cVar == q.c.MVCategory) {
                o.b(b(), (com.duoduo.data.model.c) item);
            } else {
                o.a(b(), (d) item);
            }
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_category_list;
    }
}
