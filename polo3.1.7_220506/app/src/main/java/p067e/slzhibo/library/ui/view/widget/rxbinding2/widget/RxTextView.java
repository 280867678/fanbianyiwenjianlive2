package p067e.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.widget.TextView;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.internal.C5792a;

/* renamed from: e.t.a.h.f.k.a0.d.a */
/* loaded from: classes2.dex */
public final class RxTextView {
    @CheckResult
    @NonNull
    /* renamed from: a */
    public static InitialValueObservable<CharSequence> m2837a(@NonNull TextView textView) {
        C5792a.m2839a(textView, "view == null");
        return new TextViewTextObservable(textView);
    }
}
