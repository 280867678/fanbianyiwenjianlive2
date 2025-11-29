package d.e.d.i1;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.c;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.a0;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: DownloadQualityWnd.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class b extends com.duoduo.ui.widgets.a implements AdapterView.OnItemClickListener {
    private static final String H = "DownloadQualityWnd";
    private TextView C;
    private int D;
    private int E;
    private String F;

    /* renamed from: k  reason: collision with root package name */
    protected View f8748k;
    private View l;
    private View m;
    private View n;
    private TextView o;
    private ListView p;
    private n q;
    private r s;
    private FragmentActivity v;
    private TextView w;
    private boolean t = false;
    protected boolean u = false;
    private View.OnClickListener G = new m(this, null);
    private int z = d.e.b.g.f.b().a("Vip", "FreeDlCnt", 5);
    private int A = d.e.b.g.f.b().a("Vip", "MoreDlCnt", 5);
    private int B = d.e.b.g.f.b().a("Vip", "ViewOpenCnt", 3);
    private int r = d.e.b.g.f.b().a("Vip", "DefaultQuality", -1);
    private String x = "DlCntKey_";
    private String y = "WtRwAdKey_";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class a implements d.e {

        /* compiled from: DownloadQualityWnd.java */
        /* renamed from: d.e.d.i1.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0241a implements Runnable {
            RunnableC0241a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.s != null) {
                    f0.b("FreeDl_" + b.this.s.f3687a, true);
                    n0.a("本首歌曲已可免费下载高品音质");
                    b.this.n();
                    b.this.q.notifyDataSetChanged();
                }
            }
        }

        a() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.a(b.this.v, com.duoduo.util.g.UMENGEVENT_DOWNLOAD, b.this.s.f3687a);
            b.this.i();
            o0.b("2", "HQ", "BuyVip");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
            d.e.b.g.a.L().a((Activity) b.this.v, "HQ", (Runnable) new RunnableC0241a());
            b.this.i();
            o0.b("2", "HQ", "WatchAd");
            o0.a("2", "HQ", "Open");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* renamed from: d.e.d.i1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0242b implements c.AbstractC0104c {
        C0242b() {
        }

        @Override // com.duoduo.ui.widgets.c.AbstractC0104c
        public void a() {
            o0.b("2", "HQ", "Close");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class c implements d.e {
        c() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.c(b.this.v, "SVip");
            b.this.i();
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
            b.this.i();
        }
    }

    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    class d implements PopupWindow.OnDismissListener {
        d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            b.this.k();
        }
    }

    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class f implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8755a;

        f(com.duoduo.util.w0.f fVar) {
            this.f8755a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(b.H, "缓存榜单获取成功：" + this.f8755a.g());
            b.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class g implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8757a;

        g(com.duoduo.util.w0.f fVar) {
            this.f8757a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(b.H, "网络榜单获取成功：" + this.f8757a.g());
            b.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class h implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8759a;

        h(com.duoduo.util.w0.f fVar) {
            this.f8759a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(b.H, "榜单获取失败：" + this.f8759a.g());
            b bVar = b.this;
            if (!bVar.u) {
                bVar.l.setVisibility(8);
                b.this.m.setVisibility(0);
                b.this.t = false;
                b.this.f8748k.setVisibility(8);
                b.this.n.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class i implements d.e {
        i() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.a(b.this.v, b.this.E, b.this.F);
            b.this.i();
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class j implements c.AbstractC0104c {
        j() {
        }

        @Override // com.duoduo.ui.widgets.c.AbstractC0104c
        public void a() {
            o0.b("2", "LQ", "Close");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class k implements d.e {

        /* compiled from: DownloadQualityWnd.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0.b(b.this.y, f0.a(b.this.y, 0) + 1);
                n0.a("已增加" + b.this.A + "次下载机会");
            }
        }

        k() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            d.e.b.g.a.L().a((Activity) b.this.v, "LQ", (Runnable) new a());
            o0.b("2", "LQ", "WatchAd");
            o0.a("2", "LQ", "Open");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class l implements a0.f {
        l() {
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            o.c(b.this.v, "SVip");
            b.this.r();
        }
    }

    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    private class m implements View.OnClickListener {

        /* compiled from: DownloadQualityWnd.java */
        /* loaded from: classes.dex */
        class a implements q.g {
            a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
                b.this.j();
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }

        /* compiled from: DownloadQualityWnd.java */
        /* renamed from: d.e.d.i1.b$m$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0243b implements Runnable {
            RunnableC0243b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.s != null) {
                    f0.b("FreeDl_" + b.this.s.f3687a, true);
                    n0.a("本首歌曲已可免费下载高品音质");
                    b.this.n();
                    b.this.q.notifyDataSetChanged();
                }
            }
        }

        private m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_cancel) {
                b.this.i();
            } else if (id == R.id.btn_download) {
                q.k().a((Activity) b.this.v, (q.g) new a());
            } else if (id == R.id.btn_watch_ad) {
                d.e.b.g.a.L().a((Activity) b.this.v, "HQ", (Runnable) new RunnableC0243b());
                o0.b("2", "HQ", "WatchAd");
                o0.a("2", "HQ", "Open");
            }
        }

        /* synthetic */ m(b bVar, d dVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadQualityWnd.java */
    /* loaded from: classes.dex */
    public class n extends d.e.d.h1.b<com.duoduo.data.model.b> {

        /* renamed from: e  reason: collision with root package name */
        int f8769e = d.e.b.g.f.b().a("Vip", "DefaultQuality", -1);

        /* compiled from: DownloadQualityWnd.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                n.this.f8769e = ((Integer) view.getTag()).intValue();
                n nVar = n.this;
                b.this.r = nVar.f8769e;
                n.this.notifyDataSetChanged();
                b.this.n();
            }
        }

        /* compiled from: DownloadQualityWnd.java */
        /* renamed from: d.e.d.i1.b$n$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private class C0244b {

            /* renamed from: a  reason: collision with root package name */
            ImageView f8772a;

            /* renamed from: b  reason: collision with root package name */
            TextView f8773b;

            /* renamed from: c  reason: collision with root package name */
            ImageView f8774c;

            /* renamed from: d  reason: collision with root package name */
            ImageView f8775d;

            /* renamed from: e  reason: collision with root package name */
            RadioButton f8776e;

            /* renamed from: f  reason: collision with root package name */
            TextView f8777f;

            /* renamed from: g  reason: collision with root package name */
            TextView f8778g;

            private C0244b() {
            }

            /* synthetic */ C0244b(n nVar, d dVar) {
                this();
            }
        }

        n(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        private void a(View view) {
            if (d.e.b.g.a.L().s() && f0.a("OpenBuyVipCnt", 0) >= b.this.B) {
                if (!f0.a("FreeDl_" + b.this.s.f3687a, false)) {
                    view.setVisibility(0);
                    return;
                }
            }
            view.setVisibility(8);
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            C0244b bVar;
            com.duoduo.util.v0.a.b(b.H, "getView, position " + i2 + ", Song:" + b.this.s.f3688b);
            com.duoduo.data.model.b item = getItem(i2);
            if (view == null) {
                view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_audio_info, (ViewGroup) null);
                bVar = new C0244b(this, null);
                bVar.f8772a = (ImageView) view.findViewById(R.id.quality_icon);
                bVar.f8774c = (ImageView) view.findViewById(R.id.vip_icon);
                bVar.f8773b = (TextView) view.findViewById(R.id.audio_info);
                bVar.f8775d = (ImageView) view.findViewById(R.id.download_state);
                bVar.f8776e = (RadioButton) view.findViewById(R.id.rb_sel_dl_audio);
                bVar.f8777f = (TextView) view.findViewById(R.id.btn_watch_ad);
                bVar.f8778g = (TextView) view.findViewById(R.id.tv_dl_cnt);
                view.setTag(bVar);
            } else {
                bVar = (C0244b) view.getTag();
            }
            bVar.f8773b.setText(item.a());
            bVar.f8777f.setOnClickListener(b.this.G);
            boolean z = false;
            if (item.f3600a == 0) {
                bVar.f8774c.setVisibility(8);
                bVar.f8777f.setVisibility(8);
            } else {
                bVar.f8774c.setVisibility(0);
            }
            int i3 = item.f3600a;
            if (i3 < 2) {
                bVar.f8772a.setVisibility(8);
                bVar.f8774c.setImageResource(R.drawable.ic_quality_vip);
            } else if (i3 == 2) {
                bVar.f8772a.setVisibility(0);
                bVar.f8772a.setImageResource(R.drawable.ic_quality_hq);
                bVar.f8774c.setImageResource(R.drawable.ic_quality_vip);
            } else {
                bVar.f8772a.setVisibility(0);
                bVar.f8772a.setImageResource(R.drawable.ic_quality_sq);
                bVar.f8774c.setImageResource(R.drawable.ic_quality_svip);
            }
            if (b.this.D != 0) {
                bVar.f8777f.setVisibility(8);
                bVar.f8774c.setVisibility(8);
                if (item.f3600a == 3) {
                    bVar.f8772a.setImageResource(R.drawable.ic_quality_hifi);
                }
            }
            if (d.e.c.c.e().a(b.this.s.f3687a, item.f3600a)) {
                bVar.f8775d.setVisibility(0);
            } else {
                bVar.f8775d.setVisibility(8);
            }
            RadioButton radioButton = bVar.f8776e;
            if (i2 == this.f8769e) {
                z = true;
            }
            radioButton.setChecked(z);
            bVar.f8776e.setTag(Integer.valueOf(i2));
            bVar.f8776e.setOnClickListener(new a());
            return view;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private b(FragmentActivity fragmentActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_download_quality, (ViewGroup) null), -1, -1);
        setClippingEnabled(false);
        setInputMethodMode(1);
        setSoftInputMode(16);
        this.v = fragmentActivity;
        this.q = new n(this.v);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new d());
        setTouchInterceptor(new e());
        b(getContentView());
    }

    protected final void d() {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.r = i2;
        n nVar = this.q;
        nVar.f8769e = i2;
        nVar.d();
        n();
    }

    private void b(View view) {
        a(view);
        this.o = (TextView) view.findViewById(R.id.tv_dl_sel_title);
        view.findViewById(R.id.btn_cancel).setOnClickListener(this.G);
        this.C = (TextView) view.findViewById(R.id.btn_download);
        this.C.setOnClickListener(this.G);
        this.p = (ListView) view.findViewById(R.id.lv_audio_info_list);
        this.p.setAdapter((ListAdapter) this.q);
        this.p.setOnItemClickListener(this);
        this.l = view.findViewById(R.id.state_loading);
        this.m = view.findViewById(R.id.state_loading_error);
        this.n = view.findViewById(R.id.state_no_content);
        view.findViewById(R.id.btn_reload).setOnClickListener(this.G);
        this.f8748k = view.findViewById(R.id.data_view);
        this.w = (TextView) view.findViewById(R.id.tv_offline_tips);
    }

    private void e() {
        if (this.r == 0 || this.D == 200 || q.k().f()) {
            d.e.c.c.e().a(this.s, this.q.getItem(this.r));
            n0.a(k0.b((int) R.string.vip_cur_quality_added));
            i();
            return;
        }
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.d(this.F + "为专辑,应版权方要求需购买后方可下载。是否去购买？");
        dVar.a(new i());
        dVar.a(this.v.getSupportFragmentManager(), "buyAlbum");
    }

    private void f() {
        int i2 = this.r;
        if (i2 > 0) {
            if (!(i2 == 3 || q.k().i() || q.k().c() == this.s.f3690d)) {
                if (!f0.a("FreeDl_" + this.s.f3687a, false)) {
                    i();
                    o.a(this.v, com.duoduo.util.g.UMENGEVENT_DOWNLOAD, this.s.f3687a);
                    r();
                    return;
                }
            }
            if (this.r == 3 && q.k().c() != this.s.f3690d && !q.k().f()) {
                m();
                i();
                return;
            }
        } else if (!q.k().i() && q.k().c() != this.s.f3690d && g() <= 0) {
            q();
            return;
        }
        d.e.c.c.e().a(this.s, this.q.getItem(this.r));
        if (!q.k().i() && q.k().c() != this.s.f3690d) {
            f0.b(this.x, f0.a(this.x, 0) + 1);
        }
        n0.a(k0.b((int) R.string.vip_cur_quality_added));
        i();
    }

    private int g() {
        return h() - f0.a(this.x, 0);
    }

    private int h() {
        return (f0.a(this.y, 0) * this.A) + this.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.r == -1) {
            n0.a("请先选择要下载的音质");
        } else if (this.s == null || this.q.getCount() <= this.r) {
            n0.a(k0.b((int) R.string.vip_quality_load_fail));
        } else if (d.e.c.c.e().a(this.s.f3687a, this.r)) {
            n0.a(k0.b((int) R.string.vip_cur_quality_download));
        } else if (this.D == 0) {
            f();
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.q.c(new ArrayList());
    }

    private void l() {
        c();
        r rVar = this.s;
        if (rVar != null) {
            this.o.setText(rVar.f3688b);
            a(false);
        }
    }

    private void m() {
        a0.a(this.v, k0.b((int) R.string.vip_buy_svip_tips), new l(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        int i2;
        if (this.s != null) {
            if (this.D != 0) {
                this.C.setText(k0.b((int) R.string.str_btn_download));
                return;
            }
            if (!q.k().i() && (i2 = this.r) > 0 && i2 != 3) {
                if (!f0.a("FreeDl_" + this.s.f3687a, false) && q.k().c() != this.s.f3690d) {
                    this.C.setText(k0.b((int) R.string.btn_buy_vip));
                    p();
                    return;
                }
            }
            if (this.r != 3 || q.k().f() || q.k().c() == this.s.f3690d) {
                this.C.setText(k0.b((int) R.string.str_btn_download));
                return;
            }
            this.C.setText(k0.b((int) R.string.btn_buy_svip));
            o();
        }
    }

    private void o() {
        com.duoduo.ui.widgets.c cVar = new com.duoduo.ui.widgets.c();
        cVar.f("下载提示");
        cVar.d("该资源为SVIP专享，您可以:");
        cVar.e("开通SVIP会员");
        cVar.G0();
        cVar.a(new c());
        cVar.a(this.v.getSupportFragmentManager(), "BuyVipOrWatchAd");
    }

    private void p() {
        com.duoduo.ui.widgets.c cVar = new com.duoduo.ui.widgets.c();
        cVar.f("下载提示");
        cVar.e("开会员无限下");
        cVar.d("该资源为会员专享,您可以:");
        cVar.a(new a());
        cVar.a(new C0242b());
        cVar.a(this.v.getSupportFragmentManager(), "BuyVipOrWatchAd");
    }

    private void q() {
        com.duoduo.ui.widgets.c cVar = new com.duoduo.ui.widgets.c();
        cVar.h(R.layout.common_cancel_dialog_layout);
        cVar.G0();
        cVar.f(k0.b((int) R.string.download_tips));
        cVar.d(String.format(k0.b((int) R.string.free_dl_cnt_tips), Integer.valueOf(this.A)));
        cVar.e(k0.b((int) R.string.watch_video_ad));
        cVar.n(false);
        cVar.a(new j());
        cVar.a(new k());
        cVar.a(this.v.getSupportFragmentManager(), b.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        f0.b("OpenBuyVipCnt", f0.a("OpenBuyVipCnt", 0) + 1);
    }

    public static b a(FragmentActivity fragmentActivity) {
        return new b(fragmentActivity);
    }

    public void a(View view, r rVar) {
        a(view, rVar, com.duoduo.util.g.UMENGEVENT_DOWNLOAD);
    }

    public void a(View view, r rVar, String str) {
        this.s = rVar;
        if (a((Activity) this.v)) {
            showAtLocation(view, 80, 0, a((Context) this.v));
        } else {
            showAtLocation(view, 80, 0, 0);
        }
        d();
        l();
        setFocusable(true);
    }

    private void a(boolean z) {
        if (z || (!this.t && this.l != null)) {
            int i2 = 1;
            this.t = true;
            this.l.setVisibility(0);
            this.m.setVisibility(8);
            this.n.setVisibility(8);
            this.f8748k.setVisibility(8);
            if (q.k().f()) {
                i2 = 2;
            } else if (!q.k().i()) {
                i2 = 0;
            }
            com.duoduo.util.w0.f a2 = d.e.b.c.a(this.s.f3687a, q.k().c(), i2);
            if (a2 != null) {
                com.duoduo.util.w0.k.c().a(a2, (d.a<JSONObject>) new f(a2), true, true, (d.c<JSONObject>) new g(a2), (d.b) new h(a2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null) {
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            this.f8748k.setVisibility(0);
            this.n.setVisibility(8);
            if (jSONObject.optInt("RetCode") == 404) {
                this.w.setText(jSONObject.optString("Message"));
                this.w.setVisibility(0);
                this.p.setVisibility(8);
                this.C.setVisibility(8);
                return;
            } else if (!d.e.d.h1.m.b(jSONObject)) {
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("Item");
                    if (jSONObject2.has("Formats")) {
                        List<com.duoduo.data.model.b> a2 = com.duoduo.data.model.b.a(jSONObject2.getJSONArray("Formats"));
                        if (a2 == null || a2.size() <= 1) {
                            this.s.a();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            com.duoduo.data.model.b bVar = a2.get(0);
                            bVar.f3604e = g();
                            arrayList.add(bVar);
                            arrayList.add(a2.get(1));
                            if (a2.size() > 2) {
                                arrayList.add(a2.get(2));
                            }
                            this.s.x = arrayList;
                            this.s.x = a2;
                        }
                    } else {
                        this.s.a();
                    }
                    if (this.s.x != null) {
                        this.q.c(this.s.x);
                    }
                    this.D = jSONObject.optInt("Status", 0);
                    if (!(this.D == 0 || (optJSONObject = jSONObject.optJSONObject("Info")) == null)) {
                        this.E = optJSONObject.optInt("Id");
                        this.F = optJSONObject.optString(d.e.b.e.c.NAME);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            this.l.setVisibility(8);
            this.m.setVisibility(0);
            this.n.setVisibility(8);
        }
        this.t = false;
    }

    public static boolean a(Activity activity) {
        try {
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            if (viewGroup != null) {
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    viewGroup.getChildAt(i2).getContext().getPackageName();
                    if (viewGroup.getChildAt(i2).getId() != -1 && "navigationBarBackground".equals(activity.getResources().getResourceEntryName(viewGroup.getChildAt(i2).getId()))) {
                        return true;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public int a(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                return resources.getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }
}
