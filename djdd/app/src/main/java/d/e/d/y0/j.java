package d.e.d.y0;

import android.view.View;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.s0.c;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import g.s;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: VerifyPhoneFragment.java */
/* loaded from: classes.dex */
public class j extends d.e.d.y0.a {
    @Override // d.e.d.y0.a
    protected void J0() {
        this.K0.setVisibility(0);
        c(this.H0);
    }

    public void c(String str) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Phone", str);
            jSONObject.put("OpenId", q.k().f8059c.f3718b);
            jSONObject.put("UserId", q.k().c());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "ver_phone");
        aVar.a("data", c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.y0.a, d.e.d.h1.e
    public void d(View view) {
        e(view);
        RootActivity.a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerifyPhoneFragment.java */
    /* loaded from: classes.dex */
    public class a implements o {
        a() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format("验证手机失败, 详细信息:%s", iOException.getMessage()));
            j.this.K0.setVisibility(8);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.a("验证成功");
                    q.k().f8059c.I = 1;
                    d.e.d.o.b(j.this.b());
                } else if (i3 == 0) {
                    n0.c("验证失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "验证失败");
                }
            } else {
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
            j.this.K0.setVisibility(8);
        }
    }
}
