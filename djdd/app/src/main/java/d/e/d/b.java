package d.e.d;

import a.b.a.h0;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.j;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.l0;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AlbumDetailFragment.java */
/* loaded from: classes.dex */
public class b extends n implements View.OnClickListener {
    h c1;
    ImageView d1;
    TextView e1;
    TextView f1;
    TextView g1;
    TextView h1;
    TextView i1;
    TextView j1;
    TextView k1;
    com.duoduo.data.model.a l1;
    ImageView m1;
    String n1;
    boolean o1;

    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* compiled from: AlbumDetailFragment.java */
        /* renamed from: d.e.d.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0211a implements q.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ r f8262a;

            C0211a(r rVar) {
                this.f8262a = rVar;
            }

            @Override // d.e.b.g.q.g
            public void a() {
                d.e.d.u0.c.a(this.f8262a, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) b.this).H0.f3678b, "" + ((m) b.this).H0.f3679c);
                b.this.c1.d();
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r item = b.this.c1.getItem(((Integer) view.getTag(R.id.tag)).intValue());
            switch (view.getId()) {
                case R.id.list_action_cailing /* 2131296818 */:
                    d.e.d.u0.c.a((Activity) b.this.b(), item, b.this.h());
                    return;
                case R.id.list_action_comment /* 2131296819 */:
                    d.e.d.u0.c.a(b.this.b(), item);
                    return;
                case R.id.list_action_download /* 2131296821 */:
                    d.e.d.u0.c.a(b.this.b(), item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) b.this).H0.f3678b, "" + ((m) b.this).H0.f3679c);
                    return;
                case R.id.list_action_favorite /* 2131296822 */:
                    q.k().a((Activity) b.this.b(), (q.g) new C0211a(item));
                    return;
                case R.id.list_action_ring /* 2131296824 */:
                    d.e.d.u0.c.b(b.this.b(), item);
                    return;
                case R.id.list_action_share /* 2131296825 */:
                    FragmentActivity b2 = b.this.b();
                    d.e.d.u0.c.a((Activity) b2, item, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) b.this).H0.f3678b, "" + ((m) b.this).H0.f3679c);
                    return;
                case R.id.list_song_option /* 2131296867 */:
                    if (view.getTag(R.id.tag) != null) {
                        view.showContextMenu();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: AlbumDetailFragment.java */
    /* renamed from: d.e.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0212b implements AdapterView.OnItemClickListener {
        C0212b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            int i3;
            r item;
            if (i2 >= 1 && i2 < b.this.c1.getCount() + 1 && (item = b.this.c1.getItem((i3 = i2 - 1))) != null && item.D != 2) {
                FragmentActivity b2 = b.this.b();
                d.e.d.u0.c.a((Activity) b2, ((m) b.this).H0.c(), b.this.c1.g(), b.this.c1.c(i3), b.this.f0, "" + ((m) b.this).H0.f3678b, "" + ((m) b.this).H0.f3679c);
                b.this.c1.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.e {
        d() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            b.this.M0();
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.e {
        e() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.a(b.this.b(), "Album", 1, 0);
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    public class f implements o {
        f() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.a("购买专辑错误，错误信息:" + iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                l a2 = l.a(com.duoduo.util.s0.c.e(str));
                if (a2.f5079a == 200) {
                    q.k().f8059c.y = a2.f5081c;
                    q.k().f8059c.x = a2.f5082d;
                    n0.a("购买成功");
                    return;
                }
                n0.a("购买失败" + a2.f5080b);
            }
        }
    }

    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8269a = new int[j.values().length];

        static {
            try {
                f8269a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8269a[j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    private class h extends l0 {
        public h(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // d.e.d.l0
        protected void a(int i2, l0.m mVar, r rVar) {
            super.a(i2, mVar, rVar);
            ImageView imageView = mVar.p;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = mVar.f8942g;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = mVar.f8943h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = mVar.n;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            mVar.f8939d.setVisibility(8);
            mVar.r.setImageResource(R.drawable.ic_quality_hifi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        String k2 = d.e.b.c.k();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", q.k().c());
            jSONObject.put("ItemId", this.l1.f3588a);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        d.e.b.c.a(k2, "buy_album", jSONObject.toString(), new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("购买专辑");
        dVar.d("您确定购买" + this.l1.f3589b + "吗？购买之后方可下载");
        dVar.a(new d());
        dVar.a(h(), "buyAlbum");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.d("您目前的金币数不足，是否去充值金币？");
        dVar.a(new e());
        dVar.a(h(), "coin");
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        return d.e.b.c.b(this.H0.f3681e, 0);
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

    public void g0() {
        b.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        b.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.layout_album_intro /* 2131296765 */:
            case R.id.tv_album_detail_content /* 2131297357 */:
                if (this.o1) {
                    this.i1.setText(this.n1);
                    this.m1.setImageResource(R.drawable.ic_arrows_right);
                    this.o1 = false;
                    return;
                }
                this.i1.setText(this.l1.f3596i);
                this.m1.setImageResource(R.drawable.ic_arrows_up);
                this.o1 = true;
                return;
            case R.id.tv_buy /* 2131297365 */:
                q.k().a((Activity) b(), (q.g) new c());
                return;
            case R.id.tv_buy_tips /* 2131297368 */:
                o.a(b(), "", "http://www.djduoduo.com/content/hifi.html");
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        com.duoduo.data.model.q qVar = this.H0;
        if (qVar != null) {
            String c2 = qVar.c();
            String j2 = com.duoduo.media.e.x().j();
            if (c2 == null || j2 == null || c2.equalsIgnoreCase(j2)) {
                int i2 = g.f8269a[fVar.f7831b.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    this.c1.d();
                }
            }
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_album_detail;
    }

    public static b a(com.duoduo.data.model.q qVar) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        bVar.m(bundle);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<com.duoduo.data.model.a> b2;
        super.b(i2, jSONObject);
        if (!m.b(jSONObject) && (b2 = com.duoduo.data.model.a.b(jSONObject)) != null && b2.size() > 0) {
            this.l1 = b2.get(0);
            com.duoduo.util.u0.b.a(this.l1.a(), this.d1);
            this.j1.setText(com.duoduo.util.f.a(this.l1.f3598k + "<img src='ic_coin'/> (会员价:" + this.l1.l + "<img src='ic_coin'/>)"));
            this.e1.setText(this.l1.f3590c);
            if (this.l1.f3596i.length() > 46) {
                this.n1 = this.l1.f3596i.substring(0, 46) + "...";
            } else {
                this.n1 = this.l1.f3596i;
            }
            this.i1.setText(this.n1);
            if (this.l1.f3592e == 200) {
                this.k1.setText("已购买");
            } else {
                this.k1.setText("立即购买");
            }
            List<r> list = this.l1.f3595h;
            if (list != null) {
                this.z0 = true;
                this.c1.c(list);
                return;
            }
            J0();
        }
    }

    public void c(@h0 Bundle bundle) {
        b.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (com.duoduo.data.model.q) g2.getSerializable("request");
            this.f0 = this.H0.f3682f;
        }
        this.I0 = true;
        this.c1 = new h(b());
        this.c1.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        View inflate = LayoutInflater.from(b()).inflate(R.layout.layout_album_detail_header, (ViewGroup) null);
        this.d1 = (ImageView) inflate.findViewById(R.id.iv_cover);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_album_artist);
        this.f1 = (TextView) inflate.findViewById(R.id.tv_collect);
        this.g1 = (TextView) inflate.findViewById(R.id.tv_comment);
        this.j1 = (TextView) inflate.findViewById(R.id.tv_buy_price);
        this.m1 = (ImageView) inflate.findViewById(R.id.iv_unfold);
        this.h1 = (TextView) inflate.findViewById(R.id.tv_album_detail_title);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_album_detail_content);
        this.k1 = (TextView) inflate.findViewById(R.id.tv_buy);
        this.k1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        inflate.findViewById(R.id.tv_buy_tips).setOnClickListener(this);
        inflate.findViewById(R.id.layout_album_intro).setOnClickListener(this);
        ((ListView) this.S0).addHeaderView(inflate);
        this.S0.setAdapter((ListAdapter) this.c1);
        this.S0.setOnItemClickListener(new C0212b());
        RootActivity.a(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public com.duoduo.util.w0.f j(int i2) {
        return d.e.b.c.b(this.H0.f3681e, i2);
    }

    /* compiled from: AlbumDetailFragment.java */
    /* loaded from: classes.dex */
    class c implements q.g {
        c() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (b.this.l1.f3592e != 200) {
                if (q.k().f()) {
                    b.this.k1.setVisibility(8);
                    return;
                }
                int i2 = b.this.l1.f3598k;
                if (q.k().i()) {
                    i2 = b.this.l1.l;
                }
                if (q.k().f8059c.x < i2) {
                    b.this.O0();
                } else {
                    b.this.N0();
                }
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.a("登录失败:" + str);
        }
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.a> b2 = com.duoduo.data.model.a.b(jSONObject);
        List<r> list = (b2 == null || b2.size() <= 0) ? null : b2.get(0).f3595h;
        if (list != null) {
            this.z0 = true;
            this.c1.a(list);
        }
    }
}
