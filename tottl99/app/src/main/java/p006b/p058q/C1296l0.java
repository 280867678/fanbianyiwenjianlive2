package p006b.p058q;

import android.view.View;
import android.view.WindowId;

/* renamed from: b.q.l0 */
/* loaded from: classes.dex */
class C1296l0 implements AbstractC1304m0 {

    /* renamed from: a */
    private final WindowId f6230a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1296l0(View view) {
        this.f6230a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1296l0) && ((C1296l0) obj).f6230a.equals(this.f6230a);
    }

    public int hashCode() {
        return this.f6230a.hashCode();
    }
}
