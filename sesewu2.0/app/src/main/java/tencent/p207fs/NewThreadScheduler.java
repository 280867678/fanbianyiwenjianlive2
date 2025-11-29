package tencent.p207fs;

import java.util.concurrent.ThreadFactory;
import tencent.p578rr.AbstractC5237j;

/* renamed from: tencent.fs.d */
/* loaded from: classes.dex */
public final class NewThreadScheduler extends AbstractC5237j {

    /* renamed from: b */
    public static final RxThreadFactory f9435b = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: a */
    public final ThreadFactory f9436a = f9435b;

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new NewThreadWorker(this.f9436a);
    }
}
