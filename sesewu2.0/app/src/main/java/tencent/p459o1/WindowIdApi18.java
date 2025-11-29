package tencent.p459o1;

import android.view.View;
import android.view.WindowId;

/* renamed from: tencent.o1.b0 */
/* loaded from: classes.dex */
public class WindowIdApi18 implements WindowIdImpl {

    /* renamed from: a */
    public final WindowId f15340a;

    public WindowIdApi18(View view) {
        this.f15340a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).f15340a.equals(this.f15340a);
    }

    public int hashCode() {
        return this.f15340a.hashCode();
    }
}
