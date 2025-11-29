package com.limit.cache.p343ui.page.mine;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p343ui.widget.SmartPickVideo;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p357k.C6204a;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6217h;
import com.shuyu.gsyvideoplayer.p359m.C6211b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import p063c.p089d.p090a.p093l.C1453p;

@Route(path = "/app/LocalVideoPlayActivity")
/* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity */
/* loaded from: classes.dex */
public class LocalVideoPlayActivity extends PlayerBaseActivity {

    /* renamed from: u */
    private SmartPickVideo f21936u;

    /* renamed from: v */
    private boolean f21937v;

    /* renamed from: w */
    private boolean f21938w;

    /* renamed from: x */
    private OrientationUtils f21939x;

    /* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity$a */
    /* loaded from: classes.dex */
    class C5899a extends C6211b {
        C5899a() {
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: F */
        public void mo19266F(String str, Object... objArr) {
            super.mo19266F(str, objArr);
            LocalVideoPlayActivity.this.f21939x.setEnable(true);
            LocalVideoPlayActivity.this.f21937v = true;
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: r */
        public void mo19270r(String str, Object... objArr) {
            super.mo19270r(str, objArr);
            if (LocalVideoPlayActivity.this.f21939x != null) {
                LocalVideoPlayActivity.this.f21939x.backToProtVideo();
            }
        }
    }

    /* renamed from: J0 */
    public static void m25948J0(String str, String str2, String str3, boolean z, Activity activity) {
        Intent intent = new Intent(activity, LocalVideoPlayActivity.class);
        intent.putExtra("path", str);
        intent.putExtra("title", str2);
        intent.putExtra("cover", str3);
        intent.putExtra("needRotate", z);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public /* synthetic */ void mo21607L0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public /* synthetic */ void mo21608N0(View view, boolean z) {
        OrientationUtils orientationUtils = this.f21939x;
        if (orientationUtils != null) {
            orientationUtils.setEnable(!z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public /* synthetic */ void mo21609P0(View view) {
        this.f21939x.resolveByClick();
        this.f21936u.startWindowFullscreen(this, false, true);
    }

    /* renamed from: I0 */
    protected void mo21606I0() {
        C5062h.m22686q0(this).mo18453n(true).mo18431D(EnumC5054b.FLAG_HIDE_BAR).mo18432E();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f21939x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6196c.m26993p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f21937v || this.f21938w) {
            return;
        }
        this.f21936u.onConfigurationChanged(this, configuration, this.f21939x, true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_local_play);
        mo21606I0();
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R.id.video_player);
        this.f21936u = smartPickVideo;
        smartPickVideo.getFullscreenButton().setVisibility(8);
        String stringExtra = getIntent().getStringExtra("path");
        String stringExtra2 = getIntent().getStringExtra("title");
        getIntent().getStringExtra("cover");
        boolean booleanExtra = getIntent().getBooleanExtra("needRotate", false);
        C1453p.m7404b("local", "path=" + stringExtra);
        this.f21939x = new OrientationUtils(this, this.f21936u);
        this.f21936u.setBottomProgressBarDrawable(getResources().getDrawable(R.drawable.video_seek_progress));
        this.f21939x.setEnable(false);
        if (booleanExtra) {
            this.f21939x.resolveByClick();
        }
        this.f21936u.getTitleTextView().setTextSize(14.0f);
        this.f21936u.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.mo21607L0(view);
            }
        });
        new C6204a().setIsTouchWiget(true).setRotateViewAuto(true).setLooping(true).setAutoFullWithSize(true).setShowFullAnimation(false).setUrl(stringExtra).setCacheWithPlay(true).setVideoTitle(stringExtra2).setSeekRatio(20.0f).setVideoAllCallBack(new C5899a()).setLockClickListener(new AbstractC6217h() { // from class: com.limit.cache.ui.page.mine.l
            @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6217h
            /* renamed from: a */
            public final void mo21640a(View view, boolean z) {
                LocalVideoPlayActivity.this.mo21608N0(view, z);
            }
        }).build((StandardGSYVideoPlayer) this.f21936u);
        this.f21936u.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.mo21609P0(view);
            }
        });
        this.f21936u.startPlayLogic();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f21937v) {
            this.f21936u.getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f21939x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f21936u.getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f21939x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        super.onPause();
        this.f21938w = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f21936u.getCurrentPlayer().onVideoResume(false);
        OrientationUtils orientationUtils = this.f21939x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        super.onResume();
        this.f21938w = false;
    }
}
