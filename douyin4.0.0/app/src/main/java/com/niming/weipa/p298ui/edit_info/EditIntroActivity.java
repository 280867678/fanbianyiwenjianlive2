package com.niming.weipa.p298ui.edit_info;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import cc.shinichi.library.p074b.p075a.p081f.ToastUtil;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.edit_info.EditIntroActivity */
/* loaded from: classes2.dex */
public class EditIntroActivity extends BaseActivity {

    /* renamed from: a */
    private String f29570a;

    /* renamed from: b */
    private boolean f29571b = false;
    @BindView(R.id.etEditProfileIntro)
    EditText etEditProfileIntro;
    @BindView(R.id.title_view)
    TitleView title_view;
    @BindView(R.id.tvTextNum)
    TextView tvTextNum;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_edit_intro;
    }

    /* renamed from: a */
    public static void m10852a(Context context, String str) {
        Intent intent = new Intent(context, EditIntroActivity.class);
        intent.putExtra("profileIntro", str);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f29570a = getIntent().getStringExtra("profileIntro");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title_view, "修改简介");
        this.title_view.m11733a("保存", new View.OnClickListener() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EditIntroActivity.this.m10849a(EditIntroActivity.this.etEditProfileIntro.getText().toString().trim());
            }
        });
        this.title_view.getBackLayout().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EditIntroActivity.this.onBackPressed();
            }
        });
        m10848b();
        m10847c();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getUserInfo2().getIntro().equals(this.etEditProfileIntro.getText().toString().trim())) {
            super.onBackPressed();
        } else {
            m10853a();
        }
    }

    /* renamed from: a */
    private void m10853a() {
        AlterDialogFragment.f29350e.m11122a("是否保存修改", "保存", "取消").m11137b(new AlterDialogFragment.AbstractC5261b() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.3
            @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
            /* renamed from: a */
            public void mo6425a() {
                EditIntroActivity.this.m10849a(EditIntroActivity.this.etEditProfileIntro.getText().toString().trim());
            }

            @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
            /* renamed from: b */
            public void mo6424b() {
                EditIntroActivity.this.finish();
            }
        }).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* renamed from: b */
    private void m10848b() {
        this.etEditProfileIntro.setText(this.f29570a);
        this.etEditProfileIntro.setSelection(this.f29570a.length());
        this.etEditProfileIntro.setFocusable(true);
        this.etEditProfileIntro.setFocusableInTouchMode(true);
        this.etEditProfileIntro.requestFocus();
        this.activity.getWindow().setSoftInputMode(5);
        TextView textView = this.tvTextNum;
        textView.setText(this.f29570a.length() + "/100");
    }

    /* renamed from: c */
    private void m10847c() {
        this.etEditProfileIntro.addTextChangedListener(new TextWatcher() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextView textView = EditIntroActivity.this.tvTextNum;
                textView.setText(charSequence.length() + "/100");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10849a(final String str) {
        HttpHelper2.m11293a().m11217e(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.5
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    UserInfo2 userInfo2 = EditIntroActivity.this.getUserInfo2();
                    userInfo2.setIntro(str);
                    EditIntroActivity.this.updateUserInfo2(userInfo2);
                    EditIntroActivity.this.finish();
                    return;
                }
                ToastUtil.m34062a().m34061a(EditIntroActivity.this.activity, result.getMessage());
            }
        });
    }
}
