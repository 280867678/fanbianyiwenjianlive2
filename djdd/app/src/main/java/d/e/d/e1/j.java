package d.e.d.e1;

import android.app.Activity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.s;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.e;
import com.duoduo.util.g;
import com.duoduo.util.o0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.b.f.t;
import d.e.d.a0;
import d.e.d.h1.n;
import d.e.d.h1.u;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SongMenuDetailListFragment.java */
/* loaded from: classes.dex */
public class j extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    public static final String PARAM_KEY_DATA = "ParamKeyData";
    private ListView c1;
    private a0 d1;
    private s e1;

    /* compiled from: SongMenuDetailListFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8382a = new int[com.duoduo.media.j.values().length];

        static {
            try {
                f8382a[com.duoduo.media.j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8382a[com.duoduo.media.j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public j() {
        this.I0 = true;
        this.L0 = true;
        this.M0 = true;
    }

    private void M0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (q) g2.getSerializable("request");
            this.e1 = (s) g2.getSerializable("ParamKeyData");
            this.f0 = this.e1.f3701d;
        }
    }

    public static j a(q qVar, s sVar) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        bundle.putSerializable("ParamKeyData", sVar);
        jVar.m(bundle);
        return jVar;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return c.f(this.e1.f3707j, d.e.b.g.q.k().c());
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<r> a2 = r.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.d1.c(a2);
        }
        if (this.d1.getCount() == 0) {
            i(0);
        }
    }

    public final void c(Bundle bundle) {
        j.super.c(bundle);
        M0();
        this.d1 = new a0(b());
        this.d1.a(this);
    }

    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        view.findViewById(R.id.layout_controller).setVisibility(0);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
        this.c1 = (ListView) this.v0;
        this.c1.setAdapter((ListAdapter) this.d1);
        this.c1.setOnItemClickListener(this);
        a(this.c1);
        RootActivity.a(view);
    }

    public void g0() {
        j.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        j.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_option && view.getTag() != null) {
            view.showContextMenu();
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        j.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        r item = this.d1.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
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

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        q qVar = this.H0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = a.f8382a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    this.d1.d();
                }
            }
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventSongMenu(t tVar) {
        t.a aVar = tVar.f7866b;
        if ((aVar == t.a.AddSong || aVar == t.a.RemoveSong) && tVar.f7865a == this.e1.f3707j) {
            H0();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (this.d1.getItem(i2) != null) {
            d.e.d.u0.c.a((Activity) b(), this.e1.f3707j, this.H0.c(), this.d1.b(), i2, String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
            this.d1.d();
            o0.d(o0.EVENT_SONG_LIST, "Play");
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_rank;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> a2 = r.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.d1.a(a2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r2 != 6) goto L_0x00bf;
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
            if (r0 == 0) goto L_0x00c4
            boolean r0 = r6.Y()
            if (r0 != 0) goto L_0x000f
            goto L_0x00c4
        L_0x000f:
            android.view.ContextMenu$ContextMenuInfo r0 = r7.getMenuInfo()
            android.widget.AdapterView$AdapterContextMenuInfo r0 = (android.widget.AdapterView.AdapterContextMenuInfo) r0
            d.e.d.a0 r2 = r6.d1
            int r2 = r2.getCount()
            int r0 = r0.position
            if (r2 > r0) goto L_0x0020
            return r1
        L_0x0020:
            d.e.d.a0 r2 = r6.d1
            java.lang.Object r0 = r2.getItem(r0)
            com.duoduo.data.model.r r0 = (com.duoduo.data.model.r) r0
            int r2 = r7.getItemId()
            r3 = 1
            java.lang.String r4 = ""
            if (r2 == r3) goto L_0x008a
            r5 = 8
            if (r2 == r5) goto L_0x0056
            r5 = 5
            if (r2 == r5) goto L_0x003d
            r1 = 6
            if (r2 == r1) goto L_0x008a
            goto L_0x00bf
        L_0x003d:
            com.duoduo.data.model.s r2 = r6.e1
            int r2 = r2.f3707j
            java.lang.Integer[] r3 = new java.lang.Integer[r3]
            int r0 = r0.f3687a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3[r1] = r0
            d.e.d.u0.c.a(r2, r3)
            java.lang.String r0 = "SongList"
            java.lang.String r1 = "DeleteSong"
            com.duoduo.util.o0.d(r0, r1)
            goto L_0x00bf
        L_0x0056:
            android.support.v4.app.FragmentActivity r1 = r6.b()
            com.duoduo.data.model.q$c r2 = d.e.b.a.CUR_SRC_TYPE
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            com.duoduo.data.model.q r5 = r6.H0
            com.duoduo.data.model.q$c r5 = r5.f3678b
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            com.duoduo.data.model.q r4 = r6.H0
            com.duoduo.data.model.q$c r4 = r4.f3679c
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            d.e.d.u0.c.a(r1, r0, r2, r3, r4)
            goto L_0x00bf
        L_0x008a:
            android.support.v4.app.FragmentActivity r1 = r6.b()
            com.duoduo.dj.RootActivity r1 = (com.duoduo.dj.RootActivity) r1
            com.duoduo.data.model.q$c r2 = d.e.b.a.CUR_SRC_TYPE
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            com.duoduo.data.model.q r5 = r6.H0
            com.duoduo.data.model.q$c r5 = r5.f3678b
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            com.duoduo.data.model.q r4 = r6.H0
            com.duoduo.data.model.q$c r4 = r4.f3679c
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            d.e.d.u0.c.a(r1, r0, r2, r3, r4)
        L_0x00bf:
            boolean r7 = d.e.d.e1.j.super.a(r7)
            return r7
        L_0x00c4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.e1.j.a(android.view.MenuItem):boolean");
    }
}
