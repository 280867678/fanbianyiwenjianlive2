package p006b.p058q;

import android.view.View;
import android.view.WindowId;

/* renamed from: b.q.l0 */
/* loaded from: classes.dex */
class C1314l0 implements AbstractC1322m0 {

    /* renamed from: a */
    private final WindowId f6236a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1314l0(View view) {
        this.f6236a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1314l0) && ((C1314l0) obj).f6236a.equals(this.f6236a);
    }

    public int hashCode() {
        return this.f6236a.hashCode();
    }
}
