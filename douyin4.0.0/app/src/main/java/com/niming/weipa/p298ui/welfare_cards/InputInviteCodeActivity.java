package com.niming.weipa.p298ui.welfare_cards;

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
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity */
/* loaded from: classes2.dex */
public class InputInviteCodeActivity extends BaseActivity {

    /* renamed from: a */
    private UserInfo2 f32402a;
    @BindView(R.id.et_code)
    EditText etCode;
    @BindView(R.id.title_view)
    TitleView titleView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_input_invite_code;
    }

    /* renamed from: a */
    public static void m6836a(Context context) {
        context.startActivity(new Intent(context, InputInviteCodeActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f32402a = getUserInfo2();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "绑定邀请码");
        if (!this.f32402a.getHas_parent().equals("y")) {
            this.titleView.m11733a("绑定", new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InputInviteCodeActivity.this.m6837a();
                }
            });
            this.etCode.setHint(new SpanUtils().m31160a((CharSequence) "请填写邀请码").m31173a(15, true).m31155b(Color.argb(255, 139, 140, 145)).m31134j());
            return;
        }
        this.etCode.setText(this.f32402a.getCode());
        this.etCode.setSelection(this.f32402a.getCode().length());
        this.etCode.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6837a() {
        final String obj = this.etCode.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            HttpHelper2.m11293a().m11248b(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity.2
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        ToastUtils.m30055a("绑定邀请码成功");
                        InputInviteCodeActivity.this.f32402a.setCode(obj);
                        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, InputInviteCodeActivity.this.f32402a);
                        InputInviteCodeActivity.this.finish();
                        return;
                    }
                    ToastUtils.m30055a(result.getMessage());
                }
            }.setLoadingListener(this, "绑定中"));
        }
    }
}
