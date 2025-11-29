package androidx.activity;

import java.util.ArrayDeque;
import java.util.Iterator;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p146e.Cancellable;
import tencent.p146e.OnBackPressedCallback;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a */
    public final Runnable f53a;

    /* renamed from: b */
    public final ArrayDeque<OnBackPressedCallback> f54b = new ArrayDeque<>();

    /* loaded from: classes.dex */
    public class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {

        /* renamed from: a */
        public final Lifecycle f55a;

        /* renamed from: b */
        public final OnBackPressedCallback f56b;

        /* renamed from: c */
        public Cancellable f57c;

        public LifecycleOnBackPressedCancellable(Lifecycle dVar, OnBackPressedCallback dVar2) {
            this.f55a = dVar;
            this.f56b = dVar2;
            dVar.mo9812a(this);
        }

        @Override // tencent.p146e.Cancellable
        public void cancel() {
            LifecycleRegistry hVar = (LifecycleRegistry) this.f55a;
            hVar.m9809d("removeObserver");
            hVar.f5702a.mo4463j(this);
            this.f56b.f8109b.remove(this);
            Cancellable aVar = this.f57c;
            if (aVar != null) {
                aVar.cancel();
                this.f57c = null;
            }
        }

        @Override // tencent.p052b1.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
            if (aVar == Lifecycle.EnumC0983a.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                OnBackPressedCallback dVar = this.f56b;
                onBackPressedDispatcher.f54b.add(dVar);
                C0019a aVar2 = new C0019a(dVar);
                dVar.f8109b.add(aVar2);
                this.f57c = aVar2;
            } else if (aVar == Lifecycle.EnumC0983a.ON_STOP) {
                Cancellable aVar3 = this.f57c;
                if (aVar3 != null) {
                    aVar3.cancel();
                }
            } else if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    /* loaded from: classes.dex */
    public class C0019a implements Cancellable {

        /* renamed from: a */
        public final OnBackPressedCallback f58a;

        public C0019a(OnBackPressedCallback dVar) {
            this.f58a = dVar;
        }

        @Override // tencent.p146e.Cancellable
        public void cancel() {
            OnBackPressedDispatcher.this.f54b.remove(this.f58a);
            this.f58a.f8109b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f53a = runnable;
    }

    /* renamed from: a */
    public void m12547a() {
        Iterator<OnBackPressedCallback> descendingIterator = this.f54b.descendingIterator();
        while (descendingIterator.hasNext()) {
            OnBackPressedCallback next = descendingIterator.next();
            if (next.f8108a) {
                next.mo1027a();
                return;
            }
        }
        Runnable runnable = this.f53a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
