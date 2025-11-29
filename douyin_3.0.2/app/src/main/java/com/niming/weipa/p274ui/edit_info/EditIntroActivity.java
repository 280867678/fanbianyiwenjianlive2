package com.niming.weipa.p274ui.edit_info;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.BindView;
import cc.shinichi.library.p072b.p073a.p079f.ToastUtil;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.ProfileIntroBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;

/* renamed from: com.niming.weipa.ui.edit_info.EditIntroActivity */
/* loaded from: classes2.dex */
public class EditIntroActivity extends BaseActivity {

    /* renamed from: a */
    private String f27243a;
    @BindView(R.id.etEditProfileIntro)
    EditText etEditProfileIntro;
    @BindView(R.id.flIntroContainer)
    FrameLayout flIntroContainer;
    @BindView(R.id.title_view)
    TitleView title_view;
    @BindView(R.id.tvTextNum)
    TextView tvTextNum;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_edit_intro;
    }

    /* renamed from: a */
    public static void m8626a(Context context, String str) {
        Intent intent = new Intent(context, EditIntroActivity.class);
        intent.putExtra("profileIntro", str);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f27243a = getIntent().getStringExtra("profileIntro");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title_view, "修改简介");
        this.title_view.m9353a("保存", new View.OnClickListener() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EditIntroActivity.this.m8623a(EditIntroActivity.this.etEditProfileIntro.getText().toString());
            }
        });
        m8627a();
        m8622b();
    }

    /* renamed from: a */
    private void m8627a() {
        this.etEditProfileIntro.setText(this.f27243a);
        this.etEditProfileIntro.setSelection(this.f27243a.length());
        this.etEditProfileIntro.setFocusable(true);
        this.etEditProfileIntro.setFocusableInTouchMode(true);
        this.etEditProfileIntro.requestFocus();
        this.activity.getWindow().setSoftInputMode(5);
        TextView textView = this.tvTextNum;
        textView.setText(this.f27243a.length() + "/100");
    }

    /* renamed from: b */
    private void m8622b() {
        this.etEditProfileIntro.addTextChangedListener(new TextWatcher() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.2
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
    public void m8623a(final String str) {
        HttpHelper2.m8877a().m8840d(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.edit_info.EditIntroActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    EventUtils.m9790c(new RefreshEvent(19, new ProfileIntroBus(str)));
                    EditIntroActivity.this.finish();
                    return;
                }
                ToastUtil.m30205a().m30204a(EditIntroActivity.this.activity, result.getMessage());
            }
        });
    }
}
