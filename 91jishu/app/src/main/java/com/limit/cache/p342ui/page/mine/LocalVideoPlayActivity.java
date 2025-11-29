package com.limit.cache.p342ui.page.mine;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.p342ui.widget.SmartPickVideo;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p356k.C6231a;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6244h;
import com.shuyu.gsyvideoplayer.p358m.C6238b;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import p063c.p089d.p090a.p093l.C1471p;

@Route(path = "/app/LocalVideoPlayActivity")
/* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity */
/* loaded from: classes.dex */
public class LocalVideoPlayActivity extends PlayerBaseActivity {

    /* renamed from: u */
    private SmartPickVideo f24088u;

    /* renamed from: v */
    private boolean f24089v;

    /* renamed from: w */
    private boolean f24090w;

    /* renamed from: x */
    private OrientationUtils f24091x;

    /* renamed from: com.limit.cache.ui.page.mine.LocalVideoPlayActivity$a */
    /* loaded from: classes.dex */
    class C5926a extends C6238b {
        C5926a() {
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: F */
        public void mo4997F(String str, Object... objArr) {
            super.mo4997F(str, objArr);
            LocalVideoPlayActivity.this.f24091x.setEnable(true);
            LocalVideoPlayActivity.this.f24089v = true;
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: r */
        public void mo4977r(String str, Object... objArr) {
            super.mo4977r(str, objArr);
            if (LocalVideoPlayActivity.this.f24091x != null) {
                LocalVideoPlayActivity.this.f24091x.backToProtVideo();
            }
        }
    }

    /* renamed from: J0 */
    public static void m5837J0(String str, String str2, String str3, boolean z, Activity activity) {
        Intent intent = new Intent(activity, LocalVideoPlayActivity.class);
        intent.putExtra("path", str);
        intent.putExtra("title", str2);
        intent.putExtra("cover", str3);
        intent.putExtra("needRotate", z);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public /* synthetic */ void m5835L0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public /* synthetic */ void m5833N0(View view, boolean z) {
        OrientationUtils orientationUtils = this.f24091x;
        if (orientationUtils != null) {
            orientationUtils.setEnable(!z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public /* synthetic */ void m5831P0(View view) {
        this.f24091x.resolveByClick();
        this.f24088u.startWindowFullscreen(this, false, true);
    }

    /* renamed from: I0 */
    protected void m5838I0() {
        C5087h.m8391q0(this).m8398n(true).m8446D(EnumC5079b.FLAG_HIDE_BAR).m8445E();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f24091x;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6223c.m5022p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f24089v || this.f24090w) {
            return;
        }
        this.f24088u.onConfigurationChanged(this, configuration, this.f24091x, true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_local_play);
        m5838I0();
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R.id.video_player);
        this.f24088u = smartPickVideo;
        smartPickVideo.getFullscreenButton().setVisibility(8);
        String stringExtra = getIntent().getStringExtra("path");
        String stringExtra2 = getIntent().getStringExtra("title");
        getIntent().getStringExtra("cover");
        boolean booleanExtra = getIntent().getBooleanExtra("needRotate", false);
        C1471p.m20641b("local", "path=" + stringExtra);
        this.f24091x = new OrientationUtils(this, this.f24088u);
        this.f24088u.setBottomProgressBarDrawable(getResources().getDrawable(R.drawable.video_seek_progress));
        this.f24091x.setEnable(false);
        if (booleanExtra) {
            this.f24091x.resolveByClick();
        }
        this.f24088u.getTitleTextView().setTextSize(14.0f);
        this.f24088u.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.m5835L0(view);
            }
        });
        new C6231a().setIsTouchWiget(true).setRotateViewAuto(true).setLooping(true).setAutoFullWithSize(true).setShowFullAnimation(false).setUrl(stringExtra).setCacheWithPlay(true).setVideoTitle(stringExtra2).setSeekRatio(20.0f).setVideoAllCallBack(new C5926a()).setLockClickListener(new AbstractC6244h() { // from class: com.limit.cache.ui.page.mine.l
            @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6244h
            /* renamed from: a */
            public final void mo4999a(View view, boolean z) {
                LocalVideoPlayActivity.this.m5833N0(view, z);
            }
        }).build((StandardGSYVideoPlayer) this.f24088u);
        this.f24088u.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayActivity.this.m5831P0(view);
            }
        });
        this.f24088u.startPlayLogic();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f24089v) {
            this.f24088u.getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f24091x;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f24088u.getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f24091x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        super.onPause();
        this.f24090w = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f24088u.getCurrentPlayer().onVideoResume(false);
        OrientationUtils orientationUtils = this.f24091x;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        super.onResume();
        this.f24090w = false;
    }
}
