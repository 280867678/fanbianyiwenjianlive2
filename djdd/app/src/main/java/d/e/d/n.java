package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.b0.f;
import d.e.b.f.i;
import d.e.b.g.d;
import d.e.b.g.q;
import d.e.d.h1.c;
import i.b.a.o;
import java.util.List;

/* compiled from: FavoriteFragment.java */
/* loaded from: classes.dex */
public class n extends c implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String A0 = "FavoriteFragment";
    private a0 v0;
    private ListView w0;
    private View x0;
    private TextView y0;
    private Button z0;

    /* compiled from: FavoriteFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* compiled from: FavoriteFragment.java */
        /* renamed from: d.e.d.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0248a implements q.g {
            C0248a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.k().a((Activity) n.this.b(), (q.g) new C0248a());
        }
    }

    /* compiled from: FavoriteFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8967a = new int[j.values().length];

        static {
            try {
                f8967a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8967a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void A0() {
        if (q.k().f8059c != null) {
            this.z0.setVisibility(8);
            this.y0.setText("你还没有收藏过歌曲，收藏后歌曲将会出现在这里");
            return;
        }
        this.z0.setVisibility(0);
        this.y0.setText(g.TIP_FAVORITE_NONE);
    }

    private void B0() {
        if (this.i0 && this.h0) {
            z0();
        }
    }

    public static n a(com.duoduo.data.model.q qVar) {
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        nVar.m(bundle);
        return nVar;
    }

    private void z0() {
        A0();
        List a2 = d.c().a();
        if (a2 == null || a2.size() == 0) {
            View view = this.x0;
            if (view != null) {
                view.setVisibility(0);
            }
            if (a2 != null) {
                this.v0.c(a2);
                return;
            }
            return;
        }
        View view2 = this.x0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.v0.c(a2);
    }

    public final void c(Bundle bundle) {
        n.super.c(bundle);
        this.d0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.v0 = new a0(b());
        this.v0.a(this);
    }

    public void f0() {
        n.super.f0();
        B0();
    }

    public void g0() {
        n.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        n.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
        B0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_reload) {
            B0();
        } else if (id == R.id.list_song_option && view.getTag() != null) {
            view.showContextMenu();
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        n.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        r item = this.v0.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
        contextMenu.setHeaderTitle(g.CONTEXT_MENU_TITLE);
        if (d.e.d.u0.c.e()) {
            contextMenu.add(0, 8, 0, g.CONTEXT_MENU_SHARE);
        }
        contextMenu.add(0, 5, 0, g.CONTEXT_MENU_DELETE);
        if (d.e.c.c.e().c(item.f3687a)) {
            contextMenu.add(0, 6, 0, R.string.ui_have_download_up_sq);
            return;
        }
        contextMenu.add(0, 1, 0, "下载(" + com.duoduo.util.c.b(item.f3696j) + ")");
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventFavoriteDataChanged(i iVar) {
        if (iVar.f7854a == i.a.DataChanged && this.i0) {
            com.duoduo.util.v0.a.a("event", "onMessageEvent: " + iVar.f7855b);
            z0();
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        com.duoduo.data.model.q qVar = this.d0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = b.f8967a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    com.duoduo.util.v0.a.c(A0, "Play Event: PLAYING");
                    this.v0.d();
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item = this.v0.getItem(i2);
        if (item != null) {
            List<r> b2 = this.v0.b();
            if (b2 == null || b2.size() <= 0) {
                com.duoduo.util.v0.a.b(A0, "Empty list");
            } else {
                e.x().b(this.d0.c());
                e.x().a(b2, item.f3687a);
                this.v0.d();
            }
            o0.c(String.valueOf(d.e.b.a.CUR_SRC_TYPE), String.valueOf(this.d0.f3678b), String.valueOf(this.d0.f3679c));
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_history, viewGroup, false);
        this.w0 = (ListView) inflate.findViewById(R.id.data_view);
        this.w0.setAdapter((ListAdapter) this.v0);
        a(this.w0);
        this.w0.setOnItemClickListener(this);
        inflate.findViewById(R.id.iv_tips_nocontent).setVisibility(8);
        this.x0 = inflate.findViewById(R.id.state_no_content);
        this.y0 = (TextView) inflate.findViewById(R.id.tv_tips_nocontent);
        this.z0 = (Button) inflate.findViewById(R.id.bt_tips_nocontent);
        this.z0.setText(k0.b((int) R.string.concern_login));
        this.z0.setOnClickListener(new a());
        this.h0 = true;
        return inflate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r1 != 6) goto L_0x00b6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.MenuItem r7) {
        /*
            r6 = this;
            boolean r0 = r6.G()
            r1 = 0
            if (r0 == 0) goto L_0x00bb
            boolean r0 = r6.Y()
            if (r0 != 0) goto L_0x000f
            goto L_0x00bb
        L_0x000f:
            android.view.ContextMenu$ContextMenuInfo r0 = r7.getMenuInfo()
            android.widget.AdapterView$AdapterContextMenuInfo r0 = (android.widget.AdapterView.AdapterContextMenuInfo) r0
            d.e.d.a0 r2 = r6.v0
            int r2 = r2.getCount()
            int r0 = r0.position
            if (r2 > r0) goto L_0x0020
            return r1
        L_0x0020:
            d.e.d.a0 r1 = r6.v0
            java.lang.Object r0 = r1.getItem(r0)
            com.duoduo.data.model.r r0 = (com.duoduo.data.model.r) r0
            int r1 = r7.getItemId()
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == r2) goto L_0x0081
            r2 = 8
            if (r1 == r2) goto L_0x004d
            r2 = 5
            if (r1 == r2) goto L_0x003d
            r2 = 6
            if (r1 == r2) goto L_0x0081
            goto L_0x00b6
        L_0x003d:
            d.e.b.g.b r1 = d.e.b.g.d.c()
            int r0 = r0.f3687a
            boolean r0 = r1.b(r0)
            if (r0 == 0) goto L_0x00b6
            r6.B0()
            goto L_0x00b6
        L_0x004d:
            android.support.v4.app.FragmentActivity r1 = r6.b()
            com.duoduo.data.model.q$c r2 = d.e.b.a.CUR_SRC_TYPE
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            com.duoduo.data.model.q r5 = r6.d0
            com.duoduo.data.model.q$c r5 = r5.f3678b
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            com.duoduo.data.model.q r3 = r6.d0
            com.duoduo.data.model.q$c r3 = r3.f3679c
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            d.e.d.u0.c.a(r1, r0, r2, r4, r3)
            goto L_0x00b6
        L_0x0081:
            android.support.v4.app.FragmentActivity r1 = r6.b()
            com.duoduo.dj.RootActivity r1 = (com.duoduo.dj.RootActivity) r1
            com.duoduo.data.model.q$c r2 = d.e.b.a.CUR_SRC_TYPE
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            com.duoduo.data.model.q r5 = r6.d0
            com.duoduo.data.model.q$c r5 = r5.f3678b
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            com.duoduo.data.model.q r3 = r6.d0
            com.duoduo.data.model.q$c r3 = r3.f3679c
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            d.e.d.u0.c.a(r1, r0, r2, r4, r3)
        L_0x00b6:
            boolean r7 = d.e.d.n.super.a(r7)
            return r7
        L_0x00bb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.n.a(android.view.MenuItem):boolean");
    }
}
