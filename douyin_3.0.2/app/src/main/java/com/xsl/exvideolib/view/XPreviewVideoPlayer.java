package com.xsl.exvideolib.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.GSYVideoType;
import com.xsl.video.exvideolib.C5852R;
import moe.codeest.enviews.ENDownloadView;

/* loaded from: classes2.dex */
public class XPreviewVideoPlayer extends XVideoPlayer {

    /* renamed from: a */
    public ImageView f31164a;

    /* renamed from: c */
    private AbstractC5847a f31165c;

    /* renamed from: com.xsl.exvideolib.view.XPreviewVideoPlayer$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5847a {
        /* renamed from: a */
        void mo4449a(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: T_ */
    public void mo4448T_() {
    }

    public XPreviewVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public XPreviewVideoPlayer(Context context) {
        super(context);
    }

    public XPreviewVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4424a(Context context) {
        super.mo4424a(context);
        findViewById(C5852R.C5854id.layout_top).setVisibility(8);
        this.f31164a = (ImageView) findViewById(C5852R.C5854id.thumbImage);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoHeight() {
        return super.getCurrentVideoHeight();
    }

    /* renamed from: n */
    private void m4450n() {
        int w = GSYVideoManager.m5666a().mo5041w();
        int x = GSYVideoManager.m5666a().mo5040x();
        float f = w / x;
        int g = GSYVideoType.m5468g();
        Log.d("XPreviewVideoPlayer", "videoWidth = " + w + ";  videoHeight = " + x + "; ratio = " + f + "; ratio43 = 1.3333334");
        if (f > 1.3333334f) {
            if (g != 4) {
                GSYVideoType.m5475a(4);
            }
        } else if (g != 0) {
            GSYVideoType.m5475a(0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4451a() {
        super.mo4451a();
    }

    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo4447a(Surface surface) {
        super.mo4447a(surface);
        if (this.f30533aK != null && this.f30533aK.getVisibility() == 0) {
            this.f30533aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4392k() {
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
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: G */
    protected void mo4435G() {
        Debuger.m5578a("changeUiToError");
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: p */
    public void mo4388p() {
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 0);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        mo5177b();
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4390m() {
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f30523aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4398d() {
        mo4446a((View) this.f30531aI, 4);
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30534aL, 4);
        mo4446a(this.f30527aE, 8);
        if ((this.f30523aA instanceof ENDownloadView) && ((ENDownloadView) this.f30523aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f30523aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: I */
    public void mo4452I() {
        super.mo4452I();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4395f() {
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
    }

    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        AbstractC5847a aVar = this.f31165c;
        if (aVar != null) {
            aVar.mo4449a(view);
        }
    }

    @Override // com.xsl.exvideolib.view.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: q */
    public void mo4387q() {
        if (this.f30601bm && this.f30563av && this.f30564aw) {
            mo4446a(this.f30527aE, 4);
        } else if (this.f30590bb == 1) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                mo5175l();
            } else {
                mo4398d();
            }
        } else if (this.f30590bb == 2) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5187H();
            } else {
                mo4392k();
            }
        } else if (this.f30590bb == 5) {
            if (this.f30532aJ != null) {
                mo4395f();
            }
        } else if (this.f30590bb == 6) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5184L();
            } else {
                mo4436F();
            }
        } else if (this.f30590bb == 3 && this.f30532aJ != null) {
            if (this.f30532aJ.getVisibility() == 0) {
                m5186J();
            } else {
                mo4390m();
            }
        }
    }

    public void setOnVideoClickListener(AbstractC5847a aVar) {
        this.f31165c = aVar;
    }
}
