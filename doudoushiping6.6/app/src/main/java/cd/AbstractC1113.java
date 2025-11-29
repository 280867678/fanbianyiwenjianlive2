package cd;

import android.support.annotation.RestrictTo;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̙̗ */
/* loaded from: classes6.dex */
public abstract class AbstractC1113 {
    /* renamed from: ̖ */
    public abstract void mo68660(@AbstractC22905 Runnable runnable);

    /* renamed from: ̗ */
    public abstract void mo68659(@AbstractC22905 Runnable runnable);

    /* renamed from: ̗̗ */
    public abstract boolean mo68658();

    /* renamed from: ̗̙ */
    public void m68663(@AbstractC22905 Runnable runnable) {
        if (mo68658()) {
            runnable.run();
        } else {
            mo68660(runnable);
        }
    }
}
