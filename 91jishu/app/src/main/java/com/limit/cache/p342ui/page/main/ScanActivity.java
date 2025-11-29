package com.limit.cache.p342ui.page.main;

import android.app.Activity;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.ScanBoxView;
import cn.bingoogolapple.qrcode.zxing.ZXingView;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.C3403p;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.login.C5782e;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1468n;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.p222l.AbstractC3115b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;

/* renamed from: com.limit.cache.ui.page.main.ScanActivity */
/* loaded from: classes.dex */
public class ScanActivity extends PlayerBaseActivity implements View.OnClickListener, QRCodeView.AbstractC3249e {

    /* renamed from: u */
    private ZXingView f23866u;

    /* renamed from: v */
    private ImageView f23867v;

    /* renamed from: w */
    private TextView f23868w;

    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a */
    /* loaded from: classes.dex */
    class C5807a implements C3403p.AbstractC3405b {

        /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a$a */
        /* loaded from: classes.dex */
        class C5808a extends AbstractC3115b {
            C5808a() {
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3115b
            /* renamed from: a */
            public void mo5915a(ArrayList<C3124c> arrayList, boolean z) {
                ScanActivity.this.f23866u.m14712c(arrayList.get(0).f13095c);
            }
        }

        C5807a() {
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C3104b.m15051a(ScanActivity.this, true, C1468n.m20648e()).m15059g(1).m15057i(false).m15058h("$packageName.fileProvider").m15056j(false).m15060f(false).m15053m(new C5808a());
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            ToastUtils.m14502r("请打开相机和存储权限");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$b */
    /* loaded from: classes.dex */
    public class C5809b extends AbstractC5471c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f23871d;

        /* renamed from: e */
        final /* synthetic */ String f23872e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5809b(Activity activity, boolean z, String str, String str2) {
            super(activity, z);
            this.f23871d = str;
            this.f23872e = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            C1483z.m20581e(ScanActivity.this, str);
            ScanActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n("");
            ApplicationC5344b.f22811h.m14596m("");
            ApplicationC5344b.f22811h.m14594o(auth);
            ScanActivity.this.m6118M0(this.f23871d, this.f23872e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$c */
    /* loaded from: classes.dex */
    public class C5810c extends AbstractC5471c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f23874d;

        /* renamed from: e */
        final /* synthetic */ String f23875e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5810c(Activity activity, boolean z, String str, String str2) {
            super(activity, z);
            this.f23874d = str;
            this.f23875e = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            C1483z.m20581e(ScanActivity.this, str);
            ScanActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n(this.f23874d);
            ApplicationC5344b.f22811h.m14596m(this.f23875e);
            ApplicationC5344b.f22811h.m14594o(new Auth(auth.getUser_id(), auth.getToken()));
            ScanActivity.this.m6121J0(auth.getNew_vip());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$d */
    /* loaded from: classes.dex */
    public class C5811d extends AbstractC5471c<UserInfo> {
        C5811d(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            C5782e.f23785a.m6296a(userInfo, ScanActivity.this);
            C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
            ScanActivity.this.setResult(-1);
            ScanActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public void m6121J0(int i) {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f(this)).mo2376d(new C5811d(this, true));
    }

    /* renamed from: K0 */
    private void m6120K0() {
        this.f23867v.setOnClickListener(this);
        this.f23868w.setOnClickListener(this);
    }

    /* renamed from: L0 */
    private void m6119L0() {
        this.f23867v = (ImageView) findViewById(R.id.iv_back);
        this.f23866u = (ZXingView) findViewById(R.id.zxingview);
        this.f23868w = (TextView) findViewById(R.id.tv_chose_pic);
        this.f23866u.setDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m6118M0(String str, String str2) {
        C5482i.m7101b().m7189M(str, str2).m2454k(C1477v.m20621f(this)).mo2376d(new C5810c(this, true, str2, str));
    }

    /* renamed from: N0 */
    private void m6117N0(String str, String str2) {
        C5482i.m7101b().m7124v0().m2454k(C1477v.m20621f(this)).mo2376d(new C5809b(this, true, str, str2));
    }

    /* renamed from: O0 */
    private void m6116O0() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        } else if (view.getId() != R.id.tv_chose_pic) {
        } else {
            C3403p.m14262x("STORAGE", "CAMERA").m14272n(new C5807a()).m14260z();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_scan);
        m14616B0(findViewById(R.id.rl_title));
        m6119L0();
        m6120K0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f23866u.m14704k();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f23866u.m14692z();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f23866u.m14697u();
        this.f23866u.m14693y();
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3249e
    /* renamed from: p */
    public void mo6115p() {
        C1483z.m20581e(this, getString(R.string.open_camera_error));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3249e
    /* renamed from: w */
    public void mo6114w(String str) {
        m6116O0();
        this.f23866u.m14692z();
        this.f23866u.m14718A();
        C1459g.m20687a("扫描结果：" + str);
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m14502r("扫描结果为空");
            finish();
            return;
        }
        try {
            String[] split = C5534k.m6988c(C5534k.m6988c(str).substring(7)).split(",");
            String str2 = split[0];
            String str3 = split[1];
            C1459g.m20687a("账号：" + str2);
            C1459g.m20687a("密码：" + str3);
            if (ApplicationC5344b.f22811h.m14597l()) {
                m6118M0(str2, str3);
            } else {
                m6117N0(str2, str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
            C1483z.m20581e(this, "解析出错！！！");
            finish();
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3249e
    /* renamed from: z */
    public void mo6113z(boolean z) {
        String tipText = this.f23866u.getScanBoxView().getTipText();
        String string = getString(R.string.tip_open_light);
        if (!z) {
            if (!tipText.contains(string)) {
                return;
            }
            this.f23866u.getScanBoxView().setTipText(tipText.substring(0, tipText.indexOf(string)));
        } else if (tipText == null || tipText.contains(string)) {
        } else {
            ScanBoxView scanBoxView = this.f23866u.getScanBoxView();
            scanBoxView.setTipText(tipText + string);
        }
    }
}
