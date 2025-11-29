package co.tinode.tindroid;

import android.graphics.Color;
import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tindroid.PwdNewActivity;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import p477jc.mall.p487e.AbstractC18988e;
import p477jc.mall.p487e.C18989f;
import p477jc.mall.p488f.AbstractC18999f;

/* loaded from: classes2.dex */
public class PwdNewActivity extends JCCoreBasicActivity implements AbstractC18999f {

    /* renamed from: a */
    public Toolbar f3831a;

    /* renamed from: b */
    public TextView f3832b;

    /* renamed from: c */
    public TextView f3833c;

    /* renamed from: d */
    public EditText f3834d;

    /* renamed from: e */
    public EditText f3835e;

    /* renamed from: f */
    public TextView f3836f;

    /* renamed from: g */
    public AbstractC18988e f3837g;

    /* renamed from: a */
    public void m68521a(int i) {
        if (i == 1) {
            showWaitDialog();
        } else {
            hideWwatDialog();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput();
        super.finish();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_pwd_new);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3831a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("设置交易密码");
        this.f3837g = new C18989f(this);
        this.f3832b = (TextView) findViewById(C1528R.C1531id.tv_inputPassword_title);
        this.f3833c = (TextView) findViewById(C1528R.C1531id.tv_inputPasswordAgain_title);
        this.f3832b.setText(JCUIInterface.getInstance().richTextViewStar("输入密码*：", Color.parseColor("#FF5224")));
        this.f3833c.setText(JCUIInterface.getInstance().richTextViewStar("再次确认密码*：", Color.parseColor("#FF5224")));
        this.f3834d = (EditText) findViewById(C1528R.C1531id.et_inputPassword);
        this.f3835e = (EditText) findViewById(C1528R.C1531id.et_inputPasswordAgain);
        this.f3836f = (TextView) findViewById(C1528R.C1531id.tv_submitData);
        this.f3834d.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.PwdNewActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                TextView textView;
                if (charSequence.length() > 8) {
                    textView = PwdNewActivity.this.f3836f;
                    z = true;
                } else {
                    textView = PwdNewActivity.this.f3836f;
                    z = false;
                }
                textView.setEnabled(z);
            }
        });
        this.f3836f.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.PwdNewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                PwdNewActivity pwdNewActivity = PwdNewActivity.this;
                String trim = pwdNewActivity.f3834d.getText().toString().trim();
                String trim2 = pwdNewActivity.f3835e.getText().toString().trim();
                if (JCCoreHttpInterface.isNull(trim) || JCCoreHttpInterface.isNull(trim2)) {
                    JCCoreApplication.showJcToast("密码不能为空！");
                    return;
                }
                if (!trim.equals(trim2)) {
                    str = "两次密码不一致！";
                } else if (!trim.matches(JCCoreInterface.PW_PATTERN)) {
                    str = "密码需要包含大小写英文字母和数字，长度大于8位小于32位。！";
                } else {
                    final C18989f fVar = (C18989f) pwdNewActivity.f3837g;
                    ((PwdNewActivity) fVar.f59592a).m68521a(1);
                    JCUIInterface.getInstance().jcSetPassword(trim, new RequestCallback() { // from class: co.tinode.tindroid.presenter.PwdNewPresenterImpl$1
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i, String str2, ResponseBean responseBean) {
                            JCCoreApplication.showJcToast(str2);
                            ((PwdNewActivity) C18989f.this.f59592a).m68521a(0);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean) {
                            JCCoreInterface.getInstance().getJcCoreUserData().setBusPwd(true);
                            ((PwdNewActivity) C18989f.this.f59592a).m68521a(0);
                            PwdNewActivity pwdNewActivity2 = (PwdNewActivity) C18989f.this.f59592a;
                            if (pwdNewActivity2 != null) {
                                JCCoreApplication.showJcToast("设置交易密码成功！");
                                pwdNewActivity2.finish();
                                return;
                            }
                            throw null;
                        }
                    });
                    return;
                }
                JCCoreApplication.showJcToast(str);
            }
        });
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
