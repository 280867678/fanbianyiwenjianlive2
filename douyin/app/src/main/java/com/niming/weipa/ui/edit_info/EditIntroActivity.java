package com.niming.weipa.ui.edit_info;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EditIntroActivity extends BaseActivity {
    @BindView(R.id.etEditProfileIntro)
    EditText etEditProfileIntro;
    private String o0;
    private boolean p0 = false;
    @BindView(R.id.title_view)
    TitleView title_view;
    @BindView(R.id.tvTextNum)
    TextView tvTextNum;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditIntroActivity.this.b(EditIntroActivity.this.etEditProfileIntro.getText().toString().trim());
        }
    }

    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditIntroActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements AlterDialogFragment.b {
        c() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
            EditIntroActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            EditIntroActivity.this.b(EditIntroActivity.this.etEditProfileIntro.getText().toString().trim());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements TextWatcher {
        d() {
        }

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
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8480a;

        e(String str) {
            this.f8480a = str;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                UserInfo2 userInfo2 = EditIntroActivity.this.getUserInfo2();
                userInfo2.setIntro(this.f8480a);
                EditIntroActivity.this.updateUserInfo2(userInfo2);
                EditIntroActivity.this.finish();
                return;
            }
            cc.shinichi.library.b.a.f.b.a().b(((com.niming.framework.base.BaseActivity) EditIntroActivity.this).activity, result.getMessage());
        }
    }

    private void b() {
        this.etEditProfileIntro.addTextChangedListener(new d());
    }

    private void c() {
        this.etEditProfileIntro.setText(this.o0);
        this.etEditProfileIntro.setSelection(this.o0.length());
        this.etEditProfileIntro.setFocusable(true);
        this.etEditProfileIntro.setFocusableInTouchMode(true);
        this.etEditProfileIntro.requestFocus();
        this.activity.getWindow().setSoftInputMode(5);
        TextView textView = this.tvTextNum;
        textView.setText(this.o0.length() + "/100");
    }

    private void d() {
        AlterDialogFragment.z0.a("是否保存修改", "保存", "取消").b(new c()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_edit_intro;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = getIntent().getStringExtra("profileIntro");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title_view, "修改简介");
        this.title_view.b("保存", new a());
        this.title_view.getBackLayout().setOnClickListener(new b());
        c();
        b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getUserInfo2().getIntro().equals(this.etEditProfileIntro.getText().toString().trim())) {
            super.onBackPressed();
        } else {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        com.niming.weipa.e.c.b().s(str, new e(str));
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, EditIntroActivity.class);
        intent.putExtra("profileIntro", str);
        context.startActivity(intent);
    }
}
