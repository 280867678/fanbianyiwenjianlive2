package d.e.d.g1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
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

/* compiled from: CommentListFragment.java */
/* loaded from: classes.dex */
public class d extends n implements AdapterView.OnItemClickListener {
    private static final String e1 = "CommentListFragment";
    protected c c1;
    private boolean d1 = false;

    /* compiled from: CommentListFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    public d() {
        this.f0 = k0.b((int) R.string.ugc_comment);
    }

    public static d a(q qVar) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        if (qVar.f3678b == q.c.User) {
            dVar.d1 = true;
        }
        dVar.I0 = true;
        dVar.m(bundle);
        return dVar;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.CommentList) {
            return c.e(qVar.f3681e, 0);
        }
        if (cVar == q.c.User) {
            return c.h(qVar.f3681e, 0);
        }
        return null;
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

    public final void a0() {
        d.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(e1, "onLoadFinished, from " + i2);
        if (!m.b(jSONObject)) {
            List<com.duoduo.data.model.f> a2 = com.duoduo.data.model.f.a(jSONObject, "List");
            if (a2 != null) {
                this.z0 = true;
                this.c1.c(a2);
                com.duoduo.util.v0.a.a(e1, "onRefreshFinished, from " + i2);
                return;
            }
            J0();
        }
    }

    public final void c(Bundle bundle) {
        d.super.c(bundle);
        this.H0 = (q) g().getSerializable("request");
        this.c1 = new c(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
        L0().addFooterView(LayoutInflater.from(b()).inflate(R.layout.list_item_bottom, (ViewGroup) null));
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
        if (cVar == q.c.CommentList) {
            return c.e(qVar.f3681e, i2);
        }
        if (cVar == q.c.User) {
            return c.h(qVar.f3681e, i2);
        }
        return null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (i2 >= 0 && i2 < this.c1.getCount()) {
            com.duoduo.data.model.f item = this.c1.getItem(i2);
            if (!this.d1) {
                return;
            }
            if (item == null || item.f3622g != 2) {
                r rVar = new r();
                rVar.f3687a = item.f3619d;
                rVar.f3688b = "";
                o.b(b(), rVar);
                return;
            }
            Video video = new Video();
            video.f3577a = item.f3619d;
            o.a(b(), video);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_comment_list;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.f> a2 = com.duoduo.data.model.f.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.c1.a(a2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + a2.size());
        }
    }
}
