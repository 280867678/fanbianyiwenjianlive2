package tencent.p775y7;

import android.view.View;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityViewCommand;

/* renamed from: tencent.y7.a */
/* loaded from: classes.dex */
public class SwipeDismissBehavior implements AccessibilityViewCommand {
    public final /* synthetic */ com.google.android.material.behavior.SwipeDismissBehavior this$0;

    public SwipeDismissBehavior(com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior) {
        this.this$0 = swipeDismissBehavior;
    }

    @Override // tencent.p489p0.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.AbstractC4263a aVar) {
        boolean z = false;
        if (!this.this$0.mo11732B(view)) {
            return false;
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i = this.this$0.f2005c;
        if ((i == 0 && z2) || (i == 1 && !z2)) {
            z = true;
        }
        int width = view.getWidth();
        if (z) {
            width = -width;
        }
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        Objects.requireNonNull(this.this$0);
        return true;
    }
}
