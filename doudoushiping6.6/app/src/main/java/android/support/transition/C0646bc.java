package android.support.transition;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.WindowId;

@AbstractC0213ak(m72229a = 18)
/* renamed from: android.support.transition.bc */
/* loaded from: classes3.dex */
class C0646bc implements AbstractC0647bd {

    /* renamed from: a */
    private final WindowId f2699a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0646bc(@AbstractC0208af View view) {
        this.f2699a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0646bc) && ((C0646bc) obj).f2699a.equals(this.f2699a);
    }

    public int hashCode() {
        return this.f2699a.hashCode();
    }
}
