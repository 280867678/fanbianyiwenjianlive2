package com.niming.weipa.p298ui.login;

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
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.login.LoginActivity */
/* loaded from: classes2.dex */
public class LoginActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f31113a = 1;

    /* renamed from: b */
    public static final int f31114b = 2;

    /* renamed from: c */
    public static final int f31115c = 3;
    @BindView(R.id.et_account)
    ClearAbleEditText etAccount;
    @BindView(R.id.et_validate)
    ClearAbleEditText etValidate;

    /* renamed from: g */
    private String f31119g;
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
    private String f31118f = "abcdefg";

    /* renamed from: h */
    private int f31120h = 1;

    /* renamed from: d */
    TextWatcher f31116d = new TextWatcher() { // from class: com.niming.weipa.ui.login.LoginActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginActivity.this.m8684a();
            LoginActivity.this.m8678b();
        }
    };

    /* renamed from: i */
    private boolean f31121i = false;

    /* renamed from: j */
    private int f31122j = 60;

    /* renamed from: e */
    Handler f31117e = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.login.LoginActivity.2
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                LoginActivity.this.m8675c();
                LoginActivity.m8672d(LoginActivity.this);
                if (LoginActivity.this.f31122j >= 0) {
                    LoginActivity.this.f31117e.sendEmptyMessageDelayed(1, 1000L);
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
    static /* synthetic */ int m8672d(LoginActivity loginActivity) {
        int i = loginActivity.f31122j;
        loginActivity.f31122j = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m8682a(Context context, int i) {
        Intent intent = new Intent(context, LoginActivity.class);
        intent.putExtra("loginFrom", i);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f31120h = getIntent().getIntExtra("loginFrom", this.f31120h);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView);
        this.titleView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.titleView.m11729c();
        m8683a(this.f31120h);
        this.etAccount.addTextChangedListener(this.f31116d);
        this.etValidate.addTextChangedListener(this.f31116d);
        if (this.f31120h == 3) {
            UserInfo2 userInfo2 = getUserInfo2();
            this.ivTitle.setText("解除绑定");
            this.etAccount.setText(userInfo2.getBind_mobile());
            this.etAccount.setTextColor(getResources().getColor(R.color.color_text_gray));
            this.etAccount.setEnabled(false);
        }
    }

    /* renamed from: a */
    private void m8683a(int i) {
        switch (i) {
            case 1:
                this.tvLogin.setText("手机号码登录");
                return;
            case 2:
                this.tvLogin.setText("绑定手机号码");
                return;
            case 3:
                this.tvLogin.setText("解除绑定");
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8684a() {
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
    public void m8678b() {
        String obj = this.etAccount.getText().toString();
        this.etValidate.getText().toString();
        if (this.f31121i) {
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
    public void m8675c() {
        String str;
        TextView textView = this.tvGetCode;
        if (textView != null) {
            String string = getString(R.string.login_verification_code_retry);
            Object[] objArr = new Object[1];
            if (this.f31122j > 0) {
                str = this.f31122j + "s";
            } else {
                str = "";
            }
            objArr[0] = str;
            textView.setText(String.format(string, objArr));
            if (this.f31122j <= 0) {
                this.f31121i = false;
                this.tvGetCode.setEnabled(true);
                return;
            }
            this.f31121i = true;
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
            m8671e();
        } else if (id == R.id.tv_login) {
            m8673d();
        }
    }

    /* renamed from: d */
    private void m8673d() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30055a("请填写手机号码");
        } else if (TextUtils.isEmpty(obj2)) {
            ToastUtils.m30055a("请填写验证码");
        } else {
            int i = this.f31120h;
            if (i == 3) {
                HttpHelper2.m11293a().m11244b(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.3
                    @Override // com.niming.weipa.p296d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            ToastUtils.m30055a("解除绑定成功");
                            EventUtils.m12180c(new RefreshEvent(28));
                            LoginActivity.this.finish();
                            return;
                        }
                        ToastUtils.m30055a(result.getMessage());
                    }
                }.setLoadingListener(this, "解除绑定中"));
            } else {
                HttpHelper2.m11293a().m11262a(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.4
                    @Override // com.niming.weipa.p296d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            ToastUtils.m30055a("操作成功");
                            EventUtils.m12180c(new RefreshEvent(8));
                            LoginActivity.this.finish();
                            return;
                        }
                        ToastUtils.m30055a(result.getMessage());
                    }
                }.setLoadingListener(this, i == 1 ? "绑定中" : "找回中"));
            }
        }
    }

    /* renamed from: e */
    private void m8671e() {
        String obj = this.etAccount.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30055a("请填写手机号码");
        } else if (!RegexUtils.m30572a(obj)) {
            ToastUtils.m30055a("请输入正确的手机号");
        } else {
            HttpHelper2.m11293a().m11173o(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.login.LoginActivity.5
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        LoginActivity.this.f31118f = result.getResultStr("verification_key");
                        LoginActivity.this.f31119g = result.getResultStr("verification_code");
                        LoginActivity.this.f31122j = 60;
                        LoginActivity.this.f31117e.sendEmptyMessage(1);
                        return;
                    }
                    ToastUtils.m30055a(result.getMessage());
                }
            }.setLoadingListener(this, "请求验证码"));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31117e.removeMessages(1);
    }
}
