package com.limit.cache.p342ui.page.mine.user;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5547u;
import com.p481cw.p482x173d658.R;
import java.io.File;
import java.io.IOException;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.p233q.p236c.AbstractC3143b;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;
import p421f.p439y.AbstractC7276c;

/* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity */
/* loaded from: classes.dex */
public final class AccountProofActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity$a */
    /* loaded from: classes.dex */
    public static final class C5999a implements AbstractC3143b {
        C5999a() {
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: a */
        public void mo5658a(IOException iOException) {
            if (iOException != null) {
                iOException.printStackTrace();
            }
            ToastUtils.m14501s("保存失败", new Object[0]);
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: b */
        public void mo5657b(File file) {
            ToastUtils.m14501s("保存成功", new Object[0]);
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3143b
        /* renamed from: c */
        public void mo5656c() {
            ToastUtils.m14501s("创建失败", new Object[0]);
        }
    }

    /* renamed from: G0 */
    private final String m5665G0(int i) {
        StringBuilder sb = new StringBuilder(i);
        if (i <= 0) {
            String sb2 = sb.toString();
            C7261l.m1864d(sb2, "sb.toString()");
            return sb2;
        }
        int i2 = 0;
        do {
            i2++;
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(AbstractC7276c.f29208b.mo1828d(62)));
        } while (i2 < i);
        String sb22 = sb.toString();
        C7261l.m1864d(sb22, "sb.toString()");
        return sb22;
    }

    /* renamed from: H0 */
    private final void m5664H0() {
        int m2116P;
        int m2116P2;
        String m14605d = ApplicationC5344b.f22811h.m14605d();
        String m14604e = ApplicationC5344b.f22811h.m14604e();
        if (TextUtils.isEmpty(m14605d) || TextUtils.isEmpty(m14604e)) {
            ToastUtils.m14501s("未获取到账号密码", new Object[0]);
            finish();
            return;
        }
        PromoLink m14603f = ApplicationC5344b.f22811h.m14603f();
        String link = m14603f == null ? null : m14603f.getLink();
        if (link != null) {
            m2116P = C7123q.m2116P(link, "?", 0, false, 6, null);
            if (m2116P > 0) {
                m2116P2 = C7123q.m2116P(link, "?", 0, false, 6, null);
                link = link.substring(0, m2116P2);
                C7261l.m1864d(link, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
        } else {
            link = "";
        }
        ((TextView) findViewById(R$id.tv_login_name)).setText(C7261l.m1857k("登录账号：", m14605d));
        ((TextView) findViewById(R$id.tv_login_pwd)).setText(C7261l.m1857k("登录密码：", m14604e));
        ((TextView) findViewById(R$id.tv_official_web)).setText(C7261l.m1857k("官网地址：", link));
        String m5665G0 = m5665G0(7);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) m14605d);
        sb.append(',');
        sb.append((Object) m14604e);
        String m6987d = C5534k.m6987d(C7261l.m1857k(m5665G0, C5534k.m6987d(sb.toString())));
        C1459g.f6860a.m20683a(C7261l.m1857k("二维码内容：", m6987d));
        ((ImageView) findViewById(R$id.iv_qrcode)).setImageBitmap(C5547u.m6943a(m6987d, 200, 200));
        ((Button) findViewById(R$id.btn_save)).setEnabled(true);
    }

    /* renamed from: I0 */
    private final void m5663I0() {
        ((Button) findViewById(R$id.btn_save)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountProofActivity.m5662J0(AccountProofActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m5662J0(AccountProofActivity accountProofActivity, View view) {
        C7261l.m1863e(accountProofActivity, "this$0");
        accountProofActivity.m5659M0();
    }

    /* renamed from: K0 */
    private final void m5661K0() {
    }

    /* renamed from: M0 */
    private final void m5659M0() {
        Bitmap m15050b = C3104b.m15050b((LinearLayout) findViewById(R$id.ll_qrcode_bg));
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        C3104b.m15046f(this, externalFilesDir == null ? null : externalFilesDir.getAbsolutePath(), "账号凭证", m15050b, true, new C5999a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_proof);
        m14616B0(findViewById(R.id.toolbar));
        m14612F0("账号凭证");
        m5661K0();
        m5663I0();
        m5664H0();
    }
}
