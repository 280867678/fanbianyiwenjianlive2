package com.niming.weipa.p298ui.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.p155a.SimpleTarget;
import com.bumptech.glide.request.p156b.Transition;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p298ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p298ui.main.MainActivity3;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.splash.SplashAdActivity */
/* loaded from: classes2.dex */
public class SplashAdActivity extends BaseActivity {

    /* renamed from: a */
    private AuthLoginDeviceModel.StartupBean f32202a;

    /* renamed from: b */
    private String f32203b;
    @BindView(R.id.cl_ad_panel)
    ConstraintLayout clAdPanel;
    @BindView(R.id.cl_background)
    ConstraintLayout clBackground;

    /* renamed from: e */
    private boolean f32206e;
    @BindView(R.id.iv_ad)
    ResizableImageView ivAd;
    @BindView(R.id.ivText_backup)
    ImageView ivText_backup;
    @BindView(R.id.iv_icon_backup)
    ImageView iv_icon_backup;
    @BindView(R.id.tv_skip_ad)
    TextView tvSkipAd;

    /* renamed from: c */
    private Handler f32204c = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.splash.SplashAdActivity.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    SplashAdActivity.this.m7052a();
                    break;
                case 2:
                    GlideApp.m12024c(SplashAdActivity.this.activity.getApplicationContext()).mo11805b(SplashAdActivity.this.f32203b).mo11933a(DiskCacheStrategy.f13698a).m28498a((GlideRequest<Drawable>) new SimpleTarget<Drawable>() { // from class: com.niming.weipa.ui.splash.SplashAdActivity.1.1
                        @Override // com.bumptech.glide.request.p155a.Target
                        /* renamed from: a */
                        public /* bridge */ /* synthetic */ void mo7038a(@NonNull Object obj, @Nullable Transition fVar) {
                            m7039a((Drawable) obj, (Transition<? super Drawable>) fVar);
                        }

                        @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
                        /* renamed from: b */
                        public void mo7037b(@Nullable Drawable drawable) {
                            super.mo7037b(drawable);
                            SplashAdActivity.this.clAdPanel.setVisibility(0);
                            SplashAdActivity.this.iv_icon_backup.setVisibility(0);
                            SplashAdActivity.this.ivText_backup.setVisibility(0);
                        }

                        /* renamed from: a */
                        public void m7039a(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> fVar) {
                            LogUtils.m31413b("===当前广告缓存成功了");
                            SplashAdActivity.this.clAdPanel.setVisibility(0);
                            GlideApp.m12034a(SplashAdActivity.this.activity).mo11812b(drawable).m28499a((ImageView) SplashAdActivity.this.ivAd);
                        }
                    });
                    SplashAdActivity.this.m7047c();
                    SplashAdActivity.this.clAdPanel.setAlpha(0.0f);
                    SplashAdActivity.this.clAdPanel.animate().setDuration(1000L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                    SplashAdActivity.this.f32204c.sendEmptyMessageDelayed(1, 1000L);
                    break;
                case 3:
                    SplashAdActivity.this.m7049b();
                    break;
            }
            return true;
        }
    });

    /* renamed from: d */
    private int f32205d = 5;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_splash_ad;
    }

    /* renamed from: a */
    public static void m7051a(Context context, AuthLoginDeviceModel.StartupBean startupBean) {
        Intent intent = new Intent(context, SplashAdActivity.class);
        intent.putExtra("startupBean", startupBean);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7052a() {
        this.f32205d--;
        m7047c();
        if (this.f32205d <= 0) {
            this.tvSkipAd.setText("进入");
            this.tvSkipAd.setEnabled(true);
            return;
        }
        this.tvSkipAd.setEnabled(false);
        this.f32204c.sendEmptyMessageDelayed(1, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7049b() {
        MainActivity3.m8667a(this.activity);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7047c() {
        this.tvSkipAd.setText(getString(R.string.skip_ad, new Object[]{Integer.valueOf(this.f32205d)}));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f32202a = (AuthLoginDeviceModel.StartupBean) getIntent().getSerializableExtra("startupBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        ScreenUtils.m30385a(this);
        BarUtils.m29545a((Activity) this, false);
        BarUtils.m29534a(false);
        this.clBackground.setVisibility(0);
        this.clAdPanel.setVisibility(4);
        this.tvSkipAd.setEnabled(false);
        m7043e();
    }

    /* renamed from: d */
    private void m7045d() {
        if (ObjectUtils.m30713a(this.f32202a)) {
            this.f32204c.sendEmptyMessage(3);
            return;
        }
        this.f32203b = this.f32202a.getCover();
        this.f32204c.sendEmptyMessage(2);
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f32204c.removeMessages(1);
        this.f32204c.removeMessages(2);
        this.f32204c.removeMessages(3);
    }

    @OnClick({R.id.tv_skip_ad, R.id.iv_ad})
    public void onViewClickedAD(View view) {
        int id = view.getId();
        if (id != R.id.iv_ad) {
            if (id == R.id.tv_skip_ad) {
                m7049b();
            }
        } else if (ObjectUtils.m30698b(this.f32202a)) {
            ActivityJumpUtil.m6611a(this.activity, this.f32202a.getLink(), true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f32206e) {
            this.f32204c.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BarUtils.m29517d()) {
            BarUtils.m29521c((Activity) this, false);
        }
        if (this.f32206e) {
            this.f32204c.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* renamed from: e */
    private void m7043e() {
        if (!TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
            ValidatePasswordActivity.m8740a(this.activity, 1);
        } else {
            m7045d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        L.m6439a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            m7045d();
        }
    }
}
