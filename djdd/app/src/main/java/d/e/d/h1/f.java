package d.e.d.h1;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.d.n0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BaseSingleDataTabFragment.java */
/* loaded from: classes.dex */
public class f extends d.e.d.h1.c {
    private static final String Y0 = "selIndex";
    private static final String Z0 = "title";
    private static final String a1 = "items";
    private static final String b1 = "BaseSingleDataTabFragment";
    private ViewPager B0;
    private View C0;
    private TextView E0;
    protected ImageView F0;
    protected ImageView G0;
    private int H0;
    private Resources I0;
    private h J0;
    protected int K0;
    protected View L0;
    private View M0;
    private View N0;
    protected int O0;
    protected q Q0;
    protected Button R0;
    protected View S0;
    protected boolean T0;
    protected String w0;
    public boolean v0 = true;
    protected n0[] x0 = null;
    protected int y0 = 0;
    private List<d.e.d.h1.c> z0 = new ArrayList();
    private List<String> A0 = new ArrayList();
    private TextView[] D0 = new TextView[0];
    protected int P0 = 0;
    private boolean U0 = false;
    private boolean V0 = false;
    protected int W0 = 1;
    private View.OnClickListener X0 = new a();

    /* compiled from: BaseSingleDataTabFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_reload) {
                f.this.E0();
            } else if (id == R.id.iv_left_btn) {
                f.this.C0();
            } else if (id == R.id.iv_right_btn) {
                f.this.D0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseSingleDataTabFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8651a;

        b(com.duoduo.util.w0.f fVar) {
            this.f8651a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(f.b1, "缓存榜单获取成功：" + this.f8651a);
            f.this.b(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseSingleDataTabFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8653a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8653a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(f.b1, "网络榜单获取成功：" + this.f8653a);
            f.this.b(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseSingleDataTabFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8655a;

        d(com.duoduo.util.w0.f fVar) {
            this.f8655a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(f.b1, "榜单获取失败：" + this.f8655a);
            f fVar = f.this;
            if (!fVar.T0) {
                fVar.M0.setVisibility(8);
                f.this.N0.setVisibility(0);
                f.this.U0 = false;
                f.this.L0.setVisibility(8);
            }
        }
    }

    /* compiled from: BaseSingleDataTabFragment.java */
    /* loaded from: classes.dex */
    public class e implements ViewPager.i {
        public e() {
        }

        public void onPageScrollStateChanged(int i2) {
        }

        public void onPageScrolled(int i2, float f2, int i3) {
        }

        public void onPageSelected(int i2) {
            f.this.h(i2);
        }
    }

