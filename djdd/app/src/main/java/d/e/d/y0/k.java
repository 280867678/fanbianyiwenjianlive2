package d.e.d.y0;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.s0.c;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import d.e.b.g.f;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;
import g.s;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: WithdrawCashFragment.java */
/* loaded from: classes.dex */
public class k extends e implements View.OnClickListener {
    private static final String H0 = "WithdrawCashFragment";
    private TextView B0;
    private EditText C0;
    private EditText D0;
    private EditText E0;
    private EditText F0;
    int G0;

    public k() {
        this.f0 = k0.b((int) R.string.mine_withdraw_cash);
    }

    private void E0() {
        if (!NetworkStateUtil.l()) {
            n0.a(k0.b((int) R.string.mine_no_net_tips));
            return;
        }
        String obj = this.C0.getText().toString();
        if (k0.e(obj)) {
            n0.a(k0.b((int) R.string.mine_amount_cant_empty));
        } else if (Float.parseFloat(obj) < 1000.0f) {
            n0.a(k0.b((int) R.string.mine_wdc_limit));
        } else if (Float.parseFloat(obj) > this.G0) {
            n0.a(k0.b((int) R.string.mine_not_sufficient_funds));
        } else {
            String obj2 = this.D0.getText().toString();
            if (k0.e(obj2)) {
                n0.a(k0.b((int) R.string.mine_account_cant_empty));
                return;
            }
            String obj3 = this.E0.getText().toString();
            if (k0.e(obj2)) {
                n0.a(k0.b((int) R.string.mine_actname_cant_empty));
                return;
            }
            String obj4 = this.F0.getText().toString();
            if (k0.e(obj4)) {
                n0.a(k0.b((int) R.string.mine_wal_pwd_cant_empty));
                return;
            }
            s.a aVar = new s.a();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("OpenId", q.k().f8059c.f3718b);
                jSONObject.put("UserId", q.k().f8059c.f3717a);
                jSONObject.put("Pwd", c.i(obj4));
                jSONObject.put("Amount", Float.parseFloat(obj));
                jSONObject.put("AccountId", obj2);
                jSONObject.put("AccountName", obj3);
            } catch (Exception unused) {
            }
            String jSONObject2 = jSONObject.toString();
            aVar.a("act", "withdraw");
            aVar.a("data", c.h(jSONObject2));
            f0.b("alipyAccount", obj2);
            f0.b("alipyAccountName", obj3);
            com.duoduo.util.q.a(d.e.b.c.F(), aVar, new a());
        }
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void B0() {
        super.B0();
        this.y0.setText("提现记录");
        this.y0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void D0() {
        super.D0();
        o.D(b());
    }

    public final void a0() {
        k.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.B0 = (TextView) view.findViewById(R.id.tv_cash_info);
        this.C0 = (EditText) view.findViewById(R.id.et_cash_amount);
        this.C0.setHint(String.format(k0.b((int) R.string.wallet_cash_amount_hint), Integer.valueOf((int) (f.b().a("UserUpload", "WithdrawRate", 0.0d) * 100.0d))));
        this.D0 = (EditText) view.findViewById(R.id.et_wallet_account);
        this.E0 = (EditText) view.findViewById(R.id.et_wallet_accountName);
        this.F0 = (EditText) view.findViewById(R.id.et_wallet_password);
        view.findViewById(R.id.tv_btn_submit).setOnClickListener(this);
        this.G0 = q.k().f8059c.z - q.k().f8059c.A;
        this.B0.setText(String.format(k0.b((int) R.string.wallet_cash_info), Integer.valueOf(this.G0)));
        String b2 = f0.b("alipyAccount");
        if (!k0.e(b2)) {
            this.D0.setText(b2);
        }
        String b3 = f0.b("alipyAccountName");
        if (!k0.e(b3)) {
            this.E0.setText(b3);
        }
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    public void h0() {
        k.super.h0();
        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.C0.getWindowToken(), 2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_btn_submit) {
            E0();
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_wallet_cash;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WithdrawCashFragment.java */
    /* loaded from: classes.dex */
    public class a implements com.duoduo.util.w0.o {
        a() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.mine_withdraw_fail_tips), iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    q.k().a(true);
                    n0.a(k0.b((int) R.string.mine_withdraw_suc_tips));
                    o.b(k.this.b());
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.mine_withdraw_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.mine_withdraw_fail);
                }
            } else {
                com.duoduo.util.v0.a.a(k.H0, "未知错误：" + e2);
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }
}
