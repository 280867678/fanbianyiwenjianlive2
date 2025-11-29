package com.limit.cache.p348ui.page.mine.user;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.PromoLink;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p346h.C5690z;
import com.p490wr.p491xf0493707.R;
import java.io.File;
import java.io.IOException;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p235q.p238c.AbstractC3167b;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;
import p426f.p444y.AbstractC7619c;

/* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity */
/* loaded from: classes.dex */
public final class AccountProofActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity$a */
    /* loaded from: classes.dex */
    public static final class C6292a implements AbstractC3167b {
        C6292a() {
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: c */
        public void mo5924c(File file) {
            ToastUtils.m15411t("保存成功", new Object[0]);
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: d */
        public void mo5923d(IOException iOException) {
            if (iOException != null) {
                iOException.printStackTrace();
            }
            ToastUtils.m15411t("保存失败", new Object[0]);
        }

        @Override // p063c.p221k.p222a.p235q.p238c.AbstractC3167b
        /* renamed from: e */
        public void mo5922e() {
            ToastUtils.m15411t("创建失败", new Object[0]);
        }
    }

    /* renamed from: Q0 */
    private final String m5931Q0(int i) {
        StringBuilder sb = new StringBuilder(i);
        if (i <= 0) {
            String sb2 = sb.toString();
            C7603l.m1981d(sb2, "sb.toString()");
            return sb2;
        }
        int i2 = 0;
        do {
            i2++;
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(AbstractC7619c.f29967b.mo1945d(62)));
        } while (i2 < i);
        String sb22 = sb.toString();
        C7603l.m1981d(sb22, "sb.toString()");
        return sb22;
    }

    /* renamed from: R0 */
    private final void m5930R0() {
        int m2242Q;
        int m2242Q2;
        String m15542d = ApplicationC5437b.f23061h.m15542d();
        String m15541e = ApplicationC5437b.f23061h.m15541e();
        if (TextUtils.isEmpty(m15542d) || TextUtils.isEmpty(m15541e)) {
            ToastUtils.m15411t("未获取到账号密码", new Object[0]);
            finish();
            return;
        }
        PromoLink m15540f = ApplicationC5437b.f23061h.m15540f();
        String link = m15540f == null ? null : m15540f.getLink();
        if (link != null) {
            m2242Q = C7465q.m2242Q(link, "?", 0, false, 6, null);
            if (m2242Q > 0) {
                m2242Q2 = C7465q.m2242Q(link, "?", 0, false, 6, null);
                link = link.substring(0, m2242Q2);
                C7603l.m1981d(link, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
        } else {
            link = "";
        }
        ((TextView) findViewById(R$id.tv_login_name)).setText(C7603l.m1974k("登录账号：", m15542d));
        ((TextView) findViewById(R$id.tv_login_pwd)).setText(C7603l.m1974k("登录密码：", m15541e));
        ((TextView) findViewById(R$id.tv_official_web)).setText(C7603l.m1974k("官网地址：", link));
        String m5931Q0 = m5931Q0(7);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) m15542d);
        sb.append(',');
        sb.append((Object) m15541e);
        String m7642d = C5677p.m7642d(C7603l.m1974k(m5931Q0, C5677p.m7642d(sb.toString())));
        C1474g.f6864a.m21704a(C7603l.m1974k("二维码内容：", m7642d));
        ((ImageView) findViewById(R$id.iv_qrcode)).setImageBitmap(C5690z.m7598a(m7642d, 200, 200));
        ((Button) findViewById(R$id.btn_save)).setEnabled(true);
    }

    /* renamed from: S0 */
    private final void m5929S0() {
        ((Button) findViewById(R$id.btn_save)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountProofActivity.m5928T0(AccountProofActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5928T0(AccountProofActivity accountProofActivity, View view) {
        C7603l.m1980e(accountProofActivity, "this$0");
        accountProofActivity.m5925W0();
    }

    /* renamed from: U0 */
    private final void m5927U0() {
    }

    /* renamed from: W0 */
    private final void m5925W0() {
        Bitmap m16051c = C3128b.m16051c((LinearLayout) findViewById(R$id.ll_qrcode_bg));
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        C3128b.m16047g(this, externalFilesDir == null ? null : externalFilesDir.getAbsolutePath(), "账号凭证", m16051c, true, new C6292a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_proof);
        m15552L0(findViewById(R.id.toolbar));
        m15548P0("账号凭证");
        m5927U0();
        m5929S0();
        m5930R0();
    }
}
