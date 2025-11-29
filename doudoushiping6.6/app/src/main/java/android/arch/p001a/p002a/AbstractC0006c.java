package android.arch.p001a.p002a;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.a.a.c */
/* loaded from: classes3.dex */
public abstract class AbstractC0006c {
    /* renamed from: a */
    public abstract void mo72589a(@AbstractC0208af Runnable runnable);

    /* renamed from: b */
    public abstract void mo72588b(@AbstractC0208af Runnable runnable);

    /* renamed from: d */
    public abstract boolean mo72586d();

    /* renamed from: c */
    public void m72587c(@AbstractC0208af Runnable runnable) {
        if (mo72586d()) {
            runnable.run();
        } else {
            mo72588b(runnable);
        }
    }
}
