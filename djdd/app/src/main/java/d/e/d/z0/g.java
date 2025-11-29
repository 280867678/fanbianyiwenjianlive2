package d.e.d.z0;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.util.k0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.j;
import d.e.d.h1.m;
import java.util.List;
import org.json.JSONObject;

/* compiled from: MVListFragment.java */
/* loaded from: classes.dex */
public class g extends j implements AdapterView.OnItemClickListener, View.OnClickListener {
    protected f c1;

    /* compiled from: MVListFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    /* compiled from: MVListFragment.java */
    /* loaded from: classes.dex */
    class b implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f9373a;

        b(r rVar) {
            this.f9373a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.u0.c.a(this.f9373a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) g.this).H0.f3678b, "" + ((m) g.this).H0.f3679c);
            g.this.c1.d();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: MVListFragment.java */
    /* loaded from: classes.dex */
    class c implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f9375a;

        c(r rVar) {
            this.f9375a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.u0.c.a(this.f9375a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) g.this).H0.f3678b, "" + ((m) g.this).H0.f3679c);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    private f M0() {
        com.duoduo.data.model.q qVar = this.H0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Recommend) {
            return d.e.b.c.f(qVar, 0);
        }
        if (cVar == q.c.Category) {
            return d.e.b.c.d(qVar, 0);
        }
        return null;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return M0();
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        com.duoduo.data.model.q qVar = this.H0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Recommend) {
            return d.e.b.c.f(qVar, i2);
        }
        if (cVar == q.c.Category) {
            return d.e.b.c.d(qVar, i2);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.duoduo.data.model.m item = this.c1.getItem(((Integer) view.getTag()).intValue());
        switch (view.getId()) {
            case R.id.list_action_download /* 2131296821 */:
                d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
                return;
            case R.id.list_action_favorite /* 2131296822 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new b(item));
                return;
            case R.id.list_action_share /* 2131296825 */:
                FragmentActivity b2 = b();
                d.e.d.u0.c.a((Activity) b2, (r) item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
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

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        com.duoduo.data.model.m item = this.c1.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
        if (item != null) {
            contextMenu.setHeaderTitle(item.f3688b);
            if (this.H0.f3678b == q.c.Download) {
                contextMenu.add(0, 5, 0, com.duoduo.util.g.CONTEXT_MENU_DELETE);
            } else if (d.e.c.c.e().c(item.f3687a)) {
                contextMenu.add(0, 6, 0, k0.b((int) R.string.ui_have_download));
            } else {
                contextMenu.add(0, 1, 0, String.format(k0.b((int) R.string.mv_download_prog), Long.valueOf(item.f3696j / 1024)));
            }
            g.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_mv_list;
    }

    public static g a(com.duoduo.data.model.q qVar) {
        g gVar = new g();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        gVar.m(bundle);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<com.duoduo.data.model.m> c2 = com.duoduo.data.model.m.c(jSONObject);
        if (c2 != null) {
            this.z0 = true;
            this.c1.c(c2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + c2.size());
        }
    }

    public final void c(Bundle bundle) {
        g.super.c(bundle);
        this.H0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.c1 = new f(b());
        this.c1.a(this);
        this.c1.a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
    }

    public boolean a(MenuItem menuItem) {
        if (!G() || !Y()) {
            return false;
        }
        int count = this.c1.getCount();
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        if (count <= i2) {
            return false;
        }
        com.duoduo.data.model.m item = this.c1.getItem(i2);
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3679c);
        } else if (itemId == 2) {
            d.e.b.g.q.k().a((Activity) b(), (q.g) new c(item));
        }
        return g.super.a(menuItem);
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.m> c2 = com.duoduo.data.model.m.c(jSONObject);
        if (c2 != null) {
            this.z0 = true;
            this.c1.a(c2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + c2.size());
        }
    }
}
