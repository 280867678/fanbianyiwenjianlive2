package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.util.AttributeSet;
import com.github.ybq.android.spinkit.SpinKitView;

public class PlayerLoadingView extends SpinKitView {
    PlayerLoadingView$ViewVisibilityChangeListener viewVisibilityChangeListener;

    public void setViewVisibilityChangeListener(PlayerLoadingView$ViewVisibilityChangeListener playerLoadingView$ViewVisibilityChangeListener) {
        this.viewVisibilityChangeListener = playerLoadingView$ViewVisibilityChangeListener;
    }

    public PlayerLoadingView(Context context) {
        super(context);
    }

    public PlayerLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PlayerLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PlayerLoadingView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        PlayerLoadingView$ViewVisibilityChangeListener playerLoadingView$ViewVisibilityChangeListener = this.viewVisibilityChangeListener;
        if (playerLoadingView$ViewVisibilityChangeListener != null) {
            playerLoadingView$ViewVisibilityChangeListener.onVisibilityChange(i);
        }
    }
}
