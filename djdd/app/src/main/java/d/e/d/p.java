package d.e.d;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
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
import com.duoduo.util.e0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.b0.f;
import d.e.b.g.h;
import d.e.b.g.q;
import i.b.a.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HistoryFragment.java */
/* loaded from: classes.dex */
public class p extends d.e.d.h1.c implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String A0 = "HistoryFragment";
    private a0 v0;
    private ListView w0;
    private View x0;
    private TextView y0;
    private boolean z0;

    /* compiled from: HistoryFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8992a;

        a(r rVar) {
            this.f8992a = rVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.u0.c.a(this.f8992a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.c) p.this).d0.f3678b, "" + ((d.e.d.h1.c) p.this).d0.f3679c);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: HistoryFragment.java */
    /* loaded from: classes.dex */
    class b implements d0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8994a;

        b(r rVar) {
            this.f8994a = rVar;
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            e0.a((Activity) p.this.b(), this.f8994a, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryFragment.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* compiled from: HistoryFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ List f8997e;

            a(List list) {
                this.f8997e = list;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                p.this.a(this.f8997e);
            }
        }

        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<r> b2 = h.c().b();
            ArrayList arrayList = new ArrayList();
            if (b2 != null) {
                for (r rVar : b2) {
                    if (rVar.f3687a > 0 || com.duoduo.util.p.p(rVar.F)) {
                        arrayList.add(rVar);
                    } else {
                        h.c().a(rVar.f3687a);
                    }
                }
            }
            d.e.a.a.c.b().a(new a(arrayList));
            p.this.z0 = false;
        }
    }

    /* compiled from: HistoryFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8999a = new int[j.values().length];

        static {
            try {
                f8999a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8999a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void z0() {
        if (!this.z0) {
            this.z0 = true;
            w.a(w.b.NORMAL, new c());
        }
    }

    public final void c(Bundle bundle) {
        p.super.c(bundle);
        this.d0 = (com.duoduo.data.model.q) g().getSerializable("request");
        this.v0 = new a0(b());
        this.v0.a(this);
    }

    public void g0() {
        p.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        p.super.h0();
        i.b.a.c.e().g(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
        if (this.h0 && z) {
            this.v0.d();
        }
        super.m(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_option && view.getTag() != null) {
            view.showContextMenu();
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        p.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.setHeaderTitle(g.CONTEXT_MENU_TITLE);
        contextMenu.add(0, 5, 0, g.CONTEXT_MENU_DELETE);
        r item = this.v0.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
        if (item != null && item.f3687a > 0) {
            if (d.e.c.c.e().c(item.f3687a)) {
                contextMenu.add(0, 6, 0, R.string.ui_have_download_up_sq);
                if (item.f3695i < 120) {
                    contextMenu.add(0, 9, 0, R.string.ui_set_bell);
                }
            } else {
                contextMenu.add(0, 1, 0, String.format(k0.b((int) R.string.ui_downloading), com.duoduo.util.c.b(item.f3696j)));
            }
            if (d.e.d.u0.c.e()) {
                contextMenu.add(0, 8, 0, g.CONTEXT_MENU_SHARE);
            }
        }
        contextMenu.add(0, 4, 0, g.CONTEXT_MENU_DELETE_ALL);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventHistoryListChanged(d.e.b.f.j jVar) {
        z0();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        com.duoduo.data.model.q qVar = this.d0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = e.x().j();
            if (c2 == null || j2 == null || (!j2.equalsIgnoreCase("Playing") && c2.equalsIgnoreCase(j2))) {
                int i2 = d.f8999a[fVar.f7831b.ordinal()];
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
            if (b2 != null && b2.size() > 0) {
                e.x().b(this.d0.c());
                e.x().a(b2, item.f3687a);
                this.v0.d();
            }
            o0.c(String.valueOf(d.e.b.a.CUR_SRC_TYPE), String.valueOf(this.d0.f3678b), String.valueOf(this.d0.f3679c));
        }
    }

    public static p a(com.duoduo.data.model.q qVar) {
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        pVar.m(bundle);
        return pVar;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_history, viewGroup, false);
        this.w0 = (ListView) inflate.findViewById(R.id.data_view);
        this.w0.setAdapter((ListAdapter) this.v0);
        a(this.w0);
        this.w0.setOnItemClickListener(this);
        this.x0 = inflate.findViewById(R.id.state_no_content);
        this.y0 = (TextView) inflate.findViewById(R.id.tv_tips_nocontent);
        this.y0.setText(g.TIP_HISTORY_NONE);
        z0();
        this.h0 = true;
        return inflate;
    }

    public boolean a(MenuItem menuItem) {
        r item;
        if (!G() || !Y()) {
            return false;
        }
        int count = this.v0.getCount();
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        if (count <= i2 || (item = this.v0.getItem(i2)) == null) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId != 1) {
            if (itemId == 2) {
                q.k().a((Activity) b(), (q.g) new a(item));
            } else if (itemId == 4) {
                h.c().a();
            } else if (itemId == 5) {
                h.c().a(item.f3687a);
            } else if (itemId != 6) {
                if (itemId == 8) {
                    FragmentActivity b2 = b();
                    d.e.d.u0.c.a((Activity) b2, item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.d0.f3678b, "" + this.d0.f3679c);
                } else if (itemId == 9) {
                    d0.a((Activity) b(), (d0.f) new b(item), k0.b((int) R.string.permission_purpose_set_ringtone));
                }
            }
            return p.super.a(menuItem);
        }
        d.e.d.u0.c.a(b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + this.d0.f3678b, "" + this.d0.f3679c);
        return p.super.a(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<r> list) {
        if (list == null || list.size() == 0) {
            View view = this.x0;
            if (view != null) {
                view.setVisibility(0);
            }
            this.v0.c(new ArrayList());
            return;
        }
        View view2 = this.x0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.v0.c(list);
    }
}
