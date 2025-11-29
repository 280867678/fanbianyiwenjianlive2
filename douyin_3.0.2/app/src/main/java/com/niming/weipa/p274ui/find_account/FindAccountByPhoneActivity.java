package com.niming.weipa.p274ui.find_account;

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
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.FireBaseUtil;

/* renamed from: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity */
/* loaded from: classes2.dex */
public class FindAccountByPhoneActivity extends BaseActivity {

    /* renamed from: d */
    private String f27374d;
    @BindView(R.id.et_account)
    ClearAbleEditText etAccount;
    @BindView(R.id.et_validate)
    ClearAbleEditText etValidate;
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

    /* renamed from: c */
    private String f27373c = "abcdefg";

    /* renamed from: a */
    TextWatcher f27371a = new TextWatcher() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FindAccountByPhoneActivity.this.m8528a();
            FindAccountByPhoneActivity.this.m8523b();
        }
    };

    /* renamed from: e */
    private boolean f27375e = false;

    /* renamed from: f */
    private int f27376f = 60;

    /* renamed from: b */
    Handler f27372b = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.2
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                FindAccountByPhoneActivity.this.m8520c();
                FindAccountByPhoneActivity.m8517d(FindAccountByPhoneActivity.this);
                if (FindAccountByPhoneActivity.this.f27376f >= 0) {
                    FindAccountByPhoneActivity.this.f27372b.sendEmptyMessageDelayed(1, 1000L);
                }
            }
            return true;
        }
    });

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_find_account_phone;
    }

    /* renamed from: d */
    static /* synthetic */ int m8517d(FindAccountByPhoneActivity findAccountByPhoneActivity) {
        int i = findAccountByPhoneActivity.f27376f;
        findAccountByPhoneActivity.f27376f = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m8527a(Context context) {
        context.startActivity(new Intent(context, FindAccountByPhoneActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView);
        this.titleView.m9349c();
        this.etAccount.addTextChangedListener(this.f27371a);
        this.etValidate.addTextChangedListener(this.f27371a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8528a() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2)) {
            this.tvLogin.setEnabled(false);
        } else {
            this.tvLogin.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8523b() {
        String obj = this.etAccount.getText().toString();
        this.etValidate.getText().toString();
        if (this.f27375e) {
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
    public void m8520c() {
        String str;
        TextView textView = this.tvGetCode;
        if (textView != null) {
            String string = getString(R.string.login_verification_code_retry);
            Object[] objArr = new Object[1];
            if (this.f27376f > 0) {
                str = this.f27376f + "s";
            } else {
                str = "";
            }
            objArr[0] = str;
            textView.setText(String.format(string, objArr));
            if (this.f27376f <= 0) {
                this.f27375e = false;
                this.tvGetCode.setEnabled(true);
                return;
            }
            this.f27375e = true;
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
            m8516e();
        } else if (id == R.id.tv_login) {
            m8518d();
        }
    }

    /* renamed from: d */
    private void m8518d() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m26597a("请填写手机号码");
        } else if (TextUtils.isEmpty(obj2)) {
            ToastUtils.m26597a("请填写验证码");
        } else {
            HttpHelper2.m8877a().m8863a(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.3
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FireBaseUtil.m6407a().m6401b("通过手机号码找回账号");
                        ToastUtils.m26597a("绑定成功");
                        EventUtils.m9790c(new RefreshEvent(8));
                        FindAccountByPhoneActivity.this.finish();
                        return;
                    }
                    ToastUtils.m26597a("绑定失败");
                }
            }.setLoadingListener(this, "绑定中"));
        }
    }

    /* renamed from: e */
    private void m8516e() {
        String obj = this.etAccount.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m26597a("请填写手机号码");
        } else if (!RegexUtils.m27004a(obj)) {
            ToastUtils.m26597a("請輸入正確的手機號");
        } else {
            HttpHelper2.m8877a().m8812l(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.4
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FindAccountByPhoneActivity.this.f27373c = result.getResultStr("verification_key");
                        FindAccountByPhoneActivity.this.f27374d = result.getResultStr("verification_code");
                        FindAccountByPhoneActivity.this.f27376f = 60;
                        FindAccountByPhoneActivity.this.f27372b.sendEmptyMessage(1);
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
        this.f27372b.removeMessages(1);
    }
}
