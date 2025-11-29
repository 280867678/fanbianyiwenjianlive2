package d.e.d.y0;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.support.v4.content.FileProvider;
import android.support.v7.app.c;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import g.s;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CertificateFragment.java */
/* loaded from: classes.dex */
public class a extends d.e.d.h1.e implements View.OnClickListener {
    protected static final String R0 = "CertificateFragment";
    protected static final int S0 = 10000;
    protected static Timer T0 = null;
    protected static final int U0 = 60;
    protected static SoftReference<TextView> W0;
    protected static SoftReference<Runnable> X0;
    protected View B0;
    protected EditText C0;
    protected EditText D0;
    protected EditText E0;
    protected EditText F0;
    protected TextView G0;
    protected String H0;
    protected ImageView I0;
    protected Button J0;
    protected View K0;
    protected TextView L0;
    protected ProgressBar M0;
    protected String N0;
    protected boolean O0;
    protected boolean P0;
    protected Runnable Q0 = new f();
    public static final String sCaptureTmpFile = Environment.getExternalStorageDirectory() + "/CaptureTmpFile.jpg";
    protected static int V0 = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* renamed from: d.e.d.y0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0268a implements d.c<JSONObject> {
        C0268a() {
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject == null || jSONObject.optInt("RetCode") != 200) {
                n0.e eVar = n0.e.Error;
                n0.b(eVar, k0.b((int) R.string.unknown_err) + jSONObject);
                return;
            }
            n0.a(k0.b((int) R.string.mine_code_have_send));
            a aVar = a.this;
            a.a(aVar.G0, aVar.Q0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.b {
        b() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public class c implements o {

        /* compiled from: CertificateFragment.java */
        /* renamed from: d.e.d.y0.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC0269a implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC0269a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                f0.b("CerResultShow", true);
                dialogInterface.dismiss();
            }
        }

        c() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            a.this.K0.setVisibility(8);
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            a.this.K0.setVisibility(8);
            String c2 = com.duoduo.util.s0.c.c(str);
            if (!k0.e(c2)) {
                l a2 = l.a(c2);
                int i3 = a2.f5079a;
                if (i3 == 401) {
                    TextView textView = (TextView) a.this.B0.findViewById(R.id.tv_waiting);
                    textView.setVisibility(0);
                    textView.setText(k0.e(a2.f5080b) ? k0.b((int) R.string.mine_have_certificated) : a2.f5080b);
                } else if (i3 == 402) {
                    TextView textView2 = (TextView) a.this.B0.findViewById(R.id.tv_waiting);
                    textView2.setVisibility(0);
                    textView2.setText(k0.e(a2.f5080b) ? k0.b((int) R.string.wallet_cert_checking) : a2.f5080b);
                } else if (i3 == 403 && !f0.a("CerResultShow", false)) {
                    new c.a(a.this.b()).b("认证结果").a(a2.f5080b).a(false).c("确定", new DialogInterface$OnClickListenerC0269a()).a().show();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (k0.h(editable.toString().trim())) {
                a.this.G0.setEnabled(true);
            } else {
                a.this.G0.setEnabled(false);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public static class g extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f9255a;

        /* compiled from: CertificateFragment.java */
        /* renamed from: d.e.d.y0.a$g$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0270a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f9256a;

            RunnableC0270a(int i2) {
                this.f9256a = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView;
                SoftReference<TextView> softReference = a.W0;
                if (softReference != null && (textView = softReference.get()) != null) {
                    textView.setText(String.format(k0.b((int) R.string.ctcc_replay_get), Integer.valueOf(this.f9256a)));
                }
            }
        }

        g(TextView textView) {
            this.f9255a = textView;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Runnable runnable;
            a.V0--;
            this.f9255a.post(new RunnableC0270a(a.V0));
            if (a.V0 <= 0) {
                SoftReference<Runnable> softReference = a.X0;
                if (!(softReference == null || (runnable = softReference.get()) == null)) {
                    runnable.run();
                }
                a.T0.cancel();
                a.T0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.G0.setText(R.string.wallet_cert_get_ver_code);
            a aVar = a.this;
            aVar.G0.setEnabled(k0.h(aVar.C0.getText().toString().trim()));
        }
    }

    public a() {
        this.f0 = k0.b((int) R.string.mine_dj_certif);
    }

    @Override // d.e.d.h1.e
    protected void A0() {
        this.w0.setVisibility(0);
    }

    @Override // d.e.d.h1.e
    protected void C0() {
        d.e.d.o.b(b());
    }

    protected String E0() {
        return ((int) ((Math.random() + 1.0d) * 100000.0d)) + "";
    }

    protected void F0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("UserId", q.k().f8059c.f3717a);
            jSONObject.put("User", q.k().f8059c.f3720d);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "vertify_check");
        aVar.a("data", com.duoduo.util.s0.c.g(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.E(), aVar, new c());
        this.K0.setVisibility(0);
    }

    protected void G0() {
        this.N0 = E0();
        k.b().b(d.e.b.c.b(this.H0, this.N0), new C0268a(), new b());
    }

    protected void H0() {
        this.G0.post(new h());
    }

    protected void I0() {
        String obj = this.F0.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            n0.a(k0.b((int) R.string.mine_idcard_num_cant_empty));
            return;
        }
        String obj2 = this.E0.getText().toString();
        if (TextUtils.isEmpty(obj2)) {
            n0.a(k0.b((int) R.string.mine_name_cant_empty));
        } else if (!this.P0) {
            n0.a(k0.b((int) R.string.mine_photo_cant_empty));
        } else {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Phone", this.H0.trim());
                jSONObject.put("RealName", obj2.trim());
                jSONObject.put("ICNumber", obj.trim());
                jSONObject.put("UserId", q.k().f8059c.f3717a);
                jSONObject.put("User", q.k().f8059c.f3720d);
            } catch (Exception unused) {
            }
            String jSONObject2 = jSONObject.toString();
            hashMap.put("act", "vertify");
            hashMap.put("data", com.duoduo.util.s0.c.g(jSONObject2));
            if (!k0.e(sCaptureTmpFile)) {
                File file = new File(sCaptureTmpFile);
                try {
                    if (file.exists()) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("CoverData", file);
                        com.duoduo.util.q.a(d.e.b.c.E(), hashMap, hashMap2, new d());
                        this.K0.setVisibility(0);
                    }
                } catch (SecurityException unused2) {
                }
            }
        }
    }

    protected void J0() {
        this.O0 = true;
        this.J0.setVisibility(8);
        this.B0.findViewById(R.id.rl_cert_phone).setVisibility(8);
        this.B0.findViewById(R.id.rl_cert_code).setVisibility(8);
        n(true);
        n0.a(k0.b((int) R.string.mine_verify_suc));
        f0.b(this.H0, true);
    }

    public void a(int i2, int i3, Intent intent) {
        Bitmap decodeFile;
        a.super.a(i2, i3, intent);
        if (i2 == 10000 && i3 == -1 && (decodeFile = BitmapFactory.decodeFile(sCaptureTmpFile)) != null) {
            this.P0 = true;
            this.I0.setImageBitmap(decodeFile);
            this.I0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    public final void a0() {
        a.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        e(view);
        RootActivity.a(view);
        F0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(View view) {
        this.B0 = view;
        this.C0 = (EditText) view.findViewById(R.id.et_cert_input_mobile);
        this.D0 = (EditText) view.findViewById(R.id.et_cert_input_code);
        this.E0 = (EditText) view.findViewById(R.id.et_cert_input_realName);
        this.F0 = (EditText) view.findViewById(R.id.et_cert_input_icID);
        this.G0 = (TextView) view.findViewById(R.id.tv_cert_getCode);
        this.I0 = (ImageView) view.findViewById(R.id.iv_cert_selectImage);
        this.J0 = (Button) view.findViewById(R.id.bt_cert_verify);
        this.K0 = view.findViewById(R.id.state_loading);
        this.L0 = (TextView) view.findViewById(R.id.tv_progress);
        this.M0 = (ProgressBar) view.findViewById(R.id.pb_progress);
        this.G0.setOnClickListener(this);
        this.I0.setOnClickListener(this);
        this.J0.setOnClickListener(this);
        view.findViewById(R.id.bt_cert_postCard).setOnClickListener(this);
        this.C0.addTextChangedListener(new e());
        n(false);
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    public void h0() {
        a.super.h0();
        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.C0.getWindowToken(), 2);
        }
    }

    protected void n(boolean z) {
        int i2 = 0;
        this.B0.findViewById(R.id.rl_cert_realName).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.rl_cert_icID).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.iv_cert_selectImage).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.bt_cert_postCard).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.bt_cert_description).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.tv_photo_tip_1).setVisibility(z ? 0 : 8);
        this.B0.findViewById(R.id.tv_photo_tip_2).setVisibility(z ? 0 : 8);
        View findViewById = this.B0.findViewById(R.id.tx_cert_tips);
        if (!z) {
            i2 = 8;
        }
        findViewById.setVisibility(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.bt_cert_postCard /* 2131296402 */:
                if (this.O0) {
                    I0();
                    return;
                } else {
                    n0.a(k0.b((int) R.string.mine_verify_phone));
                    return;
                }
            case R.id.bt_cert_verify /* 2131296403 */:
                String trim = this.D0.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    n0.a(k0.b((int) R.string.mine_ple_input_verify));
                    return;
                } else if (trim.equals(this.N0)) {
                    J0();
                    return;
                } else {
                    n0.a(k0.b((int) R.string.mine_verify_err));
                    return;
                }
            case R.id.iv_cert_selectImage /* 2131296701 */:
                Uri uriForFile = FileProvider.getUriForFile(b(), "com.shoujiduoduo.dj.fileprovider", new File(sCaptureTmpFile));
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("output", uriForFile);
                a(intent, 10000);
                return;
            case R.id.tv_cert_getCode /* 2131297375 */:
                this.H0 = this.C0.getText().toString();
                if (f0.a(this.H0, false)) {
                    J0();
                    return;
                } else {
                    G0();
                    return;
                }
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_wallet_cert;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificateFragment.java */
    /* loaded from: classes.dex */
    public class d implements com.duoduo.util.w0.c {
        d() {
        }

        @Override // com.duoduo.util.w0.c
        public void a(IOException iOException) {
            a.this.K0.setVisibility(8);
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.lyric_post_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, int i3) {
            String b2 = k0.b((int) R.string.mine_post_prog_tips);
            double d2 = i2;
            double d3 = i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            String format = String.format(b2, com.duoduo.util.c.b(i2), com.duoduo.util.c.b(i3), Integer.valueOf((int) ((d2 / d3) * 100.0d)));
            com.duoduo.util.v0.a.a(a.R0, format);
            a.this.M0.setProgress((i2 * 100) / i3);
            a.this.L0.setText(format);
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, String str) {
            a.this.K0.setVisibility(8);
            String c2 = com.duoduo.util.s0.c.c(str);
            try {
                if (new JSONObject(c2).optInt("RetCode") == 200) {
                    a.this.B0.findViewById(R.id.tv_waiting).setVisibility(0);
                    f0.b("CerResultShow", false);
                    n0.b(n0.e.Success, k0.b((int) R.string.mine_post_suc_tips));
                } else {
                    n0.e eVar = n0.e.Error;
                    n0.b(eVar, k0.b((int) R.string.lyric_post_fail) + c2);
                }
            } catch (JSONException unused) {
                n0.e eVar2 = n0.e.Error;
                n0.b(eVar2, k0.b((int) R.string.unknown_err) + c2);
            }
        }
    }

    protected static boolean a(TextView textView, Runnable runnable) {
        W0 = new SoftReference<>(textView);
        X0 = new SoftReference<>(runnable);
        if (T0 != null || textView == null) {
            return false;
        }
        V0 = 60;
        T0 = new Timer();
        T0.schedule(new g(textView), 0L, 1000L);
        return true;
    }
}
