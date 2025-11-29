package com.seven.movie.player.mvp.p099ui.widget.viewer;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.uitls.AnimationUtil;

/* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.PreVideoView */
/* loaded from: classes3.dex */
public class PreVideoView extends HVideoView {
    public VideoViewAttacher attacher;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void onBrightnessSlide(float f) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showProgressDialog(float f, String str, int i, String str2, int i2) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void showUserLineView() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showVolumeDialog(float f, int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void updateAdsState(int i) {
    }

    public PreVideoView(Context context) {
        super(context);
    }

    public PreVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreVideoView(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.attacher = new VideoViewAttacher(this);
        this.isNormal = true;
        ViewGroup.LayoutParams layoutParams = this.layoutMain.getLayoutParams();
        layoutParams.height = 800;
        this.layoutMain.setLayoutParams(layoutParams);
        findViewById(C5255R.C5260id.layout_top).setVisibility(8);
        setViewShowState(this.tvSpeed, 8);
        setViewShowState(this.tvResolution, 8);
        setViewShowState(this.ivBack, 8);
        setViewShowState(getFullscreenButton(), 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != null) {
            int id = view.getId();
            if (id == C5255R.C5260id.layout_top) {
                view.setVisibility(8);
                return;
            }
            boolean z = view.getVisibility() == i;
            view.setVisibility(i);
            if (z || this.isMiniSize || getCurrentState() == 1 || getCurrentState() == 3 || id != C5255R.C5260id.layout_bottom) {
                return;
            }
            if (i == 0) {
                this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
            } else {
                this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        disableLongClick();
        setViewShowState(this.tvSpeed, 8);
        setViewShowState(this.tvResolution, 8);
        if (getCurrentVideoHeight() > getCurrentVideoWidth()) {
            ViewGroup.LayoutParams layoutParams = this.layoutMain.getLayoutParams();
            layoutParams.height = -1;
            this.layoutMain.setLayoutParams(layoutParams);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
        return super.onTouch(view, motionEvent);
    }

    public void getSuppMatrix(Matrix matrix) {
        this.attacher.getSuppMatrix(matrix);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.attacher.setOnMatrixChangeListener(onMatrixChangedListener);
    }
}
