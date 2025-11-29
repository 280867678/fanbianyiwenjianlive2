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
    public void m43849a(@NonNull OnBackPressedCallback bVar) {
        m43846b(bVar);
    }

    @NonNull
    @MainThread
    /* renamed from: b */
    Cancellable m43846b(@NonNull OnBackPressedCallback bVar) {
        this.f47a.add(bVar);
        C0054a aVar = new C0054a(bVar);
        bVar.m43843a(aVar);
        return aVar;
    }

    @MainThread
    /* renamed from: a */
    public void m43848a(@NonNull LifecycleOwner iVar, @NonNull OnBackPressedCallback bVar) {
        Lifecycle lifecycle = iVar.getLifecycle();
        if (lifecycle.mo37159a() != Lifecycle.State.DESTROYED) {
            bVar.m43843a(new LifecycleOnBackPressedCancellable(lifecycle, bVar));
        }
    }

    @MainThread
    /* renamed from: a */
    public boolean m43850a() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f47a.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (descendingIterator.next().m43844a()) {
                return true;
            }
        }
        return false;
    }

    @MainThread
    /* renamed from: b */
    public void m43847b() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f47a.descendingIterator();
        while (descendingIterator.hasNext()) {
            OnBackPressedCallback next = descendingIterator.next();
            if (next.m43844a()) {
                next.mo37557c();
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
        public void mo43845a() {
            OnBackPressedDispatcher.this.f47a.remove(this.f54b);
            this.f54b.m43840b(this);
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
            lifecycle.mo37155a(this);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(@NonNull LifecycleOwner iVar, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f52d = OnBackPressedDispatcher.this.m43846b(this.f51c);
            } else if (event == Lifecycle.Event.ON_STOP) {
                Cancellable aVar = this.f52d;
                if (aVar != null) {
                    aVar.mo43845a();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                mo43845a();
            }
        }

        @Override // androidx.activity.Cancellable
        /* renamed from: a */
        public void mo43845a() {
            this.f50b.mo37150b(this);
            this.f51c.m43840b(this);
            Cancellable aVar = this.f52d;
            if (aVar != null) {
                aVar.mo43845a();
                this.f52d = null;
            }
        }
    }
}
