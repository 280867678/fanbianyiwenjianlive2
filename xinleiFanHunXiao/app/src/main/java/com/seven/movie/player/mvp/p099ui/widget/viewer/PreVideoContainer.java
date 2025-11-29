package com.seven.movie.player.mvp.p099ui.widget.viewer;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;

/* renamed from: com.seven.movie.player.mvp.ui.widget.viewer.PreVideoContainer */
/* loaded from: classes2.dex */
public class PreVideoContainer extends FrameLayout {
    public VideoViewAttacher attacher;
    PreVideoView videoView;

    public PreVideoContainer(@NonNull Context context) {
        super(context);
        initView();
    }

    public PreVideoContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.videoView = new PreVideoView(getContext());
        addView(this.videoView, layoutParams);
    }

    public PreVideoView getVideoView() {
        return this.videoView;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.attacher.update();
    }

    public void getSuppMatrix(Matrix matrix) {
        this.attacher.getSuppMatrix(matrix);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.attacher.setOnMatrixChangeListener(onMatrixChangedListener);
    }
}
