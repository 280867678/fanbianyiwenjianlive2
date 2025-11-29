package com.limit.cache.p343ui.page.mine.user;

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
import com.basics.frame.widget.C3323f;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5528z;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity */
/* loaded from: classes.dex */
public final class BindPhoneActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f22051u;

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$a */
    /* loaded from: classes.dex */
    public static final class C5973a extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f22052d;

        /* renamed from: e */
        final /* synthetic */ BindPhoneActivity f22053e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5973a(String str, BindPhoneActivity bindPhoneActivity) {
            super(bindPhoneActivity, true);
            this.f22052d = str;
            this.f22053e = bindPhoneActivity;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
            mo12205h.setMobile(this.f22052d);
            ApplicationC5319b.f20658h.mo12217s(mo12205h);
            C1465z.m7463e(this.f22053e, "绑定手机号成功");
            C7759c.m32683c().mo26425l(new BindPhoneEvent(this.f22052d));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b */
    /* loaded from: classes.dex */
    public static final class C5974b extends AbstractC5445c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC5975a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ BindPhoneActivity f22055a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC5975a(BindPhoneActivity bindPhoneActivity, long j) {
                super(j, 1000L);
                this.f22055a = bindPhoneActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                BindPhoneActivity bindPhoneActivity = this.f22055a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) bindPhoneActivity.findViewById(i);
                C7234l.m30615c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f22055a.findViewById(i);
                C7234l.m30615c(textView2);
                textView2.setText(this.f22055a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f22055a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C5974b() {
            super(BindPhoneActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            TextView textView = (TextView) BindPhoneActivity.this.findViewById(R$id.tv_request_code);
            C7234l.m30615c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SmsCode smsCode) {
            EditText editText = (EditText) BindPhoneActivity.this.findViewById(R$id.et_ver_code);
            C7234l.m30615c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            BindPhoneActivity.this.f22051u = new CountDownTimerC5975a(BindPhoneActivity.this, 60000L);
            CountDownTimer countDownTimer = BindPhoneActivity.this.f22051u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1465z.m7463e(BindPhoneActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c */
    /* loaded from: classes.dex */
    public static final class C5976c extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5977a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f22057b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5977a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f22057b = bindPhoneActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21677d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21677d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22057b.m26192P0();
            }
        }

        C5976c() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21676d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21676d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5977a(BindPhoneActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d */
    /* loaded from: classes.dex */
    public static final class C5978d extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5979a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f22059b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5979a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f22059b = bindPhoneActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21679d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21679d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22059b.m26192P0();
            }
        }

        C5978d() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21678d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21678d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5979a(BindPhoneActivity.this));
        }
    }

    /* renamed from: J0 */
    private final void m26186J0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1444i.m7375h(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5456i.m24297b().mo21029c0(str, str2).mo24599k(C1459v.m7423e(this)).mo24598d(new C5973a(str, this));
        }
    }

    /* renamed from: K0 */
    private final void m26187K0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(this, "手机号不能为空");
        } else if (!C1444i.m7375h(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5456i.m24297b().mo21058r(str, str2, 1).mo24599k(C1459v.m7424f(this)).mo24598d(new C5974b());
        }
    }

    /* renamed from: L0 */
    private final void m26188L0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
    }

    /* renamed from: M0 */
    private final void m26189M0() {
        if (getIntent().getIntExtra("type", 0) == 1) {
            mo12191z0().setVisibility(0);
            mo12191z0().setText("跳过");
            mo12191z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneActivity.m26190N0(BindPhoneActivity.this, view);
                }
            });
        }
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7234l.m30616d(editText, "et_number");
        C5508k.m24452b(editText, new C5976c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7234l.m30616d(editText2, "et_ver_code");
        C5508k.m24452b(editText2, new C5978d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m26190N0(BindPhoneActivity bindPhoneActivity, View view) {
        C7234l.m30617e(bindPhoneActivity, "this$0");
        bindPhoneActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public final void m26192P0() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7234l.m30616d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7234l.m30616d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                int i = R$id.btn_login;
                Button button = (Button) findViewById(i);
                C7234l.m30615c(button);
                button.setEnabled(true);
                Button button2 = (Button) findViewById(i);
                C7234l.m30615c(button2);
                button2.setClickable(true);
                return;
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7234l.m30615c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7234l.m30615c(button4);
        button4.setClickable(false);
    }

    @Override // android.app.Activity
    public void finish() {
        C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
        setResult(-1);
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m26186J0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7234l.m30615c(textView);
            if (!C7234l.m30613a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7234l.m30615c(editText);
            m26187K0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bind_phone);
        mo12187B0(findViewById(R.id.toolbar));
        m26189M0();
        mo12190F0("绑定手机号");
        m26188L0();
    }
}
