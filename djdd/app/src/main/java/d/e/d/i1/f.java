package d.e.d.i1;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.util.a0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: GiftWnd.java */
/* loaded from: classes.dex */
public class f extends com.duoduo.ui.widgets.a implements AdapterView.OnItemClickListener {
    private static final String C = "DownloadQualityWnd";
    private FragmentActivity A;

    /* renamed from: k  reason: collision with root package name */
    protected View f8815k;
    private View l;
    private View m;
    private View n;
    private TextView o;
    private View[] p;
    private GridView q;
    private j r;
    private com.duoduo.data.model.i s;
    private String t;
    private int u;
    private int v;
    private k z;
    private boolean x = false;
    protected boolean y = false;
    private View.OnClickListener B = new i(this, null);
    private int w = 1;

    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            f.this.f();
        }
    }

    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8818a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8818a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(f.C, "缓存榜单获取成功：" + this.f8818a.g());
            f.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8820a;

        d(com.duoduo.util.w0.f fVar) {
            this.f8820a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(f.C, "网络榜单获取成功：" + this.f8820a.g());
            f.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public class e implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8822a;

        e(com.duoduo.util.w0.f fVar) {
            this.f8822a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(f.C, "榜单获取失败：" + this.f8822a.g());
            f fVar = f.this;
            if (!fVar.y) {
                fVar.l.setVisibility(8);
                f.this.m.setVisibility(0);
                f.this.x = false;
                f.this.f8815k.setVisibility(8);
                f.this.n.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* renamed from: d.e.d.i1.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0246f implements a0.f {
        C0246f() {
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            o.a(f.this.A, k0.b((int) R.string.get_flower), "https://www.djduoduo.com/content/get-flower.html");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public class g implements a0.f {
        g() {
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            o.a(f.this.A, "Gift", 1, 0);
        }
    }

    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    private class i implements View.OnClickListener {

        /* compiled from: GiftWnd.java */
        /* loaded from: classes.dex */
        class a implements q.g {
            a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
                f.this.e();
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }

        private i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_cancel) {
                f.this.a();
            } else if (id == R.id.btn_send_gift) {
                q.k().a((Activity) f.this.A, (q.g) new a());
            } else if (id != R.id.tv_coin_recharge) {
                switch (id) {
                    case R.id.btn_gift_cnt_1 /* 2131296421 */:
                        f.this.w = 1;
                        f.this.a(0);
                        return;
                    case R.id.btn_gift_cnt_20 /* 2131296422 */:
                        f.this.w = 20;
                        f.this.a(2);
                        return;
                    case R.id.btn_gift_cnt_5 /* 2131296423 */:
                        f.this.w = 5;
                        f.this.a(1);
                        return;
                    case R.id.btn_gift_cnt_66 /* 2131296424 */:
                        f.this.w = 66;
                        f.this.a(3);
                        return;
                    case R.id.btn_gift_cnt_99 /* 2131296425 */:
                        f.this.w = 99;
                        f.this.a(4);
                        return;
                    default:
                        return;
                }
            } else {
                q.k().a((Activity) f.this.A, (q.g) new b());
            }
        }

        /* compiled from: GiftWnd.java */
        /* loaded from: classes.dex */
        class b implements q.g {
            b() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
                f.this.a();
                o.a(f.this.A, "Gift", 1, 0);
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }

        /* synthetic */ i(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public static class j extends d.e.d.h1.b<com.duoduo.data.model.i> {

        /* renamed from: e  reason: collision with root package name */
        private int f8830e;

        /* synthetic */ j(FragmentActivity fragmentActivity, a aVar) {
            this(fragmentActivity);
        }

        void c(int i2) {
            this.f8830e = i2;
            d();
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View inflate = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_gift, viewGroup, false);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_price);
            com.duoduo.data.model.i item = getItem(i2);
            com.duoduo.util.u0.b.c(item.a(50), (ImageView) inflate.findViewById(R.id.tv_gift_icon), R.drawable.ic_gift_l);
            String str = item.f3645d + "<img src='ic_coin'/>";
            if (item.f3642a == 1001) {
                str = item.f3645d + com.duoduo.util.g.FLOWER_IMG;
            }
            textView.setText(com.duoduo.util.f.a(str, 0.8f));
            if (i2 == this.f8830e) {
                inflate.setBackgroundResource(R.drawable.gift_item_pressed_bg);
            } else {
                inflate.setBackgroundResource(R.drawable.gift_item_bg);
            }
            return inflate;
        }

        private j(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }
    }

    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public interface k {
        void a(int i2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private f(FragmentActivity fragmentActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_gift, (ViewGroup) null), -1, -1);
        this.A = fragmentActivity;
        this.r = new j(this.A, null);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new a());
        setTouchInterceptor(new b());
        b(getContentView());
        b();
    }

    private void d() {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.s = this.r.getItem(i2);
        this.r.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        com.duoduo.data.model.i iVar;
        if (this.u == 0 || (iVar = this.s) == null) {
            n0.a(k0.b((int) R.string.happen_err));
            return;
        }
        if (iVar.f3642a == 1001) {
            if (q.k().f8059c.y < this.s.f3645d * this.w) {
                a0.a(this.A, k0.b((int) R.string.flower_num_short), k0.b((int) R.string.how_to_get), new C0246f(), k0.b((int) R.string.alert_dialog_ok), null, true);
            } else if (q.k().f8059c.f3717a != this.v) {
                h();
            } else {
                n0.a(k0.b((int) R.string.cant_give_gift_oneself));
            }
        } else if (q.k().f8059c.x <= this.s.f3645d * this.w) {
            a0.a(this.A, k0.b((int) R.string.coin_short), k0.b((int) R.string.buy_coin), new g(), k0.b((int) R.string.alert_dialog_ok), null, true);
        } else if (q.k().f8059c.f3717a != this.v) {
            h();
        } else {
            n0.a(k0.b((int) R.string.cant_give_gift_oneself));
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.r.c(new ArrayList());
    }

    private void g() {
        c();
        if (this.u != 0) {
            if (q.k().f8060d) {
                this.o.setText(com.duoduo.util.f.a("拥有" + q.k().f8059c.y + com.duoduo.util.g.FLOWER_IMG + q.k().f8059c.x + "<img src='ic_coin'/>"));
            } else {
                this.o.setText(R.string.ple_login);
            }
            a(false);
        }
    }

    private void h() {
        String k2 = d.e.b.c.k();
        d.e.b.c.a(k2, "give_gift", "{\"" + this.t + "\":" + this.u + ",\"GiftId\":" + this.s.f3642a + ",\"Cnt\":" + this.w + ",\"TUid\":" + this.v + ",\"Uid\":" + q.k().f8059c.f3717a + "}", new h());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWnd.java */
    /* loaded from: classes.dex */
    public class h implements com.duoduo.util.w0.o {
        h() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.a(k0.b((int) R.string.give_gift_err) + iOException.getMessage());
            if (f.this.z != null) {
                f.this.z.a(1);
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                l a2 = l.a(com.duoduo.util.s0.c.e(str));
                if (a2.f5079a == 200) {
                    q.k().f8059c.y = a2.f5081c;
                    q.k().f8059c.x = a2.f5082d;
                    if (f.this.z != null) {
                        f.this.z.a(0);
                    }
                    i.b.a.c.e().c(new x(d.e.b.f.h.UserInfoChanged, 1));
                    n0.a(k0.b((int) R.string.give_gift_suc));
                    return;
                }
                n0.a(String.format(k0.b((int) R.string.give_gift_err_tips), Integer.valueOf(a2.f5079a), a2.f5080b));
                if (f.this.z != null) {
                    f.this.z.a(a2.f5079a);
                }
            }
        }
    }

    private void b(View view) {
        a(view);
        this.o = (TextView) view.findViewById(R.id.tv_gift_coin_cnt);
        view.findViewById(R.id.btn_send_gift).setOnClickListener(this.B);
        view.findViewById(R.id.tv_coin_recharge).setOnClickListener(this.B);
        this.p = new View[5];
        View findViewById = view.findViewById(R.id.btn_gift_cnt_1);
        findViewById.setOnClickListener(this.B);
        this.p[0] = findViewById;
        View findViewById2 = view.findViewById(R.id.btn_gift_cnt_5);
        findViewById2.setOnClickListener(this.B);
        this.p[1] = findViewById2;
        View findViewById3 = view.findViewById(R.id.btn_gift_cnt_20);
        findViewById3.setOnClickListener(this.B);
        this.p[2] = findViewById3;
        View findViewById4 = view.findViewById(R.id.btn_gift_cnt_66);
        findViewById4.setOnClickListener(this.B);
        this.p[3] = findViewById4;
        View findViewById5 = view.findViewById(R.id.btn_gift_cnt_99);
        findViewById5.setOnClickListener(this.B);
        this.p[4] = findViewById5;
        a(0);
        this.q = (GridView) view.findViewById(R.id.lv_gift_list);
        this.q.setAdapter((ListAdapter) this.r);
        this.q.setOnItemClickListener(this);
        this.l = view.findViewById(R.id.state_loading);
        this.m = view.findViewById(R.id.state_loading_error);
        this.n = view.findViewById(R.id.state_no_content);
        view.findViewById(R.id.btn_reload).setOnClickListener(this.B);
        this.f8815k = view.findViewById(R.id.data_view);
    }

    public static f a(FragmentActivity fragmentActivity) {
        return new f(fragmentActivity);
    }

    public void a(View view, String str, int i2, int i3, k kVar) {
        this.u = i2;
        this.v = i3;
        this.t = str;
        this.z = kVar;
        showAtLocation(view, 81, 0, 0);
        d();
        g();
        setFocusable(true);
    }

    private void a(boolean z) {
        if (z || (!this.x && this.l != null)) {
            this.x = true;
            this.l.setVisibility(0);
            this.m.setVisibility(8);
            this.n.setVisibility(8);
            com.duoduo.util.w0.f c2 = d.e.b.c.c(0);
            if (c2 != null) {
                com.duoduo.util.w0.k.c().a(c2, (d.a<JSONObject>) new c(c2), true, true, (d.c<JSONObject>) new d(c2), (d.b) new e(c2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            this.f8815k.setVisibility(0);
            this.n.setVisibility(8);
            if (!m.b(jSONObject)) {
                try {
                    List<com.duoduo.data.model.i> a2 = com.duoduo.data.model.i.a(jSONObject);
                    if (a2 != null && a2.size() > 0) {
                        if (this.s == null) {
                            this.s = a2.get(0);
                        }
                        this.r.c(a2);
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
        this.x = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        for (View view : this.p) {
            view.setBackgroundResource(R.drawable.btn_gary_normal);
        }
        this.p[i2].setBackgroundResource(R.drawable.btn_gary_pressed);
    }
}
