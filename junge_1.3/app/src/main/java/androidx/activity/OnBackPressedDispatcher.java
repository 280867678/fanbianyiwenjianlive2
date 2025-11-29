package androidx.activity;

import a.a.b;
import a.n.d;
import a.n.e;
import a.n.g;
import a.n.h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f1553a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayDeque<b> f1554b = new ArrayDeque<>();

    /* loaded from: classes.dex */
    public class LifecycleOnBackPressedCancellable implements e, a.a.a {

        /* renamed from: a  reason: collision with root package name */
        public final d f1555a;

        /* renamed from: b  reason: collision with root package name */
        public final b f1556b;

        /* renamed from: c  reason: collision with root package name */
        public a.a.a f1557c;

        public LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f1555a = dVar;
            this.f1556b = bVar;
            dVar.a(this);
        }

        @Override // a.a.a
        public void cancel() {
            ((h) this.f1555a).f1152a.d(this);
            this.f1556b.f1b.remove(this);
            a.a.a aVar = this.f1557c;
            if (aVar != null) {
                aVar.cancel();
                this.f1557c = null;
            }
        }

        @Override // a.n.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                b bVar = this.f1556b;
                onBackPressedDispatcher.f1554b.add(bVar);
                a aVar2 = new a(bVar);
                bVar.f1b.add(aVar2);
                this.f1557c = aVar2;
            } else if (aVar == d.a.ON_STOP) {
                a.a.a aVar3 = this.f1557c;
                if (aVar3 != null) {
                    aVar3.cancel();
                }
            } else if (aVar == d.a.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* loaded from: classes.dex */
    public class a implements a.a.a {

        /* renamed from: a  reason: collision with root package name */
        public final b f1559a;

        public a(b bVar) {
            this.f1559a = bVar;
        }

        @Override // a.a.a
        public void cancel() {
            OnBackPressedDispatcher.this.f1554b.remove(this.f1559a);
            this.f1559a.f1b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f1553a = runnable;
    }

    public void a(g gVar, b bVar) {
        d a2 = gVar.a();
        if (((h) a2).f1153b != d.b.DESTROYED) {
            bVar.f1b.add(new LifecycleOnBackPressedCancellable(a2, bVar));
        }
    }

    public void b() {
        Iterator<b> descendingIterator = this.f1554b.descendingIterator();
        while (descendingIterator.hasNext()) {
            b next = descendingIterator.next();
            if (next.f0a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f1553a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
