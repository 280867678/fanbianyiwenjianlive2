package com.flurry.sdk;

import android.support.annotation.CallSuper;
import com.flurry.sdk.C1222ex;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.flurry.sdk.m */
/* loaded from: classes.dex */
public class C1409m<T> extends C1232f {
    public Set<AbstractC1416o<T>> observers;

    public C1409m(String str) {
        super(str, C1222ex.m19477a(C1222ex.EnumC1224a.PROVIDER));
        this.observers = null;
        this.observers = new HashSet();
    }

    @CallSuper
    public void destroy() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.m.3
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1409m.this.observers.clear();
            }
        });
    }

    public void notifyObservers(final T t) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.m.4
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                for (final AbstractC1416o<T> oVar : C1409m.this.observers) {
                    C1409m.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.m.4.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            oVar.mo19294a(t);
                        }
                    });
                }
            }
        });
    }

    public void refresh() {
    }

    public void start() {
    }

    public void subscribe(final AbstractC1416o<T> oVar) {
        if (oVar != null) {
            runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.m.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1409m.this.observers.add(oVar);
                }
            });
        }
    }

    public void unsubscribe(final AbstractC1416o<T> oVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.m.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1409m.this.observers.remove(oVar);
            }
        });
    }
}
