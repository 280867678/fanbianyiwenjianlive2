package androidx.core.p003os;

import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: androidx.core.os.HandlerKt$postDelayed$runnable$1 */
/* loaded from: classes3.dex */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    public final /* synthetic */ AbstractC1618lv<C2122zs> $action;

    public HandlerKt$postDelayed$runnable$1(AbstractC1618lv<C2122zs> lvVar) {
        this.$action = lvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
