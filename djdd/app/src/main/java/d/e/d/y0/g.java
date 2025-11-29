package d.e.d.y0;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.t;
import com.duoduo.util.u0.b;
import com.shoujiduoduo.dj.R;
import d.e.b.g.f;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;

/* compiled from: MyWalletFragment.java */
/* loaded from: classes.dex */
public class g extends e implements View.OnClickListener {
    private static final String G0 = "MyWalletFragment";
    private TextView B0;
    private TextView C0;
    private ImageView D0;
    private TextView E0;
    private TextView F0;

    public g() {
        this.f0 = k0.b((int) R.string.mine_my_wallet);
    }

    private boolean E0() {
        return f.b().a("UserUpload", "WithdrawEnable", 1) == 1;
    }

    private void e(View view) {
        String str;
        if (q.k().f8060d) {
            v vVar = q.k().f8059c;
            b.b(vVar != null ? vVar.b() : "", this.D0, R.drawable.default_user);
            this.B0.setText(vVar.f3720d);
            if (vVar.z > 0 || vVar.B > 0) {
                if (vVar.A > 0) {
                    str = "拥有" + vVar.y + com.duoduo.util.g.FLOWER_IMG + vVar.x + "<img src='ic_coin'/>，收到" + vVar.B + com.duoduo.util.g.FLOWER_IMG + vVar.z + "<img src='ic_coin'/>，已提现" + vVar.A + "<img src='ic_coin'/>";
                } else {
                    str = "拥有" + vVar.y + com.duoduo.util.g.FLOWER_IMG + vVar.x + "<img src='ic_coin'/>，收到" + vVar.B + com.duoduo.util.g.FLOWER_IMG + vVar.z + "<img src='ic_coin'/>";
                }
                this.C0.setText(com.duoduo.util.f.a(str, 0.83f));
            } else {
                this.C0.setText(com.duoduo.util.f.a("拥有" + vVar.y + com.duoduo.util.g.FLOWER_IMG + vVar.x + "<img src='ic_coin'/>", 0.83f));
            }
            if (q.k().f8059c.d()) {
                view.findViewById(R.id.wallet_cert_icon).setVisibility(0);
            } else {
                view.findViewById(R.id.wallet_cert_icon).setVisibility(8);
            }
            if (q.k().i()) {
                this.E0.setVisibility(0);
                if (vVar.v == 5) {
                    this.E0.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_svip_user_small, 0, 0, 0);
                } else {
                    this.E0.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_vip_user_small, 0, 0, 0);
                }
                String str2 = vVar.w;
                long a2 = new t(str2).a(new t(), t.T_DAY) + 1;
                if (a2 > 18250) {
                    this.E0.setText(R.string.ui_svip);
                } else if (a2 < 7) {
                    this.E0.setText(String.format(k0.b((int) R.string.ui_remain_date), 2131690412L));
                    this.E0.setTextColor(Color.parseColor("#FF00ff"));
                } else {
                    this.E0.setText("(" + str2 + ")");
                }
            } else {
                this.E0.setVisibility(4);
            }
        }
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        o.b(b());
    }

    public final void a0() {
        g.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.D0 = (ImageView) view.findViewById(R.id.wallet_user_icon);
        this.B0 = (TextView) view.findViewById(R.id.tv_mine_login_title);
        this.C0 = (TextView) view.findViewById(R.id.tv_mine_login_info);
        this.E0 = (TextView) view.findViewById(R.id.iv_vip_icon);
        this.F0 = (TextView) view.findViewById(R.id.tv_cert);
        view.findViewById(R.id.btn_recharge).setOnClickListener(this);
        view.findViewById(R.id.btn_cash).setOnClickListener(this);
        view.findViewById(R.id.btn_my_bang).setOnClickListener(this);
        view.findViewById(R.id.btn_cert).setOnClickListener(this);
        view.findViewById(R.id.btn_setPassword).setOnClickListener(this);
        e(view);
        if (q.k().f8059c.A > 0) {
            view.findViewById(R.id.btn_withdraw_list).setVisibility(0);
            view.findViewById(R.id.withdraw_list_separator).setVisibility(0);
            view.findViewById(R.id.btn_withdraw_list).setOnClickListener(this);
        }
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_cash /* 2131296410 */:
                if (!E0()) {
                    n0.a("提现功能暂时关闭，如有疑问请联系官方");
                    return;
                } else if (q.k().f8059c.f3725i < 5) {
                    n0.a("无提现权限，请联系客服");
                    return;
                } else {
                    int i2 = q.k().f8059c.z - q.k().f8059c.A;
                    if (i2 > 0 && !q.k().f8059c.d()) {
                        o.i(b());
                        n0.a(k0.b((int) R.string.mine_ple_cert));
                        return;
                    } else if (i2 < 1000) {
                        n0.a("可提现金币满一千才能提现");
                        return;
                    } else if (!q.k().f8059c.d()) {
                        o.i(b());
                        n0.a(k0.b((int) R.string.mine_ple_cert));
                        return;
                    } else if (q.k().f8059c.f()) {
                        o.h(b());
                        return;
                    } else {
                        o.v(b());
                        n0.a(k0.b((int) R.string.mine_ple_set_draw_cash_pwd));
                        return;
                    }
                }
            case R.id.btn_cert /* 2131296411 */:
                if (!q.k().f8059c.d()) {
                    o.i(b());
                    return;
                } else {
                    n0.a(k0.b((int) R.string.mine_cert_suc_tips));
                    return;
                }
            case R.id.btn_my_bang /* 2131296432 */:
                v vVar = q.k().f8059c;
                q.b bVar = q.b.Gift;
                q.c cVar = q.c.MyUserFond;
                o.a(b(), new com.duoduo.data.model.q(bVar, cVar, cVar, vVar.f3717a, vVar.f3720d));
                return;
            case R.id.btn_recharge /* 2131296439 */:
                o.a(b(), "Wallet", 1, 0);
                return;
            case R.id.btn_setPassword /* 2131296446 */:
                o.v(b());
                return;
            case R.id.btn_withdraw_list /* 2131296453 */:
                o.D(b());
                return;
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_my_wallet;
    }
}
