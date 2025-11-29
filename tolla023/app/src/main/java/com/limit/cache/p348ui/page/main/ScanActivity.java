package com.limit.cache.p348ui.page.main;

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
import com.blankj.utilcode.util.C3476p;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.login.C6057j;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1484o;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;

/* renamed from: com.limit.cache.ui.page.main.ScanActivity */
/* loaded from: classes.dex */
public class ScanActivity extends PlayerBaseActivity implements View.OnClickListener, QRCodeView.AbstractC3310e {

    /* renamed from: u */
    private ZXingView f24488u;

    /* renamed from: v */
    private ImageView f24489v;

    /* renamed from: w */
    private TextView f24490w;

    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a */
    /* loaded from: classes.dex */
    class C6086a implements C3476p.AbstractC3478b {

        /* renamed from: com.limit.cache.ui.page.main.ScanActivity$a$a */
        /* loaded from: classes.dex */
        class C6087a extends AbstractC3139b {
            C6087a() {
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                ScanActivity.this.f24488u.m15649c(arrayList.get(0).f13123c);
            }
        }

        C6086a() {
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C3128b.m16052b(ScanActivity.this, true, C1484o.m21662e()).m16063j(1).m16061l(false).m16062k("$packageName.fileProvider").m16060m(false).m16064i(false).m16056q(new C6087a());
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            ToastUtils.m15412s("请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$b */
    /* loaded from: classes.dex */
    class C6088b extends AbstractC5583c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f24493d;

        /* renamed from: e */
        final /* synthetic */ String f24494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6088b(Activity activity, boolean z, String str, String str2) {
            super(activity, z);
            this.f24493d = str;
            this.f24494e = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            C1467b0.m21713e(ScanActivity.this, str);
            ScanActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n(this.f24493d);
            ApplicationC5437b.f23061h.m15533m(this.f24494e);
            ApplicationC5437b.f23061h.m15531o(new Auth(auth.getUser_id(), auth.getToken()));
            ScanActivity.this.m6414S0(auth.getNew_vip());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.ScanActivity$c */
    /* loaded from: classes.dex */
    public class C6089c extends AbstractC5583c<UserInfo> {
        C6089c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            C6057j.f24392a.m6619a(userInfo, ScanActivity.this);
            C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
            ScanActivity.this.setResult(-1);
            ScanActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public void m6414S0(int i) {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f(this)).mo2505d(new C6089c(this, true));
    }

    /* renamed from: T0 */
    private void m6413T0() {
        this.f24489v.setOnClickListener(this);
        this.f24490w.setOnClickListener(this);
    }

    /* renamed from: U0 */
    private void m6412U0() {
        this.f24489v = (ImageView) findViewById(R.id.iv_back);
        this.f24488u = (ZXingView) findViewById(R.id.zxingview);
        this.f24490w = (TextView) findViewById(R.id.tv_chose_pic);
        this.f24488u.setDelegate(this);
    }

    /* renamed from: V0 */
    private void m6411V0() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3310e
    /* renamed from: C */
    public void mo6418C(String str) {
        m6411V0();
        this.f24488u.m15629z();
        this.f24488u.m15655A();
        C1474g.m21708a("扫描结果：" + str);
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15412s("扫描结果为空");
            finish();
            return;
        }
        try {
            String[] split = C5677p.m7643c(C5677p.m7643c(str).substring(7)).split(",");
            String str2 = split[0];
            String str3 = split[1];
            C1474g.m21708a("账号：" + str2);
            C1474g.m21708a("密码：" + str3);
            C5594i.m7839b().m7930W(str2, str3).m2583k(C1493w.m21634f(this)).mo2505d(new C6088b(this, true, str3, str2));
        } catch (Exception e) {
            e.printStackTrace();
            C1467b0.m21713e(this, "解析出错！！！");
            finish();
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3310e
    /* renamed from: G */
    public void mo6417G(boolean z) {
        String tipText = this.f24488u.getScanBoxView().getTipText();
        if (!TextUtils.isEmpty(tipText)) {
            String string = getString(R.string.tip_open_light);
            if (!z) {
                if (!tipText.contains(string)) {
                    return;
                }
                this.f24488u.getScanBoxView().setTipText(tipText.substring(0, tipText.indexOf(string)));
            } else if (tipText == null || tipText.contains(string)) {
            } else {
                ScanBoxView scanBoxView = this.f24488u.getScanBoxView();
                scanBoxView.setTipText(tipText + string);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        } else if (view.getId() != R.id.tv_chose_pic) {
        } else {
            C3476p.m15173x("STORAGE", "CAMERA").m15183n(new C6086a()).m15171z();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_scan);
        m15552L0(findViewById(R.id.rl_title));
        m6412U0();
        m6413T0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f24488u.m15641k();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f24488u.m15629z();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f24488u.m15634u();
        this.f24488u.m15630y();
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC3310e
    /* renamed from: s */
    public void mo6410s() {
        C1467b0.m21713e(this, getString(R.string.open_camera_error));
    }
}
