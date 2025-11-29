package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.DefaultHeadAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import org.jsoup.helper.C21214b;

/* renamed from: com.one.cucumber.ui.mine.DefaultHeadActivity */
/* loaded from: classes4.dex */
public class DefaultHeadActivity extends BackBaseActivity {

    /* renamed from: d */
    private RecyclerView f32903d;

    /* renamed from: e */
    private RelativeLayout f32904e;

    /* renamed from: f */
    private DefaultHeadAdapter f32905f;

    /* renamed from: g */
    private final int f32906g = 1001;

    /* renamed from: a */
    public static void m39087a(Context context) {
        context.startActivity(new Intent(context, DefaultHeadActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f32903d.setLayoutManager(new GridLayoutManager(this, 3));
        this.f32905f = new DefaultHeadAdapter();
        this.f32903d.setAdapter(this.f32905f);
        int vipLogo = C10633an.m36595a().m36558l().getVipLogo();
        this.f32904e.setVisibility((vipLogo < 1 || vipLogo > 4) ? 0 : 8);
        this.f32905f.setOnItemClickListener(new DefaultHeadAdapter.AbstractC8695b() { // from class: com.one.cucumber.ui.mine.-$$Lambda$DefaultHeadActivity$8M5qBmZzBaEd15c_F2yvk869KZk
            @Override // com.one.cucumber.adapter.DefaultHeadAdapter.AbstractC8695b
            public final void onItemClick(int i, int i2) {
                DefaultHeadActivity.this.m39088a(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39088a(int i, int i2) {
        showWaitingDialog();
        C10633an.m36595a().m36584a("default_head", i2);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), i);
        File file = new File(getCacheDir(), "head.jpg");
        FileUtils.saveBitmap(decodeResource, file);
        m39085c(file.getAbsolutePath());
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.default_head;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f32905f.m41884a(C10633an.m36595a().m36576b("default_head", -1));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_default_head;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32903d = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f32904e = (RelativeLayout) findViewById(C8607R.C8610id.rl_up);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.tv_get) {
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30130m);
            VipRechargeActivity.m38389a(this.mContext);
            finish();
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_get);
    }

    /* renamed from: b */
    public void m39086b(final String str) {
        C8940b.m41303c(C8915i.f29168ak).m41250a(C17720u.f56303aa, str).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.DefaultHeadActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                UserInfoBean l = C10633an.m36595a().m36558l();
                l.setIcon(str);
                C10633an.m36595a().m36587a(l);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a("修改失败");
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                DefaultHeadActivity.this.finish();
            }
        });
    }

    /* renamed from: c */
    public void m39085c(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 1001, (Class) null, 111111));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1001) {
            m39086b(baseModel.url);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (message.what != 1001) {
            return true;
        }
        hideWaitingDialog();
        C10650ay.m36467a("修改失败");
        return true;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        if (message.what != 1001) {
            return true;
        }
        hideWaitingDialog();
        C10650ay.m36467a("修改失败");
        return true;
    }
}
