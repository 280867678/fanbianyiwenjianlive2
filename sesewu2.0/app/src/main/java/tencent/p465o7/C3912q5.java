package tencent.p465o7;

import android.database.ContentObserver;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.q5 */
/* loaded from: classes.dex */
public final class C3912q5 extends ContentObserver {
    public C3912q5() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        AbstractC3688b6.f15525h.incrementAndGet();
    }
}
