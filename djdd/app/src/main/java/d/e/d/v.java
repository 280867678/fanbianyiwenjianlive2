package d.e.d;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.a0;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.t;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.u;
import d.e.b.f.x;
import d.e.b.g.f;
import d.e.b.g.q;
import g.s;
import i.b.a.j;
import i.b.a.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* compiled from: MineFragment.java */
/* loaded from: classes.dex */
public class v extends d.e.d.h1.d implements View.OnClickListener {
    private static final String e1 = "GET_COIN_TIME_KEY";
    private TextView T0;
    private TextView U0;
    private ImageView V0;
    private ImageView W0;
    private ImageView X0;
    private TextView Y0;
    private ImageView Z0;
    private View a1;
    private long b1 = -1;
    private TextView c1;
    private TextView d1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MineFragment.java */
    /* loaded from: classes.dex */
    public class a implements d.e {

        /* compiled from: MineFragment.java */
        /* renamed from: d.e.d.v$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0257a implements q.g {
            C0257a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
                v.this.I0();
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.a(f.c.j.a.ERRMSG_ANDROID_SYS_LOGIN_FAIL);
            }
        }

        a() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            q.k().a((Activity) v.this.b(), (q.g) new C0257a());
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MineFragment.java */
    /* loaded from: classes.dex */
    public class c implements q.g {
        c() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o.b(v.this.b(), q.k().f8059c);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* compiled from: MineFragment.java */
    /* loaded from: classes.dex */
    class d implements q.g {
        d() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o.p(v.this.b());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    public v() {
        this.z0 = new ArrayList();
        String b2 = k0.b((int) R.string.ui_local);
        q.b bVar = q.b.Local;
        q.c cVar = q.c.Local;
        String b3 = k0.b((int) R.string.ui_history);
        q.b bVar2 = q.b.History;
        q.c cVar2 = q.c.History;
        String b4 = k0.b((int) R.string.ui_download);
        q.b bVar3 = q.b.Download;
        q.c cVar3 = q.c.Download;
        String b5 = k0.b((int) R.string.ui_favorite);
        q.b bVar4 = q.b.Favorite;
        q.c cVar4 = q.c.Favorite;
        String b6 = k0.b((int) R.string.ui_video);
        q.b bVar5 = q.b.DownloadMV;
        q.c cVar5 = q.c.DownloadMV;
        Collections.addAll(this.z0, new n0(b2, new com.duoduo.data.model.q(bVar, cVar, cVar, 2, "本地")), new n0(b3, new com.duoduo.data.model.q(bVar2, cVar2, cVar2, 12, "历史")), new n0(b4, new com.duoduo.data.model.q(bVar3, cVar3, cVar3, 13, "缓存DJ")), new n0(b5, new com.duoduo.data.model.q(bVar4, cVar4, cVar4, 1, o0.ACTION_FAV)), new n0(k0.b((int) R.string.ui_song_menu), new com.duoduo.data.model.q(q.b.SongMenuList, q.c.Songlist, q.c.MSonglist, 0, "歌单")), new n0(b6, new com.duoduo.data.model.q(bVar5, cVar5, cVar5, 13, "缓存MV")));
        this.y0 = k0.b((int) R.string.ui_mine);
        this.L0 = false;
        this.M0 = true;
        this.N0 = 0;
    }

    private void F0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new c());
    }

