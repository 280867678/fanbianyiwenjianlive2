package com.slzhibo.library.p095ui.view.widget.rxbinding2.widget;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.widget.TextView;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.InitialValueObservable;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.internal.Preconditions;

/* renamed from: com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView */
public final class RxTextView {
    @CheckResult
    @NonNull
    public static InitialValueObservable<CharSequence> textChanges(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return new TextViewTextObservable(textView);
    }
}
