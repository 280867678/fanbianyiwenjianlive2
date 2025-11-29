package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Functions;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;

public final class RxTextView {
    @CheckResult
    @NonNull
    public static Observable<Integer> editorActions(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return editorActions(textView, Functions.PREDICATE_ALWAYS_TRUE);
    }

    @CheckResult
    @NonNull
    public static Observable<Integer> editorActions(@NonNull TextView textView, @NonNull Predicate<? super Integer> predicate) {
        Preconditions.checkNotNull(textView, "view == null");
        Preconditions.checkNotNull(predicate, "handled == null");
        return new TextViewEditorActionObservable(textView, predicate);
    }

    @CheckResult
    @NonNull
    public static InitialValueObservable<CharSequence> textChanges(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return new TextViewTextObservable(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super CharSequence> text(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$Z0WOApe9t_GI-Nl7rWS-T4ChqkU(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super Integer> textRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$3T9Oy5tHRPCurAB0D-kpi2DumeI(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super CharSequence> error(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$bUQzP4z3NbIbRCFm1ZSEoQaZb48(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super Integer> errorRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return new -$$Lambda$RxTextView$IPHAzVRF3HGmhAscdGZfPA5KRhw(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super CharSequence> hint(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$7NIEI8IHGttGLhgT1qkxvKBVIN8(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super Integer> hintRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$fAbUhY88ka4VzxnV966iLa-RpqQ(textView);
    }

    @CheckResult
    @NonNull
    @Deprecated
    public static Consumer<? super Integer> color(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new -$$Lambda$qB7FLs68jbv-Zbpr1mncsyqu76o(textView);
    }

    private RxTextView() {
        throw new AssertionError("No instances.");
    }
}
