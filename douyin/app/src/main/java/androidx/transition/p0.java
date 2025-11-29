package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: WindowIdApi18.java */
@RequiresApi(18)
/* loaded from: classes.dex */
class p0 implements q0 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f2028a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0(@NonNull View view) {
        this.f2028a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof p0) && ((p0) obj).f2028a.equals(this.f2028a);
    }

    public int hashCode() {
        return this.f2028a.hashCode();
    }
}
