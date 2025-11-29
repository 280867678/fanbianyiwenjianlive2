package d.e.d.g1;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.duoduo.data.model.d;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.n;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: USongListFragment.java */
/* loaded from: classes.dex */
public class q extends n implements AdapterView.OnItemClickListener {
    private o c1;

    /* compiled from: USongListFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8583a = new int[j.values().length];

        static {
            try {
                f8583a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8583a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8583a[j.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8583a[j.TRACK_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void M0() {
        if (g() != null) {
            this.H0 = (com.duoduo.data.model.q) g().getSerializable("request");
            com.duoduo.data.model.q qVar = this.H0;
            this.f0 = qVar.f3682f;
            this.g0 = this.f0;
            if (qVar.f3678b == q.c.User) {
                this.g0 = "User";
            }
        }
    }

    public static q a(com.duoduo.data.model.q qVar) {
        q qVar2 = new q();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        qVar2.m(bundle);
        return qVar2;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Channel) {
            return c.a(qVar, 0);
        }
        if (cVar == q.c.User) {
            return c.i(qVar.f3681e, 0);
        }
        return c.e(qVar, 0);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a("USonglist", jSONObject.toString());
        List<r> b2 = d.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.c1.c(b2);
            K0();
        }
    }

    public final void c(Bundle bundle) {
        q.super.c(bundle);
        M0();
        this.c1 = new o(b());
        this.c1.a((View.OnClickListener) null);
    }

    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0 = L0();
        ((ListView) this.S0).setAdapter((ListAdapter) this.c1);
        this.S0.setOnItemClickListener(this);
    }

    public void g0() {
        q.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        q.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Channel) {
            return c.a(qVar, i2);
        }
        if (cVar == q.c.User) {
            return c.i(qVar.f3681e, i2);
        }
        return c.e(qVar, i2);
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = a.f8583a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                    this.c1.d();
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item = this.c1.getItem(i2);
        if (item != null) {
            if (this.H0.f3678b == q.c.Channel) {
                d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.b(), i2, String.valueOf(this.H0.f3678b), this.H0.f3682f);
            } else {
                d.e.d.u0.c.a((Activity) b(), this.H0.c(), this.c1.b(), i2, String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
            }
            o.b(b(), item);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_usonglist;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> b2 = d.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.c1.a(b2);
            K0();
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + b2.size());
        }
    }
}
