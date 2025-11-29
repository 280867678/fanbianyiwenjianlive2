package android.support.p014d;

import android.view.View;
import android.view.WindowId;

/* renamed from: android.support.d.ak */
/* loaded from: classes.dex */
class WindowIdApi18 implements WindowIdImpl {

    /* renamed from: a */
    private final WindowId f679a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowIdApi18(View view) {
        this.f679a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).f679a.equals(this.f679a);
    }

    public int hashCode() {
        return this.f679a.hashCode();
    }
}
