package d.e.d;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import g.s;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DelAccountFragment.java */
/* loaded from: classes.dex */
public class i extends d.e.d.h1.e implements View.OnClickListener {
    protected static Timer I0 = null;
    protected static final int J0 = 60;
    protected static int K0;
    protected static SoftReference<TextView> L0;
    protected static SoftReference<Runnable> M0;
    protected TextView B0;
    protected EditText C0;
    protected TextView D0;
    protected String E0;
    protected EditText F0;
    protected String G0;
    protected Runnable H0 = new a();

    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.G0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    public static class b extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f8730a;

        /* compiled from: DelAccountFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8731a;

            a(int i2) {
                this.f8731a = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView;
                SoftReference<TextView> softReference = i.L0;
                if (softReference != null && (textView = softReference.get()) != null) {
                    textView.setText(String.format(k0.b((int) R.string.ctcc_replay_get), Integer.valueOf(this.f8731a)));
                }
            }
        }

        b(TextView textView) {
            this.f8730a = textView;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Runnable runnable;
            i.K0--;
            this.f8730a.post(new a(i.K0));
            if (i.K0 <= 0) {
                SoftReference<Runnable> softReference = i.M0;
                if (!(softReference == null || (runnable = softReference.get()) == null)) {
                    runnable.run();
                }
                i.I0.cancel();
                i.I0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.D0.setText(R.string.wallet_cert_get_ver_code);
            i iVar = i.this;
            iVar.D0.setEnabled(k0.h(iVar.B0.getText().toString().trim()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {
        d() {
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject == null || jSONObject.optInt("RetCode") != 200) {
                n0.e eVar = n0.e.Error;
                n0.b(eVar, k0.b((int) R.string.unknown_err) + jSONObject);
                return;
            }
            n0.a(k0.b((int) R.string.mine_code_have_send));
            i iVar = i.this;
            i.a(iVar.D0, iVar.H0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.b {
        e() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    class f implements d.e {
        f() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            i.this.H0();
            i.this.I0();
            i.this.c("DelAccount");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    public i() {
        this.f0 = "用户注销";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("OpenId", q.k().f8059c.f3718b);
            jSONObject.put("UserId", q.k().f8059c.f3717a);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "del_account");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        String trim = this.F0.getText().toString().trim();
        if (!k0.e(trim)) {
            String str = "【注销】" + trim;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("AppId", 100);
                jSONObject.put("SVer", com.duoduo.util.b.VERSION_NAME);
                jSONObject.put("Ver", com.duoduo.util.b.VERSION_CODE);
                jSONObject.put("OSVer", h.OS_VERSION);
                jSONObject.put("Brand", h.BRAND);
                jSONObject.put("Network", NetworkStateUtil.f());
                jSONObject.put("YYS", NetworkStateUtil.g());
                jSONObject.put("Msg", str);
                jSONObject.put("Contact", "");
                jSONObject.put("Device", h.MODEL_NAME);
                jSONObject.put("Uid", h.DEVICE_ID);
                jSONObject.put("Channel", com.duoduo.util.b.UMENG_CHANNEL);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            p0.a("fb", jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        o0.d("DelAccount", str);
    }

    private void e(View view) {
        this.B0 = (TextView) view.findViewById(R.id.et_cert_input_mobile);
        this.C0 = (EditText) view.findViewById(R.id.et_cert_input_code);
        this.D0 = (TextView) view.findViewById(R.id.tv_cert_getCode);
        this.F0 = (EditText) view.findViewById(R.id.et_fb_content);
        view.findViewById(R.id.btn_write_off).setOnClickListener(this);
        this.D0.setOnClickListener(this);
        this.E0 = q.k().f8059c.F;
        if (k0.e(this.E0)) {
            view.findViewById(R.id.rl_cert_phone).setVisibility(8);
            view.findViewById(R.id.rl_cert_code).setVisibility(8);
            return;
        }
        this.B0.setText(this.E0);
    }

    protected String E0() {
        return ((int) ((Math.random() + 1.0d) * 100000.0d)) + "";
    }

    protected void F0() {
        this.G0 = E0();
        k.b().b(d.e.b.c.b(this.E0, this.G0), new d(), new e());
    }

    protected void G0() {
        this.D0.post(new c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        e(view);
        c("DelAccountFragment");
    }

    public void h0() {
        i.super.h0();
        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.B0.getWindowToken(), 2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_cert_getCode) {
            view.setEnabled(false);
            F0();
        } else if (view.getId() != R.id.btn_write_off) {
        } else {
            if (k0.e(this.E0) || this.C0.getText().toString().equals(this.G0)) {
                com.duoduo.ui.widgets.e eVar = new com.duoduo.ui.widgets.e();
                eVar.n(false);
                eVar.h(11);
                eVar.f("注销提示");
                eVar.d("1.注销后所有的用户数据(评论、关注、收藏、上传、会员、礼物等)将被全部删除且不可恢复\r\n2.注销成功后对应的微信或QQ账号不可以重新注册，请谨慎操作");
                eVar.a(new f());
                eVar.a(h(), "delAccount");
                c("ClickDelAccountBtn");
                return;
            }
            n0.a("请先验证手机号");
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_write_off;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelAccountFragment.java */
    /* loaded from: classes.dex */
    public class g implements o {
        g() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.del_account_fail_tips), iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.a("注销成功");
                    q.k().a((Activity) i.this.b());
                    o.b(i.this.b());
                } else if (i3 == 0) {
                    n0.c("注销失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "注销失败");
                }
            } else {
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    protected static boolean a(TextView textView, Runnable runnable) {
        L0 = new SoftReference<>(textView);
        M0 = new SoftReference<>(runnable);
        if (I0 != null || textView == null) {
            return false;
        }
        K0 = 60;
        I0 = new Timer();
        I0.schedule(new b(textView), 0L, 1000L);
        return true;
    }
}
