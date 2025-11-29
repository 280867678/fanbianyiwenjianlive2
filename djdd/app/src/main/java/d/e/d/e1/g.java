package d.e.d.e1;

import a.b.a.h0;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.duoduo.data.model.s;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.t;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.d.e1.l;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.o;
import d.e.d.v0.a.b;
import i.b.a.j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: MSongMenuListFragment.java */
/* loaded from: classes.dex */
public class g extends r {
    private l d1;
    private Button e1;

    /* compiled from: MSongMenuListFragment.java */
    /* loaded from: classes.dex */
    class a implements b.c {
        a() {
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            s f2 = g.this.d1.f(i2);
            if (f2.f3698a) {
                g.this.P0();
            } else {
                o.a(g.this.b(), ((m) g.this).H0, f2);
            }
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* compiled from: MSongMenuListFragment.java */
    /* loaded from: classes.dex */
    class b implements l.b {
        b() {
        }

        @Override // d.e.d.e1.l.b
        public void a(s sVar, int i2) {
            g.this.a(sVar);
        }
    }

    /* compiled from: MSongMenuListFragment.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MSongMenuListFragment.java */
    /* loaded from: classes.dex */
    public class d implements q.g {
        d() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MSongMenuListFragment.java */
    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8354a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f8355b;

        e(Dialog dialog, s sVar) {
            this.f8354a = dialog;
            this.f8355b = sVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8354a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.c.e(this.f8355b.f3707j);
            o0.d(o0.EVENT_SONG_LIST, "Delete");
        }
    }

    public g() {
        this.L0 = true;
        this.M0 = true;
    }

    private void M0() {
        this.e1.setText(k0.b((int) R.string.concern_login));
        this.A0.setText("登录后可查看您所有的歌单");
        this.e1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        q.k().a((Activity) b(), (q.g) new d());
    }

    private void O0() {
        this.z0 = false;
        this.C0 = false;
        this.d1.e();
        if (this.O0 != null) {
            this.e1.setText(k0.b((int) R.string.concern_login));
            this.A0.setText("登录后可查看您所有的歌单");
            this.w0.setVisibility(8);
            this.e1.setVisibility(0);
            this.y0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        new d.e.d.e1.c().a(h(), "showCreateSongMenuDialog");
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return d.e.b.c.j(q.k().c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void B0() {
        if (q.k().f8059c != null) {
            super.B0();
        }
    }

    public void g0() {
        g.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        g.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        super.m(z);
        if (z && this.h0) {
            if (q.k().f8059c == null) {
                O0();
            } else if (!this.z0) {
                B0();
            }
        }
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventSongMenu(t tVar) {
        H0();
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (!this.i0 || xVar.f7870a != h.UserLogin) {
            return;
        }
        if (xVar.f7871b == 1) {
            H0();
        } else {
            O0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_song_menu_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        this.a1.setRefreshing(false);
        List b2 = s.b(jSONObject);
        if (b2 == null || b2.size() < 3) {
            s sVar = new s();
            sVar.f3698a = true;
            sVar.f3701d = "新建歌单";
            if (b2 == null) {
                b2 = new ArrayList();
            }
            b2.add(sVar);
        }
        this.d1.b(b2);
        this.z0 = true;
    }

    public void c(@h0 Bundle bundle) {
        g.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (com.duoduo.data.model.q) g2.getSerializable("request");
        }
        this.d1 = new l(b());
        this.d1.a(new a());
        this.d1.a(new b());
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    protected void d(View view) {
        super.d(view);
        this.S0.setLayoutManager(new LinearLayoutManager(i()));
        this.S0.setAdapter(this.d1);
        i(8);
        view.findViewById(R.id.iv_tips_nocontent).setVisibility(8);
        this.e1 = (Button) view.findViewById(R.id.bt_tips_nocontent);
        this.e1.setOnClickListener(new c());
        M0();
        if (q.k().f8059c == null) {
            this.w0.setVisibility(8);
            this.y0.setVisibility(0);
        }
    }

    public static g a(com.duoduo.data.model.q qVar) {
        g gVar = new g();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        gVar.m(bundle);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(s sVar) {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        inflate.findViewById(R.id.tv_action_more_2).setVisibility(8);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.CONTEXT_MENU_DELETE);
        textView.setOnClickListener(new e(a2, sVar));
        a2.show();
    }
}
