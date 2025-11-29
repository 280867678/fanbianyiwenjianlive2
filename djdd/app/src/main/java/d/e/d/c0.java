package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.duoduo.data.model.p;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.h1.u;
import d.e.d.u0.c;
import i.b.a.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: RankFragment.java */
/* loaded from: classes.dex */
public class c0 extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    private ListView c1;
    private l0 d1;

    /* compiled from: RankFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8294a;

        a(r rVar) {
            this.f8294a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            c.a(this.f8294a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) c0.this).H0.f3678b, "" + ((m) c0.this).H0.f3682f);
            c0.this.d1.d();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: RankFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8296a = new int[j.values().length];

        static {
            try {
                f8296a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8296a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c0() {
        this.I0 = true;
    }

    private void M0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (com.duoduo.data.model.q) g2.getSerializable("request");
            this.f0 = this.H0.f3682f;
        }
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3679c;
        if (cVar == q.c.Rank) {
            return d.e.b.c.d(qVar.f3681e, 0);
        }
        if (cVar == q.c.Songlist) {
            return d.e.b.c.g(qVar.f3681e, 0);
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

    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        view.findViewById(R.id.layout_controller).setVisibility(0);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
        this.c1 = (ListView) this.v0;
        this.c1.setAdapter((ListAdapter) this.d1);
        this.c1.setOnItemClickListener(this);
        RootActivity.a(view);
    }

    public void g0() {
        c0.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        c0.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3679c;
        if (cVar == q.c.Rank) {
            return d.e.b.c.d(qVar.f3681e, i2);
        }
        if (cVar == q.c.Songlist) {
            return d.e.b.c.g(qVar.f3681e, i2);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        r item = this.d1.getItem(((Integer) view.getTag(R.id.tag)).intValue());
        switch (view.getId()) {
            case R.id.list_action_comment /* 2131296819 */:
                o.b(b(), item);
                return;
            case R.id.list_action_download /* 2131296821 */:
                c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3682f);
                return;
            case R.id.list_action_favorite /* 2131296822 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new a(item));
                return;
            case R.id.list_action_share /* 2131296825 */:
                FragmentActivity b2 = b();
                c.a((Activity) b2, item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.H0.f3678b, "" + this.H0.f3682f);
                return;
            case R.id.list_action_user /* 2131296826 */:
            case R.id.list_song_info /* 2131296865 */:
                if (item.f3690d != 0) {
                    v vVar = new v();
                    vVar.f3717a = item.f3690d;
                    vVar.f3720d = item.f3691e;
                    o.b(b(), vVar);
                    return;
                }
                return;
            case R.id.list_song_option /* 2131296867 */:
                if (view.getTag(R.id.tag) != null) {
                    view.showContextMenu();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = b.f8296a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    this.d1.d();
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (this.d1.getItem(i2) != null) {
            c.a((Activity) b(), this.H0.c(), this.d1.b(), i2, String.valueOf(this.H0.f3678b), this.H0.f3682f);
            this.d1.d();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_rank;
    }

    public static c0 a(com.duoduo.data.model.q qVar) {
        c0 c0Var = new c0();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        c0Var.m(bundle);
        return c0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<r> c2 = p.c(jSONObject);
        if (c2 != null) {
            this.z0 = true;
            this.d1.c(c2);
        }
    }

    public final void c(Bundle bundle) {
        c0.super.c(bundle);
        M0();
        this.d1 = new l0(b());
        this.d1.a(this);
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> c2 = p.c(jSONObject);
        if (c2 != null) {
            this.z0 = true;
            this.d1.a(c2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + c2.size());
        }
    }
}
