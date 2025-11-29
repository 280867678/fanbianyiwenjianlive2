package com.xsl.exvideolib.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.xsl.video.exvideolib.C5852R;
import moe.codeest.enviews.ENDownloadView;

/* loaded from: classes2.dex */
public class XVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    private boolean f31166a = false;

    /* renamed from: b */
    AbstractC5848a f31167b;

    /* renamed from: c */
    private ImageView f31168c;

    /* renamed from: d */
    private RelativeLayout f31169d;

    /* renamed from: e */
    private RelativeLayout f31170e;

    /* renamed from: com.xsl.exvideolib.view.XVideoPlayer$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5848a {
        /* renamed from: a */
        void m4444a();

        /* renamed from: a */
        void m4443a(boolean z, boolean z2);

        /* renamed from: b */
        void m4442b();
    }

    public XVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public XVideoPlayer(Context context) {
        super(context);
    }

    public XVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4424a(Context context) {
        super.mo4424a(context);
        this.f31168c = (ImageView) findViewById(C5852R.C5854id.thumbImage);
        this.f31169d = (RelativeLayout) findViewById(C5852R.C5854id.rlRootContainer);
        this.f31170e = (RelativeLayout) findViewById(C5852R.C5854id.thumb);
        if (this.f30601bm) {
            this.f31169d.setBackgroundColor(Color.parseColor("#000000"));
            this.f31170e.setBackgroundColor(Color.parseColor("#000000"));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        if (this.f30544ac == -1) {
            return C5852R.C5853drawable.icon_video_enlarge;
        }
        return this.f30544ac;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        if (this.f30545ad == -1) {
            return C5852R.C5853drawable.icon_video_enlarge;
        }
        return this.f30545ad;
    }

    public ImageView getThumbImage() {
        return this.f31168c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((XVideoPlayer) gSYBaseVideoPlayer2).f31166a = ((XVideoPlayer) gSYBaseVideoPlayer).f31166a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f31166a) {
            return super.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4398d() {
        Debuger.m5578a("changeUiToPreparingShow");
        if (!this.f31166a) {
            mo4446a((View) this.f30531aI, 4);
            mo4446a((View) this.f30532aJ, 4);
            mo4446a(this.f30566ay, 4);
            mo4446a(this.f30523aA, 0);
            mo4446a((View) this.f30533aK, 4);
            mo4446a(this.f30534aL, 4);
            mo4446a(this.f30527aE, 8);
            if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
                ((ENDownloadView) this.f30523aA).m1938b();
                return;
            }
            return;
        }
        super.mo4398d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4390m() {
        if (!this.f31166a) {
            Debuger.m5578a("changeUiToPlayingBufferingShow");
            mo4446a((View) this.f30531aI, 4);
            mo4446a((View) this.f30532aJ, 4);
            mo4446a(this.f30566ay, 4);
            mo4446a(this.f30523aA, 0);
            mo4446a((View) this.f30533aK, 4);
            mo4446a(this.f30534aL, 4);
            mo4446a(this.f30527aE, 8);
            if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
                ((ENDownloadView) this.f30523aA).m1938b();
                return;
            }
            return;
        }
        super.mo4390m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4395f() {
        if (!this.f31166a) {
            Debuger.m5578a("changeUiToPauseShow");
            mo4446a((View) this.f30531aI, 4);
            mo4446a((View) this.f30532aJ, 4);
            mo4446a(this.f30566ay, 4);
            mo4446a(this.f30523aA, 4);
            mo4446a((View) this.f30533aK, 4);
            mo4446a(this.f30534aL, 4);
            mo4446a(this.f30527aE, 8);
            if (this.f30523aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f30523aA).m1936c();
            }
            mo5177b();
            m5094aw();
            return;
        }
        super.mo4395f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4392k() {
        if (!this.f31166a) {
            mo4446a((View) this.f30531aI, 4);
            mo4446a((View) this.f30532aJ, 4);
            mo4446a(this.f30566ay, 4);
            mo4446a(this.f30523aA, 4);
            mo4446a((View) this.f30533aK, 4);
            mo4446a(this.f30534aL, 4);
            mo4446a(this.f30527aE, (!this.f30601bm || !this.f30564aw) ? 8 : 0);
            if (this.f30523aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f30523aA).m1936c();
            }
            mo5177b();
            return;
        }
        super.mo4392k();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo4447a(Surface surface) {
        super.mo4447a(surface);
        if (this.f30533aK != null && this.f30533aK.getVisibility() == 0) {
            this.f30533aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4446a(View view, int i) {
        if (view == this.f30533aK && i != 0) {
            return;
        }
        if (view == this.f30534aL && i == 0) {
            view.setVisibility(4);
        } else {
            super.mo4446a(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4423a(context, z, z2);
        if (a != null) {
            XVideoPlayer xVideoPlayer = (XVideoPlayer) a;
            xVideoPlayer.setLockClickListener(this.f30538aP);
            xVideoPlayer.setNeedLockFull(m5121av());
            m4445a(xVideoPlayer);
            xVideoPlayer.setxVideoPlayerListener(this.f31167b);
        }
        return a;
    }

    /* renamed from: a */
    private void m4445a(XVideoPlayer xVideoPlayer) {
        if (this.f30469q != null) {
            xVideoPlayer.setBottomProgressBarDrawable(this.f30469q);
        }
        if (!(this.f30470r == null || this.f30471s == null)) {
            xVideoPlayer.m5183a(this.f30470r, this.f30471s);
        }
        if (this.f30472t != null) {
            xVideoPlayer.setDialogVolumeProgressBar(this.f30472t);
        }
        if (this.f30473u != null) {
            xVideoPlayer.setDialogProgressBar(this.f30473u);
        }
        if (this.f30474v >= 0 && this.f30475w >= 0) {
            xVideoPlayer.m5176c(this.f30474v, this.f30475w);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    public void setClickEnable(boolean z) {
        this.f31166a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: T_ */
    public void mo4448T_() {
        if (this.f31166a) {
            super.mo4448T_();
        }
    }

    public void setxVideoPlayerListener(AbstractC5848a aVar) {
        this.f31167b = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: A */
    public void mo4441A() {
        super.mo4441A();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        if (this.f30601bm) {
            return C5852R.C5855layout.video_layout_x_player;
        }
        return C5852R.C5855layout.video_layout_x_player;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            this.f30528aF.setText(CommonUtil.m5598a((int) ((i / 100.0f) * duration)));
        }
    }
}
