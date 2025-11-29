package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f28a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayDeque<b> f29b;

    /* loaded from: classes.dex */
    private class LifecycleOnBackPressedCancellable implements g, androidx.activity.a {
        private final Lifecycle o0;
        private final b p0;
        @Nullable
        private androidx.activity.a q0;

        LifecycleOnBackPressedCancellable(@NonNull Lifecycle lifecycle, @NonNull b bVar) {
            this.o0 = lifecycle;
            this.p0 = bVar;
            lifecycle.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.o0.b(this);
            this.p0.b(this);
            androidx.activity.a aVar = this.q0;
            if (aVar != null) {
                aVar.cancel();
                this.q0 = null;
            }
        }

        @Override // androidx.lifecycle.g
        public void onStateChanged(@NonNull i iVar, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.q0 = OnBackPressedDispatcher.this.b(this.p0);
            } else if (event == Lifecycle.Event.ON_STOP) {
                androidx.activity.a aVar = this.q0;
                if (aVar != null) {
                    aVar.cancel();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements androidx.activity.a {
        private final b o0;

        a(b bVar) {
            this.o0 = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f29b.remove(this.o0);
            this.o0.b(this);
        }
    }

    public OnBackPressedDispatcher() {
        this(null);
    }

    @MainThread
    public void a(@NonNull b bVar) {
        b(bVar);
    }

    @NonNull
    @MainThread
    androidx.activity.a b(@NonNull b bVar) {
        this.f29b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f29b = new ArrayDeque<>();
        this.f28a = runnable;
    }

    @MainThread
    public void a(@NonNull i iVar, @NonNull b bVar) {
        Lifecycle lifecycle = iVar.getLifecycle();
        if (lifecycle.a() != Lifecycle.State.DESTROYED) {
            bVar.a(new LifecycleOnBackPressedCancellable(lifecycle, bVar));
        }
    }

    @MainThread
    public void b() {
        Iterator<b> descendingIterator = this.f29b.descendingIterator();
        while (descendingIterator.hasNext()) {
            b next = descendingIterator.next();
            if (next.b()) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f28a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @MainThread
    public boolean a() {
        Iterator<b> descendingIterator = this.f29b.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (descendingIterator.next().b()) {
                return true;
            }
        }
        return false;
    }
}
