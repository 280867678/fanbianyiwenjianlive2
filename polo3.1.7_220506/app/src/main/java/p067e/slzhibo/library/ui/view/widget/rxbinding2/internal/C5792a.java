package p067e.slzhibo.library.ui.view.widget.rxbinding2.internal;

import android.os.Looper;
import android.support.annotation.RestrictTo;
import io1.reactivex.Observer;
import io1.reactivex.p507y.Disposables;

/* compiled from: Preconditions.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: e.t.a.h.f.k.a0.b.a */
/* loaded from: classes2.dex */
public final class C5792a {
    /* renamed from: a */
    public static void m2839a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: a */
    public static boolean m2840a(Observer<?> rVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        rVar.onSubscribe(Disposables.m442b());
        rVar.onError(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
        return false;
    }
}
