package d.e.d.g1;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.j;
import com.duoduo.util.a0;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.b.a.u.k.l;
import d.b.a.u.l.f;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.h1.s;
import d.e.d.o;
import d.e.d.u0.c;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserDetailFragment.java */
/* loaded from: classes.dex */
public class t extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String w1 = "UserFragment";
    private static final int x1 = 0;
    private TextView c1;
    private TextView d1;
    private TextView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private ImageView j1;
    private ImageView k1;
    private ImageView l1;
    private ImageView m1;
    private TextView n1;
    private TextView o1;
    private TextView p1;
    private ImageView q1;
    private TextView r1;
    private TextView s1;
    private v t1;
    private o u1;
    private int v1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    public class a extends l<Bitmap> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: UserDetailFragment.java */
        /* renamed from: d.e.d.g1.t$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0233a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bitmap f8598a;

            /* compiled from: UserDetailFragment.java */
            /* renamed from: d.e.d.g1.t$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0234a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Bitmap f8600a;

                RunnableC0234a(Bitmap bitmap) {
                    this.f8600a = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    t.this.j1.setImageBitmap(this.f8600a);
                }
            }

            RunnableC0233a(Bitmap bitmap) {
                this.f8598a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                t.this.j1.post(new RunnableC0234a(com.duoduo.util.u0.b.a(this.f8598a, 20)));
            }
        }

        a() {
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
            w.a(w.b.NORMAL, new RunnableC0233a(bitmap));
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    class b implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8602a;

        b(r rVar) {
            this.f8602a = rVar;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            t.this.a(this.f8602a);
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    class c implements q.g {
        c() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            t.this.M0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    public class d implements c.n0 {
        d() {
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            if (k0.b((int) R.string.ugc_cancel_follow).equals(t.this.n1.getText())) {
                t.this.n1.setText(k0.b((int) R.string.ugc_follow_ta));
                TextView textView = t.this.h1;
                String b2 = k0.b((int) R.string.ugc_fans_cnt_d);
                v vVar = t.this.t1;
                int i2 = vVar.m - 1;
                vVar.m = i2;
                textView.setText(String.format(b2, Integer.valueOf(i2)));
                t.this.t1.t = 0;
                return;
            }
            t.this.n1.setText(k0.b((int) R.string.ugc_cancel_follow));
            TextView textView2 = t.this.h1;
            String b3 = k0.b((int) R.string.ugc_fans_cnt_d);
            v vVar2 = t.this.t1;
            int i3 = vVar2.m + 1;
            vVar2.m = i3;
            textView2.setText(String.format(b3, Integer.valueOf(i3)));
            t.this.t1.t = 1;
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8606a = new int[j.values().length];

        static {
            try {
                f8606a[j.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8606a[j.TRACK_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public t() {
        this.I0 = true;
        this.f0 = k0.b((int) R.string.app_name);
        this.g0 = k0.b((int) R.string.ugc_user_detail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        d.e.d.u0.c.a(this.t1, k0.b((int) R.string.ugc_cancel_follow).equals(this.n1.getText()), this.w0, new d());
    }

    private void N0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new com.duoduo.data.model.q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            com.duoduo.data.model.q qVar = this.H0;
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.User;
            this.t1 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    private void O0() {
        if (this.t1.f3717a == d.e.b.g.q.k().c()) {
            this.s1.setVisibility(0);
            String str = d.e.b.g.q.k().f8059c.w;
            long a2 = new com.duoduo.util.t(str).a(new com.duoduo.util.t(), com.duoduo.util.t.T_DAY) + 1;
            if (a2 > 18250) {
                this.s1.setText(R.string.ui_svip);
            } else if (a2 < 7) {
                this.s1.setText(String.format(k0.b((int) R.string.ui_remain_date), 2131690412L));
                this.s1.setTextColor(Color.parseColor("#FF00ff"));
            } else {
                TextView textView = this.s1;
                textView.setText("(" + str + ")");
            }
        } else {
            this.s1.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0232  */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.content.Context, com.duoduo.dj.App] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void P0() {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.g1.t.P0():void");
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        if (this.H0 == null) {
            return null;
        }
        return d.e.b.c.b(this.t1.f3717a, d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        if (!d.e.b.g.q.k().f8060d || this.t1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.G0.setVisibility(8);
            return;
        }
        this.G0.setText(k0.b((int) R.string.settings_logout));
        this.G0.setVisibility(0);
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

    @Override // d.e.d.h1.m
    protected void G0() {
        if (d.e.b.g.q.k().f8060d && this.t1.f3717a == d.e.b.g.q.k().f8059c.f3717a) {
            d.e.b.g.q.k().a((Activity) b());
            o.b(b());
        }
    }

    public void e0() {
        t.super.e0();
        o0.b("UserDetailFragment");
    }

    public void f0() {
        t.super.f0();
        o0.c("UserDetailFragment");
    }

    public void g0() {
        t.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        t.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public com.duoduo.util.w0.f j(int i2) {
        return d.e.b.c.i(this.H0.f3681e, i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_user_header /* 2131296745 */:
                if (this.t1.f3725i != -1) {
                    com.duoduo.ui.widgets.b bVar = new com.duoduo.ui.widgets.b();
                    bVar.c(this.t1.a());
                    bVar.a(h(), "avatar");
                    return;
                }
                return;
            case R.id.tv_ban_user /* 2131297361 */:
                d.e.d.u0.c.a(this.t1.f3717a, h());
                return;
            case R.id.tv_chat_user /* 2131297376 */:
                o.a(b(), this.t1);
                return;
            case R.id.tv_cnt_comment /* 2131297380 */:
                o.c(b(), this.t1);
                return;
            case R.id.tv_cnt_fans /* 2131297382 */:
                o.a(b(), this.t1, 0);
                return;
            case R.id.tv_cnt_follower /* 2131297384 */:
                o.a(b(), this.t1, 1);
                return;
            case R.id.tv_edit_info /* 2131297401 */:
                o.l(b());
                return;
            case R.id.tv_follow_user /* 2131297405 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new c());
                return;
            default:
                return;
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        r item;
        int i2 = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        if (i2 >= 1 && (item = this.u1.getItem(i2 - 1)) != null) {
            contextMenu.setHeaderTitle(item.f3688b);
            contextMenu.add(0, 0, 0, g.CONTEXT_MENU_OFFLINE);
            t.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = e.f8606a[fVar.f7831b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            com.duoduo.util.v0.a.c(w1, "Play Event: PLAYING");
            H0();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        int i3 = i2 - 1;
        if (i3 >= 0) {
            FragmentActivity b2 = b();
            d.e.d.u0.c.a((Activity) b2, this.H0.c(), this.u1.b(), i3, "" + this.H0.f3678b, "" + this.H0.f3679c);
            o.a(b(), this.u1.getItem(i3), "UserDetail");
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_user;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        v a2;
        if (!m.b(jSONObject) && (a2 = v.a(jSONObject)) != null) {
            this.t1 = a2;
            P0();
            List<r> b2 = r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.u1.c(b2);
                return;
            }
            J0();
        }
    }

    public final void c(Bundle bundle) {
        t.super.c(bundle);
        N0();
        this.u1 = new o(b());
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null) {
            o0.d("UserDetail", qVar.b());
        } else {
            o0.d("UserDetail", "UnknownSrc");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.sub_fragment_user_header, (ViewGroup) null);
        this.v1 = s.a(App.d(), h.DP_WIDTH);
        this.j1 = (ImageView) inflate.findViewById(R.id.iv_song_cover);
        this.k1 = (ImageView) inflate.findViewById(R.id.hot_user_vip_icon);
        int i2 = this.v1;
        double d2 = i2;
        Double.isNaN(d2);
        this.j1.setLayoutParams(new RelativeLayout.LayoutParams(i2, (int) (d2 * 0.6d)));
        this.q1 = (ImageView) inflate.findViewById(R.id.iv_user_header);
        this.q1.setOnClickListener(this);
        this.c1 = (TextView) inflate.findViewById(R.id.tv_user_name);
        this.d1 = (TextView) inflate.findViewById(R.id.tv_user_id);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_user_intro);
        this.r1 = (TextView) inflate.findViewById(R.id.tv_flower_cnt);
        this.l1 = (ImageView) inflate.findViewById(R.id.iv_user_cert);
        this.m1 = (ImageView) inflate.findViewById(R.id.iv_user_original);
        this.p1 = (TextView) inflate.findViewById(R.id.tv_edit_info);
        this.p1.setOnClickListener(this);
        this.n1 = (TextView) inflate.findViewById(R.id.tv_follow_user);
        this.n1.setOnClickListener(this);
        this.o1 = (TextView) inflate.findViewById(R.id.tv_chat_user);
        this.o1.setOnClickListener(this);
        if (!d.e.b.g.q.k().f8060d || this.t1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.n1.setVisibility(0);
            this.o1.setVisibility(0);
            this.p1.setVisibility(8);
        } else {
            this.n1.setVisibility(8);
            this.o1.setVisibility(8);
            this.p1.setVisibility(0);
        }
        View findViewById = inflate.findViewById(R.id.tv_ban_user);
        if (d.e.b.g.q.k().g()) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(this);
        } else {
            findViewById.setVisibility(8);
        }
        this.f1 = (TextView) inflate.findViewById(R.id.tv_cnt_play);
        this.g1 = (TextView) inflate.findViewById(R.id.tv_cnt_comment);
        if (this.t1.f3717a == d.e.b.g.q.k().c() || d.e.b.g.q.k().e()) {
            this.g1.setVisibility(0);
        } else {
            this.g1.setVisibility(8);
        }
        this.h1 = (TextView) inflate.findViewById(R.id.tv_cnt_fans);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_cnt_follower);
        this.s1 = (TextView) inflate.findViewById(R.id.iv_vip_icon);
        this.g1.setOnClickListener(this);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        P0();
        this.S0 = (ListView) this.v0;
        ((ListView) this.S0).addHeaderView(inflate);
        this.S0.setAdapter((ListAdapter) this.u1);
        this.S0.setOnItemClickListener(this);
        if (d.e.b.g.q.k().f8059c != null && d.e.b.g.q.k().f8059c.f3717a == this.t1.f3717a) {
            a(this.S0);
        }
        if (d.e.b.a.IsNeedRefreshUserInfo) {
            H0();
            d.e.b.a.IsNeedRefreshUserInfo = false;
        }
        RootActivity.a(view);
    }

    public static t a(com.duoduo.data.model.q qVar) {
        t tVar = new t();
        tVar.m(a(qVar.f3682f, qVar.f3681e));
        return tVar;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    public boolean a(MenuItem menuItem) {
        int i2;
        if (!G() || !Y() || (i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position) < 1) {
            return false;
        }
        r item = this.u1.getItem(i2 - 1);
        if (menuItem.getItemId() == 0 && item != null) {
            a0.a(b(), String.format(k0.b((int) R.string.ugc_song_offline_tips), item.f3688b), new b(item), null);
        }
        return t.super.a(menuItem);
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        if (!m.b(jSONObject)) {
            List<r> b2 = r.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.u1.a(b2);
                com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + b2.size());
                return;
            }
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(r rVar) {
        d.e.d.u0.c.a(rVar, (c.n0) null);
    }
}