    /* compiled from: BaseSingleDataTabFragment.java */
    /* renamed from: d.e.d.h1.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0237f implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private int f8658a;

        public View$OnClickListenerC0237f(int i2) {
            this.f8658a = 0;
            this.f8658a = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.B0.setCurrentItem(this.f8658a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        if (!this.U0 && !this.V0) {
            this.U0 = true;
            this.M0.setVisibility(0);
            this.N0.setVisibility(8);
            com.duoduo.util.w0.f z0 = z0();
            k.c().a(z0, new b(z0), true, new c(z0), new d(z0));
        }
    }

    private void F0() {
        this.y0 = g().getInt(Y0, 0);
        this.w0 = g().getString("title");
        Object[] objArr = (Object[]) g().getSerializable(a1);
        n0[] n0VarArr = new n0[objArr.length];
        System.arraycopy(objArr, 0, n0VarArr, 0, objArr.length);
        a(n0VarArr);
    }

    private void e(View view) {
        this.M0 = view.findViewById(R.id.state_loading);
        this.N0 = view.findViewById(R.id.state_loading_error);
        ((Button) view.findViewById(R.id.btn_reload)).setOnClickListener(this.X0);
        this.L0 = view.findViewById(R.id.data_view);
        if (this.U0) {
            this.M0.setVisibility(0);
            this.L0.setVisibility(8);
        }
        E0();
    }

    private void f(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.titleTabsLayout);
        for (int i2 = 0; i2 < this.A0.size(); i2++) {
            this.D0[i2] = i(i2);
            this.D0[i2].setOnClickListener(new View$OnClickListenerC0237f(i2));
            linearLayout.addView(this.D0[i2]);
        }
    }

    private void g(View view) {
        this.B0 = view.findViewById(R.id.viewPager);
        this.B0.setAdapter(this.J0);
        this.B0.setCurrentItem(this.y0);
        this.B0.setOnPageChangeListener(new e());
        this.J0.notifyDataSetChanged();
    }

    private void h(View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        b().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.H0 = displayMetrics.widthPixels / (this.A0.size() == 0 ? 1 : this.A0.size());
        this.C0 = view.findViewById(R.id.iv_bottom_line);
        this.C0.setLayoutParams(new LinearLayout.LayoutParams(this.H0, 8, 1.0f));
    }

    private TextView i(int i2) {
        TextView textView = new TextView(b());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        if (i2 == this.y0) {
            textView.setTextColor(this.I0.getColor(R.color.tab_select_color));
        } else {
            textView.setTextColor(this.I0.getColor(R.color.tab_normal_color));
        }
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        textView.setText(this.A0.get(i2));
        return textView;
    }

    protected void A0() {
    }

    protected void B0() {
    }

    protected void C0() {
    }

    protected void D0() {
    }

    protected void a(JSONObject jSONObject) {
    }

    public void f0() {
        f.super.f0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
    }

    protected com.duoduo.util.w0.f z0() {
        return null;
    }

    public static f b(String str, n0[] n0VarArr, int i2) {
        f fVar = new f();
        fVar.m(a(str, n0VarArr, i2));
        return fVar;
    }

    private void d(View view) {
        this.E0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        this.E0.setText(this.w0);
        this.F0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        this.F0.setOnClickListener(this.X0);
        A0();
        this.G0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.G0.setOnClickListener(this.X0);
        B0();
    }

    public final void c(Bundle bundle) {
        f.super.c(bundle);
        if (this.v0) {
            a(this.x0);
        } else {
            F0();
        }
        this.J0 = new h(this, this.z0, this.A0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.L0.setVisibility(0);
            this.J0.notifyDataSetChanged();
            this.V0 = true;
        } else {
            this.M0.setVisibility(8);
            this.N0.setVisibility(0);
        }
        this.U0 = false;
    }

    public static f a(String str, n0[] n0VarArr) {
        return b(str, n0VarArr, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static Bundle a(String str, n0[] n0VarArr, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(Y0, i2);
        bundle.putString("title", str);
        bundle.putSerializable(a1, n0VarArr);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i2) {
        int i3 = this.H0;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.y0 * i3, i3 * i2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        this.D0[this.y0].setTextColor(this.I0.getColor(R.color.tab_normal_color));
        this.D0[i2].setTextColor(this.I0.getColor(R.color.tab_select_color));
        this.y0 = i2;
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(200L);
        this.C0.startAnimation(translateAnimation);
    }

    private void a(n0[] n0VarArr) {
        if (n0VarArr != null) {
            for (n0 n0Var : n0VarArr) {
                this.A0.add(n0Var.f8969a);
                this.z0.add(q.a(n0Var.f8970b));
            }
            this.D0 = new TextView[this.A0.size()];
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_singledata_templete, viewGroup, false);
        this.I0 = x();
        d(inflate);
        h(inflate);
        f(inflate);
        g(inflate);
        h(this.y0);
        e(inflate);
        this.h0 = true;
        return inflate;
    }

    public void a(int i2, int i3, Intent intent) {
        f.super.a(i2, i3, intent);
        List<d.e.d.h1.c> list = this.z0;
        if (list != null) {
            for (Fragment fragment : list) {
                if (fragment.G()) {
                    fragment.a(i2, i3, intent);
                }
            }
        }
    }
}
