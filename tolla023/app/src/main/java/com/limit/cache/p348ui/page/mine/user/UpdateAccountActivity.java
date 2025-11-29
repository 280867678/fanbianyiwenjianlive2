package com.limit.cache.p348ui.page.mine.user;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity */
/* loaded from: classes.dex */
public final class UpdateAccountActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity$a */
    /* loaded from: classes.dex */
    public static final class C6300a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24860d;

        /* renamed from: e */
        final /* synthetic */ UpdateAccountActivity f24861e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6300a(String str, UpdateAccountActivity updateAccountActivity) {
            super(updateAccountActivity, true);
            this.f24860d = str;
            this.f24861e = updateAccountActivity;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            ApplicationC5437b.f23061h.m15533m(this.f24860d);
            ApplicationC5437b.f23061h.m15538h().setAccount(this.f24860d);
            C1467b0.m21713e(this.f24861e, "用户名修改成功");
            C8162c.m177c().m168l(new UpdateUserClearInfoEvent());
            C8162c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f24861e.finish();
        }
    }

    /* renamed from: Q0 */
    private final void m5906Q0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15411t("请输入原用户名", new Object[0]);
        } else if (!C7603l.m1984a(str, ApplicationC5437b.f23061h.m15538h().getAccount())) {
            ToastUtils.m15411t("原用户名输入有误", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15411t("请输入新用户名", new Object[0]);
        } else if (C7603l.m1984a(str, str2)) {
            ToastUtils.m15411t("两次输入用户名一致，不需要修改！", new Object[0]);
        } else {
            m5900W0(str2);
        }
    }

    /* renamed from: R0 */
    private final void m5905R0() {
    }

    /* renamed from: S0 */
    private final void m5904S0() {
        ((Button) findViewById(R$id.btn_submit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateAccountActivity.m5903T0(UpdateAccountActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5903T0(UpdateAccountActivity updateAccountActivity, View view) {
        C7603l.m1980e(updateAccountActivity, "this$0");
        updateAccountActivity.m5906Q0(((EditText) updateAccountActivity.findViewById(R$id.et_account_old)).getText().toString(), ((EditText) updateAccountActivity.findViewById(R$id.et_account_new)).getText().toString());
    }

    /* renamed from: U0 */
    private final void m5902U0() {
        m15552L0(findViewById(R.id.toolbar));
        m15548P0("修改用户名");
    }

    /* renamed from: W0 */
    private final void m5900W0(String str) {
        C5594i.m7839b().m7937S0(str).m2583k(C1493w.m21634f(this)).mo2505d(new C6300a(str, this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_update);
        m15552L0(findViewById(R.id.toolbar));
        m15548P0("账号凭证");
        m5902U0();
        m5904S0();
        m5905R0();
    }
}
