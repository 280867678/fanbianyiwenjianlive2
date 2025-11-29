package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.L;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p291a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p293c.LockClickListener;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p296f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.exvideolib.view.XVideoPlayer;
import java.util.HashMap;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;

/* renamed from: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity */
/* loaded from: classes2.dex */
public abstract class BaseVideoDetailActivity extends BaseActivity {

    /* renamed from: a */
    protected boolean f27421a;

    /* renamed from: b */
    protected boolean f27422b;

    /* renamed from: c */
    private OrientationUtils f27423c;
    @BindView(R.id.detailVideoPlayer)
    XVideoPlayer detailVideoPlayer;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m8491a(final VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            L.m6387a("niming", "===" + videoInfo2.getDuration());
            String smu = videoInfo2.getSmu();
            L.m6387a("niming", "===url:" + smu);
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ImageLoaderUtils.m9148c(this, videoInfo2.getCover(), imageView);
            m8489b();
            this.f27423c = new OrientationUtils(this, this.detailVideoPlayer);
            this.f27423c.m5323a(false);
            HashMap hashMap = new HashMap();
            hashMap.put("ee", "33");
            hashMap.put("allowCrossProtocolRedirects", "true");
            new GSYVideoOptionBuilder().m5771a(imageView).m5746h(true).m5760b(10.0f).m5750d(true).m5749e(false).m5761a(true).m5756b(false).m5739o(true).m5737q(true).m5755c(videoInfo2.getId()).m5763a(AbstractC4806a.f26844D).m5757b(smu).m5752c(true).m5762a(hashMap).m5741m(true).m5753c(videoInfo2.getTitle()).m5768a(new GSYSampleCallBack() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.3
                @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
                /* renamed from: a */
                public void mo5688a(String str, Object... objArr) {
                    ImageView thumbImage = BaseVideoDetailActivity.this.detailVideoPlayer.getThumbImage();
                    if (!ImageLoaderUtils.m9167a(BaseVideoDetailActivity.this)) {
                        ImageLoaderUtils.m9148c(BaseVideoDetailActivity.this, videoInfo2.getCover(), thumbImage);
                    }
                    if (GSYVideoType.m5468g() != 0) {
                        GSYVideoType.m5475a(0);
                    }
                    Debuger.m5571c("***** onPrepared **** " + objArr[0]);
                    Debuger.m5571c("***** onPrepared **** " + objArr[1]);
                    super.mo5688a(str, objArr);
                    BaseVideoDetailActivity.this.f27423c.m5323a(true);
                    BaseVideoDetailActivity baseVideoDetailActivity = BaseVideoDetailActivity.this;
                    baseVideoDetailActivity.f27421a = true;
                    if (baseVideoDetailActivity.detailVideoPlayer.getGSYVideoManager().mo5045s() instanceof Exo2PlayerManager) {
                        Debuger.m5571c("***** setSeekParameter **** ");
                    }
                }

                @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
                /* renamed from: b */
                public void mo5687b(String str, Object... objArr) {
                    super.mo5687b(str, objArr);
                    Debuger.m5571c("***** onEnterFullscreen **** " + objArr[0]);
                    Debuger.m5571c("***** onEnterFullscreen **** " + objArr[1]);
                }

                @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
                /* renamed from: c */
                public void mo5686c(String str, Object... objArr) {
                    super.mo5686c(str, objArr);
                    Log.d(BaseVideoDetailActivity.this.TAG, "播放完了");
                }

                @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
                /* renamed from: d */
                public void mo5685d(String str, Object... objArr) {
                    super.mo5685d(str, objArr);
                }

                @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
                /* renamed from: e */
                public void mo5684e(String str, Object... objArr) {
                    super.mo5684e(str, objArr);
                    Debuger.m5571c("***** onQuitFullscreen **** " + objArr[0]);
                    Debuger.m5571c("***** onQuitFullscreen **** " + objArr[1]);
                    if (BaseVideoDetailActivity.this.f27423c != null) {
                        BaseVideoDetailActivity.this.f27423c.m5322b();
                    }
                }
            }).m5769a(new LockClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.2
                @Override // com.shuyu.gsyvideoplayer.p293c.LockClickListener
                /* renamed from: a */
                public void mo5689a(View view, boolean z) {
                    if (BaseVideoDetailActivity.this.f27423c != null) {
                        BaseVideoDetailActivity.this.f27423c.m5323a(!z);
                    }
                }
            }).m5770a(new GSYVideoProgressListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.1
                @Override // com.shuyu.gsyvideoplayer.p293c.GSYVideoProgressListener
                /* renamed from: a */
                public void mo5690a(int i, int i2, int i3, int i4) {
                    Debuger.m5578a(" progress " + i + " secProgress " + i2 + " currentPosition " + i3 + " duration " + i4);
                }
            }).m5766a((StandardGSYVideoPlayer) this.detailVideoPlayer);
            this.detailVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseVideoDetailActivity.this.f27423c.m5328a();
                    BaseVideoDetailActivity.this.detailVideoPlayer.mo4423a((Context) BaseVideoDetailActivity.this.activity, true, true);
                }
            });
            this.detailVideoPlayer.mo4441A();
        }
    }

    /* renamed from: b */
    private void m8489b() {
        this.detailVideoPlayer.getTitleTextView().setVisibility(8);
        this.detailVideoPlayer.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseVideoDetailActivity.this.finish();
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f27423c;
        if (nVar != null) {
            nVar.m5322b();
        }
        if (!GSYVideoManager.m5664a((Context) this)) {
            super.onBackPressed();
            GSYVideoManager.m5666a().mo5054j();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        m8492a().mo4386x();
        super.onPause();
        this.f27422b = true;
    }

    /* renamed from: a */
    protected GSYVideoPlayer m8492a() {
        if (this.detailVideoPlayer.getFullWindowPlayer() != null) {
            return this.detailVideoPlayer.getFullWindowPlayer();
        }
        return this.detailVideoPlayer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        m8492a().mo5086c(false);
        super.onResume();
        this.f27422b = false;
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f27421a) {
            m8492a().mo5118U_();
        }
        OrientationUtils nVar = this.f27423c;
        if (nVar != null) {
            nVar.m5312d();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f27421a && !this.f27422b) {
            this.detailVideoPlayer.m5161a((Activity) this, configuration, this.f27423c, true, true);
        }
    }
}
