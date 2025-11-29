package tencent.p428n1;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: tencent.n1.e */
/* loaded from: classes.dex */
public class SwipeRefreshLayout extends Animation {
    public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout this$0;

    public SwipeRefreshLayout(androidx.swiperefreshlayout.widget.SwipeRefreshLayout swipeRefreshLayout) {
        this.this$0 = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.this$0.setAnimationProgress(f);
    }
}
