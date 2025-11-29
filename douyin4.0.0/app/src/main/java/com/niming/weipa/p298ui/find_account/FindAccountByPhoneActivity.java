package com.niming.weipa.p298ui.find_account;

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
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.FireBaseUtil;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity */
/* loaded from: classes2.dex */
public class FindAccountByPhoneActivity extends BaseActivity {

    /* renamed from: d */
    private String f29779d;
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
    private String f29778c = "abcdefg";

    /* renamed from: a */
    TextWatcher f29776a = new TextWatcher() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FindAccountByPhoneActivity.this.m10676a();
            FindAccountByPhoneActivity.this.m10671b();
        }
    };

    /* renamed from: e */
    private boolean f29780e = false;

    /* renamed from: f */
    private int f29781f = 60;

    /* renamed from: b */
    Handler f29777b = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.2
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                FindAccountByPhoneActivity.this.m10668c();
                FindAccountByPhoneActivity.m10665d(FindAccountByPhoneActivity.this);
                if (FindAccountByPhoneActivity.this.f29781f >= 0) {
                    FindAccountByPhoneActivity.this.f29777b.sendEmptyMessageDelayed(1, 1000L);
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
    static /* synthetic */ int m10665d(FindAccountByPhoneActivity findAccountByPhoneActivity) {
        int i = findAccountByPhoneActivity.f29781f;
        findAccountByPhoneActivity.f29781f = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m10675a(Context context) {
        context.startActivity(new Intent(context, FindAccountByPhoneActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView);
        this.titleView.m11729c();
        this.etAccount.addTextChangedListener(this.f29776a);
        this.etValidate.addTextChangedListener(this.f29776a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10676a() {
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
    public void m10671b() {
        String obj = this.etAccount.getText().toString();
        this.etValidate.getText().toString();
        if (this.f29780e) {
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
    public void m10668c() {
        String str;
        TextView textView = this.tvGetCode;
        if (textView != null) {
            String string = getString(R.string.login_verification_code_retry);
            Object[] objArr = new Object[1];
            if (this.f29781f > 0) {
                str = this.f29781f + "s";
            } else {
                str = "";
            }
            objArr[0] = str;
            textView.setText(String.format(string, objArr));
            if (this.f29781f <= 0) {
                this.f29780e = false;
                this.tvGetCode.setEnabled(true);
                return;
            }
            this.f29780e = true;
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
            m10664e();
        } else if (id == R.id.tv_login) {
            m10666d();
        }
    }

    /* renamed from: d */
    private void m10666d() {
        String obj = this.etAccount.getText().toString();
        String obj2 = this.etValidate.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30055a("请填写手机号码");
        } else if (TextUtils.isEmpty(obj2)) {
            ToastUtils.m30055a("请填写验证码");
        } else {
            HttpHelper2.m11293a().m11262a(obj, obj2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.3
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FireBaseUtil.m6459a().m6453b("通过手机号码找回账号");
                        ToastUtils.m30055a("绑定成功");
                        EventUtils.m12180c(new RefreshEvent(8));
                        FindAccountByPhoneActivity.this.finish();
                        return;
                    }
                    ToastUtils.m30055a("绑定失败");
                }
            }.setLoadingListener(this, "绑定中"));
        }
    }

    /* renamed from: e */
    private void m10664e() {
        String obj = this.etAccount.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30055a("请填写手机号码");
        } else if (!RegexUtils.m30572a(obj)) {
            ToastUtils.m30055a("請輸入正確的手機號");
        } else {
            HttpHelper2.m11293a().m11173o(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity.4
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FindAccountByPhoneActivity.this.f29778c = result.getResultStr("verification_key");
                        FindAccountByPhoneActivity.this.f29779d = result.getResultStr("verification_code");
                        FindAccountByPhoneActivity.this.f29781f = 60;
                        FindAccountByPhoneActivity.this.f29777b.sendEmptyMessage(1);
                        return;
                    }
                    ToastUtils.m30055a("請求驗證碼失敗");
                }
            }.setLoadingListener(this, "請求驗證碼"));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f29777b.removeMessages(1);
    }
}
