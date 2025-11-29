package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.widget.DialogC3330k;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5526y;
import com.limit.cache.p343ui.page.main.MainActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1448l;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.p426c0.C7086i;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity */
/* loaded from: classes.dex */
public final class OffSiteDialogActivity extends RxAppCompatActivity {

    /* renamed from: u */
    private CountDownTimer f21566u;

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$a */
    /* loaded from: classes.dex */
    public static final class C5717a extends AbstractC5445c<Auth> {

        /* renamed from: e */
        final /* synthetic */ String f21568e;

        /* renamed from: f */
        final /* synthetic */ String f21569f;

        /* renamed from: g */
        final /* synthetic */ String f21570g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5717a(String str, String str2, String str3) {
            super(OffSiteDialogActivity.this, false);
            this.f21568e = str;
            this.f21569f = str2;
            this.f21570g = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            C1441g.f6854a.mo6765a(C7234l.m30623k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
            if (isFinishing || C5354k.m23873m() == null) {
                return;
            }
            ApplicationC5319b.f20658h.mo12212o(C5354k.m23873m());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: g */
        public void mo21076g(Throwable th, String str) {
            String m30304f;
            super.mo21076g(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("登陆失效，游客错误，\n接口报错：");
            sb.append((Object) C5354k.m23868h());
            sb.append("/api/app/init_userinfo,\n参数deviceId=");
            sb.append(this.f21568e);
            sb.append(",time=");
            sb.append(this.f21569f);
            sb.append(",sign=");
            sb.append(this.f21570g);
            sb.append("\n错误信息：【");
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("】\n【msg=+");
            sb.append((Object) str);
            sb.append((char) 12305);
            m30304f = C7086i.m30304f(sb.toString());
            C1463x.f6874a.mo6789f(ApplicationC5319b.f20658h, m30304f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            boolean isFinishing = OffSiteDialogActivity.this.isFinishing();
            if (!isFinishing) {
                C5354k.m23882w(auth);
                ApplicationC5319b.f20658h.mo12212o(auth);
            }
            C1441g.f6854a.mo6765a(C7234l.m30623k("OffSiteDialogActivity=", Boolean.valueOf(!isFinishing)));
        }
    }

    /* renamed from: com.limit.cache.ui.page.dialogAct.OffSiteDialogActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5718b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3330k f21571a;

        /* renamed from: b */
        final /* synthetic */ OffSiteDialogActivity f21572b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5718b(DialogC3330k dialogC3330k, OffSiteDialogActivity offSiteDialogActivity) {
            super(10000L, 1000L);
            this.f21571a = dialogC3330k;
            this.f21572b = offSiteDialogActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f21571a.dismiss();
            this.f21572b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3330k dialogC3330k = this.f21571a;
            dialogC3330k.mo12575d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public static final void m25294C0(OffSiteDialogActivity offSiteDialogActivity, DialogC3330k dialogC3330k) {
        C7234l.m30617e(offSiteDialogActivity, "this$0");
        C7234l.m30617e(dialogC3330k, "$dialog");
        CountDownTimer countDownTimer = offSiteDialogActivity.f21566u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3330k.dismiss();
        offSiteDialogActivity.finish();
    }

    /* renamed from: z0 */
    private final void m25295z0() {
        String m24459i = C5508k.m24459i();
        String m7389a = C1448l.m7389a();
        String m24458h = C5508k.m24458h(m24459i);
        C5456i.m24297b().mo20980B(m7389a, m24459i, m24458h).mo24599k(C1459v.m7424f(this)).mo24598d(new C5717a(m7389a, m24459i, m24458h));
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: B0 */
    public final void mo21406B0(String str, String str2) {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, str, str2);
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        this.f21566u = new CountDownTimerC5718b(dialogC3330k, this);
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.dialogAct.h
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                OffSiteDialogActivity.m25294C0(OffSiteDialogActivity.this, dialogC3330k);
            }
        });
        CountDownTimer countDownTimer = this.f21566u;
        if (countDownTimer == null) {
            return;
        }
        countDownTimer.start();
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f21566u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (C5354k.m23873m() != null) {
            ApplicationC5319b.f20658h.mo12212o(C5354k.m23873m());
        }
        ApplicationC5319b.f20658h.mo12198a();
        C7759c.m32683c().mo26425l(new UpdateUserClearInfoEvent());
        C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
        boolean mo21178c = C5526y.f21069a.mo21178c(this, MainActivity.class);
        C1441g.f6854a.mo6766b("isHave", String.valueOf(mo21178c));
        if (mo21178c) {
            C5352i.m23825c(this);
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
        mo21406B0("提示", stringExtra);
        m25295z0();
    }
}
