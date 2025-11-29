package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.PwdEditText;

/* loaded from: classes2.dex */
public class YoungModePasswordActivity extends BaseActivity {
    private static final String IS_INPUT_PASSWORD = "from_type";
    @BindView
    TextView mDesTv;
    private String mLastPassword = "";
    @BindView
    TextView mOptionTv;
    @BindView
    PwdEditText mPassCodeEt;
    @BindView
    TextView mTitlePasswordTv;

    public static void startYoungPasswordActivity(Context context, boolean z) {
        Intent intent = new Intent(context, YoungModePasswordActivity.class);
        intent.putExtra(IS_INPUT_PASSWORD, z);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_young_mode_password_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.verify_password);
        this.mHeadLineV.setVisibility(4);
        initStart();
        showSoftInput();
    }

    private void initStart() {
        if (getIntent().getBooleanExtra(IS_INPUT_PASSWORD, false)) {
            this.mDesTv.setText(getString(R.string.close_password_des));
            this.mOptionTv.setText(getString(R.string.confirm));
        }
        this.mPassCodeEt.setOnTextChangeListeven(new PwdEditText.AbstractC6104a() { // from class: com.wasai.apk.activity.YoungModePasswordActivity.1
            @Override // com.wasai.apk.view.PwdEditText.AbstractC6104a
            /* renamed from: a */
            public void mo3629a(String str) {
                if (!TextUtils.isEmpty(str) && str.length() >= 4) {
                    YoungModePasswordActivity.this.hideSoft();
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.option_tv) {
            doOption();
        }
    }

    private void doOption() {
        String trim = this.mPassCodeEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() == 0) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_password);
        } else if (trim.length() < 4) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_long_password);
        } else {
            String trim2 = this.mOptionTv.getText().toString().trim();
            if (trim2.equals(getString(R.string.next_step))) {
                this.mLastPassword = trim;
                this.mTitlePasswordTv.setText(getString(R.string.please_input_password_again));
                this.mOptionTv.setText(getString(R.string.finish));
                this.mPassCodeEt.m3632a();
                showSoftInput();
            } else if (trim2.equals(getString(R.string.finish))) {
                if (!TextUtils.equals(this.mLastPassword, trim)) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.password_wrong);
                    return;
                }
                SharedPreferenceHelper.m4322i(getApplicationContext(), trim);
                finish();
            } else if (!trim2.equals(getString(R.string.confirm))) {
            } else {
                if (!TextUtils.equals(SharedPreferenceHelper.m4315m(getApplicationContext()), trim)) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_password);
                    return;
                }
                SharedPreferenceHelper.m4322i(getApplicationContext(), "");
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSoft() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (inputMethodManager != null && this.mPassCodeEt != null) {
                inputMethodManager.hideSoftInputFromWindow(this.mPassCodeEt.getWindowToken(), 0);
                this.mPassCodeEt.clearFocus();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showSoftInput() {
        try {
            getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.YoungModePasswordActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager inputMethodManager = (InputMethodManager) YoungModePasswordActivity.this.getSystemService("input_method");
                    if (inputMethodManager != null && YoungModePasswordActivity.this.mPassCodeEt != null && YoungModePasswordActivity.this.mPassCodeEt.requestFocus()) {
                        inputMethodManager.showSoftInput(YoungModePasswordActivity.this.mPassCodeEt, 0);
                    }
                }
            }, 200L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
