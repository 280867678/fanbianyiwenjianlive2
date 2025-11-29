package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.widget.DialogC3348k;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5552y;
import com.limit.cache.p342ui.page.main.MainActivity;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1466l;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.p424c0.C7113i;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity */
/* loaded from: classes.dex */
public final class OffSiteDialogActivity extends RxAppCompatActivity {

    /* renamed from: u */
    private CountDownTimer f23718u;

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$a */
    /* loaded from: classes.dex */
    public static final class C5743a extends AbstractC5471c<Auth> {

        /* renamed from: e */
        final /* synthetic */ String f23720e;

        /* renamed from: f */
        final /* synthetic */ String f23721f;

        /* renamed from: g */
        final /* synthetic */ String f23722g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5743a(String str, String str2, String str3) {
            super(OffSiteDialogActivity.this, false);
            this.f23720e = str;
            this.f23721f = str2;
            this.f23722g = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            C1459g.f6860a.m20683a(C7261l.m1857k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
            if (isFinishing || C5379k.m7457m() == null) {
                return;
            }
            ApplicationC5344b.f22811h.m14594o(C5379k.m7457m());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: g */
        public void mo6181g(Throwable th, String str) {
            String m2154f;
            super.mo6181g(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("登陆失效，游客错误，\n接口报错：");
            sb.append((Object) C5379k.m7462h());
            sb.append("/api/app/init_userinfo,\n参数deviceId=");
            sb.append(this.f23720e);
            sb.append(",time=");
            sb.append(this.f23721f);
            sb.append(",sign=");
            sb.append(this.f23722g);
            sb.append("\n错误信息：【");
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("】\n【msg=+");
            sb.append((Object) str);
            sb.append((char) 12305);
            m2154f = C7113i.m2154f(sb.toString());
            C1481x.f6880a.m20603f(ApplicationC5344b.f22811h, m2154f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            if (!isFinishing) {
                C5379k.m7447w(auth);
                ApplicationC5344b.f22811h.m14594o(auth);
            }
            C1459g.f6860a.m20683a(C7261l.m1857k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
        }
    }

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5744b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3348k f23723a;

        /* renamed from: b */
        final /* synthetic */ OffSiteDialogActivity f23724b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5744b(DialogC3348k dialogC3348k, OffSiteDialogActivity offSiteDialogActivity) {
            super(10000L, 1000L);
            this.f23723a = dialogC3348k;
            this.f23724b = offSiteDialogActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23723a.dismiss();
            this.f23724b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3348k dialogC3348k = this.f23723a;
            dialogC3348k.m14528d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public static final void m6374C0(OffSiteDialogActivity offSiteDialogActivity, DialogC3348k dialogC3348k) {
        C7261l.m1863e(offSiteDialogActivity, "this$0");
        C7261l.m1863e(dialogC3348k, "$dialog");
        CountDownTimer countDownTimer = offSiteDialogActivity.f23718u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3348k.dismiss();
        offSiteDialogActivity.finish();
    }

    /* renamed from: z0 */
    private final void m6373z0() {
        String m6982i = C5534k.m6982i();
        String m20651a = C1466l.m20651a();
        String m6983h = C5534k.m6983h(m6982i);
        C5482i.m7101b().m7211B(m20651a, m6982i, m6983h).m2454k(C1477v.m20621f(this)).mo2376d(new C5743a(m20651a, m6982i, m6983h));
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: B0 */
    public final void m6375B0(String str, String str2) {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, str, str2);
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        this.f23718u = new CountDownTimerC5744b(dialogC3348k, this);
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.dialogAct.h
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                OffSiteDialogActivity.m6374C0(OffSiteDialogActivity.this, dialogC3348k);
            }
        });
        CountDownTimer countDownTimer = this.f23718u;
        if (countDownTimer == null) {
            return;
        }
        countDownTimer.start();
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f23718u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (C5379k.m7457m() != null) {
            ApplicationC5344b.f22811h.m14594o(C5379k.m7457m());
        }
        ApplicationC5344b.f22811h.m14608a();
        C7786c.m177c().m168l(new UpdateUserClearInfoEvent());
        C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        boolean m6924c = C5552y.f23221a.m6924c(this, MainActivity.class);
        C1459g.f6860a.m20682b("isHave", String.valueOf(m6924c));
        if (m6924c) {
            C5377i.m7511c(this);
        }
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("msg");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() == 0) {
            stringExtra = getString(R.string.login_has_expired);
        }
        m6375B0("提示", stringExtra);
        m6373z0();
    }
}
