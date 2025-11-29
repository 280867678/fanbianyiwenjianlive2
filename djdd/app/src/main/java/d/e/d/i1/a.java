package d.e.d.i1;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.i;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.h;
import d.e.b.f.n;
import d.e.b.g.f;
import d.e.b.g.m;
import d.e.d.h1.m;
import d.e.d.o;
import i.b.a.j;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BuyVipFragment.java */
/* loaded from: classes.dex */
public class a extends m implements View.OnClickListener, AdapterView.OnItemClickListener {
    private GridView U0;
    private e V0;
    private i W0;
    private m.k X0;
    private TextView Y0;
    private TextView Z0;
    private RadioButton a1;
    private RadioButton b1;
    private RadioButton c1;
    private RoundImageView d1;
    private ImageView e1;
    private TextView f1;
    private View g1;
    private View h1;
    private TextView i1;
    private View j1;
    private TextView k1;
    private int l1;
    private String S0 = "Unknown";
    private int T0 = 0;
    private boolean m1 = false;
    private boolean n1 = false;

    /* compiled from: BuyVipFragment.java */
    /* renamed from: d.e.d.i1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0240a implements CompoundButton.OnCheckedChangeListener {
        C0240a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z && a.this.W0 != null) {
                a.this.X0 = m.k.Weixin;
                a.this.f1.setText(k0.b((int) R.string.vip_summary) + String.format("%.2f", Float.valueOf(a.this.W0.f3645d / 100.0f)));
                ((d.e.d.h1.m) a.this).v0.setVisibility(0);
                a.this.h1.setVisibility(8);
            }
        }
    }

    /* compiled from: BuyVipFragment.java */
    /* loaded from: classes.dex */
    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z && a.this.W0 != null) {
                a.this.X0 = m.k.Ali;
                a.this.f1.setText(k0.b((int) R.string.vip_summary) + String.format("%.2f", Float.valueOf(a.this.W0.f3645d / 100.0f)));
                ((d.e.d.h1.m) a.this).v0.setVisibility(0);
                a.this.h1.setVisibility(8);
            }
        }
    }

    /* compiled from: BuyVipFragment.java */
    /* loaded from: classes.dex */
    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                a.this.X0 = m.k.DianXin;
                a.this.f1.setText(R.string.vip_summary_10);
                ((d.e.d.h1.m) a.this).v0.setVisibility(8);
                a.this.h1.setVisibility(0);
                o0.d("CTCC", "电信包月");
            }
        }
    }

    /* compiled from: BuyVipFragment.java */
    /* loaded from: classes.dex */
    class d extends c.d {
        d() {
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            o.b(a.this.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BuyVipFragment.java */
    /* loaded from: classes.dex */
    public static class e extends d.e.d.h1.b<i> {

        /* renamed from: e  reason: collision with root package name */
        private int f8746e;

        /* renamed from: f  reason: collision with root package name */
        private int f8747f;

        /* synthetic */ e(FragmentActivity fragmentActivity, C0240a aVar) {
            this(fragmentActivity);
        }

        void c(int i2) {
            this.f8746e = i2;
            d();
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View inflate = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_goods, viewGroup, false);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_name);
            TextView textView2 = (TextView) inflate.findViewById(R.id.tv_price);
            TextView textView3 = (TextView) inflate.findViewById(R.id.tv_ori_price);
            TextView textView4 = (TextView) inflate.findViewById(R.id.tv_in_stock);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_svip);
            i item = getItem(i2);
            if (this.f8747f == 1) {
                textView.setText(item.f3651j);
                textView4.setVisibility(8);
            } else {
                textView.setText(String.format(k0.b((int) R.string.vip_title), item.f3651j));
                if (!k0.e(item.m)) {
                    textView4.setText(item.m);
                } else if (item.f3648g < 100) {
                    textView4.setText(String.format(k0.b((int) R.string.vip_surplus_num), Integer.valueOf(item.f3648g)));
                } else if (item.f3647f < 1800) {
                    textView4.setText(((item.f3645d / 100) / (item.f3647f / 30)) + k0.b((int) R.string.vip_month_price));
                } else {
                    textView4.setText(R.string.vip_plenty_of);
                }
                if (item.f3649h == 5) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(4);
                }
            }
            textView2.setText((item.f3645d / 100) + k0.b((int) R.string.vip_price));
            SpannableString spannableString = new SpannableString("￥" + (item.f3644c / 100));
            spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 0);
            textView3.setText(spannableString);
            if (i2 == this.f8746e) {
                inflate.setBackgroundResource(R.drawable.goods_item_pressed_bg);
            } else {
                inflate.setBackgroundResource(R.drawable.goods_item_bg);
            }
            return inflate;
        }

        private e(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }
    }

    public a() {
        this.f0 = k0.b((int) R.string.ui_buy_vip);
        this.I0 = true;
    }

    private void I0() {
        i iVar = this.W0;
        if (iVar != null) {
            if (iVar.f3648g > 0) {
                if (this.X0 != m.k.DianXin) {
                    n0.a(k0.b((int) R.string.vip_creating_order));
                }
                a(this.X0, this.W0.f3642a, !k0.e(this.W0.f3652k) && "Contract".equals(this.W0.f3652k));
                return;
            }
            n0.a(k0.b((int) R.string.vip_sell_out));
        }
    }

    private void J0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            this.f0 = this.H0.f3682f;
        }
    }

    private void K0() {
        v vVar = d.e.b.g.q.k().f8059c;
        this.Y0.setText(vVar.f3720d);
        if (vVar.j()) {
            TextView textView = this.Z0;
            textView.setText(k0.b((int) R.string.vip_indate) + vVar.w);
        } else {
            this.Z0.setText(R.string.vip_no_buy);
        }
        if (!k0.e(vVar.b())) {
            com.duoduo.util.u0.b.c(vVar.b(), this.d1, R.drawable.ic_user);
        } else {
            this.d1.setImageResource(R.drawable.ic_user);
        }
        if (vVar.v >= 1) {
            this.e1.setImageResource(R.drawable.icon_vip_user);
        } else {
            this.e1.setImageResource(R.drawable.icon_uvip_user);
        }
        this.f1.setText(R.string.vip_summary_8);
        if (this.T0 == 1) {
            this.g1.setVisibility(8);
        }
    }

    private boolean L0() {
        return f.b().a("Vip", "EnableCTCC", 1) == 1;
    }

    private boolean M0() {
        return f.b().a("Vip", "EnableVideo", 1) == 1;
    }

    private void N0() {
        this.i1.setText(k0.b((int) R.string.sq_quality));
        this.i1.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vip_right_sq, 0, 0);
        this.j1.setVisibility(4);
    }

    private void O0() {
        this.i1.setText(k0.b((int) R.string.high_quality));
        this.i1.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.vip_right_dd_study, 0, 0);
        this.j1.setVisibility(4);
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        if (this.T0 == 1) {
            return d.e.b.c.l();
        }
        return d.e.b.c.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.F0.setVisibility(8);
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

    public void a0() {
        a.super.a0();
        i.b.a.c.e().g(this);
    }

    public void e0() {
        a.super.e0();
        this.m1 = false;
    }

    public void f0() {
        a.super.f0();
        this.m1 = true;
        if (this.n1) {
            o.b(b());
            this.n1 = false;
        } else if (d.e.b.g.m.a()) {
            o.b(b());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_pay) {
            I0();
            if (this.k1.getVisibility() == 0) {
                o0.d("ToutiaoVideoAd", "开通VIP");
            }
        }
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventPayResult(n nVar) {
        if (nVar != null && nVar.f7859a == h.VipPay) {
            if (nVar.f7861c) {
                if (nVar.f7860b == m.k.Ali || this.m1) {
                    d.e.a.a.c.b().a(800, new d());
                } else {
                    this.n1 = true;
                }
                n0.c(k0.b((int) R.string.vip_pay_suc));
                o0.d(o0.EVENT_BUY_VIP_RESULT, nVar.f7860b.toString() + "_suc");
                return;
            }
            n0.d(k0.b((int) R.string.vip_pay_fail));
            o0.d(o0.EVENT_BUY_VIP_RESULT, nVar.f7860b.toString() + "_failed");
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.W0 = this.V0.getItem(i2);
        this.V0.c(i2);
        this.f1.setText(k0.b((int) R.string.vip_summary) + String.format("%.2f", Float.valueOf(this.W0.f3645d / 100.0f)));
        if ("Contract".equals(this.W0.f3652k)) {
            this.X0 = m.k.Ali;
            this.a1.setEnabled(false);
            this.a1.setChecked(false);
            this.b1.setEnabled(true);
            this.b1.setChecked(true);
        } else {
            this.a1.setEnabled(true);
            this.a1.setChecked(true);
            this.b1.setEnabled(true);
            this.b1.setChecked(false);
        }
        if (this.T0 != 0) {
            return;
        }
        if (this.W0.f3649h == 5) {
            N0();
        } else {
            O0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_buy_vip;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<i> a2 = i.a(jSONObject);
        if (a2 != null && a2.size() > 0) {
            Iterator<i> it = a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i next = it.next();
                if (next.f3646e == -1) {
                    a2.remove(next);
                    break;
                }
            }
            this.z0 = true;
            this.V0.f8747f = this.T0;
            this.V0.c(a2);
            if ("SVip".equals(this.S0)) {
                int a3 = a(a2);
                if (a3 != -1) {
                    a(a3, a2);
                    N0();
                } else {
                    a(0, a2);
                }
            } else {
                a(0, a2);
            }
            this.f1.setText(k0.b((int) R.string.vip_summary) + String.format("%.2f", Float.valueOf(this.W0.f3645d / 100.0f)));
        }
    }

    public final void c(Bundle bundle) {
        a.super.c(bundle);
        J0();
        this.X0 = m.k.Weixin;
        this.V0 = new e(b(), null);
        o0.d(o0.EVENT_ENTRY_VIP_SRC, this.S0);
        i.b.a.c.e().e(this);
    }

    @Override // d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        view.findViewById(R.id.tv_pay).setOnClickListener(this);
        this.Y0 = (TextView) view.findViewById(R.id.tv_user_name);
        this.Z0 = (TextView) view.findViewById(R.id.tv_vip_time);
        this.f1 = (TextView) view.findViewById(R.id.tv_pay_summary);
        this.d1 = (RoundImageView) view.findViewById(R.id.iv_user_header);
        this.e1 = (ImageView) view.findViewById(R.id.iv_vip_icon);
        this.i1 = (TextView) view.findViewById(R.id.tv_vip_quality);
        this.j1 = view.findViewById(R.id.tv_vip_look_forward);
        this.k1 = (TextView) view.findViewById(R.id.tv_showAD);
        this.k1.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.buy_list_name);
        if (this.T0 == 0) {
            textView.setText(k0.b((int) R.string.vip_package));
        } else {
            textView.setText("| 选择D币套餐");
        }
        this.a1 = (RadioButton) view.findViewById(R.id.rb_pay_wx);
        this.a1.setOnCheckedChangeListener(new C0240a());
        this.b1 = (RadioButton) view.findViewById(R.id.rb_pay_ali);
        this.b1.setOnCheckedChangeListener(new b());
        this.c1 = (RadioButton) view.findViewById(R.id.rb_pay_dx);
        this.c1.setOnCheckedChangeListener(new c());
        if (L0() && com.duoduo.util.h.f()) {
            this.c1.setVisibility(0);
            o0.d("CTCC", "显示电信支付");
        }
        this.g1 = view.findViewById(R.id.vip_value_layout);
        this.h1 = view.findViewById(R.id.rl_message_dxpay);
        K0();
        this.U0 = (GridView) this.v0;
        this.U0.setAdapter((ListAdapter) this.V0);
        this.U0.setOnItemClickListener(this);
        this.U0.setSelector(new ColorDrawable(0));
        RootActivity.a(view);
        o0.d("CTCC", "订购页面");
    }

    public static a a(String str, String str2, int i2, int i3) {
        a aVar = new a();
        aVar.f0 = str;
        aVar.S0 = str2;
        aVar.T0 = i2;
        aVar.l1 = i3;
        return aVar;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    private void a(int i2, List<i> list) {
        this.V0.c(i2);
        this.W0 = list.get(i2);
    }

    private int a(List<i> list) {
        if (list == null) {
            return -1;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).f3642a == 1007) {
                return i2;
            }
        }
        return -1;
    }

    private void a(m.k kVar, int i2, boolean z) {
        o0.d(o0.EVENT_BUY_VIP_INFO, kVar.toString() + LoginConstants.UNDER_LINE + i2);
        d.e.b.g.m.c(b(), kVar, (long) i2, this.S0, z);
    }
}
