package androidx.activity;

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

    /* renamed from: a */
    final ArrayDeque<OnBackPressedCallback> f47a;
    @Nullable

    /* renamed from: b */
    private final Runnable f48b;

    public OnBackPressedDispatcher() {
        this(null);
    }

    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f47a = new ArrayDeque<>();
        this.f48b = runnable;
    }

    @MainThread
    /* renamed from: a */
    public void m38916a(@NonNull OnBackPressedCallback bVar) {
        m38913b(bVar);
    }

    @NonNull
    @MainThread
    /* renamed from: b */
    Cancellable m38913b(@NonNull OnBackPressedCallback bVar) {
        this.f47a.add(bVar);
        C0054a aVar = new C0054a(bVar);
        bVar.m38910a(aVar);
        return aVar;
    }

    @MainThread
    /* renamed from: a */
    public void m38915a(@NonNull LifecycleOwner kVar, @NonNull OnBackPressedCallback bVar) {
        Lifecycle lifecycle = kVar.getLifecycle();
        if (lifecycle.mo33478a() != Lifecycle.State.DESTROYED) {
            bVar.m38910a(new LifecycleOnBackPressedCancellable(lifecycle, bVar));
        }
    }

    @MainThread
    /* renamed from: a */
    public boolean m38917a() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f47a.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (descendingIterator.next().m38911a()) {
                return true;
            }
        }
        return false;
    }

    @MainThread
    /* renamed from: b */
    public void m38914b() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f47a.descendingIterator();
        while (descendingIterator.hasNext()) {
            OnBackPressedCallback next = descendingIterator.next();
            if (next.m38911a()) {
                next.mo33879c();
                return;
            }
        }
        Runnable runnable = this.f48b;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    /* loaded from: classes.dex */
    public class C0054a implements Cancellable {

        /* renamed from: b */
        private final OnBackPressedCallback f54b;

        C0054a(OnBackPressedCallback bVar) {
            this.f54b = bVar;
        }

        @Override // androidx.activity.Cancellable
        /* renamed from: a */
        public void mo38912a() {
            OnBackPressedDispatcher.this.f47a.remove(this.f54b);
            this.f54b.m38907b(this);
        }
    }

    /* loaded from: classes.dex */
    private class LifecycleOnBackPressedCancellable implements Cancellable, LifecycleEventObserver {

        /* renamed from: b */
        private final Lifecycle f50b;

        /* renamed from: c */
        private final OnBackPressedCallback f51c;
        @Nullable

        /* renamed from: d */
        private Cancellable f52d;

        LifecycleOnBackPressedCancellable(Lifecycle lifecycle, @NonNull OnBackPressedCallback bVar) {
            this.f50b = lifecycle;
            this.f51c = bVar;
            lifecycle.mo33474a(this);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        /* renamed from: a */
        public void mo31869a(@NonNull LifecycleOwner kVar, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f52d = OnBackPressedDispatcher.this.m38913b(this.f51c);
            } else if (event == Lifecycle.Event.ON_STOP) {
                Cancellable aVar = this.f52d;
                if (aVar != null) {
                    aVar.mo38912a();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                mo38912a();
            }
        }

        @Override // androidx.activity.Cancellable
        /* renamed from: a */
        public void mo38912a() {
            this.f50b.mo33469b(this);
            this.f51c.m38907b(this);
            Cancellable aVar = this.f52d;
            if (aVar != null) {
                aVar.mo38912a();
                this.f52d = null;
            }
        }
    }
}
