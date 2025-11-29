package androidx.activity;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    @Nullable

    /* renamed from: a */
    public final Runnable f47a;

    /* renamed from: b */
    public final ArrayDeque<OnBackPressedCallback> f48b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {

        /* renamed from: a */
        public final Lifecycle f49a;

        /* renamed from: b */
        public final OnBackPressedCallback f50b;
        @Nullable

        /* renamed from: c */
        public Cancellable f51c;

        public LifecycleOnBackPressedCancellable(@NonNull Lifecycle lifecycle, @NonNull OnBackPressedCallback onBackPressedCallback) {
            this.f49a = lifecycle;
            this.f50b = onBackPressedCallback;
            lifecycle.mo38242a(this);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        /* renamed from: a */
        public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f51c = OnBackPressedDispatcher.this.m42784a(this.f50b);
            } else if (event == Lifecycle.Event.ON_STOP) {
                Cancellable cancellable = this.f51c;
                if (cancellable != null) {
                    cancellable.cancel();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        }

        @Override // androidx.activity.Cancellable
        public void cancel() {
            this.f49a.mo38237b(this);
            this.f50b.m42787b(this);
            Cancellable cancellable = this.f51c;
            if (cancellable != null) {
                cancellable.cancel();
                this.f51c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class OnBackPressedCancellable implements Cancellable {

        /* renamed from: a */
        public final OnBackPressedCallback f52a;

        public OnBackPressedCancellable(OnBackPressedCallback onBackPressedCallback) {
            this.f52a = onBackPressedCallback;
        }

        @Override // androidx.activity.Cancellable
        public void cancel() {
            OnBackPressedDispatcher.this.f48b.remove(this.f52a);
            this.f52a.m42787b(this);
        }
    }

    public OnBackPressedDispatcher() {
        this(null);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public Cancellable m42784a(@NonNull OnBackPressedCallback onBackPressedCallback) {
        this.f48b.add(onBackPressedCallback);
        OnBackPressedCancellable onBackPressedCancellable = new OnBackPressedCancellable(onBackPressedCallback);
        onBackPressedCallback.m42790a(onBackPressedCancellable);
        return onBackPressedCancellable;
    }

    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f48b = new ArrayDeque<>();
        this.f47a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    @MainThread
    /* renamed from: a */
    public void m42783a(@NonNull LifecycleOwner lifecycleOwner, @NonNull OnBackPressedCallback onBackPressedCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.mo38246a() != Lifecycle.State.DESTROYED) {
            onBackPressedCallback.m42790a(new LifecycleOnBackPressedCancellable(lifecycle, onBackPressedCallback));
        }
    }

    @MainThread
    /* renamed from: a */
    public void m42785a() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f48b.descendingIterator();
        while (descendingIterator.hasNext()) {
            OnBackPressedCallback next = descendingIterator.next();
            if (next.m42788b()) {
                next.mo38479a();
                return;
            }
        }
        Runnable runnable = this.f47a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
