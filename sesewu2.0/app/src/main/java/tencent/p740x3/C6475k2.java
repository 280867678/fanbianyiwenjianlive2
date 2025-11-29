package tencent.p740x3;

import java.util.Timer;
import java.util.concurrent.Executor;
import tencent.p740x3.AbstractC6464j4;

/* renamed from: tencent.x3.k2 */
/* loaded from: classes.dex */
public final class C6475k2 extends C6529o3 {

    /* renamed from: g */
    public Executor f24377g;

    static {
        new Timer("ExecutorQueue Global Timer", true);
    }

    public C6475k2(Executor executor, String str) {
        super(str);
        this.f24377g = executor;
    }

    @Override // tencent.p740x3.C6410f5
    /* renamed from: i */
    public final synchronized boolean mo1577i(AbstractC6464j4.C6466b bVar) {
        boolean z;
        try {
            synchronized (bVar) {
                z = bVar.f24350b == 0;
            }
            if (z) {
                bVar.run();
            } else {
                this.f24377g.execute(bVar);
            }
        } catch (Exception unused) {
            return false;
        }
        return true;
    }
}
