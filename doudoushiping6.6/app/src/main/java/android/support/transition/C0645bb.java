package android.support.transition;

import android.os.IBinder;
import android.support.annotation.AbstractC0213ak;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.bb */
/* loaded from: classes3.dex */
class C0645bb implements AbstractC0647bd {

    /* renamed from: a */
    private final IBinder f2698a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0645bb(IBinder iBinder) {
        this.f2698a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0645bb) && ((C0645bb) obj).f2698a.equals(this.f2698a);
    }

    public int hashCode() {
        return this.f2698a.hashCode();
    }
}