    private void G0() {
        try {
            a(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.shoujiduoduo.dj")));
            this.b1 = System.currentTimeMillis();
            c("click");
        } catch (Exception e2) {
            e2.printStackTrace();
            n0.d(c((int) R.string.none_app_store));
        }
    }

    private void H0() {
        if (d.e.b.g.q.k().f8060d) {
            com.duoduo.data.model.v vVar = d.e.b.g.q.k().f8059c;
            com.duoduo.util.u0.b.b(vVar != null ? vVar.b() : "", this.V0, R.drawable.icon_mine_deafut_avater);
            this.T0.setText(vVar.f3720d);
            this.U0.setVisibility(8);
            this.d1.setVisibility(0);
            this.c1.setVisibility(0);
            if (vVar.B > vVar.y) {
                TextView textView = this.c1;
                textView.setText("收到" + vVar.B);
                TextView textView2 = this.d1;
                textView2.setText("" + vVar.z);
            } else {
                TextView textView3 = this.c1;
                textView3.setText("拥有" + vVar.y);
                TextView textView4 = this.d1;
                textView4.setText("" + vVar.x);
            }
            if (d.e.b.g.q.k().i()) {
                this.W0.setVisibility(0);
                this.X0.setVisibility(0);
                if (vVar.v == 5) {
                    this.W0.setImageDrawable(x().getDrawable(R.drawable.icon_svip_crown));
                    this.X0.setImageDrawable(x().getDrawable(R.drawable.icon_svip_user_bottom));
                } else {
                    this.W0.setImageDrawable(x().getDrawable(R.drawable.icon_vip_crown));
                    this.X0.setImageDrawable(x().getDrawable(R.drawable.icon_vip_user_bottom));
                }
                this.Y0.setText("续费");
                if (new t(vVar.w).a(new t(), t.T_DAY) + 1 > 18250) {
                    this.Y0.setVisibility(8);
                } else {
                    this.Y0.setVisibility(0);
                }
            } else {
                this.W0.setVisibility(4);
                this.X0.setVisibility(8);
                this.Y0.setText("开通VIP");
                this.Y0.setVisibility(0);
            }
        } else {
            this.Y0.setVisibility(8);
            this.U0.setVisibility(0);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                this.V0.setImageResource(R.drawable.icon_mine_deafut_avater_classic);
            } else {
                this.V0.setImageResource(R.drawable.icon_mine_deafut_avater);
            }
            this.W0.setVisibility(4);
            this.X0.setVisibility(8);
            this.T0.setText(R.string.ui_no_login);
            this.U0.setText(R.string.ui_login_can_fav);
            this.d1.setVisibility(8);
            this.c1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("User", d.e.b.g.q.k().f8059c.f3720d);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("UserId", d.e.b.g.q.k().f8059c.f3717a);
            jSONObject.put("Info", "好评得金币");
            jSONObject.put("Coin", d.e.b.g.a.L().S);
            jSONObject.put("Type", 2);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "video_money");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.t(), aVar, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        if (G()) {
            a0.a(b(), "奖励提示", "成功获取0.1元现金，三天后可再次评价", "确定", null, null, null, true);
        }
    }

    private boolean K0() {
        String b2 = f.b().b("UGC", "FiveStarChannel", "Huawei");
        return !b2.contains(com.duoduo.util.b.UMENG_CHANNEL) && !b2.equals("All");
    }

    private void L0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.e("去登录");
        dVar.c("不差钱");
        dVar.f("好评完成");
        dVar.d("登录后即可领取现金");
        dVar.a(new a());
        dVar.a(h(), v.class.getSimpleName());
    }

    @Override // d.e.d.h1.d
    protected void A0() {
    }

    @Override // d.e.d.h1.d
    protected void B0() {
        this.G0.setVisibility(0);
        this.G0.setImageResource(R.drawable.settings);
    }

    @Override // d.e.d.h1.d
    protected void D0() {
        F0();
    }

    @Override // d.e.d.h1.d
    protected void E0() {
        o.w(b());
    }

    @Override // d.e.d.h1.d
    protected void d(View view) {
    }

