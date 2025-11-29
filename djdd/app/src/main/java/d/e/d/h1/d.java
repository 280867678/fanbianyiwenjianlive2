package d.e.d.h1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.ui.widgets.ScaleTransitionPagerTitleView;
import com.duoduo.ui.widgets.SkinCompatMagicIndicator;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.d0;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.shoujiduoduo.dj.R;
import d.e.b.g.f;
import d.e.b.g.q;
import d.e.d.k0;
import d.e.d.n0;
import d.e.d.o;
import d.e.d.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* compiled from: BaseMagicTabFragment.java */
/* loaded from: classes.dex */
public class d extends d.e.d.h1.c {
    private static final int P0 = 1;
    private static final String Q0 = "selIndex";
    private static final String R0 = "title";
    private static final String S0 = "items";
    protected ViewPager C0;
    private TextView E0;
    protected ImageView F0;
    protected ImageView G0;
    private Resources H0;
    private h I0;
    private SkinCompatMagicIndicator J0;
    protected net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a K0;
    protected boolean M0;
    protected String y0;
    public boolean v0 = true;
    public boolean w0 = false;
    public boolean x0 = true;
    protected List<n0> z0 = null;
    private List<d.e.d.h1.c> A0 = new ArrayList();
    private List<String> B0 = new ArrayList();
    private TextView[] D0 = new TextView[0];
    protected boolean L0 = true;
    protected int N0 = 10;
    private View.OnClickListener O0 = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseMagicTabFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            dVar.C0.setCurrentItem(dVar.e0);
            d.this.I0.a(3, d.this.A0.size() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseMagicTabFragment.java */
    /* loaded from: classes.dex */
    public class b extends net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a {

        /* compiled from: BaseMagicTabFragment.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8643a;

            a(int i2) {
                this.f8643a = i2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.this.C0.setCurrentItem(this.f8643a);
            }
        }

        b() {
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public int a() {
            if (d.this.B0 == null) {
                return 0;
            }
            return d.this.B0.size();
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c a(Context context) {
            return null;
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d a(Context context, int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context, d.this.N0);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                if (d.this.z0.get(i2).f8970b.f3679c == q.c.CatSQ) {
                    scaleTransitionPagerTitleView.setNormalColor(d.this.H0.getColor(R.color.sq_table_color_classic));
                } else {
                    scaleTransitionPagerTitleView.setNormalColor(d.this.H0.getColor(R.color.swipe_tab_normal_color_classic));
                }
                scaleTransitionPagerTitleView.setSelectedColor(d.this.H0.getColor(R.color.swipe_tab_sel_color_classic));
            } else {
                if (d.this.z0.get(i2).f8970b.f3679c == q.c.CatSQ) {
                    scaleTransitionPagerTitleView.setNormalColor(d.this.H0.getColor(R.color.sq_table_color));
                } else {
                    scaleTransitionPagerTitleView.setNormalColor(d.this.H0.getColor(R.color.swipe_tab_normal_color));
                }
                scaleTransitionPagerTitleView.setSelectedColor(d.this.H0.getColor(R.color.swipe_tab_sel_color));
            }
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setMinScale(0.7f);
            scaleTransitionPagerTitleView.setText((CharSequence) d.this.B0.get(i2));
            scaleTransitionPagerTitleView.setOnClickListener(new a(i2));
            return scaleTransitionPagerTitleView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseMagicTabFragment.java */
    /* renamed from: d.e.d.h1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0236d implements q.g {
        C0236d() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (f.b().a("UserUpload", "UploadEnable", 1) == 0) {
                com.duoduo.util.n0.a("上传功能正在维护中，敬请期待");
                return;
            }
            int a2 = f.b().a("UserUpload", "RequirePhoneVerify", 1);
            if (d.e.b.g.q.k().f8059c.I == 1 || a2 == 0) {
                int a3 = f.b().a("UserUpload", "SongUploadEnable", 1);
                int a4 = f.b().a("UserUpload", "VideoUploadEnable", 1);
                if (a3 == 1 && a4 == 1) {
                    o0.a(d.this.b()).d();
                } else if (a4 == 1) {
                    o.C(d.this.b());
                } else {
                    o.c(d.this.b());
                }
            } else {
                d.this.G0();
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseMagicTabFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.e {
        e() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.B(d.this.b());
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    private void F0() {
        this.e0 = g().getInt(Q0, 0);
        this.y0 = g().getString("title");
        b((ArrayList) g().getSerializable(S0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.d("您还没有验证电话号码,验证后可上传歌曲和视频。");
        dVar.e("去验证");
        dVar.a(new e());
        dVar.a(h(), "Certification");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new C0236d());
    }

    private void g(View view) {
        this.J0 = (SkinCompatMagicIndicator) view.findViewById(R.id.magic_indicator);
        if (!this.L0) {
            this.J0.setPadding(0, 0, 0, 0);
        }
        CommonNavigator commonNavigator = new CommonNavigator(b());
        commonNavigator.setAdjustMode(this.M0);
        this.K0 = new b();
        commonNavigator.setAdapter(this.K0);
        this.J0.setNavigator(commonNavigator);
        this.J0.b(this.e0);
    }

    private void h(View view) {
        this.C0 = view.findViewById(R.id.viewPager);
        this.C0.setOffscreenPageLimit(1);
        this.C0.setAdapter(this.I0);
        this.C0.setCurrentItem(this.e0);
        this.I0.notifyDataSetChanged();
    }

    protected void A0() {
    }

    protected void B0() {
    }

    protected void C0() {
        this.I0.notifyDataSetChanged();
    }

    protected void D0() {
    }

    protected void E0() {
    }

    protected void e(View view) {
    }

    protected int z0() {
        return R.layout.fragment_magictab_templete;
    }

    /* compiled from: BaseMagicTabFragment.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btn_qd /* 2131296438 */:
                    HashMap hashMap = new HashMap();
                    hashMap.put("存储空间", "上传功能需要存储权限来读取本地歌曲、视频、图片");
                    hashMap.put("电话", "上传功能需要校验常用设备IMEI号，防止账号被盗");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(com.yanzhenjie.permission.n.e.WRITE_EXTERNAL_STORAGE);
                    arrayList.add(com.yanzhenjie.permission.n.e.READ_EXTERNAL_STORAGE);
                    if (Build.VERSION.SDK_INT < 29) {
                        arrayList.add(com.yanzhenjie.permission.n.e.READ_PHONE_STATE);
                    }
                    d0.a(d.this.b(), true, new a(), hashMap, (String[]) arrayList.toArray(new String[arrayList.size()]));
                    return;
                case R.id.btn_skin /* 2131296447 */:
                    k0.a(d.this.b()).b(d.this.b().a());
                    return;
                case R.id.ev_search_query /* 2131296585 */:
                    o.r(d.this.b());
                    return;
                case R.id.iv_left_btn /* 2131296716 */:
                    d.this.D0();
                    return;
                case R.id.iv_right_btn /* 2131296731 */:
                    d.this.E0();
                    return;
                default:
                    return;
            }
        }

