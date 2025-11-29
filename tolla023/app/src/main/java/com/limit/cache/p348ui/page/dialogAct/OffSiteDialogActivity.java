package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.widget.DialogC3421o;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5655d0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.MainActivity;
import com.p490wr.p491xf0493707.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1482m;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity */
/* loaded from: classes.dex */
public final class OffSiteDialogActivity extends RxAppCompatActivity {

    /* renamed from: u */
    private CountDownTimer f24296u;

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$a */
    /* loaded from: classes.dex */
    public static final class C5996a extends AbstractC5583c<Auth> {
        C5996a() {
            super(OffSiteDialogActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            C1474g.f6864a.m21704a(C7603l.m1974k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
            if (isFinishing || C5479l.m8245q() == null) {
                return;
            }
            ApplicationC5437b.f23061h.m15531o(C5479l.m8245q());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            if (!isFinishing) {
                C5479l.m8277A(auth);
                ApplicationC5437b.f23061h.m15531o(auth);
            }
            C1474g.f6864a.m21704a(C7603l.m1974k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
        }
    }

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5997b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3421o f24298a;

        /* renamed from: b */
        final /* synthetic */ OffSiteDialogActivity f24299b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5997b(DialogC3421o dialogC3421o, OffSiteDialogActivity offSiteDialogActivity) {
            super(10000L, 1000L);
            this.f24298a = dialogC3421o;
            this.f24299b = offSiteDialogActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f24298a.dismiss();
            this.f24299b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3421o dialogC3421o = this.f24298a;
            dialogC3421o.m15439d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: J0 */
    private final void m6727J0() {
        String m7637i = C5677p.m7637i();
        C5594i.m7839b().m7960H(C1482m.m21668a(), m7637i, C5677p.m7638h(m7637i)).m2583k(C1493w.m21634f(this)).mo2505d(new C5996a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m6724M0(OffSiteDialogActivity offSiteDialogActivity, DialogC3421o dialogC3421o) {
        C7603l.m1980e(offSiteDialogActivity, "this$0");
        C7603l.m1980e(dialogC3421o, "$dialog");
        CountDownTimer countDownTimer = offSiteDialogActivity.f24296u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3421o.dismiss();
        offSiteDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: L0 */
    public final void m6725L0(String str, String str2) {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, str, str2);
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        this.f24296u = new CountDownTimerC5997b(dialogC3421o, this);
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.dialogAct.k
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                OffSiteDialogActivity.m6724M0(OffSiteDialogActivity.this, dialogC3421o);
            }
        });
        CountDownTimer countDownTimer = this.f24296u;
        if (countDownTimer == null) {
            return;
        }
        countDownTimer.start();
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f24296u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (C5479l.m8245q() != null) {
            ApplicationC5437b.f23061h.m15531o(C5479l.m8245q());
        }
        ApplicationC5437b.f23061h.m15545a();
        C8162c.m177c().m168l(new UpdateUserClearInfoEvent());
        C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        boolean m7678c = C5655d0.f23505a.m7678c(this, MainActivity.class);
        C1474g.f6864a.m21703b("isHave", String.valueOf(m7678c));
        if (m7678c) {
            C5477j.m8306g(this);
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
        m6725L0("提示", stringExtra);
        m6727J0();
    }
}
