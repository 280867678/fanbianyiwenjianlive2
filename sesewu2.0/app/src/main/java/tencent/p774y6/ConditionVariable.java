package tencent.p774y6;

/* renamed from: tencent.y6.k */
/* loaded from: classes.dex */
public class ConditionVariable {

    /* renamed from: a */
    public final AbstractC6953h f26331a = AbstractC6953h.f26316a;

    /* renamed from: b */
    public boolean f26332b;

    /* renamed from: a */
    public synchronized boolean m666a() {
        boolean z;
        z = this.f26332b;
        this.f26332b = false;
        return z;
    }

    /* renamed from: b */
    public synchronized boolean m665b() {
        if (this.f26332b) {
            return false;
        }
        this.f26332b = true;
        notifyAll();
        return true;
    }
}
