package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.event.MainEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10650ay;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.mine.UploadLoginActivity */
/* loaded from: classes4.dex */
public class UploadLoginActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f33316a = "key_scan_result";

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m38772a(Context context, String str) {
        Intent intent = new Intent(context, UploadLoginActivity.class);
        intent.putExtra(f33316a, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_login, C8607R.C8610id.tv_cancel, C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.tv_login) {
            m38771a(getIntent().getStringExtra(f33316a));
        } else if (id == C8607R.C8610id.tv_cancel) {
            finish();
        } else if (id == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_upload_login;
    }

    /* renamed from: a */
    private void m38771a(String str) {
        C8940b.m41303c(C8915i.f29151aT).m41250a("qrCode", str).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UploadLoginActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                UploadLoginActivity.this.showWaitingDialog(false);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                C10650ay.m36467a(baseModel2.msg);
                EventBus.getDefault().post(new MainEvent(1003));
                UploadLoginActivity.this.finish();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a(baseModel2.msg);
                UploadLoginActivity.this.finish();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UploadLoginActivity.this.hideWaitingDialog();
            }
        });
    }
}
