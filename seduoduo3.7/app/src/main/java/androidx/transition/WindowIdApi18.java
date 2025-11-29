package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class WindowIdApi18 implements WindowIdImpl {

    /* renamed from: a */
    public final WindowId f6201a;

    public WindowIdApi18(@NonNull View view) {
        this.f6201a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).f6201a.equals(this.f6201a);
    }

    public int hashCode() {
        return this.f6201a.hashCode();
    }
}
