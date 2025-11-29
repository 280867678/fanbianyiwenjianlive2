package com.niming.weipa.ui.welfare_cards;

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
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.e.c;
import com.niming.weipa.model.UserInfo2;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InputInviteCodeActivity extends BaseActivity {
    @BindView(R.id.et_code)
    EditText etCode;
    private UserInfo2 o0;
    @BindView(R.id.title_view)
    TitleView titleView;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InputInviteCodeActivity.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9236a;

        b(String str) {
            this.f9236a = str;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                ToastUtils.d("绑定邀请码成功");
                InputInviteCodeActivity.this.o0.setCode(this.f9236a);
                h.a().a(com.niming.weipa.b.a.e, InputInviteCodeActivity.this.o0);
                InputInviteCodeActivity.this.finish();
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_input_invite_code;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = getUserInfo2();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "绑定邀请码");
        if (!this.o0.getHas_parent().equals("y")) {
            this.titleView.b("绑定", new a());
            this.etCode.setHint(new SpanUtils().a((CharSequence) "请填写邀请码").a(15, true).g(Color.argb(255, 139, 140, 145)).b());
            return;
        }
        this.etCode.setText(this.o0.getCode());
        this.etCode.setSelection(this.o0.getCode().length());
        this.etCode.setEnabled(false);
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, InputInviteCodeActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        String obj = this.etCode.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            c.b().o(obj, new b(obj).setLoadingListener(this, "绑定中"));
        }
    }
}
