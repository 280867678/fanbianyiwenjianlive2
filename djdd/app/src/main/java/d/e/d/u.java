package d.e.d;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.d0;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.b0.f;
import d.e.b.f.k;
import d.e.b.g.n;
import d.e.b.g.q;
import i.b.a.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: LocalFragment.java */
/* loaded from: classes.dex */
public class u extends d.e.d.h1.c implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String z0 = "LocalFragment";
    private t v0;
    private ListView w0;
    private View x0;
    private TextView y0;

    /* compiled from: LocalFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f9064a;

        a(r rVar) {
            this.f9064a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.u0.c.a(this.f9064a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.c) u.this).d0.f3678b, "" + ((d.e.d.h1.c) u.this).d0.f3679c);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LocalFragment.java */
    /* loaded from: classes.dex */
    public class b implements d0.f {
        b() {
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            u.this.z0();
        }
    }

    /* compiled from: LocalFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9067a = new int[j.values().length];

        static {
            try {
                f9067a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9067a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void A0() {
        d0.a((Activity) b(), (d0.f) new b(), k0.b((int) R.string.permission_purpose_local));
    }

    private void B0() {
        if (this.i0 && this.h0) {
            A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        ArrayList arrayList = new ArrayList();
        List<r> b2 = n.h().b();
        if (b2 != null && b2.size() > 0) {
            arrayList.addAll(b2);
        }
        TreeSet<String> a2 = n.h().a();
        if (a2.size() > 0) {
            Iterator<String> it = a2.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (f0.a(next, false)) {
                    arrayList.addAll(n.h().a(next));
                }
            }
            this.v0.a(true);
        } else {
            this.v0.a(false);
        }
        if (arrayList.size() == 0) {
            View view = this.x0;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.x0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.v0.c(arrayList);
    }

    public void f0() {
        u.super.f0();
    }

    public void g0() {
        u.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        u.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
        if (z) {
            B0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_option && view.getTag() != null) {
            view.showContextMenu();
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        u.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.setHeaderTitle(g.CONTEXT_MENU_TITLE);
        contextMenu.add(0, 5, 0, g.CONTEXT_MENU_DELETE);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventLocalSongDirChanged(k kVar) {
        A0();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        com.duoduo.data.model.q qVar = this.d0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = c.f9067a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    com.duoduo.util.v0.a.c(z0, "Play Event: PLAYING");
                    this.v0.d();
                }
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item;
        if (this.v0.c(i2) && (item = this.v0.getItem(i2)) != null) {
            List<r> b2 = this.v0.b();
            if (b2 == null || b2.size() <= 0) {
                com.duoduo.util.v0.a.b(z0, "Empty list");
            } else {
                e.x().b(this.d0.c());
                e.x().a(b2, item.f3687a);
                this.v0.d();
            }
            o0.c(String.valueOf(d.e.b.a.CUR_SRC_TYPE), String.valueOf(this.d0.f3678b), String.valueOf(this.d0.f3679c));
        }
    }

    public static u a(com.duoduo.data.model.q qVar) {
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        uVar.m(bundle);
        return uVar;
    }

    public final void c(Bundle bundle) {
        u.super.c(bundle);
        this.d0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.v0 = new t(b());
        this.v0.a(this);
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_history, viewGroup, false);
        this.w0 = (ListView) inflate.findViewById(R.id.data_view);
        this.w0.setAdapter((ListAdapter) this.v0);
        a(this.w0);
        this.w0.setOnItemClickListener(this);
        this.x0 = inflate.findViewById(R.id.state_no_content);
        this.y0 = (TextView) inflate.findViewById(R.id.tv_tips_nocontent);
        this.y0.setText(g.TIP_LOCAL_NONE);
        this.h0 = true;
        return inflate;
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        u.super.a(view, bundle);
        B0();
    }

    public boolean a(MenuItem menuItem) {
        if (!G() || !Y()) {
            return false;
        }
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo();
        if (!this.v0.c(adapterContextMenuInfo.position)) {
            return false;
        }
        r item = this.v0.getItem(adapterContextMenuInfo.position);
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.d0.f3678b, "" + this.d0.f3679c);
        } else if (itemId == 2) {
            q.k().a((Activity) b(), (q.g) new a(item));
        } else if (itemId == 5) {
            n.h().a(item.f3687a);
            this.v0.a(item);
        } else if (itemId == 9) {
            d.e.d.u0.c.b(b(), item);
        }
        return u.super.a(menuItem);
    }
}
