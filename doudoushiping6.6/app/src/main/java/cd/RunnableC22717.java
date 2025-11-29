package cd;

import android.arch.lifecycle.LiveData;

/* renamed from: cd.̗̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22717 implements Runnable {

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ LiveData f68760;

    public RunnableC22717(LiveData liveData) {
        this.f68760 = liveData;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        synchronized (this.f68760.mDataLock) {
            obj = this.f68760.mPendingData;
            this.f68760.mPendingData = LiveData.NOT_SET;
        }
        this.f68760.setValue(obj);
    }
}
