package com.limit.cache.p343ui.page.mine.user;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5521u;
import com.p486fq.p000x2d5a7ca1.R;
import java.io.File;
import java.io.IOException;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.p233q.p236c.AbstractC3125b;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;
import p423f.p441y.AbstractC7249c;

/* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity */
/* loaded from: classes.dex */
public final class AccountProofActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.user.AccountProofActivity$a */
    /* loaded from: classes.dex */
    public static final class C5972a implements AbstractC3125b {
        C5972a() {
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: a */
        public void mo10559a(IOException iOException) {
            if (iOException != null) {
                iOException.printStackTrace();
            }
            ToastUtils.m15311s("保存失败", new Object[0]);
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: b */
        public void mo10560b(File file) {
            ToastUtils.m15311s("保存成功", new Object[0]);
        }

        @Override // p063c.p219j.p220a.p233q.p236c.AbstractC3125b
        /* renamed from: c */
        public void mo10561c() {
            ToastUtils.m15311s("创建失败", new Object[0]);
        }
    }

    /* renamed from: G0 */
    private final String m26173G0(int i) {
        StringBuilder sb = new StringBuilder(i);
        if (i <= 0) {
            String sb2 = sb.toString();
            C7234l.m30616d(sb2, "sb.toString()");
            return sb2;
        }
        int i2 = 0;
        do {
            i2++;
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(AbstractC7249c.f26359b.mo25041d(62)));
        } while (i2 < i);
        String sb22 = sb.toString();
        C7234l.m30616d(sb22, "sb.toString()");
        return sb22;
    }

    /* renamed from: H0 */
    private final void m26174H0() {
        int m30344P;
        int m30344P2;
        String mo12201d = ApplicationC5319b.f20658h.mo12201d();
        String mo12202e = ApplicationC5319b.f20658h.mo12202e();
        if (TextUtils.isEmpty(mo12201d) || TextUtils.isEmpty(mo12202e)) {
            ToastUtils.m15311s("未获取到账号密码", new Object[0]);
            finish();
            return;
        }
        PromoLink mo12203f = ApplicationC5319b.f20658h.mo12203f();
        String link = mo12203f == null ? null : mo12203f.getLink();
        if (link != null) {
            m30344P = C7096q.m30344P(link, "?", 0, false, 6, null);
            if (m30344P > 0) {
                m30344P2 = C7096q.m30344P(link, "?", 0, false, 6, null);
                link = link.substring(0, m30344P2);
                C7234l.m30616d(link, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
        } else {
            link = "";
        }
        ((TextView) findViewById(R$id.tv_login_name)).setText(C7234l.m30623k("登录账号：", mo12201d));
        ((TextView) findViewById(R$id.tv_login_pwd)).setText(C7234l.m30623k("登录密码：", mo12202e));
        ((TextView) findViewById(R$id.tv_official_web)).setText(C7234l.m30623k("官网地址：", link));
        String m26173G0 = m26173G0(7);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) mo12201d);
        sb.append(',');
        sb.append((Object) mo12202e);
        String m24454d = C5508k.m24454d(C7234l.m30623k(m26173G0, C5508k.m24454d(sb.toString())));
        C1441g.f6854a.mo6765a(C7234l.m30623k("二维码内容：", m24454d));
        ((ImageView) findViewById(R$id.iv_qrcode)).setImageBitmap(C5521u.m24501a(m24454d, 200, 200));
        ((Button) findViewById(R$id.btn_save)).setEnabled(true);
    }

    /* renamed from: I0 */
    private final void m26175I0() {
        ((Button) findViewById(R$id.btn_save)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.user.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountProofActivity.m26176J0(AccountProofActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m26176J0(AccountProofActivity accountProofActivity, View view) {
        C7234l.m30617e(accountProofActivity, "this$0");
        accountProofActivity.m26179M0();
    }

    /* renamed from: K0 */
    private final void m26177K0() {
    }

    /* renamed from: M0 */
    private final void m26179M0() {
        Bitmap m14709b = C3086b.m14709b((LinearLayout) findViewById(R$id.ll_qrcode_bg));
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        C3086b.m14713f(this, externalFilesDir == null ? null : externalFilesDir.getAbsolutePath(), "账号凭证", m14709b, true, new C5972a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_account_proof);
        mo12187B0(findViewById(R.id.toolbar));
        mo12190F0("账号凭证");
        m26177K0();
        m26175I0();
        m26174H0();
    }
}
