package com.niming.weipa.p274ui.welfare_cards;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import butterknife.BindView;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;

/* renamed from: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity */
/* loaded from: classes2.dex */
public class InputInviteCodeActivity extends BaseActivity {

    /* renamed from: a */
    private UserInfo2 f28916a;
    @BindView(R.id.et_code)
    EditText etCode;
    @BindView(R.id.title_view)
    TitleView titleView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_input_invite_code;
    }

    /* renamed from: a */
    public static void m6660a(Context context) {
        context.startActivity(new Intent(context, InputInviteCodeActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28916a = getUserInfo2();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "綁定邀請碼");
        if (!this.f28916a.getHas_parent()) {
            this.titleView.m9353a("綁定", new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InputInviteCodeActivity.this.m6661a();
                }
            });
            this.etCode.setHint(new SpanUtils().m27460a((CharSequence) "請填寫邀請碼").m27472a(15, true).m27455b(Color.argb(255, 139, 140, 145)).m27436i());
            return;
        }
        this.etCode.setText(this.f28916a.getCode());
        this.etCode.setSelection(this.f28916a.getCode().length());
        this.etCode.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6661a() {
        final String obj = this.etCode.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            HttpHelper2.m8877a().m8866a(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity.2
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        ToastUtils.m26597a("綁定邀請碼成功");
                        InputInviteCodeActivity.this.f28916a.setCode(obj);
                        ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, InputInviteCodeActivity.this.f28916a);
                        InputInviteCodeActivity.this.finish();
                        return;
                    }
                    ToastUtils.m26597a(result.getMessage());
                }
            }.setLoadingListener(this, "綁定中"));
        }
    }
}
