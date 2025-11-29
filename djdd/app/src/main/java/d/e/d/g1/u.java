package d.e.d.g1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserFragment.java */
/* loaded from: classes.dex */
public class u extends n implements AdapterView.OnItemClickListener {
    private static final String d1 = "CommentListFragment";
    protected r c1;

    /* compiled from: UserFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    public u() {
        this.f0 = k0.b((int) R.string.ugc_attention_fans);
    }

    public static u a(q qVar) {
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Fans || cVar == q.c.Follower) {
            uVar.I0 = true;
        } else {
            uVar.I0 = false;
        }
        uVar.m(bundle);
        return uVar;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Fans) {
            return c.b("fans", qVar.f3681e, 0);
        }
        if (cVar == q.c.Follower) {
            return c.b("followers", qVar.f3681e, 0);
        }
        return c.a("artist", 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    public final void a0() {
        u.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(d1, "onLoadFinished, from " + i2);
        if (!m.b(jSONObject)) {
            List<v> a2 = v.a(jSONObject, "List");
            if (a2 != null) {
                this.z0 = true;
                this.c1.c(a2);
                com.duoduo.util.v0.a.a(d1, "onRefreshFinished, from " + i2);
                return;
            }
            i(0);
            J0();
        }
    }

    public final void c(Bundle bundle) {
        u.super.c(bundle);
        this.H0 = (q) g().getSerializable("request");
        this.c1 = new r(b());
        if (this.H0.f3679c == q.c.Fans) {
            this.f0 = k0.b((int) R.string.ugc_fans);
        } else {
            this.f0 = k0.b((int) R.string.ugc_attention);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
        L0().addFooterView(LayoutInflater.from(b()).inflate(R.layout.list_item_bottom, (ViewGroup) null));
        if (this.H0.f3678b == q.c.User) {
            view.findViewById(R.id.header).setVisibility(8);
        }
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Fans) {
            return c.b("fans", qVar.f3681e, i2);
        }
        if (cVar == q.c.Follower) {
            return c.b("followers", qVar.f3681e, i2);
        }
        return c.a("artist", i2);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        v item;
        if (i2 >= 0 && i2 < this.c1.getCount() && (item = this.c1.getItem(i2)) != null) {
            o.b(b(), item);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_user_list;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<v> a2 = v.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.c1.a(a2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + a2.size());
        }
    }
}
