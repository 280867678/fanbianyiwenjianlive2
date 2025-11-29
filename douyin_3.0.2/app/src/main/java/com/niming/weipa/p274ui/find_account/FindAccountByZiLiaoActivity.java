package com.niming.weipa.p274ui.find_account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.update.NoticeAppDialogFragment;

/* renamed from: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity */
/* loaded from: classes2.dex */
public class FindAccountByZiLiaoActivity extends BaseActivity {

    /* renamed from: a */
    private TextWatcher f27391a = new TextWatcher() { // from class: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(FindAccountByZiLiaoActivity.this.etNote.getText().toString())) {
                FindAccountByZiLiaoActivity.this.tvLogin.setEnabled(false);
            } else {
                FindAccountByZiLiaoActivity.this.tvLogin.setEnabled(true);
            }
        }
    };
    @BindView(R.id.et_login_time)
    EditText etLoginTime;
    @BindView(R.id.et_nick_name)
    EditText etNickName;
    @BindView(R.id.et_note)
    EditText etNote;
    @BindView(R.id.et_order_id)
    EditText etOrderId;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_login)
    TextView tvLogin;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_find_account_zi_liao;
    }

    /* renamed from: a */
    public static void m8514a(Context context) {
        context.startActivity(new Intent(context, FindAccountByZiLiaoActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "填写资料找回");
        this.etNote.addTextChangedListener(this.f27391a);
    }

    @OnClick({R.id.tv_login})
    public void onViewClicked() {
        String obj = this.etOrderId.getText().toString();
        String obj2 = this.etLoginTime.getText().toString();
        HttpHelper.m9008a().m8969b(this.etNickName.getText().toString(), obj, obj2, this.etNote.getText().toString(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    NoticeAppDialogFragment a = NoticeAppDialogFragment.m6592a("我们已经收到您提交的资料,请等待管理员审核结果,如有疑问请到客服群联系管理员.");
                    a.m6593a(new NoticeAppDialogFragment.AbstractC5464a() { // from class: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity.2.1
                        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                        /* renamed from: a */
                        public void mo6587a() {
                            FindAccountByZiLiaoActivity.this.finish();
                        }

                        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                        /* renamed from: b */
                        public void mo6586b() {
                            FindAccountByZiLiaoActivity.this.finish();
                        }
                    });
                    a.m6588c(FindAccountByZiLiaoActivity.this.activity);
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        }.setLoadingListener(this, "提交资料中"));
    }
}
