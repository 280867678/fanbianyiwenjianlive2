package com.limit.cache.p343ui.page.mine.user;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity */
/* loaded from: classes.dex */
public final class UpdateAccountActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity$a */
    /* loaded from: classes.dex */
    public static final class C5980a extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f22060d;

        /* renamed from: e */
        final /* synthetic */ UpdateAccountActivity f22061e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5980a(String str, UpdateAccountActivity updateAccountActivity) {
            super(updateAccountActivity, true);
            this.f22060d = str;
            this.f22061e = updateAccountActivity;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            ApplicationC5319b.f20658h.mo12210m(this.f22060d);
            ApplicationC5319b.f20658h.mo12205h().setAccount(this.f22060d);
            C1465z.m7463e(this.f22061e, "用户名修改成功");
            C7759c.m32683c().mo26425l(new UpdateUserClearInfoEvent());
            C7759c.m32683c().mo26425l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f22061e.finish();
        }
    }

    /* renamed from: G0 */
    private final void m26205G0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15311s("请输入原用户名", new Object[0]);
        } else if (!C7234l.m30613a(str, ApplicationC5319b.f20658h.mo12205h().getAccount())) {
            ToastUtils.m15311s("原用户名输入有误", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15311s("请输入新用户名", new Object[0]);
        } else if (C7234l.m30613a(str, str2)) {
            ToastUtils.m15311s("两次输入用户名一致，不需要修改！", new Object[0]);
        } else {
            m26211M0(str2);
        }
    }

    /* renamed from: H0 */
    private final void m26206H0() {
    }

    /* renamed from: I0 */
    private final void m26207I0() {
        ((Button) findViewById(R$id.btn_submit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateAccountActivity.m26208J0(UpdateAccountActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m26208J0(UpdateAccountActivity updateAccountActivity, View view) {
        C7234l.m30617e(updateAccountActivity, "this$0");
        updateAccountActivity.m26205G0(((EditText) updateAccountActivity.findViewById(R$id.et_account_old)).getText().toString(), ((EditText) updateAccountActivity.findViewById(R$id.et_account_new)).getText().toString());
    }

    /* renamed from: K0 */
    private final void m26209K0() {
        mo12187B0(findViewById(R.id.toolbar));
        mo12190F0("修改用户名");
    }

    /* renamed from: M0 */
    private final void m26211M0(String str) {
        C5456i.m24297b().mo21073y0(str).mo24599k(C1459v.m7424f(this)).mo24598d(new C5980a(str, this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_update);
        mo12187B0(findViewById(R.id.toolbar));
        mo12190F0("账号凭证");
        m26209K0();
        m26207I0();
        m26206H0();
    }
}
