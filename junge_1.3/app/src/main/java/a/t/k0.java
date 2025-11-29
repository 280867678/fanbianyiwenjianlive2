package a.t;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
public class k0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final WindowId f1439a;

    public k0(View view) {
        this.f1439a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof k0) && ((k0) obj).f1439a.equals(this.f1439a);
    }

    public int hashCode() {
        return this.f1439a.hashCode();
    }
}
