package com.seven.movie.player.mvp.ui.widget.viewer;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.uitls.AnimationUtil;

public class PreVideoView extends HVideoView {
    public VideoViewAttacher attacher;

    protected void onBrightnessSlide(float f) {
    }

    protected void showProgressDialog(float f, String str, int i, String str2, int i2) {
    }

    public void showUserLineView() {
    }

    protected void showVolumeDialog(float f, int i) {
    }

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

    protected void init(Context context) {
        super.init(context);
        this.attacher = new VideoViewAttacher(this);
        this.isNormal = true;
        context = this.layoutMain.getLayoutParams();
        context.height = 800;
        this.layoutMain.setLayoutParams(context);
        findViewById(R.id.layout_top).setVisibility(8);
        setViewShowState(this.tvSpeed, 8);
        setViewShowState(this.tvResolution, 8);
        setViewShowState(this.ivBack, 8);
        setViewShowState(getFullscreenButton(), 8);
    }

    protected void onClickUiToggle() {
        super.onClickUiToggle();
    }

    protected void setViewShowState(View view, int i) {
        if (view != null) {
            int id = view.getId();
            if (id == R.id.layout_top) {
                view.setVisibility(8);
                return;
            }
            Object obj = view.getVisibility() == i ? 1 : null;
            view.setVisibility(i);
            if (obj == null && this.isMiniSize == null && getCurrentState() != 1) {
                if (getCurrentState() != 3) {
                    if (id == R.id.layout_bottom) {
                        if (i == 0) {
                            this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
                        } else {
                            this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
                        }
                    }
                }
            }
        }
    }

    public void setLayoutParams(LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void onPrepared() {
        super.onPrepared();
        disableLongClick();
        setViewShowState(this.tvSpeed, 8);
        setViewShowState(this.tvResolution, 8);
        if ((getCurrentVideoHeight() > getCurrentVideoWidth() ? 1 : null) != null) {
            LayoutParams layoutParams = this.layoutMain.getLayoutParams();
            layoutParams.height = -1;
            this.layoutMain.setLayoutParams(layoutParams);
        }
    }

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
