package d.e.d;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.v4.view.ViewPager;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.widgets.SkinCompatMagicIndicator;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.t;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.b.a.u.k.l;
import d.b.a.u.l.f;
import d.e.b.f.x;
import d.e.b.g.q;
import d.e.d.h1.h;
import d.e.d.u0.c;
import i.b.a.j;
import i.b.a.o;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* compiled from: UserDetailHomeFra.java */
/* loaded from: classes.dex */
public class p0 extends d.e.d.h1.c implements View.OnClickListener {
    private static final String V0 = "KEY_CUR_INDEX";
    private TextView A0;
    private ImageView B0;
    private ImageView C0;
    private ImageView D0;
    private ImageView E0;
    private TextView F0;
    private TextView G0;
    private TextView H0;
    private ImageView I0;
    private TextView J0;
    private TextView K0;
    private ImageView L0;
    private v M0;
    private View O0;
    private int P0;
    private ViewPager Q0;
    private h R0;
    private SkinCompatMagicIndicator S0;
    private TextView v0;
    private TextView w0;
    private TextView x0;
    private TextView y0;
    private TextView z0;
    private boolean N0 = true;
    private List<d.e.d.h1.c> T0 = new ArrayList();
    private List<String> U0 = new ArrayList();

    /* compiled from: UserDetailHomeFra.java */
    /* loaded from: classes.dex */
    class a implements AppBarLayout.c {

        /* renamed from: a  reason: collision with root package name */
        boolean f9000a = false;

        a() {
        }

