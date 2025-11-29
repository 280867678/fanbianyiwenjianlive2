package tencent.p438nb;

import tencent.p500pb.HttpProgressOnNextListener;
import tencent.p702vr.AbstractC5960c;

/* renamed from: tencent.nb.e */
/* loaded from: classes.dex */
public class ProgressDownSubscriber implements AbstractC5960c<Long> {
    public final /* synthetic */ C3430f this$0;

    public ProgressDownSubscriber(C3430f fVar) {
        this.this$0 = fVar;
    }

    @Override // tencent.p702vr.AbstractC5960c
    public void accept(Long l) {
        Long l2 = l;
        C3430f fVar = this.this$0;
        DownInfo aVar = fVar.f14777b;
        DownState bVar = aVar.f14762i;
        if (bVar != DownState.PAUSE && bVar != DownState.STOP) {
            aVar.f14762i = DownState.DOWN;
            ((HttpProgressOnNextListener) fVar.f14776a.get()).mo3529d(l2.longValue(), this.this$0.f14777b.f14758e);
        }
    }
}
