package p006b.p058q;

import android.view.View;
import android.view.WindowId;

/* renamed from: b.q.l0 */
/* loaded from: classes.dex */
class C1322l0 implements AbstractC1330m0 {

    /* renamed from: a */
    private final WindowId f6223a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1322l0(View view) {
        this.f6223a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1322l0) && ((C1322l0) obj).f6223a.equals(this.f6223a);
    }

    public int hashCode() {
        return this.f6223a.hashCode();
    }
}
