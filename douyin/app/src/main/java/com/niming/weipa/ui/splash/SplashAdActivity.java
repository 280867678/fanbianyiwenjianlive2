package com.niming.weipa.ui.splash;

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
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.e;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.v0;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.request.k.n;
import com.bumptech.glide.request.l.f;
import com.niming.framework.basedb.h;
import com.niming.framework.image.c;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.ui.lock.ValidatePasswordActivity;
import com.niming.weipa.ui.main.MainActivity3;
import com.niming.weipa.utils.b;
import com.niming.weipa.utils.u;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class SplashAdActivity extends BaseActivity {
    @BindView(R.id.cl_ad_panel)
    ConstraintLayout clAdPanel;
    @BindView(R.id.cl_background)
    ConstraintLayout clBackground;
    @BindView(R.id.iv_ad)
    ResizableImageView ivAd;
    @BindView(R.id.ivText_backup)
    ImageView ivText_backup;
    @BindView(R.id.iv_icon_backup)
    ImageView iv_icon_backup;
    private AuthLoginDeviceModel.StartupBean o0;
    private String p0;
    private Handler q0 = new Handler(new a());
    private int r0 = 5;
    private boolean s0;
    @BindView(R.id.tv_skip_ad)
    TextView tvSkipAd;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Handler.Callback {

        /* renamed from: com.niming.weipa.ui.splash.SplashAdActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0341a extends n<Drawable> {
            C0341a() {
            }

            @Override // com.bumptech.glide.request.k.p
            public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable f fVar) {
                a((Drawable) obj, (f<? super Drawable>) fVar);
            }

            @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
            public void a(@Nullable Drawable drawable) {
                super.a(drawable);
                SplashAdActivity.this.clAdPanel.setVisibility(0);
                SplashAdActivity.this.iv_icon_backup.setVisibility(0);
                SplashAdActivity.this.ivText_backup.setVisibility(0);
            }

            public void a(@NonNull Drawable drawable, @Nullable f<? super Drawable> fVar) {
                LogUtils.b("===当前广告缓存成功了");
                if (!((com.niming.framework.base.BaseActivity) SplashAdActivity.this).activity.isDestroyed()) {
                    SplashAdActivity.this.clAdPanel.setVisibility(0);
                    com.niming.framework.image.a.a(((com.niming.framework.base.BaseActivity) SplashAdActivity.this).activity).d(drawable).a((ImageView) SplashAdActivity.this.ivAd);
                }
            }
        }

        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                SplashAdActivity.this.d();
            } else if (i == 2) {
                com.niming.framework.image.a.c(((com.niming.framework.base.BaseActivity) SplashAdActivity.this).activity.getApplicationContext()).a(SplashAdActivity.this.p0).a(j.f3828a).b((c<Drawable>) new C0341a());
                SplashAdActivity.this.g();
                SplashAdActivity.this.clAdPanel.setAlpha(0.0f);
                SplashAdActivity.this.clAdPanel.animate().setDuration(1000L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                SplashAdActivity.this.q0.sendEmptyMessageDelayed(1, 1000L);
            } else if (i == 3) {
                SplashAdActivity.this.c();
            }
            return true;
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_splash_ad;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = (AuthLoginDeviceModel.StartupBean) getIntent().getSerializableExtra("startupBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        v0.d(this);
        e.d((Activity) this, false);
        e.a(false);
        this.clBackground.setVisibility(0);
        this.clAdPanel.setVisibility(4);
        this.tvSkipAd.setEnabled(false);
        b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        u.a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            h();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.q0.removeMessages(1);
        this.q0.removeMessages(2);
        this.q0.removeMessages(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.s0) {
            this.q0.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (e.d()) {
            e.b((Activity) this, false);
        }
        if (this.s0) {
            this.q0.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    @OnClick({R.id.tv_skip_ad, R.id.iv_ad})
    public void onViewClickedAD(View view) {
        int id = view.getId();
        if (id != R.id.iv_ad) {
            if (id == R.id.tv_skip_ad) {
                c();
            }
        } else if (k0.c(this.o0)) {
            b.a(this.activity, this.o0.getLink(), true, true, "start_up");
        }
    }

    public static void a(Context context, AuthLoginDeviceModel.StartupBean startupBean) {
        Intent intent = new Intent(context, SplashAdActivity.class);
        intent.putExtra("startupBean", startupBean);
        context.startActivity(intent);
    }

    private void b() {
        if (!TextUtils.isEmpty(h.a().c(com.niming.weipa.b.a.k))) {
            ValidatePasswordActivity.a(this.activity, 1);
        } else {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        MainActivity3.a(this.activity);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.r0--;
        g();
        if (this.r0 <= 0) {
            this.tvSkipAd.setText("进入");
            this.tvSkipAd.setEnabled(true);
            return;
        }
        this.tvSkipAd.setEnabled(false);
        this.q0.sendEmptyMessageDelayed(1, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.tvSkipAd.setText(getString(R.string.skip_ad, new Object[]{Integer.valueOf(this.r0)}));
    }

    private void h() {
        if (k0.b(this.o0)) {
            this.q0.sendEmptyMessage(3);
            return;
        }
        this.p0 = this.o0.getCover();
        this.q0.sendEmptyMessage(2);
    }
}