    @Override // d.e.d.h1.d
    protected void e(View view) {
        this.V0 = (ImageView) view.findViewById(R.id.login_user_header);
        this.T0 = (TextView) view.findViewById(R.id.tv_mine_login_title);
        this.U0 = (TextView) view.findViewById(R.id.tv_mine_login_info);
        this.Y0 = (TextView) view.findViewById(R.id.btn_mine_buy);
        this.W0 = (ImageView) view.findViewById(R.id.iv_vip_icon);
        this.X0 = (ImageView) view.findViewById(R.id.iv_mine_vip);
        this.Z0 = (ImageView) view.findViewById(R.id.iv_msg);
        this.d1 = (TextView) view.findViewById(R.id.tv_mine_coin_info);
        this.c1 = (TextView) view.findViewById(R.id.tv_mine_flower_info);
        this.a1 = view.findViewById(R.id.btn_good);
        this.a1.setOnClickListener(this);
        this.Y0.setOnClickListener(this);
        this.V0.setOnClickListener(this);
        this.T0.setOnClickListener(this);
        this.U0.setOnClickListener(this);
        this.Z0.setOnClickListener(this);
        this.Z0.setVisibility(0);
        view.findViewById(R.id.iv_setting).setOnClickListener(this);
        view.findViewById(R.id.tv_mine_flower_info).setOnClickListener(this);
        view.findViewById(R.id.tv_mine_coin_info).setOnClickListener(this);
        if (!K0() || System.currentTimeMillis() - f0.a(e1, 0L) <= 259200000) {
            this.a1.setVisibility(8);
        } else {
            this.a1.setVisibility(0);
        }
        H0();
    }

    public void e0() {
        v.super.e0();
        o0.b("MineFragment");
    }

    public void f0() {
        v.super.f0();
        o0.c("MineFragment");
    }

    public void g0() {
        v.super.g0();
        i.b.a.c.e().e(this);
        long currentTimeMillis = (System.currentTimeMillis() - this.b1) / 1000;
        if (currentTimeMillis > 10 && currentTimeMillis < 300) {
            if (d.e.b.g.q.k().f8059c == null) {
                L0();
            } else {
                I0();
            }
            c("success");
        } else if (currentTimeMillis < 10) {
            n0.a("好评未完成");
            c("fail");
        }
        this.b1 = -1L;
    }

    public void h0() {
        v.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_good /* 2131296426 */:
                G0();
                return;
            case R.id.btn_mine_buy /* 2131296431 */:
                o.c(b(), "Mine");
                return;
            case R.id.iv_msg /* 2131296721 */:
                o.o(b());
                return;
            case R.id.iv_setting /* 2131296733 */:
                o.w(b());
                return;
            case R.id.login_user_header /* 2131296912 */:
            case R.id.tv_mine_login_title /* 2131297424 */:
                F0();
                return;
            case R.id.tv_mine_coin_info /* 2131297421 */:
            case R.id.tv_mine_flower_info /* 2131297422 */:
            case R.id.tv_mine_login_info /* 2131297423 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new d());
                return;
            default:
                return;
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventThemeChange(u uVar) {
        this.K0.b();
        if (d.e.b.g.q.k().f8060d) {
            return;
        }
        if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
            this.V0.setImageResource(R.drawable.icon_mine_deafut_avater_classic);
        } else {
            this.V0.setImageResource(R.drawable.icon_mine_deafut_avater);
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar != null) {
            H0();
            if (xVar.f7870a == h.UserLogin) {
                int i2 = xVar.f7871b;
                if (i2 == 1) {
                    n0.a(k0.b((int) R.string.ui_login_success));
                } else if (i2 == 2) {
                    n0.a(k0.b((int) R.string.ui_have_logout));
                } else {
                    n0.a(k0.b((int) R.string.ui_login_fail));
                }
            }
        }
    }

    @Override // d.e.d.h1.d
    protected int z0() {
        return R.layout.fragment_swipetab_mine;
    }

    private void c(String str) {
        o0.d("FiveStar", str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MineFragment.java */
    /* loaded from: classes.dex */
    public class b implements com.duoduo.util.w0.o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.add_coin_fail_tips), iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    v.this.J0();
                    f0.b(v.e1, System.currentTimeMillis());
                    if (v.this.a1 != null) {
                        v.this.a1.setVisibility(8);
                    }
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.add_coin_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.add_coin_fail);
                }
            } else {
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }
}
