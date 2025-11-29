package p067e.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.view.View;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.internal.C5792a;
import io1.reactivex.Observable;

/* renamed from: e.t.a.h.f.k.a0.c.a */
/* loaded from: classes2.dex */
public final class RxView {
    @CheckResult
    @NonNull
    /* renamed from: a */
    public static Observable<Object> m2838a(@NonNull View view) {
        C5792a.m2839a(view, "view == null");
        return new ViewClickObservable(view);
    }
}
