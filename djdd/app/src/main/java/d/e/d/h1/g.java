package d.e.d.h1;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.d0;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.b.g.f;
import d.e.b.g.q;
import d.e.d.k0;
import d.e.d.n0;
import d.e.d.o;
import d.e.d.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: BaseSwipeTabFragment.java */
/* loaded from: classes.dex */
public class g extends d.e.d.h1.c {
    private static final int N0 = 1;
    private static final int O0 = 90;
    private static final String P0 = "selIndex";
    private static final String Q0 = "title";
    private static final String R0 = "items";
    private ViewPager D0;
    private View E0;
    private TextView G0;
    protected ImageView H0;
    protected ImageView I0;
    private int J0;
    private Resources K0;
    private h L0;
    protected String y0;
    public boolean v0 = true;
    public boolean w0 = false;
    public boolean x0 = true;
    protected n0[] z0 = null;
    public boolean A0 = false;
    private List<d.e.d.h1.c> B0 = new ArrayList();
    private List<String> C0 = new ArrayList();
    private TextView[] F0 = new TextView[0];
    private View.OnClickListener M0 = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseSwipeTabFragment.java */
    /* loaded from: classes.dex */
    public class b implements q.g {
        b() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (f.b().a("UserUpload", "UploadEnable", 1) == 0) {
                com.duoduo.util.n0.a("上传功能正在维护中，敬请期待");
                return;
            }
            int a2 = f.b().a("UserUpload", "RequirePhoneVerify", 1);
            if (q.k().f8059c.I == 1 || a2 == 0) {
                int a3 = f.b().a("UserUpload", "SongUploadEnable", 1);
                int a4 = f.b().a("UserUpload", "VideoUploadEnable", 1);
                if (a3 == 1 && a4 == 1) {
                    o0.a(g.this.b()).d();
                } else if (a4 == 1) {
                    o.C(g.this.b());
                } else {
                    o.c(g.this.b());
                }
            } else {
                g.this.G0();
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseSwipeTabFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.e {
        c() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.B(g.this.b());
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* compiled from: BaseSwipeTabFragment.java */
    /* loaded from: classes.dex */
    public class d implements ViewPager.i {
        public d() {
        }

        public void onPageScrollStateChanged(int i2) {
        }

        public void onPageScrolled(int i2, float f2, int i3) {
        }

        public void onPageSelected(int i2) {
            g.this.i(i2);
            if (g.this.B0.size() > i2) {
                ((d.e.d.h1.c) g.this.B0.get(i2)).y0();
            }
        }
    }

    /* compiled from: BaseSwipeTabFragment.java */
    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private int f8665a;

        public e(int i2) {
            this.f8665a = 0;
            this.f8665a = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.D0.setCurrentItem(this.f8665a);
        }
    }

    private void F0() {
        this.e0 = g().getInt(P0, 0);
        this.y0 = g().getString("title");
        Object[] objArr = (Object[]) g().getSerializable(R0);
        n0[] n0VarArr = new n0[objArr.length];
        System.arraycopy(objArr, 0, n0VarArr, 0, objArr.length);
        a(n0VarArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.d("您还没有验证电话号码,验证后可上传歌曲和视频。");
        dVar.e("去验证");
        dVar.a(new c());
        dVar.a(h(), "Certification");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        q.k().a((Activity) b(), (q.g) new b());
    }

    private void e(View view) {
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
        view.findViewById(R.id.ev_search_query).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_skin).setOnClickListener(this.M0);
        view.findViewById(R.id.btn_qd).setOnClickListener(this.M0);
        this.G0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        TextView textView = this.G0;
        if (textView != null) {
            textView.setText(this.y0);
        }
        this.H0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        ImageView imageView = this.H0;
        if (imageView != null) {
            imageView.setOnClickListener(this.M0);
            A0();
        }
        this.I0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.M0);
            B0();
        }
    }

