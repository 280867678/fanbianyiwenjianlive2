package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.util.AttributeSet;
import com.github.ybq.android.spinkit.SpinKitView;

/* loaded from: classes.dex */
public class PlayerLoadingView extends SpinKitView {
    a d;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i);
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

    public void setViewVisibilityChangeListener(a aVar) {
        this.d = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(i);
        }
    }
}
