package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.XVideoPlayer;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p320a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p322c.LockClickListener;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p325f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;

/* renamed from: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity */
/* loaded from: classes2.dex */
public abstract class BaseVideoDetailActivity extends BaseActivity {

    /* renamed from: a */
    protected boolean f29818a;

    /* renamed from: b */
    protected boolean f29819b;

    /* renamed from: c */
    private OrientationUtils f29820c;
    @BindView(R.id.detailVideoPlayer)
    public XVideoPlayer detailVideoPlayer2;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m10641a(VideoInfo2 videoInfo2) {
        m10640a(videoInfo2, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m10640a(final VideoInfo2 videoInfo2, int i, VideoDetails videoDetails) {
        if (videoInfo2 != null) {
            L.m6439a("niming", "===" + videoInfo2.getDuration());
            String smu = videoInfo2.getSmu();
            L.m6439a("niming", "===url:" + smu);
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageLoaderUtils.m11504c(this, videoInfo2.getCover(), imageView);
            m10638b();
            this.f29820c = new OrientationUtils(this, this.detailVideoPlayer2);
            this.f29820c.m5244a(false);
            HashMap hashMap = new HashMap();
            hashMap.put("ee", "33");
            hashMap.put("allowCrossProtocolRedirects", "true");
            new GSYVideoOptionBuilder().m5692a(imageView).m5667h(true).m5681b(10.0f).m5671d(true).m5670e(false).m5682a(true).m5677b(false).m5660o(true).m5658q(true).m5676c(videoInfo2.getId()).m5684a(AbstractC5211a.f29080E).m5678b(smu).m5695a(i).m5673c(true).m5683a(hashMap).m5662m(true).m5674c(videoInfo2.getTitle()).m5689a(new GSYSampleCallBack() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.3
                @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
                /* renamed from: a */
                public void mo5609a(String str, Object... objArr) {
                    ImageView thumbImage = BaseVideoDetailActivity.this.detailVideoPlayer2.getThumbImage();
                    if (!ImageLoaderUtils.m11524a(BaseVideoDetailActivity.this)) {
                        ImageLoaderUtils.m11504c(BaseVideoDetailActivity.this, videoInfo2.getCover(), thumbImage);
                    }
                    if (GSYVideoType.m5389g() != 0) {
                        GSYVideoType.m5396a(0);
                    }
                    Debuger.m5492c("***** onPrepared **** " + objArr[0]);
                    Debuger.m5492c("***** onPrepared **** " + objArr[1]);
                    super.mo5609a(str, objArr);
                    BaseVideoDetailActivity.this.f29820c.m5244a(true);
                    BaseVideoDetailActivity baseVideoDetailActivity = BaseVideoDetailActivity.this;
                    baseVideoDetailActivity.f29818a = true;
                    if (baseVideoDetailActivity.detailVideoPlayer2.getGSYVideoManager().mo4961s() instanceof Exo2PlayerManager) {
                        Debuger.m5492c("***** setSeekParameter **** ");
                    }
                }

                @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
                /* renamed from: b */
                public void mo5608b(String str, Object... objArr) {
                    super.mo5608b(str, objArr);
                    Debuger.m5492c("***** onEnterFullscreen **** " + objArr[0]);
                    Debuger.m5492c("***** onEnterFullscreen **** " + objArr[1]);
                }

                @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
                /* renamed from: c */
                public void mo5607c(String str, Object... objArr) {
                    super.mo5607c(str, objArr);
                    Log.d(BaseVideoDetailActivity.this.TAG, "播放完了");
                }

                @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
                /* renamed from: d */
                public void mo5606d(String str, Object... objArr) {
                    super.mo5606d(str, objArr);
                }

                @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
                /* renamed from: e */
                public void mo5605e(String str, Object... objArr) {
                    super.mo5605e(str, objArr);
                    Debuger.m5492c("***** onQuitFullscreen **** " + objArr[0]);
                    Debuger.m5492c("***** onQuitFullscreen **** " + objArr[1]);
                    if (BaseVideoDetailActivity.this.f29820c != null) {
                        BaseVideoDetailActivity.this.f29820c.m5243b();
                    }
                }
            }).m5690a(new LockClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.2
                @Override // com.shuyu.gsyvideoplayer.p322c.LockClickListener
                /* renamed from: a */
                public void mo5610a(View view, boolean z) {
                    if (BaseVideoDetailActivity.this.f29820c != null) {
                        BaseVideoDetailActivity.this.f29820c.m5244a(!z);
                    }
                }
            }).m5691a(new GSYVideoProgressListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.1
                @Override // com.shuyu.gsyvideoplayer.p322c.GSYVideoProgressListener
                /* renamed from: a */
                public void mo5611a(int i2, int i3, int i4, int i5) {
                    Debuger.m5499a(" progress " + i2 + " secProgress " + i3 + " currentPosition " + i4 + " duration " + i5);
                }
            }).m5687a((StandardGSYVideoPlayer) this.detailVideoPlayer2);
            this.detailVideoPlayer2.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseVideoDetailActivity.this.f29820c.m5249a();
                    BaseVideoDetailActivity.this.detailVideoPlayer2.mo4350a((Context) BaseVideoDetailActivity.this.activity, true, true);
                }
            });
            if (!(videoDetails == null || videoDetails.getAuth_error() == null)) {
                this.detailVideoPlayer2.setPermission(videoDetails);
            }
            this.detailVideoPlayer2.mo4357U_();
        }
    }

    /* renamed from: b */
    private void m10638b() {
        this.detailVideoPlayer2.getTitleTextView().setVisibility(8);
        this.detailVideoPlayer2.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseVideoDetailActivity.this.finish();
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f29820c;
        if (nVar != null) {
            nVar.m5243b();
        }
        if (!GSYVideoManager.m5585a((Context) this)) {
            super.onBackPressed();
            GSYVideoManager.m5587a().mo4970j();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        m10642a().mo4312y();
        super.onPause();
        this.f29819b = true;
    }

    /* renamed from: a */
    protected GSYVideoPlayer m10642a() {
        if (this.detailVideoPlayer2.getFullWindowPlayer() != null) {
            return this.detailVideoPlayer2.getFullWindowPlayer();
        }
        return this.detailVideoPlayer2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        m10642a().mo5001c(false);
        super.onResume();
        this.f29819b = false;
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f29818a) {
            m10642a().mo5035A();
        }
        OrientationUtils nVar = this.f29820c;
        if (nVar != null) {
            nVar.m5233d();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f29818a && !this.f29819b) {
            this.detailVideoPlayer2.m5082a((Activity) this, configuration, this.f29820c, true, true);
        }
    }
}
