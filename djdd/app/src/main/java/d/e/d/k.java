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
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.t;
import com.duoduo.util.a0;
import com.duoduo.util.b0;
import com.duoduo.util.d0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.v;
import d.e.b.f.x;
import d.e.b.g.p;
import d.e.b.g.q;
import i.b.a.j;
import i.b.a.o;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DownloadDetailFragment.java */
/* loaded from: classes.dex */
public class k extends d.e.d.h1.c implements View.OnClickListener, AdapterView.OnItemClickListener {
    private static final String F0 = "DownloadDetailFragment";
    private TextView A0;
    private TextView B0;
    private View C0;
    private TextView D0;
    private Button E0;
    private j v0;
    private ListView w0;
    private View x0;
    private TextView y0;
    private View z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* compiled from: DownloadDetailFragment.java */
        /* renamed from: d.e.d.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0247a implements q.g {
            C0247a() {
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
            q.k().a((Activity) k.this.b(), (q.g) new C0247a());
        }
    }

    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    class b implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f8847a;

        b(File file) {
            this.f8847a = file;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            k.this.a(this.f8847a);
        }
    }

    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    class c implements a0.f {
        c() {
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            if (com.duoduo.util.f.c()) {
                o.f(k.this.b());
            } else {
                FragmentActivity b2 = k.this.b();
                o.a(b2, "拷贝U盘", d.e.b.a.d() + "/apppage/copy_usb.php?Did=" + com.duoduo.util.h.DEVICE_ID);
            }
            o0.d("CopyUSB", "toWeb");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f8850a;

        /* compiled from: DownloadDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements p.b {
            a() {
            }

            @Override // d.e.b.g.p.b
            public void a() {
                k.this.x0.setVisibility(0);
            }
        }

        d(File file) {
            this.f8850a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.d().a(false, this.f8850a, new a());
        }
    }

    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    class e implements d0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8853a;

        e(int i2) {
            this.f8853a = i2;
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            k.this.h(this.f8853a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f8855a;

        /* compiled from: DownloadDetailFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                f fVar = f.this;
                k.this.a(fVar.f8855a);
            }
        }

        f(List list) {
            this.f8855a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<com.duoduo.data.model.h> list = this.f8855a;
            if (list != null) {
                for (com.duoduo.data.model.h hVar : list) {
                    k.this.a(hVar);
                }
            }
            d.e.a.a.c.b().a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    public class g implements com.duoduo.util.t0.c<com.duoduo.data.model.h> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f8858a;

        g(t tVar) {
            this.f8858a = tVar;
        }

        public boolean a(com.duoduo.data.model.h hVar) {
            return hVar.a().equals(this.f8858a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailFragment.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8860a = new int[d.e.c.d.values().length];

        static {
            try {
                f8860a[d.e.c.d.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8860a[d.e.c.d.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8860a[d.e.c.d.WAITING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8860a[d.e.c.d.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8860a[d.e.c.d.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void A0() {
        B0();
        w.a(w.b.NORMAL, new f(d.e.c.c.e().a()));
    }

    private void B0() {
        if (q.k().f8059c != null) {
            this.E0.setVisibility(8);
            this.D0.setText("你还没有下载过歌曲，下载后歌曲将会出现在这里");
            return;
        }
        this.E0.setVisibility(0);
        this.D0.setText("登录后，下载的歌曲将会出现在这里");
    }

    public static k C0() {
        return new k();
    }

    private void D0() {
        A0();
    }

    private void b(com.duoduo.data.model.h hVar) {
        int a2;
        if (hVar != null && this.v0.b() != null && (a2 = a(hVar.a())) != -1) {
            i(a2);
        }
    }

    private void d(View view) {
        this.v0.a(this);
        this.w0 = (ListView) view.findViewById(R.id.data_view);
        this.w0.setAdapter((ListAdapter) this.v0);
        this.w0.setOnItemClickListener(this);
        a(this.w0);
        this.x0 = view.findViewById(R.id.state_loading);
        this.y0 = (TextView) view.findViewById(R.id.tv_progress);
        this.z0 = view.findViewById(R.id.layout_usb_info);
        this.A0 = (TextView) view.findViewById(R.id.tv_usb_info);
        this.B0 = (TextView) view.findViewById(R.id.tv_close_usb);
        this.B0.setOnClickListener(this);
        view.findViewById(R.id.iv_tips_nocontent).setVisibility(8);
        this.C0 = view.findViewById(R.id.state_no_content);
        this.D0 = (TextView) view.findViewById(R.id.tv_tips_nocontent);
        this.E0 = (Button) view.findViewById(R.id.bt_tips_nocontent);
        this.E0.setText(k0.b((int) R.string.concern_login));
        this.E0.setOnClickListener(new a());
        this.h0 = true;
        A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i2) {
        com.duoduo.data.model.h item = this.v0.getItem(i2);
        if (item != null) {
            d.e.c.d dVar = item.f3641k;
            if (b0.a(F0, 500L).booleanValue()) {
                int i3 = h.f8860a[dVar.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    d.e.c.c.e().f(item.a());
                    item.f3641k = d.e.c.d.WAITING;
                    this.v0.d();
                } else if (i3 == 3 || i3 == 4) {
                    d.e.c.c.e().e(item.a());
                    item.f3641k = d.e.c.d.PAUSE;
                    this.v0.d();
                } else if (i3 == 5 && (!com.duoduo.media.e.x().q() || !com.duoduo.media.e.x().c(item.f3631a.f3687a))) {
                    com.duoduo.data.model.h d2 = d.e.c.c.e().d(item.a());
                    if (d2 != null) {
                        String str = d2.f3637g;
                        if (com.duoduo.util.p.p(str)) {
                            com.duoduo.media.e.x().a(d.e.c.c.a(this.v0.b()), d2.f3631a.f3687a);
                            o0.c(String.valueOf(d.e.b.a.CUR_SRC_TYPE), com.duoduo.util.g.UMENGEVENT_DOWNLOAD, com.duoduo.util.g.UMENGEVENT_DOWNLOAD);
                        } else {
                            n0.d(str);
                        }
                    } else {
                        return;
                    }
                }
            }
            this.v0.d();
        }
    }

    private void i(int i2) {
        int firstVisiblePosition = this.w0.getFirstVisiblePosition();
        int lastVisiblePosition = this.w0.getLastVisiblePosition();
        if (i2 >= firstVisiblePosition && i2 <= lastVisiblePosition) {
            try {
                View childAt = this.w0.getChildAt(i2 - firstVisiblePosition);
                if (childAt != null) {
                    this.v0.getView(i2, childAt, this.w0);
                }
            } catch (Exception unused) {
                com.duoduo.util.v0.a.c(F0, "更新进度失败");
            }
        }
    }

    private int z0() {
        return R.layout.fragment_download_detail;
    }

    public void a0() {
        k.super.a0();
    }

    public void c(Bundle bundle) {
        k.super.c(bundle);
        this.v0 = new j(b());
        d.e.b.g.c.c();
    }

    public void g0() {
        k.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        k.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_opt_menu) {
            if (id == R.id.tv_close_usb) {
                p.d().a();
                this.z0.setVisibility(8);
            }
        } else if (view.getTag() != null) {
            view.showContextMenu();
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        k.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.setHeaderTitle(com.duoduo.util.g.CONTEXT_MENU_TITLE);
        contextMenu.add(0, 5, 0, com.duoduo.util.g.CONTEXT_MENU_DELETE);
        contextMenu.add(0, 9, 0, R.string.ui_set_bell);
        contextMenu.add(0, 12, 0, R.string.ui_up_quality);
        if (d.e.d.u0.c.e()) {
            contextMenu.add(0, 8, 0, com.duoduo.util.g.CONTEXT_MENU_SHARE);
        }
        if (p.f()) {
            contextMenu.add(0, 13, 0, "拷贝到U盘");
        }
    }

    @j(sticky = true, threadMode = o.MAIN)
    public void onEventCopyUsb(d.e.b.f.e eVar) {
        if (eVar != null) {
            this.x0.setVisibility(8);
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventCopyUsbProgress(d.e.b.f.f fVar) {
        if (fVar != null) {
            TextView textView = this.y0;
            textView.setText("正在拷贝,进度" + fVar.f7851a + "%,速度" + fVar.f7852b + "KB/S");
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventDownloadDataChanged(d.e.b.f.a0.a aVar) {
        if (aVar != null) {
            D0();
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventDownloadListChanged(d.e.b.f.g gVar) {
        if (gVar != null) {
            A0();
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventDownloadProgressChanged(d.e.b.f.a0.c cVar) {
        com.duoduo.data.model.h hVar = cVar.f7816a;
        if (hVar != null && hVar.f3640j.d()) {
            b(cVar.f7816a);
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventDownloadStateChanged(d.e.b.f.a0.d dVar) {
        com.duoduo.data.model.h hVar = dVar.f7816a;
        if (hVar != null && hVar.f3640j.d()) {
            a(dVar.f7816a, dVar.f7818c);
        }
    }

    @j(sticky = true, threadMode = o.MAIN)
    public void onEventUsbLink(v vVar) {
        if (vVar == null) {
            return;
        }
        if (vVar.f7868a == 0) {
            this.z0.setVisibility(0);
            this.A0.setText(String.format("U盘已连接,总空间:%sG,可用空间:%sG", Float.valueOf(p.d().f8046e), Float.valueOf(p.d().b())));
            return;
        }
        this.x0.setVisibility(8);
        this.z0.setVisibility(8);
    }

    @j(threadMode = o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == d.e.b.f.h.UserLogin && this.h0) {
            D0();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        d0.a((Activity) b(), (d0.f) new e(i2), k0.b((int) R.string.permission_purpose_dl));
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        d(inflate);
        return inflate;
    }

    public boolean a(MenuItem menuItem) {
        if (!G() || !Y()) {
            return false;
        }
        int count = this.v0.getCount();
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        if (count <= i2) {
            return false;
        }
        com.duoduo.data.model.h item = this.v0.getItem(i2);
        if (item == null) {
            return k.super.a(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == 5) {
            try {
                d.e.c.c.e().a(item.a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (d.e.b.g.c.c().b(item.a().f3709a)) {
                A0();
            }
        } else if (itemId == 8) {
            FragmentActivity b2 = b();
            d.e.d.u0.c.a((Activity) b2, item.e(), String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + q.c.Download, "" + q.c.Download);
        } else if (itemId == 9) {
            d.e.d.u0.c.b(b(), item.e());
        } else if (itemId == 12) {
            d.e.d.i1.b.a(b()).a(b().a(), item.e(), "Upgrade");
        } else if (itemId == 13) {
            if (!p.d().c()) {
                a0.a(b(), k0.b((int) R.string.copy_usb_no_connect_tips), "查看", new c(), "取消", null, false);
            } else if (item.f3641k != d.e.c.d.COMPLETED) {
                n0.a(k0.b((int) R.string.copy_usb_dl_no_completed));
            } else {
                File file = new File(item.f3637g);
                if (!file.exists()) {
                    n0.a(k0.b((int) R.string.copy_usb_no_file_tips));
                } else {
                    if (item.n == 0) {
                        a0.a(b(), k0.b((int) R.string.copy_usb_not_mp3), "继续", new b(file), "取消", null, false);
                    } else {
                        a(file);
                    }
                    o0.d("CopyUSB", "isConnected");
                }
            }
            o0.d("CopyUSB", "click");
        }
        return k.super.a(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        new Thread(new d(file)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<com.duoduo.data.model.h> list) {
        if (list == null || list.size() <= 0) {
            View view = this.C0;
            if (view != null) {
                view.setVisibility(0);
            }
            this.v0.c(new ArrayList());
            return;
        }
        View view2 = this.C0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.v0.c(list);
    }

    private void a(com.duoduo.data.model.h hVar, d.e.c.d dVar) {
        int a2;
        if (this.v0.b() != null && (a2 = a(hVar.a())) != -1) {
            com.duoduo.data.model.h item = this.v0.getItem(a2);
            if (item != null && dVar == d.e.c.d.COMPLETED) {
                item.f3632b = hVar.f3632b;
                item.f3636f = 100;
            }
            i(a2);
        }
    }

    private int a(t tVar) {
        return com.duoduo.util.x.b(this.v0.b(), new g(tVar));
    }

    private void a(com.duoduo.data.model.h hVar, int i2, String str) {
        hVar.f3641k = d.e.c.d.COMPLETED;
        hVar.f3632b = com.duoduo.util.p.i(str);
        hVar.f3635e = hVar.f3632b;
        hVar.f3636f = 100;
        hVar.f3637g = str;
        hVar.n = i2;
        hVar.f3634d = com.duoduo.data.model.h.QUALITY_FORMATS[i2];
        d.e.b.e.b.k().b(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.h hVar) {
        if (hVar.f3641k != d.e.c.d.COMPLETED) {
            String replace = hVar.f3637g.replace("[LQ].dat", "[SQ].flac");
            if (com.duoduo.util.p.p(replace)) {
                a(hVar, 3, replace);
                return;
            }
            String replace2 = hVar.f3637g.replace("[LQ].dat", "[HQ].mp3");
            if (com.duoduo.util.p.p(replace2)) {
                a(hVar, 2, replace2);
                return;
            }
            String replace3 = hVar.f3637g.replace("[LQ].dat", "[NQ].mp3");
            if (com.duoduo.util.p.p(replace3)) {
                a(hVar, 1, replace3);
            } else if (com.duoduo.util.p.p(hVar.f3637g)) {
                a(hVar, hVar.n, hVar.f3637g);
            }
        }
    }
}
