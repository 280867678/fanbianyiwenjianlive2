package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.util.AttributeSet;
import com.github.ybq.android.spinkit.SpinKitView;

/* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerLoadingView */
/* loaded from: classes4.dex */
public class PlayerLoadingView extends SpinKitView {

    /* renamed from: a */
    AbstractC5583a f16227a;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerLoadingView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5583a {
        /* renamed from: a */
        void mo51862a(int i);
    }

    public void setViewVisibilityChangeListener(AbstractC5583a aVar) {
        this.f16227a = aVar;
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

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        AbstractC5583a aVar = this.f16227a;
        if (aVar != null) {
            aVar.mo51862a(i);
        }
    }
}
