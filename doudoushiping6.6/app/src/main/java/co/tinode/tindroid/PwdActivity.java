package co.tinode.tindroid;

import android.graphics.Color;
import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tindroid.PwdActivity;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import p477jc.mall.p487e.AbstractC18990g;
import p477jc.mall.p487e.C18991h;
import p477jc.mall.p488f.AbstractC19000g;

/* loaded from: classes2.dex */
public class PwdActivity extends JCCoreBasicActivity implements AbstractC19000g {

    /* renamed from: a */
    public Toolbar f3820a;

    /* renamed from: b */
    public TextView f3821b;

    /* renamed from: c */
    public TextView f3822c;

    /* renamed from: d */
    public TextView f3823d;

    /* renamed from: e */
    public EditText f3824e;

    /* renamed from: f */
    public EditText f3825f;

    /* renamed from: g */
    public EditText f3826g;

    /* renamed from: h */
    public TextView f3827h;

    /* renamed from: i */
    public AbstractC18990g f3828i;

    /* renamed from: j */
    public int f3829j = 0;

    /* renamed from: k */
    public int f3830k = 0;

    /* renamed from: a */
    public void m68522a(int i) {
        if (i == 1) {
            showWaitDialog();
        } else {
            hideWwatDialog();
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_pwd);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3820a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("修改交易密码");
        this.f3828i = new C18991h(this);
        this.f3821b = (TextView) findViewById(C1528R.C1531id.tv_oldPassword_title);
        this.f3822c = (TextView) findViewById(C1528R.C1531id.tv_inputPassword_title);
        this.f3823d = (TextView) findViewById(C1528R.C1531id.tv_inputPasswordAgain_title);
        this.f3821b.setText(JCUIInterface.getInstance().richTextViewStar("输入原密码*：", Color.parseColor("#FF5224")));
        this.f3822c.setText(JCUIInterface.getInstance().richTextViewStar("输入密码*：", Color.parseColor("#FF5224")));
        this.f3823d.setText(JCUIInterface.getInstance().richTextViewStar("再次确认密码*：", Color.parseColor("#FF5224")));
        this.f3824e = (EditText) findViewById(C1528R.C1531id.et_oldPassword);
        this.f3825f = (EditText) findViewById(C1528R.C1531id.et_inputPassword);
        this.f3826g = (EditText) findViewById(C1528R.C1531id.et_inputPasswordAgain);
        this.f3827h = (TextView) findViewById(C1528R.C1531id.tv_submitData);
        this.f3824e.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.PwdActivity.1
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
                PwdActivity.this.f3829j = charSequence.length();
                PwdActivity pwdActivity = PwdActivity.this;
                if (pwdActivity.f3829j <= 8 || pwdActivity.f3830k <= 8) {
                    textView = PwdActivity.this.f3827h;
                    z = false;
                } else {
                    textView = pwdActivity.f3827h;
                    z = true;
                }
                textView.setEnabled(z);
            }
        });
        this.f3825f.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.PwdActivity.2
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
                PwdActivity.this.f3830k = charSequence.length();
                PwdActivity pwdActivity = PwdActivity.this;
                if (pwdActivity.f3830k <= 8 || pwdActivity.f3829j <= 8) {
                    textView = PwdActivity.this.f3827h;
                    z = false;
                } else {
                    textView = pwdActivity.f3827h;
                    z = true;
                }
                textView.setEnabled(z);
            }
        });
        this.f3827h.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.PwdActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                PwdActivity pwdActivity = PwdActivity.this;
                String trim = pwdActivity.f3824e.getText().toString().trim();
                if (JCCoreHttpInterface.isNull(trim)) {
                    str = "原密码不能为空！";
                } else {
                    String trim2 = pwdActivity.f3825f.getText().toString().trim();
                    String trim3 = pwdActivity.f3826g.getText().toString().trim();
                    if (JCCoreHttpInterface.isNull(trim2) || JCCoreHttpInterface.isNull(trim3)) {
                        JCCoreApplication.showJcToast("密码不能为空！");
                        return;
                    } else if (!trim2.equals(trim3)) {
                        str = "两次密码不一致！";
                    } else if (!trim2.matches(JCCoreInterface.PW_PATTERN)) {
                        str = "密码需要包含大小写英文字母和数字，长度大于8位小于32位。！";
                    } else {
                        final C18991h hVar = (C18991h) pwdActivity.f3828i;
                        ((PwdActivity) hVar.f59593a).m68522a(1);
                        JCUIInterface.getInstance().jcUpdatePassword(trim, trim2, new RequestCallback() { // from class: co.tinode.tindroid.presenter.PwdPresenterImpl$1
                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onFailure(int i, String str2, ResponseBean responseBean) {
                                JCCoreApplication.showJcToast(str2);
                                ((PwdActivity) C18991h.this.f59593a).m68522a(0);
                            }

                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onSuccess(ResponseBean responseBean) {
                                ((PwdActivity) C18991h.this.f59593a).m68522a(0);
                                PwdActivity pwdActivity2 = (PwdActivity) C18991h.this.f59593a;
                                if (pwdActivity2 != null) {
                                    JCCoreApplication.showJcToast("修改交易密码成功！");
                                    pwdActivity2.finish();
                                    return;
                                }
                                throw null;
                            }
                        });
                        return;
                    }
                }
                JCCoreApplication.showJcToast(str);
            }
        });
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hideSoftInput();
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
