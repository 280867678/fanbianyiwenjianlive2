package d.e.d.w0;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.f.h;
import d.e.b.f.n;
import d.e.b.g.m;
import d.e.b.g.q;
import g.s;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FlowPkgOrderFragment.java */
/* loaded from: classes.dex */
public class a extends d.e.d.h1.e implements View.OnClickListener {
    private static Timer I0 = null;
    private static final int J0 = 60;
    private static int K0;
    private static SoftReference<TextView> L0;
    private static SoftReference<Runnable> M0;
    private EditText B0;
    private EditText C0;
    private TextView D0;
    private Button E0;
    private String F0;
    private String G0;
    private Runnable H0 = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* renamed from: d.e.d.w0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0262a implements o {
        C0262a() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(a.this.c((int) R.string.ctcc_pay_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (200 == jSONObject.optInt("RetCode")) {
                        q.k().f8059c.v = 1;
                        i.b.a.c.e().c(new n(h.VipPay, m.k.DianXin, true));
                        q.k().a(true);
                        d.e.d.o.b(a.this.b());
                        n0.a(a.this.c((int) R.string.ctcc_pay_suc));
                        o0.d("CTCC", "支付成功");
                    } else {
                        n0.a(jSONObject.optString("Message"));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            } else {
                n0.a(a.this.c((int) R.string.ctcc_pay_fail));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    public class b implements o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(a.this.c((int) R.string.ctcc_get_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (200 == jSONObject.optInt("RetCode")) {
                        a.b(a.this.D0, a.this.H0);
                        n0.a(a.this.c((int) R.string.ctcc_get_code_suc));
                    } else {
                        n0.a(jSONObject.optString("Message"));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            } else {
                n0.a(a.this.c((int) R.string.ctcc_get_code_fail));
            }
        }
    }

    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.K0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    public static class d extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f9210a;

        /* compiled from: FlowPkgOrderFragment.java */
        /* renamed from: d.e.d.w0.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0263a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f9211a;

            RunnableC0263a(int i2) {
                this.f9211a = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView;
                if (a.L0 != null && (textView = (TextView) a.L0.get()) != null) {
                    textView.setText(String.format(d.this.f9210a.getContext().getString(R.string.ctcc_replay_get), Integer.valueOf(this.f9211a)));
                }
            }
        }

        d(TextView textView) {
            this.f9210a = textView;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Runnable runnable;
            a.F0();
            this.f9210a.post(new RunnableC0263a(a.K0));
            if (a.K0 <= 0) {
                if (!(a.M0 == null || (runnable = (Runnable) a.M0.get()) == null)) {
                    runnable.run();
                }
                a.I0.cancel();
                Timer unused = a.I0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.D0.setText(R.string.wallet_cert_get_ver_code);
            a.this.D0.setEnabled(k0.h(a.this.B0.getText().toString().trim()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    public class f implements TextWatcher {
        f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (k0.h(charSequence.toString().trim())) {
                a.this.D0.setEnabled(true);
            } else {
                a.this.D0.setEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlowPkgOrderFragment.java */
    /* loaded from: classes.dex */
    public class g implements TextWatcher {
        g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (charSequence.length() == 4) {
                a.this.E0.setEnabled(true);
            } else {
                a.this.E0.setEnabled(false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public a() {
        this.f0 = App.d().getString(R.string.ctcc_pay);
    }

    static /* synthetic */ int F0() {
        int i2 = K0;
        K0 = i2 - 1;
        return i2;
    }

    private void J0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Phone", this.F0);
            jSONObject.put("UserId", q.k().c());
            jSONObject.put("Did", com.duoduo.util.h.DEVICE_ID);
            jSONObject.put("Imsi", com.duoduo.util.h.b());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "order");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.j(), aVar, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        this.D0.post(new e());
    }

    private void L0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Phone", this.F0);
            jSONObject.put("RandKey", this.G0);
            jSONObject.put("UserId", q.k().c());
            jSONObject.put("Did", com.duoduo.util.h.DEVICE_ID);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "subscribe");
        aVar.a("data", jSONObject2);
        com.duoduo.util.q.a(d.e.b.c.j(), aVar, new C0262a());
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        d.e.d.o.b(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.get_verify_code_tv) {
            this.F0 = this.B0.getText().toString();
            J0();
        } else if (id == R.id.order_flow_package_tv) {
            this.G0 = this.C0.getText().toString();
            L0();
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_flow_pkg_order;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(TextView textView, Runnable runnable) {
        L0 = new SoftReference<>(textView);
        M0 = new SoftReference<>(runnable);
        if (I0 != null || textView == null) {
            return false;
        }
        K0 = 60;
        I0 = new Timer();
        I0.schedule(new d(textView), 0L, 1000L);
        return true;
    }

    private void e(View view) {
        this.B0 = (EditText) view.findViewById(R.id.phone_num_input);
        this.C0 = (EditText) view.findViewById(R.id.verify_code_input);
        this.D0 = (TextView) view.findViewById(R.id.get_verify_code_tv);
        this.E0 = (Button) view.findViewById(R.id.order_flow_package_tv);
        this.D0.setOnClickListener(this);
        this.E0.setOnClickListener(this);
        this.B0.addTextChangedListener(new f());
        this.C0.addTextChangedListener(new g());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        e(view);
        o0.d("CTCC", "支付页面");
    }
}
