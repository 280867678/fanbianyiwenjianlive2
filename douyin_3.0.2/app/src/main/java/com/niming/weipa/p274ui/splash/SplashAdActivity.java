package com.niming.weipa.p274ui.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p274ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p274ui.main.MainActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.L;
import java.io.File;
import java.util.concurrent.ExecutionException;

/* renamed from: com.niming.weipa.ui.splash.SplashAdActivity */
/* loaded from: classes2.dex */
public class SplashAdActivity extends BaseActivity {

    /* renamed from: a */
    private AuthLoginDeviceModel.StartupBean f28766a;

    /* renamed from: b */
    private String f28767b;
    @BindView(R.id.cl_ad_panel)
    ConstraintLayout clAdPanel;
    @BindView(R.id.cl_background)
    ConstraintLayout clBackground;

    /* renamed from: e */
    private boolean f28770e;
    @BindView(R.id.iv_ad)
    ImageView ivAd;
    @BindView(R.id.tv_skip_ad)
    TextView tvSkipAd;

    /* renamed from: c */
    private Handler f28768c = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.splash.SplashAdActivity.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    SplashAdActivity.this.m6779a();
                    break;
                case 2:
                    SplashAdActivity.this.clAdPanel.setVisibility(0);
                    GlideApp.m9654a(SplashAdActivity.this.activity).mo9425b(SplashAdActivity.this.f28767b).mo9452m().mo9450o().mo9456k().m25366a(SplashAdActivity.this.ivAd);
                    SplashAdActivity.this.m6774c();
                    SplashAdActivity.this.clAdPanel.setAlpha(0.0f);
                    SplashAdActivity.this.clAdPanel.animate().setDuration(1000L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                    SplashAdActivity.this.f28768c.sendEmptyMessageDelayed(1, 1000L);
                    break;
                case 3:
                    SplashAdActivity.this.m6776b();
                    break;
            }
            return true;
        }
    });

    /* renamed from: d */
    private int f28769d = 5;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_splash_ad;
    }

    /* renamed from: a */
    public static void m6778a(Context context, AuthLoginDeviceModel.StartupBean startupBean) {
        Intent intent = new Intent(context, SplashAdActivity.class);
        intent.putExtra("startupBean", startupBean);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6779a() {
        this.f28769d--;
        m6774c();
        if (this.f28769d <= 0) {
            this.tvSkipAd.setText("进入");
            this.tvSkipAd.setEnabled(true);
            return;
        }
        this.tvSkipAd.setEnabled(false);
        this.f28768c.sendEmptyMessageDelayed(1, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6776b() {
        MainActivity.m7649a(this.activity);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m6774c() {
        this.tvSkipAd.setText(getString(R.string.skip_ad, new Object[]{Integer.valueOf(this.f28769d)}));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28766a = (AuthLoginDeviceModel.StartupBean) getIntent().getSerializableExtra("startupBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        ScreenUtils.m26830a(this);
        BarUtils.m26432a((Activity) this, false);
        BarUtils.m26423a(false);
        this.clBackground.setVisibility(0);
        this.clAdPanel.setVisibility(4);
        this.tvSkipAd.setEnabled(false);
        m6770e();
    }

    /* renamed from: d */
    private void m6772d() {
        if (ObjectUtils.m27085a(this.f28766a)) {
            this.f28768c.sendEmptyMessage(3);
            return;
        }
        this.f28767b = this.f28766a.getCover();
        new Thread(new Runnable() { // from class: com.niming.weipa.ui.splash.SplashAdActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    File file = GlideApp.m9654a(SplashAdActivity.this.activity).mo9404n().mo9510b(SplashAdActivity.this.f28767b).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9489c(true)).m25358b().get();
                    if (file.exists()) {
                        LogUtils.m27671b("===当前广告的缓存：" + file.getAbsolutePath());
                        SplashAdActivity.this.f28768c.sendEmptyMessage(2);
                    } else {
                        LogUtils.m27671b("===当前广告没有缓存：");
                        SplashAdActivity.this.f28768c.sendEmptyMessage(3);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    SplashAdActivity.this.f28768c.sendEmptyMessage(3);
                } catch (ExecutionException e2) {
                    e2.printStackTrace();
                    SplashAdActivity.this.f28768c.sendEmptyMessage(3);
                }
            }
        }).start();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f28768c.removeMessages(1);
        this.f28768c.removeMessages(2);
        this.f28768c.removeMessages(3);
    }

    @OnClick({R.id.tv_skip_ad, R.id.iv_ad})
    public void onViewClickedAD(View view) {
        int id = view.getId();
        if (id != R.id.iv_ad) {
            if (id == R.id.tv_skip_ad) {
                m6776b();
            }
        } else if (ObjectUtils.m27072b(this.f28766a)) {
            ActivityJumpUtil.m6491a(this.activity, this.f28766a.getLink(), true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f28770e) {
            this.f28768c.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BarUtils.m26407d()) {
            BarUtils.m26411c((Activity) this, false);
        }
        if (this.f28770e) {
            this.f28768c.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* renamed from: e */
    private void m6770e() {
        if (!TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
            ValidatePasswordActivity.m7730a(this.activity, 1);
        } else {
            m6772d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        L.m6387a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            m6772d();
        }
    }
}
