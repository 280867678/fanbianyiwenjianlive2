package com.niming.weipa.p298ui.record_video.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.widget.XVideoPlayer;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p320a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p322c.LockClickListener;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.record_video.activity.LocalVideoPlayerActivity */
/* loaded from: classes2.dex */
public class LocalVideoPlayerActivity extends BaseActivity {

    /* renamed from: a */
    XVideoPlayer f31843a;

    /* renamed from: b */
    private String f31844b;

    /* renamed from: c */
    private boolean f31845c;

    /* renamed from: d */
    private boolean f31846d;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_local_video_play;
    }

    /* renamed from: a */
    public static void m7537a(Context context, String str) {
        Intent intent = new Intent(context, LocalVideoPlayerActivity.class);
        intent.putExtra("videoPath", str);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f31844b = getIntent().getStringExtra("videoPath");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f31843a = (XVideoPlayer) findViewById(R.id.player);
        m7538a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f31843a.mo4312y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f31843a.mo4993z();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31843a.setVideoAllCallBack(null);
        GSYVideoManager.m5582b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    /* renamed from: a */
    private void m7538a() {
        new GSYVideoOptionBuilder().m5667h(true).m5671d(true).m5670e(false).m5665j(false).m5682a(true).m5677b(false).m5658q(true).m5678b(this.f31844b).m5695a(0L).m5662m(false).m5674c("").m5690a(new LockClickListener() { // from class: com.niming.weipa.ui.record_video.activity.LocalVideoPlayerActivity.2
            @Override // com.shuyu.gsyvideoplayer.p322c.LockClickListener
            /* renamed from: a */
            public void mo5610a(View view, boolean z) {
            }
        }).m5689a(new VideoAllCallBack() { // from class: com.niming.weipa.ui.record_video.activity.LocalVideoPlayerActivity.1
            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: a */
            public void mo5609a(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: b */
            public void mo5608b(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: c */
            public void mo5607c(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: d */
            public void mo5606d(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: e */
            public void mo5605e(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: f */
            public void mo5604f(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: g */
            public void mo5603g(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: h */
            public void mo5602h(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: i */
            public void mo5601i(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: j */
            public void mo5600j(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: k */
            public void mo5599k(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: l */
            public void mo5598l(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: m */
            public void mo5597m(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: n */
            public void mo5596n(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: o */
            public void mo5595o(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: p */
            public void mo5594p(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: q */
            public void mo5593q(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: r */
            public void mo5592r(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: s */
            public void mo5591s(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: t */
            public void mo5590t(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: u */
            public void mo5589u(String str, Object... objArr) {
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: v */
            public void mo5588v(String str, Object... objArr) {
            }
        }).m5687a((StandardGSYVideoPlayer) this.f31843a);
        this.f31843a.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.record_video.activity.LocalVideoPlayerActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LocalVideoPlayerActivity.this.f31843a.mo4350a((Context) LocalVideoPlayerActivity.this, true, true);
            }
        });
        this.f31843a.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.record_video.activity.LocalVideoPlayerActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LocalVideoPlayerActivity.this.finish();
            }
        });
        this.f31843a.mo4357U_();
    }
}
