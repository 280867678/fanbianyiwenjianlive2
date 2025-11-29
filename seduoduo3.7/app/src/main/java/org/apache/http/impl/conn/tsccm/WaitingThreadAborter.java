package org.apache.http.impl.conn.tsccm;

@Deprecated
/* loaded from: classes3.dex */
public class WaitingThreadAborter {

    /* renamed from: a */
    public WaitingThread f43816a;

    /* renamed from: b */
    public boolean f43817b;

    /* renamed from: a */
    public void m902a() {
        this.f43817b = true;
        WaitingThread waitingThread = this.f43816a;
        if (waitingThread != null) {
            waitingThread.m905a();
        }
    }

    /* renamed from: a */
    public void m901a(WaitingThread waitingThread) {
        this.f43816a = waitingThread;
        if (this.f43817b) {
            waitingThread.m905a();
        }
    }
}
