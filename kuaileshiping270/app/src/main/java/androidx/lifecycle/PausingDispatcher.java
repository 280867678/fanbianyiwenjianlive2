package androidx.lifecycle;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC1875sz;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.l00;

/* loaded from: classes3.dex */
public final class PausingDispatcher extends AbstractC1875sz {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        C1907tw.OooO0o0(kuVar, "context");
        C1907tw.OooO0o0(runnable, "block");
        this.dispatchQueue.dispatchAndEnqueue(kuVar, runnable);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public boolean isDispatchNeeded(AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(kuVar, "context");
        if (l00.OooO0O0().OooOOOo().isDispatchNeeded(kuVar)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}
