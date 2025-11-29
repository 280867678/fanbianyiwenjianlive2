package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.rank.ZhenRenAuthStatus;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11019c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.MimeType;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import org.jsoup.helper.C21214b;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.mine.PersonCertificationActivity */
/* loaded from: classes4.dex */
public class PersonCertificationActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f33232a = 2006;

    /* renamed from: g */
    private static final int f33233g = 2004;

    /* renamed from: b */
    private TextView f33234b;

    /* renamed from: c */
    private TextView f33235c;

    /* renamed from: d */
    private ImageView f33236d;

    /* renamed from: e */
    private TextView f33237e;

    /* renamed from: f */
    private TextView f33238f;

    /* renamed from: a */
    public static void m38862a(Context context) {
        context.startActivity(new Intent(context, PersonCertificationActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m38864a();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_person_certification;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33235c = (TextView) findViewById(C8607R.C8610id.tv_cet_now);
        this.f33235c.setOnClickListener(this);
        this.f33236d = (ImageView) findViewById(C8607R.C8610id.iv_status);
        findViewById(C8607R.C8610id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$PersonCertificationActivity$Su58PhaXm7y1FRy_YwsybdEtr20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PersonCertificationActivity.this.m38861a(view);
            }
        });
        this.f33237e = (TextView) findViewById(C8607R.C8610id.tv_desc1);
        this.f33238f = (TextView) findViewById(C8607R.C8610id.tv_status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38861a(View view) {
        finish();
    }

    /* renamed from: a */
    public void m38864a() {
        C8940b.m41306a(C8915i.f29293dC, ZhenRenAuthStatus.class).m41253a(new RequestCallback<ZhenRenAuthStatus>() { // from class: com.one.cucumber.ui.mine.PersonCertificationActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ZhenRenAuthStatus> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    int state = baseModel2.dataList.get(0).getState();
                    PersonCertificationActivity.this.m38863a(state);
                    C10624ag.m36660a("test", "requestStatus status:" + state);
                }
            }
        });
    }

    /* renamed from: a */
    public void m38863a(int i) {
        if (i == -1) {
            return;
        }
        if (i == 0) {
            this.f33235c.setVisibility(8);
            this.f33236d.setImageResource(C8607R.C8609drawable.mine_live_authentication_wait);
            this.f33237e.setVisibility(8);
            this.f33238f.setText("真人认证正在审核...");
            this.f33238f.setVisibility(0);
        } else if (i == 1) {
            this.f33235c.setVisibility(8);
            this.f33236d.setImageResource(C8607R.C8609drawable.mine_live_authentication_done);
            this.f33237e.setVisibility(8);
            this.f33238f.setText("已经认证真人成功！");
            this.f33238f.setVisibility(0);
        } else if (i == 2) {
            this.f33235c.setVisibility(8);
            this.f33236d.setImageResource(C8607R.C8609drawable.mine_live_authentication_fail);
            this.f33237e.setVisibility(8);
            this.f33238f.setText("真人认证被拒绝\n请重新拍摄视频提交审核");
            this.f33238f.setTextColor(-1693399);
            this.f33238f.setVisibility(0);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        view.getId();
        int i = C8607R.C8610id.tv_cet_now;
    }

    /* renamed from: b */
    public void m38859b() {
        final C11019c cVar = new C11019c(this);
        cVar.m35009a(C8607R.C8611layout.pop_modify_homepage_banner);
        ((TextView) cVar.m35002b(C8607R.C8610id.tv_default_head)).setText("拍摄视频");
        cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.PersonCertificationActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getId() != C8607R.C8610id.tv_default_head) {
                    int i = C8607R.C8610id.tv_choice_album;
                }
                cVar.dismiss();
            }
        }, C8607R.C8610id.tv_default_head, C8607R.C8610id.tv_choice_album, C8607R.C8610id.tv_cancel);
        cVar.m35004a(findViewById(C8607R.C8610id.root));
    }

    /* renamed from: c */
    private void m38858c() {
        new RxPermissions(this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new C99013());
    }

    /* renamed from: com.one.cucumber.ui.mine.PersonCertificationActivity$3 */
    /* loaded from: classes4.dex */
    class C99013 implements AbstractC17742ag<Boolean> {
        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
        }

        C99013() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            if (!bool.booleanValue()) {
                C10650ay.m36467a("请打开拍照和存储权限");
            } else {
                C17381b.m18542a(PersonCertificationActivity.this).m18538a(MimeType.ofVideo(), false).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1).m18518b(1).m18511e(false).m18522a(C9826xe5f6e751.INSTANCE).m18506j(2006);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m38857a() {
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30121d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2006 && i2 == -1) {
            m38860a(C17381b.m18536b(intent).get(0));
        }
    }

    /* renamed from: a */
    public void m38860a(String str) {
        showWaitingDialog();
        C1002b.m70391a(this.TAG).mo70346e("请求头像上传", new Object[0]);
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 2004, (Class) null, 111111));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2004) {
            String str = baseModel.url;
            C1002b.AbstractC1005b a = C1002b.m70391a(this.TAG);
            a.mo70346e("上传成功：" + baseModel.url, new Object[0]);
        }
        return super.handleResponseError(message);
    }
}
