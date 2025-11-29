package d.e.d.y0;

import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import com.duoduo.dj.App;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.s0.c;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.e;
import g.s;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: SetPasswordFragment.java */
/* loaded from: classes.dex */
public class i extends e {
    private static final String E0 = "SetPasswordFragment";
    private EditText B0;
    private EditText C0;
    private Button D0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetPasswordFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.E0();
        }
    }

    public i() {
        this.f0 = k0.b((int) R.string.mine_set_pwd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        String obj = this.B0.getText().toString();
        String obj2 = this.C0.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            n0.a(k0.b((int) R.string.mine_pwd_cant_empty));
        } else if (TextUtils.isEmpty(obj2)) {
            n0.a(k0.b((int) R.string.mine_verpwd_cant_empty));
        } else if (!obj.equals(obj2)) {
            n0.a(k0.b((int) R.string.mine_pwd_not_same));
        } else {
            c(obj);
        }
    }

    private void c(String str) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Pwd", c.i(str));
            jSONObject.put("OpenId", q.k().f8059c.f3718b);
            jSONObject.put("Id", q.k().f8059c.f3717a);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "pwd");
        aVar.a("data", c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new b());
    }

    private void e(View view) {
        this.B0 = (EditText) view.findViewById(R.id.et_password);
        this.C0 = (EditText) view.findViewById(R.id.et_verify_password);
        this.D0 = (Button) view.findViewById(R.id.bt_setPassword_submit);
        this.D0.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        e(view);
    }

    public void h0() {
        i.super.h0();
        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.B0.getWindowToken(), 2);
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_set_password;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetPasswordFragment.java */
    /* loaded from: classes.dex */
    public class b implements o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.mine_set_pwd_fail_tips), iOException.getMessage()));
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
                    n0.b(n0.e.Success, k0.b((int) R.string.mine_set_pwd_suc));
                    d.e.d.o.b(i.this.b());
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.mine_set_pwd_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.mine_set_pwd_fail);
                }
            } else {
                com.duoduo.util.v0.a.a(i.E0, "未知错误：" + e2);
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }
}