    private void f(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.titleTabsLayout);
        for (int i2 = 0; i2 < this.C0.size(); i2++) {
            this.F0[i2] = j(i2);
            this.F0[i2].setOnClickListener(new e(i2));
            linearLayout.addView(this.F0[i2]);
        }
    }

    private void g(View view) {
        this.D0 = view.findViewById(R.id.viewPager);
        this.D0.setOffscreenPageLimit(1);
        this.D0.setAdapter(this.L0);
        this.D0.setCurrentItem(this.e0);
        this.D0.setOnPageChangeListener(new d());
        this.L0.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context, com.duoduo.dj.App] */
    public void i(int i2) {
        TextView[] textViewArr = this.F0;
        int length = textViewArr.length;
        int i3 = this.e0;
        if (length > i3 && textViewArr.length > i2) {
            int i4 = this.J0;
            TranslateAnimation translateAnimation = new TranslateAnimation((i3 * i4) + ((i4 - 90) / 2), (i4 * i2) + ((i4 - 90) / 2), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            if (Build.VERSION.SDK_INT < 23) {
                this.F0[this.e0].setTextColor(android.support.v4.content.c.a(i(), (int) R.color.swipe_tab_normal_color));
                this.F0[i2].setTextColor(android.support.v4.content.c.a(i(), (int) R.color.app_active_color));
            } else {
                this.F0[this.e0].setTextAppearance(App.d(), R.style.TopIndicatorNormalText);
                this.F0[i2].setTextAppearance(App.d(), R.style.TopIndicatorSelText);
            }
            this.e0 = i2;
            translateAnimation.setFillAfter(true);
            translateAnimation.setDuration(200L);
            this.E0.startAnimation(translateAnimation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, com.duoduo.dj.App] */
    private TextView j(int i2) {
        TextView textView = (TextView) b().getLayoutInflater().inflate(R.layout.sub_layout_textview, (ViewGroup) null);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        if (i2 == this.e0) {
            if (Build.VERSION.SDK_INT < 23) {
                textView.setTextColor(this.K0.getColor(R.color.app_active_color));
            } else {
                textView.setTextAppearance(App.d(), R.style.TopIndicatorSelText);
            }
        } else if (Build.VERSION.SDK_INT < 23) {
            textView.setTextColor(this.K0.getColor(R.color.swipe_tab_normal_color));
        } else {
            textView.setTextAppearance(App.d(), R.style.TopIndicatorNormalText);
        }
        textView.setTextSize(0, x().getDimension(R.dimen.item_title_fontsize));
        textView.setGravity(17);
        textView.setText(this.C0.get(i2));
        return textView;
    }

    protected void A0() {
    }

    protected void B0() {
    }

    protected void C0() {
        this.L0.notifyDataSetChanged();
    }

    protected void D0() {
    }

    protected void E0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(View view) {
    }

    protected void h(int i2) {
        if (i2 >= 0 && i2 < this.B0.size()) {
            this.B0.get(i2).g(0);
        }
    }

    protected int z0() {
        return R.layout.fragment_swipetab_templete;
    }

    /* compiled from: BaseSwipeTabFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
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
                    d0.a(g.this.b(), true, new C0238a(), hashMap, (String[]) arrayList.toArray(new String[arrayList.size()]));
                    return;
                case R.id.btn_skin /* 2131296447 */:
                    k0.a(g.this.b()).b(g.this.b().a());
                    return;
                case R.id.ev_search_query /* 2131296585 */:
                    o.r(g.this.b());
                    return;
                case R.id.iv_left_btn /* 2131296716 */:
                    g.this.D0();
                    return;
                case R.id.iv_right_btn /* 2131296731 */:
                    g.this.E0();
                    return;
                default:
                    return;
            }
        }

        /* compiled from: BaseSwipeTabFragment.java */
        /* renamed from: d.e.d.h1.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0238a implements d0.g {
            C0238a() {
            }

            @Override // com.duoduo.util.d0.g
            public void a(List<String> list, boolean z) {
                g.this.H0();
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

    public void c(Bundle bundle) {
        g.super.c(bundle);
        if (this.x0) {
            a(this.z0);
        } else {
            F0();
        }
        this.L0 = new h(this, this.B0, this.C0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle a(String str, n0[] n0VarArr, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(P0, i2);
        bundle.putString("title", str);
        bundle.putSerializable(R0, n0VarArr);
        return bundle;
    }

    private void h(View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        b().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.J0 = displayMetrics.widthPixels / (this.C0.size() == 0 ? 1 : this.C0.size());
        this.E0 = view.findViewById(R.id.iv_bottom_line);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.E0.getLayoutParams();
        layoutParams.width = 90;
        this.E0.setLayoutParams(layoutParams);
    }

    private void a(n0[] n0VarArr) {
        if (n0VarArr != null) {
            for (n0 n0Var : n0VarArr) {
                this.C0.add(n0Var.f8969a);
                d.e.d.h1.c a2 = com.duoduo.data.model.q.a(n0Var.f8970b);
                a2.f0 = this.y0;
                this.B0.add(a2);
            }
            this.F0 = new TextView[this.C0.size()];
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        this.K0 = x();
        e(inflate);
        h(inflate);
        f(inflate);
        g(inflate);
        i(this.e0);
        d(inflate);
        s.a(inflate);
        return inflate;
    }

    protected void a(int i2, String str) {
        if (str != null && i2 >= 0 && i2 < this.C0.size()) {
            this.C0.set(i2, str);
            this.F0[i2].setText(str);
            this.z0[i2].f8969a = str;
        }
    }

    public void a(int i2, int i3, Intent intent) {
        g.super.a(i2, i3, intent);
        List<d.e.d.h1.c> list = this.B0;
        if (list != null) {
            for (Fragment fragment : list) {
                if (fragment.G()) {
                    fragment.a(i2, i3, intent);
                }
            }
        }
    }
}
