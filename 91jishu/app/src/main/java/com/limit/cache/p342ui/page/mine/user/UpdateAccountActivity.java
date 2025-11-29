package com.limit.cache.p342ui.page.mine.user;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity */
/* loaded from: classes.dex */
public final class UpdateAccountActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.UpdateAccountActivity$a */
    /* loaded from: classes.dex */
    public static final class C6007a extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24212d;

        /* renamed from: e */
        final /* synthetic */ UpdateAccountActivity f24213e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6007a(String str, UpdateAccountActivity updateAccountActivity) {
            super(updateAccountActivity, true);
            this.f24212d = str;
            this.f24213e = updateAccountActivity;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            ApplicationC5344b.f22811h.m14596m(this.f24212d);
            ApplicationC5344b.f22811h.m14601h().setAccount(this.f24212d);
            C1483z.m20581e(this.f24213e, "用户名修改成功");
            C7786c.m177c().m168l(new UpdateUserClearInfoEvent());
            C7786c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f24213e.finish();
        }
    }

    /* renamed from: G0 */
    private final void m5640G0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m14501s("请输入原用户名", new Object[0]);
        } else if (!C7261l.m1867a(str, ApplicationC5344b.f22811h.m14601h().getAccount())) {
            ToastUtils.m14501s("原用户名输入有误", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m14501s("请输入新用户名", new Object[0]);
        } else if (C7261l.m1867a(str, str2)) {
            ToastUtils.m14501s("两次输入用户名一致，不需要修改！", new Object[0]);
        } else {
            m5634M0(str2);
        }
    }

    /* renamed from: H0 */
    private final void m5639H0() {
    }

    /* renamed from: I0 */
    private final void m5638I0() {
        ((Button) findViewById(R$id.btn_submit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateAccountActivity.m5637J0(UpdateAccountActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m5637J0(UpdateAccountActivity updateAccountActivity, View view) {
        C7261l.m1863e(updateAccountActivity, "this$0");
        updateAccountActivity.m5640G0(((EditText) updateAccountActivity.findViewById(R$id.et_account_old)).getText().toString(), ((EditText) updateAccountActivity.findViewById(R$id.et_account_new)).getText().toString());
    }

    /* renamed from: K0 */
    private final void m5636K0() {
        m14616B0(findViewById(R.id.toolbar));
        m14612F0("修改用户名");
    }

    /* renamed from: M0 */
    private final void m5634M0(String str) {
        C5482i.m7101b().m7118y0(str).m2454k(C1477v.m20621f(this)).mo2376d(new C6007a(str, this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_update);
        m14616B0(findViewById(R.id.toolbar));
        m14612F0("账号凭证");
        m5636K0();
        m5638I0();
        m5639H0();
    }
}