        /* JADX WARN: Type inference failed for: r3v12, types: [android.app.Application, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r3v6, types: [android.app.Application, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r3v9, types: [android.app.Application, com.duoduo.dj.App] */
        public void a(AppBarLayout appBarLayout, int i2) {
            int i3;
            if (Math.abs(i2) >= appBarLayout.getTotalScrollRange()) {
                int a2 = f0.a(g.SP_CUR_THEME_ID, 1);
                if (a2 == 2) {
                    i3 = App.d().getResources().getColor(R.color.user_detail_bg_black);
                } else if (a2 == 3) {
                    i3 = App.d().getResources().getColor(R.color.user_detail_bg_classic);
                } else {
                    i3 = App.d().getResources().getColor(R.color.user_detail_bg);
                }
                p0.this.O0.setBackgroundColor(i3);
                this.f9000a = true;
            } else if (this.f9000a) {
                p0.this.O0.setBackgroundResource(R.drawable.song_detail_top_gradient);
                this.f9000a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailHomeFra.java */
    /* loaded from: classes.dex */
    public class b extends l<Bitmap> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: UserDetailHomeFra.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bitmap f9003a;

            /* compiled from: UserDetailHomeFra.java */
            /* renamed from: d.e.d.p0$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0249a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Bitmap f9005a;

                RunnableC0249a(Bitmap bitmap) {
                    this.f9005a = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    p0.this.B0.setImageBitmap(this.f9005a);
                }
            }

            a(Bitmap bitmap) {
                this.f9003a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                p0.this.B0.post(new RunnableC0249a(com.duoduo.util.u0.b.a(this.f9003a, 20)));
            }
        }

        b() {
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
            w.a(w.b.NORMAL, new a(bitmap));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailHomeFra.java */
    /* loaded from: classes.dex */
    public class c implements c.n0 {
        c() {
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            if (k0.b((int) R.string.ugc_cancel_follow).equals(p0.this.F0.getText().toString())) {
                p0.this.F0.setText(k0.b((int) R.string.ugc_follow_ta));
                TextView textView = p0.this.z0;
                String b2 = k0.b((int) R.string.ugc_fans_cnt_d);
                v vVar = p0.this.M0;
                int i2 = vVar.m - 1;
                vVar.m = i2;
                textView.setText(String.format(b2, Integer.valueOf(i2)));
                p0.this.M0.t = 0;
                return;
            }
            p0.this.F0.setText(k0.b((int) R.string.ugc_cancel_follow));
            TextView textView2 = p0.this.z0;
            String b3 = k0.b((int) R.string.ugc_fans_cnt_d);
            v vVar2 = p0.this.M0;
            int i3 = vVar2.m + 1;
            vVar2.m = i3;
            textView2.setText(String.format(b3, Integer.valueOf(i3)));
            p0.this.M0.t = 1;
        }
    }

    /* compiled from: UserDetailHomeFra.java */
    /* loaded from: classes.dex */
    class d implements q.g {
        d() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            p0.this.z0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailHomeFra.java */
    /* loaded from: classes.dex */
    public class e extends net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a {

        /* compiled from: UserDetailHomeFra.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f9010a;

            a(int i2) {
                this.f9010a = i2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                p0.this.Q0.setCurrentItem(this.f9010a);
            }
        }

        e() {
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public int a() {
            if (p0.this.U0 == null) {
                return 0;
            }
            return p0.this.U0.size();
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c a(Context context) {
            return null;
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a
        public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d a(Context context, int i2) {
            ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
            colorTransitionPagerTitleView.setNormalColor(p0.this.x().getColor(R.color.swipe_tab_normal_color));
            colorTransitionPagerTitleView.setTextSize(20.0f);
            colorTransitionPagerTitleView.setSelectedColor(p0.this.x().getColor(R.color.swipe_tab_sel_color));
            colorTransitionPagerTitleView.setText((CharSequence) p0.this.U0.get(i2));
            colorTransitionPagerTitleView.setOnClickListener(new a(i2));
            return colorTransitionPagerTitleView;
        }
    }

    public p0() {
        this.f0 = k0.b((int) R.string.app_name);
        this.g0 = k0.b((int) R.string.ugc_user_detail);
    }

    private void A0() {
        this.U0.add("歌曲");
        this.U0.add("视频");
        SparseArray<Object> sparseArray = d.e.b.a.UserMap;
        v vVar = this.M0;
        sparseArray.put(vVar.f3717a, vVar);
        q.b bVar = q.b.User;
        q.c cVar = q.c.User;
        v vVar2 = this.M0;
        com.duoduo.data.model.q qVar = new com.duoduo.data.model.q(bVar, cVar, cVar, vVar2.f3717a, vVar2.f3720d);
        q0 a2 = q0.a(qVar);
        r0 a3 = r0.a(qVar);
        this.T0.add(a2);
        this.T0.add(a3);
        this.R0 = new h(this, this.T0, this.U0);
    }

    private void B0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.P0 = g2.getInt(V0, 0);
            this.d0 = new com.duoduo.data.model.q(q.b.Category);
            this.d0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.d0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            com.duoduo.data.model.q qVar = this.d0;
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.User;
            this.M0 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    private void C0() {
        if (this.M0.f3717a == d.e.b.g.q.k().c()) {
            this.K0.setVisibility(0);
            String str = d.e.b.g.q.k().f8059c.w;
            long a2 = new t(str).a(new t(), t.T_DAY) + 1;
            if (a2 > 18250) {
                this.K0.setText(R.string.ui_svip);
            } else if (a2 < 7) {
                this.K0.setText(String.format(k0.b((int) R.string.ui_remain_date), 2131690412L));
                this.K0.setTextColor(Color.parseColor("#ff00ff"));
            } else {
                TextView textView = this.K0;
                textView.setText("(" + str + ")");
            }
        } else {
            this.K0.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02ab  */
    /* JADX WARN: Type inference failed for: r1v34, types: [android.content.Context, com.duoduo.dj.App] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void D0() {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.p0.D0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        d.e.d.u0.c.a(this.M0, k0.b((int) R.string.ugc_cancel_follow).equals(this.F0.getText().toString()), (View) null, new c());
    }

    public void e0() {
        p0.super.e0();
        o0.b("UserDetailHomeFra");
    }

    public void f0() {
        p0.super.f0();
        o0.c("UserDetailHomeFra");
    }

    public void g0() {
        p0.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        p0.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_back /* 2131296694 */:
                o.b(b());
                return;
            case R.id.iv_user_header /* 2131296745 */:
                if (this.M0.f3725i != -1) {
                    com.duoduo.ui.widgets.b bVar = new com.duoduo.ui.widgets.b();
                    bVar.c(this.M0.a());
                    bVar.a(h(), "avatar");
                    return;
                }
                return;
            case R.id.tv_ban_user /* 2131297361 */:
                d.e.d.u0.c.a(this.M0.f3717a, h());
                return;
            case R.id.tv_chat_user /* 2131297376 */:
                if (!d.e.b.g.q.k().f8060d || this.M0.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
                    o.a(b(), this.M0);
                    return;
                }
                d.e.b.g.q.k().a((Activity) b());
                o.b(b());
                return;
            case R.id.tv_cnt_comment /* 2131297380 */:
                o.c(b(), this.M0);
                return;
            case R.id.tv_cnt_fans /* 2131297382 */:
                o.a(b(), this.M0, 0);
                return;
            case R.id.tv_cnt_follower /* 2131297384 */:
                o.a(b(), this.M0, 1);
                return;
            case R.id.tv_edit_info /* 2131297401 */:
                o.l(b());
                return;
            case R.id.tv_follow_user /* 2131297405 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new d());
                return;
            case R.id.tv_user_intro /* 2131297489 */:
                if (this.x0.getLineCount() > 3) {
                    if (this.N0) {
                        this.x0.setMaxLines(20);
                        this.L0.setImageResource(R.drawable.ic_arrows_up);
                    } else {
                        this.x0.setMaxLines(3);
                        this.L0.setImageResource(R.drawable.ic_arrows_below);
                    }
                    this.N0 = !this.N0;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventUserDetailChanged(d.e.b.f.w wVar) {
        v vVar = wVar.f7869a;
        if (vVar != null) {
            this.M0 = vVar;
            D0();
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventUserInfoChanged(x xVar) {
        if (xVar != null && xVar.f7870a == d.e.b.f.h.UserInfoChanged && this.M0 != null && d.e.b.g.q.k().c() == this.M0.f3717a) {
            v vVar = d.e.b.g.q.k().f8059c;
            if (vVar.z > 0 || vVar.B > 0) {
                this.J0.setText(com.duoduo.util.f.a("拥有" + vVar.y + g.FLOWER_IMG + vVar.x + "<img src='ic_coin'/>，收到" + vVar.B + g.FLOWER_IMG + vVar.z + "<img src='ic_coin'/>", 0.83f));
                return;
            }
            this.J0.setText(com.duoduo.util.f.a("拥有" + vVar.y + g.FLOWER_IMG + vVar.x + "<img src='ic_coin'/>", 0.83f));
        }
    }

    public static p0 a(com.duoduo.data.model.q qVar, int i2) {
        p0 p0Var = new p0();
        p0Var.m(a(qVar.f3682f, qVar.f3681e, i2));
        return p0Var;
    }

    private void d(View view) {
        this.B0 = (ImageView) view.findViewById(R.id.iv_song_cover);
        this.C0 = (ImageView) view.findViewById(R.id.hot_user_vip_icon);
        this.I0 = (ImageView) view.findViewById(R.id.iv_user_header);
        this.I0.setOnClickListener(this);
        this.v0 = (TextView) view.findViewById(R.id.tv_user_name);
        this.w0 = (TextView) view.findViewById(R.id.tv_user_id);
        this.x0 = (TextView) view.findViewById(R.id.tv_user_intro);
        this.x0.setOnClickListener(this);
        this.J0 = (TextView) view.findViewById(R.id.tv_flower_cnt);
        this.L0 = (ImageView) view.findViewById(R.id.iv_arrows);
        this.D0 = (ImageView) view.findViewById(R.id.iv_user_cert);
        this.E0 = (ImageView) view.findViewById(R.id.iv_user_original);
        this.H0 = (TextView) view.findViewById(R.id.tv_edit_info);
        this.H0.setOnClickListener(this);
        this.F0 = (TextView) view.findViewById(R.id.tv_follow_user);
        this.F0.setOnClickListener(this);
        this.G0 = (TextView) view.findViewById(R.id.tv_chat_user);
        this.G0.setOnClickListener(this);
        if (!d.e.b.g.q.k().f8060d || this.M0.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.F0.setVisibility(0);
            this.G0.setText(k0.b((int) R.string.str_btn_chat));
            this.H0.setVisibility(8);
        } else {
            this.F0.setVisibility(8);
            this.G0.setText(k0.b((int) R.string.user_detail_logout));
            this.H0.setVisibility(0);
        }
        View findViewById = view.findViewById(R.id.tv_ban_user);
        if (d.e.b.g.q.k().g()) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(this);
        } else {
            findViewById.setVisibility(8);
        }
        this.y0 = (TextView) view.findViewById(R.id.tv_cnt_comment);
        if (this.M0.f3717a == d.e.b.g.q.k().c() || d.e.b.g.q.k().e()) {
            this.y0.setVisibility(0);
        } else {
            this.y0.setVisibility(8);
        }
        this.z0 = (TextView) view.findViewById(R.id.tv_cnt_fans);
        this.A0 = (TextView) view.findViewById(R.id.tv_cnt_follower);
        this.K0 = (TextView) view.findViewById(R.id.iv_vip_icon);
        this.y0.setOnClickListener(this);
        this.z0.setOnClickListener(this);
        this.A0.setOnClickListener(this);
    }

    private void e(View view) {
        this.S0 = (SkinCompatMagicIndicator) view.findViewById(R.id.magic_indicator);
        CommonNavigator commonNavigator = new CommonNavigator(b());
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new e());
        this.S0.setNavigator(commonNavigator);
        this.S0.b(this.P0);
    }

    private void f(View view) {
        this.Q0 = view.findViewById(R.id.view_pager);
        this.Q0.setAdapter(this.R0);
        this.Q0.setCurrentItem(this.P0);
    }

    public void c(@h0 Bundle bundle) {
        p0.super.c(bundle);
        B0();
        com.duoduo.data.model.q qVar = this.d0;
        if (qVar != null) {
            o0.d("UserDetail", qVar.b());
        } else {
            o0.d("UserDetail", "UnknownSrc");
        }
    }

    protected static Bundle a(String str, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt(V0, i3);
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    private SpannableStringBuilder c(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(com.duoduo.util.j.a(12.0f)), str.length() - 2, str.length(), 33);
        return spannableStringBuilder;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_user_detail_home, viewGroup, false);
        this.O0 = inflate.findViewById(R.id.layout_back);
        inflate.findViewById(R.id.iv_back).setOnClickListener(this);
        inflate.findViewById(R.id.app_bar_layout).a(new a());
        return inflate;
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        p0.super.a(view, bundle);
        d(view);
        D0();
        A0();
        e(view);
        f(view);
        net.lucode.hackware.magicindicator.f.a(this.S0, this.Q0);
        RootActivity.a(view);
    }
}
