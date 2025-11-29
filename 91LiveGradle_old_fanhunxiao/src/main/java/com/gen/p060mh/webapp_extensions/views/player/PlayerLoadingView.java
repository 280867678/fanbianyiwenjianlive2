package com.gen.p060mh.webapp_extensions.views.player;

import android.content.Context;
import android.util.AttributeSet;
import com.github.ybq.android.spinkit.SpinKitView;

/* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerLoadingView */
public class PlayerLoadingView extends SpinKitView {
    ViewVisibilityChangeListener viewVisibilityChangeListener;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerLoadingView$ViewVisibilityChangeListener */
    public interface ViewVisibilityChangeListener {
        void onVisibilityChange(int i);
    }

    public void setViewVisibilityChangeListener(ViewVisibilityChangeListener viewVisibilityChangeListener2) {
        this.viewVisibilityChangeListener = viewVisibilityChangeListener2;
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
        ViewVisibilityChangeListener viewVisibilityChangeListener2 = this.viewVisibilityChangeListener;
        if (viewVisibilityChangeListener2 != null) {
            viewVisibilityChangeListener2.onVisibilityChange(i);
        }
    }
}
