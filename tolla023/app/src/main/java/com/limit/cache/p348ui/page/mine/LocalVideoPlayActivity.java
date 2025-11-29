package com.limit.cache.p348ui.page.mine;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p348ui.widget.CoverVideoPlayer;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p361k.C6573a;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6586h;
import com.shuyu.gsyvideoplayer.p363m.C6580b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import p063c.p089d.p090a.p093l.C1487q;

@Route(path = "/app/LocalVideoPlayActivity")
/* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity */
/* loaded from: classes.dex */
public class LocalVideoPlayActivity extends PlayerBaseActivity {

    /* renamed from: u */
    private CoverVideoPlayer f24736u;

    /* renamed from: v */
    private boolean f24737v;

    /* renamed from: w */
    private boolean f24738w;

    /* renamed from: x */
    private OrientationUtils f24739x;

    /* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity$a */
    /* loaded from: classes.dex */
    class C6219a extends C6580b {
        C6219a() {
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: M */
        public void mo5124M(String str, Object... objArr) {
            super.mo5124M(str, objArr);
            LocalVideoPlayActivity.this.f24739x.setEnable(true);
            LocalVideoPlayActivity.this.f24737v = true;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: v */
        public void mo5104v(String str, Object... objArr) {
            super.mo5104v(str, objArr);
            if (LocalVideoPlayActivity.this.f24739x != null) {
                LocalVideoPlayActivity.this.f24739x.backToProtVideo();
            }
        }
    }

    /* renamed from: T0 */
    public static void m6101T0(String str, String str2, String str3, boolean z, Activity activity) {
        Intent intent = new Intent(activity, LocalVideoPlayActivity.class);
        intent.putExtra("path", str);
        intent.putExtra("title", str2);
        intent.putExtra("cover", str3);
        intent.putExtra("needRotate", z);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public /* synthetic */ void m6099V0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public /* synthetic */ void m6097X0(View view, boolean z) {
        OrientationUtils orientationUtils = this.f24739x;
        if (orientationUtils != null) {
            orientationUtils.setEnable(!z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public /* synthetic */ void m6095Z0(View view) {
        this.f24739x.resolveByClick();
        this.f24736u.startWindowFullscreen(this, false, true);
    }

    /* renamed from: S0 */
    protected void m6102S0() {
        C5160h.m9301q0(this).m9308n(true).m9356D(EnumC5152b.FLAG_HIDE_BAR).m9355E();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f24739x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6565c.m5149p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f24737v || this.f24738w) {
            return;
        }
        this.f24736u.onConfigurationChanged(this, configuration, this.f24739x, true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_local_play);
        m6102S0();
        this.f24736u = (CoverVideoPlayer) findViewById(R.id.video_player);
        String stringExtra = getIntent().getStringExtra("path");
        String stringExtra2 = getIntent().getStringExtra("title");
        getIntent().getStringExtra("cover");
        boolean booleanExtra = getIntent().getBooleanExtra("needRotate", false);
        C1487q.m21655b("local", "path=" + stringExtra);
        this.f24739x = new OrientationUtils(this, this.f24736u);
        this.f24736u.setBottomProgressBarDrawable(getResources().getDrawable(R.drawable.video_seek_progress));
        this.f24739x.setEnable(false);
        if (booleanExtra) {
            this.f24739x.resolveByClick();
        }
        this.f24736u.getTitleTextView().setTextSize(14.0f);
        this.f24736u.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.m6099V0(view);
            }
        });
        new C6573a().setIsTouchWiget(true).setRotateViewAuto(true).setLooping(true).setAutoFullWithSize(true).setShowFullAnimation(false).setUrl(stringExtra).setCacheWithPlay(true).setVideoTitle(stringExtra2).setSeekRatio(20.0f).setVideoAllCallBack(new C6219a()).setLockClickListener(new AbstractC6586h() { // from class: com.limit.cache.ui.page.mine.l
            @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6586h
            /* renamed from: a */
            public final void mo5126a(View view, boolean z) {
                LocalVideoPlayActivity.this.m6097X0(view, z);
            }
        }).build((StandardGSYVideoPlayer) this.f24736u);
        this.f24736u.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.m6095Z0(view);
            }
        });
        this.f24736u.startPlayLogic();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f24737v) {
            this.f24736u.getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f24739x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f24736u.getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f24739x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        super.onPause();
        this.f24738w = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f24736u.getCurrentPlayer().onVideoResume(false);
        OrientationUtils orientationUtils = this.f24739x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        super.onResume();
        this.f24738w = false;
    }
}
