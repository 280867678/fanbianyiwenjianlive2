package com.limit.cache.p342ui.page.mine.user;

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
import com.basics.frame.widget.C3341f;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5554z;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity */
/* loaded from: classes.dex */
public final class BindPhoneActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f24203u;

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$a */
    /* loaded from: classes.dex */
    public static final class C6000a extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24204d;

        /* renamed from: e */
        final /* synthetic */ BindPhoneActivity f24205e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6000a(String str, BindPhoneActivity bindPhoneActivity) {
            super(bindPhoneActivity, true);
            this.f24204d = str;
            this.f24205e = bindPhoneActivity;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
            m14601h.setMobile(this.f24204d);
            ApplicationC5344b.f22811h.m14590s(m14601h);
            C1483z.m20581e(this.f24205e, "绑定手机号成功");
            C7786c.m177c().m168l(new BindPhoneEvent(this.f24204d));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b */
    /* loaded from: classes.dex */
    public static final class C6001b extends AbstractC5471c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$b$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC6002a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ BindPhoneActivity f24207a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC6002a(BindPhoneActivity bindPhoneActivity, long j) {
                super(j, 1000L);
                this.f24207a = bindPhoneActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                BindPhoneActivity bindPhoneActivity = this.f24207a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) bindPhoneActivity.findViewById(i);
                C7261l.m1865c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f24207a.findViewById(i);
                C7261l.m1865c(textView2);
                textView2.setText(this.f24207a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f24207a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C6001b() {
            super(BindPhoneActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            TextView textView = (TextView) BindPhoneActivity.this.findViewById(R$id.tv_request_code);
            C7261l.m1865c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SmsCode smsCode) {
            EditText editText = (EditText) BindPhoneActivity.this.findViewById(R$id.et_ver_code);
            C7261l.m1865c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            BindPhoneActivity.this.f24203u = new CountDownTimerC6002a(BindPhoneActivity.this, 60000L);
            CountDownTimer countDownTimer = BindPhoneActivity.this.f24203u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1483z.m20581e(BindPhoneActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c */
    /* loaded from: classes.dex */
    public static final class C6003c extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6004a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f24209b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6004a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f24209b = bindPhoneActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5643d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5643d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24209b.m5646P0();
            }
        }

        C6003c() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5644d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5644d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C6004a(BindPhoneActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d */
    /* loaded from: classes.dex */
    public static final class C6005d extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.user.BindPhoneActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6006a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ BindPhoneActivity f24211b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6006a(BindPhoneActivity bindPhoneActivity) {
                super(1);
                this.f24211b = bindPhoneActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5641d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5641d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24211b.m5646P0();
            }
        }

        C6005d() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5642d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5642d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C6006a(BindPhoneActivity.this));
        }
    }

    /* renamed from: J0 */
    private final void m5652J0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1462i.m20665h(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5482i.m7101b().m7162c0(str, str2).m2454k(C1477v.m20622e(this)).mo2376d(new C6000a(str, this));
        }
    }

    /* renamed from: K0 */
    private final void m5651K0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, "手机号不能为空");
        } else if (!C1462i.m20665h(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5482i.m7101b().m7133r(str, str2, 1).m2454k(C1477v.m20621f(this)).mo2376d(new C6001b());
        }
    }

    /* renamed from: L0 */
    private final void m5650L0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
    }

    /* renamed from: M0 */
    private final void m5649M0() {
        if (getIntent().getIntExtra("type", 0) == 1) {
            m14611z0().setVisibility(0);
            m14611z0().setText("跳过");
            m14611z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneActivity.m5648N0(BindPhoneActivity.this, view);
                }
            });
        }
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7261l.m1864d(editText, "et_number");
        C5534k.m6989b(editText, new C6003c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7261l.m1864d(editText2, "et_ver_code");
        C5534k.m6989b(editText2, new C6005d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m5648N0(BindPhoneActivity bindPhoneActivity, View view) {
        C7261l.m1863e(bindPhoneActivity, "this$0");
        bindPhoneActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public final void m5646P0() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7261l.m1864d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7261l.m1864d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                int i = R$id.btn_login;
                Button button = (Button) findViewById(i);
                C7261l.m1865c(button);
                button.setEnabled(true);
                Button button2 = (Button) findViewById(i);
                C7261l.m1865c(button2);
                button2.setClickable(true);
                return;
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7261l.m1865c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7261l.m1865c(button4);
        button4.setClickable(false);
    }

    @Override // android.app.Activity
    public void finish() {
        C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m5652J0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7261l.m1865c(textView);
            if (!C7261l.m1867a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7261l.m1865c(editText);
            m5651K0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bind_phone);
        m14616B0(findViewById(R.id.toolbar));
        m5649M0();
        m14612F0("绑定手机号");
        m5650L0();
    }
}
