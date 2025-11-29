package tencent.p488p;

import android.view.View;

/* renamed from: tencent.p.d0 */
/* loaded from: classes.dex */
public class ScrollingTabContainerView implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ View f16670a;
    public final /* synthetic */ androidx.appcompat.widget.ScrollingTabContainerView this$0;

    public ScrollingTabContainerView(androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView, View view) {
        this.this$0 = scrollingTabContainerView;
        this.f16670a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.smoothScrollTo(this.f16670a.getLeft() - ((this.this$0.getWidth() - this.f16670a.getWidth()) / 2), 0);
        this.this$0.f331a = null;
    }
}
