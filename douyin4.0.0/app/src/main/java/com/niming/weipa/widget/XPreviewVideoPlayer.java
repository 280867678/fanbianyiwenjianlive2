package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.GSYVideoType;
import com.wechat.gogogo_0423.R;
import moe.codeest.enviews.ENDownloadView;

/* loaded from: classes2.dex */
public class XPreviewVideoPlayer extends XVideoPlayer {

    /* renamed from: a */
    public ImageView f33007a;

    /* renamed from: d */
    private AbstractC6619a f33008d;

    /* renamed from: com.niming.weipa.widget.XPreviewVideoPlayer$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6619a {
        /* renamed from: a */
        void mo6149a(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: W_ */
    public void mo5058W_() {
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
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        findViewById(R.id.layout_top).setVisibility(8);
        this.f33007a = (ImageView) findViewById(R.id.thumbImage);
    }

    /* renamed from: B */
    private void m6150B() {
        int w = GSYVideoManager.m5587a().mo4957w();
        int x = GSYVideoManager.m5587a().mo4956x();
        float f = w / x;
        int g = GSYVideoType.m5389g();
        Log.d("XPreviewVideoPlayer", "videoWidth = " + w + ";  videoHeight = " + x + "; ratio = " + f + "; ratio43 = 1.3333334");
        if (f > 1.3333334f) {
            if (g != 4) {
                GSYVideoType.m5396a(4);
            }
        } else if (g != 0) {
            GSYVideoType.m5396a(0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo5033a() {
        super.mo5033a();
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo5068a(Surface surface) {
        super.mo5068a(surface);
        if (this.f34166aK != null && this.f34166aK.getVisibility() == 0) {
            this.f34166aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5054a(View view, int i) {
        if (view == this.f34166aK && i != 0) {
            return;
        }
        if (view == this.f34167aL && i == 0) {
            view.setVisibility(4);
        } else {
            super.mo5054a(view, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4317k() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: c */
    protected void mo4329c() {
        Debuger.m5499a("changeUiToError");
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: h */
    public void mo4319h() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 0);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        mo5098b();
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4315m() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f34156aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4325d() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if ((this.f34156aA instanceof ENDownloadView) && ((ENDownloadView) this.f34156aA).getCurrentState() == 0) {
            ((ENDownloadView) this.f34156aA).m1938b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: i */
    public void mo5096i() {
        super.mo5096i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4322f() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34167aL, 4);
        mo5054a(this.f34160aE, 8);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
        m5009aw();
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        AbstractC6619a aVar = this.f33008d;
        if (aVar != null) {
            aVar.mo6149a(view);
        }
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: r */
    public void mo4313r() {
        if (this.f34234bm && this.f34196av && this.f34197aw) {
            mo5054a(this.f34160aE, 4);
        } else if (this.f34223bb == 1) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                mo5095l();
            } else {
                mo4325d();
            }
        } else if (this.f34223bb == 2) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5108J();
            } else {
                mo4317k();
            }
        } else if (this.f34223bb == 5) {
            if (this.f34165aJ != null) {
                mo4322f();
            }
        } else if (this.f34223bb == 6) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5105M();
            } else {
                mo4362I();
            }
        } else if (this.f34223bb == 3 && this.f34165aJ != null) {
            if (this.f34165aJ.getVisibility() == 0) {
                m5107K();
            } else {
                mo4315m();
            }
        }
    }

    public void setOnVideoClickListener(AbstractC6619a aVar) {
        this.f33008d = aVar;
    }
}
