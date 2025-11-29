package com.slzhibo.library.ui.activity.home;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.FastLoginEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p067e.blankj.utilcode.util.AppUtils;
import p067e.slzhibo.library.base.BasePresenter;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.home.FastAuthLoginActivity */
/* loaded from: classes2.dex */
public class FastAuthLoginActivity extends BaseActivity {

    /* renamed from: n */
    public ImageView f4706n;

    /* renamed from: o */
    public String f4707o;

    /* renamed from: com.slzhibo.library.ui.activity.home.FastAuthLoginActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC1987a implements View.OnClickListener {
        public View$OnClickListenerC1987a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(FastAuthLoginActivity.this.f4707o)) {
                FastAuthLoginActivity.this.m18333i0();
            } else {
                FastAuthLoginActivity.this.m18334h0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.FastAuthLoginActivity$b */
    /* loaded from: classes2.dex */
    public class C1988b extends SimpleRxObserver<FastLoginEntity> {
        public C1988b(boolean z) {
            super(z);
        }

        /* renamed from: a */
        public void accept(FastLoginEntity fastLoginEntity) {
            if (fastLoginEntity != null) {
                FastAuthLoginActivity.this.m18332j(fastLoginEntity.accessToken);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            FastAuthLoginActivity.this.m18334h0();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.FastAuthLoginActivity$c */
    /* loaded from: classes2.dex */
    public class C1989c extends ServerResultFunction<FastLoginEntity> {
        public C1989c(FastAuthLoginActivity fastAuthLoginActivity) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_fast_auth_login;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        findViewById(R$id.tv_auth_login).setOnClickListener(new View$OnClickListenerC1987a());
    }

    /* renamed from: h0 */
    public final void m18334h0() {
        m18393j(R$string.fq_fast_auth_login_error_tips);
        finish();
    }

    /* renamed from: i0 */
    public final void m18333i0() {
        ApiRetrofit.getInstance().getApiService().authorizedLoginService(new RequestParams().getAuthorizedLoginParams(this.f4707o)).m484c(new C1989c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C1988b(false));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f4707o = getIntent().getStringExtra(ConstantUtils.LOGIN_ACCESS_TOKEN);
        String stringExtra = getIntent().getStringExtra(ConstantUtils.LOGIN_TYPE_LOGO);
        this.f4706n = (ImageView) findViewById(R$id.iv_type_logo);
        if (!TextUtils.isEmpty(stringExtra)) {
            GlideUtils.loadAvatar(this.f4601c, this.f4706n, stringExtra, R$drawable.fq_ic_login_sapgui);
        }
    }

    /* renamed from: j */
    public final void m18332j(String str) {
        if (AppUtils.m10413a("com.livesdk.livebroadcast")) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.livesdk.livebroadcast", "com.livesdk.login.library.LoginActivity"));
                intent.putExtra(ConstantUtils.LOGIN_ACCESS_TOKEN, str);
                startActivity(intent);
                finish();
            } catch (Exception e) {
                e.printStackTrace();
                m18334h0();
            }
        } else {
            m18334h0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }
}
