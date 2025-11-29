package p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p355c;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.view.View;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p354b.C5792a;
import p481f.p482a.Observable;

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
