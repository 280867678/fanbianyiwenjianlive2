package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.media.e;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: HotSongListFragment.java */
/* loaded from: classes.dex */
public class r extends m0 implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String k1 = "SongListFragment";
    private GridView h1;
    private s i1;
    private List<v> j1;

    /* compiled from: HotSongListFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    /* compiled from: HotSongListFragment.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9037a;

        b(String str) {
            this.f9037a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(this.f9037a)) {
                o.a(r.this.b(), "公告", this.f9037a);
            }
        }
    }

    /* compiled from: HotSongListFragment.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.d(r.this.b());
        }
    }

    /* compiled from: HotSongListFragment.java */
    /* loaded from: classes.dex */
    class d implements AdapterView.OnItemClickListener {
        d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            o.d(r.this.b());
        }
    }

    public static r a(q qVar) {
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        rVar.m(bundle);
        return rVar;
    }

    @Override // d.e.d.m0, d.e.d.h1.m
    protected f A0() {
        return M0();
    }

    @Override // d.e.d.m0
    protected f M0() {
        return d.e.b.c.b(this.H0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(k1, "onLoadFinished, from " + i2);
        d(jSONObject);
        if (!m.b(jSONObject)) {
            if (jSONObject.has("User")) {
                try {
                    this.j1 = v.a(jSONObject, "User");
                    int min = Math.min(5, this.j1.size());
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < min; i3++) {
                        arrayList.add(this.j1.get(i3));
                    }
                    this.i1.c(arrayList);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            List<com.duoduo.data.model.r> b2 = com.duoduo.data.model.r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.c1.c(b2);
                this.d1 = e.x().l();
                com.duoduo.util.v0.a.a(k1, "onRefreshFinished, from " + i2);
                return;
            }
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
        this.i1 = new s(b());
        View inflate = LayoutInflater.from(b()).inflate(R.layout.sub_fragment_hot_user_header, (ViewGroup) null);
        this.h1 = (GridView) inflate.findViewById(R.id.gv_hot_user);
        this.h1.setAdapter((ListAdapter) this.i1);
        View findViewById = inflate.findViewById(R.id.layout_announcement);
        if (1 == d.e.b.g.f.b().a("Announcement", "Enable", 0)) {
            findViewById.setVisibility(0);
            String b2 = d.e.b.g.f.b().b("Announcement", "Title", "公告");
            String b3 = d.e.b.g.f.b().b("Announcement", "Url", "");
            ((TextView) inflate.findViewById(R.id.tv_announcement)).setText(b2);
            findViewById.setOnClickListener(new b(b3));
        } else {
            findViewById.setVisibility(8);
        }
        inflate.findViewById(R.id.tv_more_user).setOnClickListener(new c());
        try {
            L0().addHeaderView(inflate);
        } catch (Exception unused) {
        }
        this.h1.setOnItemClickListener(new d());
        List<v> list = this.j1;
        if (list != null && list.size() > 0) {
            this.i1.c(this.j1);
        }
    }

    @Override // d.e.d.m0, d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        super.m(z);
    }

    @Override // d.e.d.m0, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        com.duoduo.data.model.r item;
        int i3 = i2 - 1;
        if (i3 >= 0 && i3 < this.c1.getCount() && (item = this.c1.getItem(i3)) != null && item.D != 2) {
            d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.g(), this.c1.c(i3), String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
            this.c1.notifyDataSetChanged();
            if (d.e.b.g.f.b().a("UGC", "ClickToDetail", 1) == 1) {
                d.e.d.u0.c.a(b(), item);
            }
        }
    }
}
