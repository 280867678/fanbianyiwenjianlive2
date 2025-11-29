package com.niming.weipa.p274ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.FireBaseUtil;

/* renamed from: com.niming.weipa.ui.login.LoginActivity */
/* loaded from: classes2.dex */
public class LoginActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f28102a = 1;

    /* renamed from: b */
    public static final int f28103b = 2;

    /* renamed from: c */
    public static final int f28104c = 3;
    @BindView(R.id.et_account)
    ClearAbleEditText etAccount;
    @BindView(R.id.et_validate)
    ClearAbleEditText etValidate;

    /* renamed from: g */
    private String f28108g;
    @BindView(R.id.ivTitle)
    TextView ivTitle;
    @BindView(R.id.rl_account)
    RelativeLayout rlAccount;
    @BindView(R.id.rl_validate)
    RelativeLayout rlValidate;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_country_code)
    TextView tvCountryCode;
    @BindView(R.id.tv_get_code)
    TextView tvGetCode;
    @BindView(R.id.tv_login)
    TextView tvLogin;

    /* renamed from: f */
    private String f28107f = "abcdefg";

    /* renamed from: h */
    private int f28109h = 1;

    /* renamed from: d */
    TextWatcher f28105d = new TextWatcher() { // from class: com.niming.weipa.ui.login.LoginActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginActivity.this.m7674a();
            LoginActivity.this.m7668b();
        }
    };

    /* renamed from: i */
    private boolean f28110i = false;

    /* renamed from: j */
    private int f28111j = 60;

    /* renamed from: e */
    Handler f28106e = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.login.LoginActivity.2
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                LoginActivity.this.m7665c();
                LoginActivity.m7662d(LoginActivity.this);
                if (LoginActivity.this.f28111j >= 0) {
                    LoginActivity.this.f28106e.sendEmptyMessageDelayed(1, 1000L);
                }
            }
            return true;
        }
    });

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_login;
    }

    /* renamed from: d */
    static /* synthetic */ int m7662d(LoginActivity loginActivity) {
        int i = loginActivity.f28111j;
        loginActivity.f28111j = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m7672a(Context context, int i) {
        Intent intent = new Intent(context, LoginActivity.class);
        intent.putExtra("loginFrom", i);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28109h = getIntent().getIntExtra("loginFrom", this.f28109h);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView);
        this.titleView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.titleView.m9349c();
        m7673a(this.f28109h);
        this.etAccount.addTextChangedListener(this.f28105d);
        this.etValidate.addTextChangedListener(this.f28105d);
        if (this.f28109h == 3) {
            UserInfo2 userInfo2 = getUserInfo2();
            this.ivTitle.setText("解除綁定");
            this.etAccount.setText(userInfo2.getBind_mobile());
            this.etAccount.setTextColor(getResources().getColor(R.color.color_text_gray));
            this.etAccount.setEnabled(false);
        }
    }

    /* renamed from: a */
    private void m7673a(int i) {
        switch (i) {
            case 1:
                this.tvLogin.setText("手機號碼登錄");
                return;
            case 2:
                this.tvLogin.setText("綁定手機號碼");
                return;
            case 3:
                this.tvLogin.setText("解除綁定");
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7674a() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2)) {
            this.tvLogin.setEnabled(false);
            this.tvLogin.setTextColor(getResources().getColor(R.color.color_text_gray));
            return;
        }
        this.tvLogin.setEnabled(true);
        this.tvLogin.setTextColor(getResources().getColor(R.color.white));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7668b() {
        String obj = this.etAccount.getText().toString();
        this.etValidate.getText().toString();
        if (this.f28110i) {
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            this.tvGetCode.setEnabled(false);
        } else {
            this.tvGetCode.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7665c() {
        String str;
        TextView textView = this.tvGetCode;
        if (textView != null) {
            String string = getString(R.string.login_verification_code_retry);
            Object[] objArr = new Object[1];
            if (this.f28111j > 0) {
                str = this.f28111j + "s";
            } else {
                str = "";
            }
            objArr[0] = str;
            textView.setText(String.format(string, objArr));
            if (this.f28111j <= 0) {
                this.f28110i = false;
                this.tvGetCode.setEnabled(true);
                return;
            }
            this.f28110i = true;
            this.tvGetCode.setEnabled(false);
        }
    }

    @OnClick({R.id.tv_country_code, R.id.tv_get_code, R.id.tv_login})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.tv_country_code) {
            return;
        }
        if (id == R.id.tv_get_code) {
            m7661e();
        } else if (id == R.id.tv_login) {
            m7663d();
        }
    }

    /* renamed from: d */
    private void m7663d() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m26597a("請填寫手機號碼");
        } else if (TextUtils.isEmpty(obj2)) {
            ToastUtils.m26597a("請填寫驗證碼");
        } else if (this.f28109h == 3) {
            HttpHelper2.m8877a().m8853b(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.3
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FireBaseUtil.m6407a().m6401b("解除绑定手机号");
                        ToastUtils.m26597a("解除綁定成功");
                        EventUtils.m9790c(new RefreshEvent(28));
                        LoginActivity.this.finish();
                        return;
                    }
                    ToastUtils.m26597a("綁定失敗");
                }
            }.setLoadingListener(this, "綁定中"));
        } else {
            HttpHelper2.m8877a().m8863a(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.4
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FireBaseUtil.m6407a().m6401b("绑定手机号");
                        ToastUtils.m26597a("綁定成功");
                        EventUtils.m9790c(new RefreshEvent(8));
                        LoginActivity.this.finish();
                        return;
                    }
                    ToastUtils.m26597a("綁定失敗");
                }
            }.setLoadingListener(this, "綁定中"));
        }
    }

    /* renamed from: e */
    private void m7661e() {
        String obj = this.etAccount.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m26597a("請填寫手機號碼");
        } else if (!RegexUtils.m27004a(obj)) {
            ToastUtils.m26597a("請輸入正確的手機號");
        } else {
            HttpHelper2.m8877a().m8812l(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.5
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        LoginActivity.this.f28107f = result.getResultStr("verification_key");
                        LoginActivity.this.f28108g = result.getResultStr("verification_code");
                        LoginActivity.this.f28111j = 60;
                        LoginActivity.this.f28106e.sendEmptyMessage(1);
                        return;
                    }
                    ToastUtils.m26597a("請求驗證碼失敗");
                }
            }.setLoadingListener(this, "請求驗證碼"));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f28106e.removeMessages(1);
    }
}
