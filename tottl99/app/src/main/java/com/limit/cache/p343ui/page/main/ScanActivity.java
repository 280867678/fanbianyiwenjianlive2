package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.C3385p;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.login.C5756e;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1450n;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.p222l.AbstractC3097b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p272cn.bingoogolapple.qrcode.core.QRCodeView;
import p272cn.bingoogolapple.qrcode.core.ScanBoxView;
import p272cn.bingoogolapple.qrcode.zxing.ZXingView;

/* renamed from: com.limit.cache.ui.page.main.ScanActivity */
/* loaded from: classes.dex */
public class ScanActivity extends PlayerBaseActivity implements View.OnClickListener, QRCodeView.AbstractC3231e {

    /* renamed from: u */
    private ZXingView f21714u;

    /* renamed from: v */
    private ImageView f21715v;

    /* renamed from: w */
    private TextView f21716w;

    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a */
    /* loaded from: classes.dex */
    class C5781a implements C3385p.AbstractC3387b {

        /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a$a */
        /* loaded from: classes.dex */
        class C5782a extends AbstractC3097b {
            C5782a() {
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3097b
            /* renamed from: a */
            public void mo10517a(ArrayList<C3106c> arrayList, boolean z) {
                ScanActivity.this.f21714u.mo10744c(arrayList.get(0).f13089c);
            }
        }

        C5781a() {
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C3086b.m14708a(ScanActivity.this, true, C1450n.m7392e()).mo10511g(1).mo10513i(false).mo10512h("$packageName.fileProvider").mo10514j(false).mo10510f(false).mo10516m(new C5782a());
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            ToastUtils.m15310r("请打开相机和存储权限");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$b */
    /* loaded from: classes.dex */
    public class C5783b extends AbstractC5445c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f21719d;

        /* renamed from: e */
        final /* synthetic */ String f21720e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5783b(Activity activity, boolean z, String str, String str2) {
            super(activity, z);
            this.f21719d = str;
            this.f21720e = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            C1465z.m7463e(ScanActivity.this, str);
            ScanActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n("");
            ApplicationC5319b.f20658h.mo12210m("");
            ApplicationC5319b.f20658h.mo12212o(auth);
            ScanActivity.this.m25609M0(this.f21719d, this.f21720e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$c */
    /* loaded from: classes.dex */
    public class C5784c extends AbstractC5445c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f21722d;

        /* renamed from: e */
        final /* synthetic */ String f21723e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5784c(Activity activity, boolean z, String str, String str2) {
            super(activity, z);
            this.f21722d = str;
            this.f21723e = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            C1465z.m7463e(ScanActivity.this, str);
            ScanActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n(this.f21722d);
            ApplicationC5319b.f20658h.mo12210m(this.f21723e);
            ApplicationC5319b.f20658h.mo12212o(new Auth(auth.getUser_id(), auth.getToken()));
            ScanActivity.this.m25606J0(auth.getNew_vip());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$d */
    /* loaded from: classes.dex */
    public class C5785d extends AbstractC5445c<UserInfo> {
        C5785d(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            C5756e.f21633a.mo21450a(userInfo, ScanActivity.this);
            C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
            ScanActivity.this.setResult(-1);
            ScanActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public void m25606J0(int i) {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7424f(this)).mo24598d(new C5785d(this, true));
    }

    /* renamed from: K0 */
    private void m25607K0() {
        this.f21715v.setOnClickListener(this);
        this.f21716w.setOnClickListener(this);
    }

    /* renamed from: L0 */
    private void m25608L0() {
        this.f21715v = (ImageView) findViewById(R.id.iv_back);
        this.f21714u = (ZXingView) findViewById(R.id.zxingview);
        this.f21716w = (TextView) findViewById(R.id.tv_chose_pic);
        this.f21714u.setDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m25609M0(String str, String str2) {
        C5456i.m24297b().mo21002M(str, str2).mo24599k(C1459v.m7424f(this)).mo24598d(new C5784c(this, true, str2, str));
    }

    /* renamed from: N0 */
    private void m25610N0(String str, String str2) {
        C5456i.m24297b().mo21067v0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5783b(this, true, str, str2));
    }

    /* renamed from: O0 */
    private void m25611O0() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        } else if (view.getId() != R.id.tv_chose_pic) {
        } else {
            C3385p.m15561x("STORAGE", "CAMERA").mo12680n(new C5781a()).mo12681z();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_scan);
        mo12187B0(findViewById(R.id.rl_title));
        m25608L0();
        m25607K0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f21714u.mo10752k();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f21714u.mo10767z();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f21714u.mo10763u();
        this.f21714u.mo10766y();
    }

    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3231e
    /* renamed from: p */
    public void mo10771p() {
        C1465z.m7463e(this, getString(R.string.open_camera_error));
    }

    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3231e
    /* renamed from: w */
    public void mo10772w(String str) {
        m25611O0();
        this.f21714u.mo10767z();
        this.f21714u.mo10741A();
        C1441g.m7353a("扫描结果：" + str);
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15310r("扫描结果为空");
            finish();
            return;
        }
        try {
            String[] split = C5508k.m24453c(C5508k.m24453c(str).substring(7)).split(",");
            String str2 = split[0];
            String str3 = split[1];
            C1441g.m7353a("账号：" + str2);
            C1441g.m7353a("密码：" + str3);
            if (ApplicationC5319b.f20658h.mo12209l()) {
                m25609M0(str2, str3);
            } else {
                m25610N0(str2, str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
            C1465z.m7463e(this, "解析出错！！！");
            finish();
        }
    }

    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3231e
    /* renamed from: z */
    public void mo10773z(boolean z) {
        String tipText = this.f21714u.getScanBoxView().getTipText();
        String string = getString(R.string.tip_open_light);
        if (!z) {
            if (!tipText.contains(string)) {
                return;
            }
            this.f21714u.getScanBoxView().setTipText(tipText.substring(0, tipText.indexOf(string)));
        } else if (tipText == null || tipText.contains(string)) {
        } else {
            ScanBoxView scanBoxView = this.f21714u.getScanBoxView();
            scanBoxView.setTipText(tipText + string);
        }
    }
}
