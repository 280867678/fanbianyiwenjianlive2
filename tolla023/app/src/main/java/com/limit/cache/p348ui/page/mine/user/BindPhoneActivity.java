package com.limit.cache.p348ui.page.mine.user;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3412i;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity */
/* loaded from: classes.dex */
public final class BindPhoneActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f24851u;

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$a */
    /* loaded from: classes.dex */
    public static final class C6293a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24852d;

        /* renamed from: e */
        final /* synthetic */ BindPhoneActivity f24853e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6293a(String str, BindPhoneActivity bindPhoneActivity) {
            super(bindPhoneActivity, true);
            this.f24852d = str;
            this.f24853e = bindPhoneActivity;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
            m15538h.setMobile(this.f24852d);
            ApplicationC5437b.f23061h.m15527s(m15538h);
            C1467b0.m21713e(this.f24853e, "绑定手机号成功");
            C8162c.m177c().m168l(new BindPhoneEvent(this.f24852d));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b */
    /* loaded from: classes.dex */
    public static final class C6294b extends AbstractC5583c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC6295a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ BindPhoneActivity f24855a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC6295a(BindPhoneActivity bindPhoneActivity, long j) {
                super(j, 1000L);
                this.f24855a = bindPhoneActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                BindPhoneActivity bindPhoneActivity = this.f24855a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) bindPhoneActivity.findViewById(i);
                C7603l.m1982c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f24855a.findViewById(i);
                C7603l.m1982c(textView2);
                textView2.setText(this.f24855a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f24855a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C6294b() {
            super(BindPhoneActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            TextView textView = (TextView) BindPhoneActivity.this.findViewById(R$id.tv_request_code);
            C7603l.m1982c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SmsCode smsCode) {
            EditText editText = (EditText) BindPhoneActivity.this.findViewById(R$id.et_ver_code);
            C7603l.m1982c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            BindPhoneActivity.this.f24851u = new CountDownTimerC6295a(BindPhoneActivity.this, 60000L);
            CountDownTimer countDownTimer = BindPhoneActivity.this.f24851u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1467b0.m21713e(BindPhoneActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c */
    /* loaded from: classes.dex */
    public static final class C6296c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6297a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f24857b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6297a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f24857b = bindPhoneActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5909d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5909d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24857b.m5912Z0();
            }
        }

        C6296c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5910d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5910d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6297a(BindPhoneActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d */
    /* loaded from: classes.dex */
    public static final class C6298d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6299a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f24859b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6299a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f24859b = bindPhoneActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5907d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5907d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24859b.m5912Z0();
            }
        }

        C6298d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5908d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5908d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6299a(BindPhoneActivity.this));
        }
    }

    /* renamed from: T0 */
    private final void m5918T0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1478j.m21682l(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5594i.m7839b().m7870r0(str, str2).m2583k(C1493w.m21635e(this)).mo2505d(new C6293a(str, this));
        }
    }

    /* renamed from: U0 */
    private final void m5917U0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, "手机号不能为空");
        } else if (!C1478j.m21682l(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5594i.m7839b().m7865u(str, str2, 1).m2583k(C1493w.m21634f(this)).mo2505d(new C6294b());
        }
    }

    /* renamed from: V0 */
    private final void m5916V0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
    }

    /* renamed from: W0 */
    private final void m5915W0() {
        if (getIntent().getIntExtra("type", 0) == 1) {
            m15554J0().setVisibility(0);
            m15554J0().setText("跳过");
            m15554J0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneActivity.m5914X0(BindPhoneActivity.this, view);
                }
            });
        }
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7603l.m1981d(editText, "et_number");
        C5677p.m7644b(editText, new C6296c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7603l.m1981d(editText2, "et_ver_code");
        C5677p.m7644b(editText2, new C6298d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m5914X0(BindPhoneActivity bindPhoneActivity, View view) {
        C7603l.m1980e(bindPhoneActivity, "this$0");
        bindPhoneActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public final void m5912Z0() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7603l.m1981d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7603l.m1981d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                int i = R$id.btn_login;
                Button button = (Button) findViewById(i);
                C7603l.m1982c(button);
                button.setEnabled(true);
                Button button2 = (Button) findViewById(i);
                C7603l.m1982c(button2);
                button2.setClickable(true);
                return;
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7603l.m1982c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7603l.m1982c(button4);
        button4.setClickable(false);
    }

    @Override // android.app.Activity
    public void finish() {
        C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m5918T0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7603l.m1982c(textView);
            if (!C7603l.m1984a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7603l.m1982c(editText);
            m5917U0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bind_phone);
        m15552L0(findViewById(R.id.toolbar));
        m5915W0();
        m15548P0("绑定手机号");
        m5916V0();
    }
}
