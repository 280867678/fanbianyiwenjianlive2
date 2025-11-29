package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.widget.TextView;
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

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super CharSequence> text(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$Z0WOApe9t_GINl7rWST4ChqkU */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setText((CharSequence) obj);
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super Integer> textRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$3T9Oy5tHRPCurAB0Dkpi2DumeI */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setText(((Integer) obj).intValue());
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super CharSequence> error(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$bUQzP4z3NbIbRCFm1ZSEoQaZb48 */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setError((CharSequence) obj);
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super Integer> errorRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$RxTextView$IPHAzVRF3HGmhAscdGZfPA5KRhw */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                TextView textView;
                textView.setError(this.f$0.getContext().getResources().getText(((Integer) obj).intValue()));
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super CharSequence> hint(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$7NIEI8IHGttGLhgT1qkxvKBVIN8 */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setHint((CharSequence) obj);
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super Integer> hintRes(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$fAbUhY88ka4VzxnV966iLaRpqQ */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setHint(((Integer) obj).intValue());
            }
        };
    }

    @NonNull
    @Deprecated
    @CheckResult
    public static Consumer<? super Integer> color(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        textView.getClass();
        return new Consumer(textView) {
            /* class com.slzhibo.library.ui.view.widget.rxbinding2.widget.$$Lambda$qB7FLs68jbvZbpr1mncsyqu76o */
            private final /* synthetic */ TextView f$0;

            {
                this.f$0 = r1;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.setTextColor(((Integer) obj).intValue());
            }
        };
    }

    private RxTextView() {
        throw new AssertionError("No instances.");
    }
}
