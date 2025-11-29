package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.d;
import com.shuyu.gsyvideoplayer.k.c;
import com.shuyu.gsyvideoplayer.k.f;
import com.wechat.zeroone_twenty_five_0125.R;
import moe.codeest.enviews.ENDownloadView;

/* loaded from: classes2.dex */
public class XPreviewVideoPlayer extends XVideoPlayer {
    public ImageView g3;
    private a h3;

    /* loaded from: classes2.dex */
    public interface a {
        void onClick(View view);
    }

    public XPreviewVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    private void Q0() {
        int b2 = d.z().b();
        int d2 = d.z().d();
        float f = b2 / d2;
        int f2 = f.f();
        Log.d("XPreviewVideoPlayer", "videoWidth = " + b2 + ";  videoHeight = " + d2 + "; ratio = " + f + "; ratio43 = 1.3333334");
        if (f > 1.3333334f) {
            if (f2 != 4) {
                f.b(4);
            }
        } else if (f2 != 0) {
            f.b(0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void I() {
        super.I();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void L0() {
        super.L0();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void S() {
        c.b("changeUiToError");
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void T() {
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 0);
        a(this.a2, 4);
        a(this.T1, 8);
        P0();
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void U() {
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        P0();
        O();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void V() {
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
            ((ENDownloadView) this.P1).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void W() {
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void X() {
        a((View) this.X1, 4);
        a((View) this.Y1, 4);
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.a2, 4);
        a(this.T1, 8);
        View view = this.P1;
        if ((view instanceof ENDownloadView) && ((ENDownloadView) view).getCurrentState() == 0) {
            ((ENDownloadView) this.P1).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(View view, int i) {
        if (view == this.Z1 && i != 0) {
            return;
        }
        if (view == this.a2 && i == 0) {
            view.setVisibility(4);
        } else {
            super.a(view, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        findViewById(R.id.layout_top).setVisibility(8);
        this.g3 = (ImageView) findViewById(R.id.thumbImage);
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.b.c
    public void c(Surface surface) {
        super.c(surface);
        RelativeLayout relativeLayout = this.Z1;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            this.Z1.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void n0() {
        ViewGroup viewGroup;
        if (!this.I0 || !this.K1 || !this.L1) {
            int i = this.x0;
            if (i == 1) {
                ViewGroup viewGroup2 = this.Y1;
                if (viewGroup2 == null) {
                    return;
                }
                if (viewGroup2.getVisibility() == 0) {
                    O0();
                } else {
                    X();
                }
            } else if (i == 2) {
                ViewGroup viewGroup3 = this.Y1;
                if (viewGroup3 == null) {
                    return;
                }
                if (viewGroup3.getVisibility() == 0) {
                    N0();
                } else {
                    W();
                }
            } else if (i == 5) {
                if (this.Y1 != null) {
                    U();
                }
            } else if (i == 6) {
                ViewGroup viewGroup4 = this.Y1;
                if (viewGroup4 == null) {
                    return;
                }
                if (viewGroup4.getVisibility() == 0) {
                    K0();
                } else {
                    R();
                }
            } else if (i == 3 && (viewGroup = this.Y1) != null) {
                if (viewGroup.getVisibility() == 0) {
                    M0();
                } else {
                    V();
                }
            }
        } else {
            a(this.T1, 4);
        }
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        a aVar = this.h3;
        if (aVar != null) {
            aVar.onClick(view);
        }
    }

    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.widget.XVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void s0() {
    }

    public void setOnVideoClickListener(a aVar) {
        this.h3 = aVar;
    }

    public XPreviewVideoPlayer(Context context) {
        super(context);
    }

    public XPreviewVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