        /* compiled from: BaseMagicTabFragment.java */
        /* loaded from: classes.dex */
        class a implements d0.g {
            a() {
            }

            @Override // com.duoduo.util.d0.g
            public void a(List<String> list, boolean z) {
                d.this.H0();
                if (z) {
                    i.b.a.c.e().c(new d.e.b.f.o(list));
                    d0.d(list);
                }
            }

            @Override // com.duoduo.util.d0.g
            public void a(List<String> list) {
                d0.c(list);
            }
        }
    }

    protected static Bundle a(String str, ArrayList<n0> arrayList, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(Q0, i2);
        bundle.putString("title", str);
        bundle.putSerializable(S0, arrayList);
        return bundle;
    }

    private void b(List<n0> list) {
        if (list != null) {
            for (n0 n0Var : list) {
                this.B0.add(n0Var.f8969a);
                d.e.d.h1.c a2 = com.duoduo.data.model.q.a(n0Var.f8970b);
                a2.f0 = this.y0;
                this.A0.add(a2);
            }
            this.D0 = new TextView[this.B0.size()];
        }
    }

    private void f(View view) {
        View findViewById;
        if (!this.L0 && (findViewById = view.findViewById(R.id.iv_edit_item)) != null) {
            findViewById.setVisibility(8);
        }
    }

    public void c(Bundle bundle) {
        d.super.c(bundle);
        if (this.x0) {
            b(this.z0);
        } else {
            F0();
        }
        this.I0 = new h(this, this.A0, this.B0);
    }

    protected void d(View view) {
        View findViewById = view.findViewById(R.id.layout_title);
        if (this.v0) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
        View findViewById2 = view.findViewById(R.id.layout_search);
        if (this.w0) {
            findViewById2.setVisibility(0);
        } else {
            findViewById2.setVisibility(8);
        }
        view.findViewById(R.id.ev_search_query).setOnClickListener(this.O0);
        view.findViewById(R.id.btn_skin).setOnClickListener(this.O0);
        view.findViewById(R.id.btn_qd).setOnClickListener(this.O0);
        this.E0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        TextView textView = this.E0;
        if (textView != null) {
            textView.setText(this.y0);
        }
        this.F0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        ImageView imageView = this.F0;
        if (imageView != null) {
            imageView.setOnClickListener(this.O0);
            A0();
        }
        this.G0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        ImageView imageView2 = this.G0;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.O0);
            B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(List<n0> list) {
        if (b() != null) {
            if (Build.VERSION.SDK_INT < 17 || !b().isDestroyed()) {
                this.A0.clear();
                this.B0.clear();
                this.z0 = list;
                b(list);
                this.I0.notifyDataSetChanged();
                this.K0.b();
                this.C0.post(new a());
            }
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        this.H0 = x();
        d(inflate);
        f(inflate);
        g(inflate);
        h(inflate);
        net.lucode.hackware.magicindicator.f.a(this.J0, this.C0);
        e(inflate);
        s.a(inflate);
        return inflate;
    }

    protected void a(int i2, String str) {
        if (str != null && i2 >= 0 && i2 < this.B0.size()) {
            this.B0.set(i2, str);
            this.D0[i2].setText(str);
            this.z0.get(i2).f8969a = str;
        }
    }

    public void a(int i2, int i3, Intent intent) {
        d.super.a(i2, i3, intent);
        List<d.e.d.h1.c> list = this.A0;
        if (list != null) {
            for (Fragment fragment : list) {
                if (fragment.G()) {
                    fragment.a(i2, i3, intent);
                }
            }
        }
    }
}
