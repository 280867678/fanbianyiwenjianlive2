package com.flurry.sdk;

import android.support.annotation.CallSuper;
import com.flurry.sdk.ex;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class m<T> extends f {
    public Set<o<T>> observers;

    public m(String str) {
        super(str, ex.a(ex.a.PROVIDER));
        this.observers = null;
        this.observers = new HashSet();
    }

    @CallSuper
    public void destroy() {
        runAsync(new eb() { // from class: com.flurry.sdk.m.3
            @Override // com.flurry.sdk.eb
            public final void a() {
                m.this.observers.clear();
            }
        });
    }

    public void notifyObservers(final T t) {
        runAsync(new eb() { // from class: com.flurry.sdk.m.4
            @Override // com.flurry.sdk.eb
            public final void a() {
                for (final o<T> oVar : m.this.observers) {
                    m.this.runAsync(new eb() { // from class: com.flurry.sdk.m.4.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                            oVar.a(t);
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

    public void subscribe(final o<T> oVar) {
        if (oVar != null) {
            runAsync(new eb() { // from class: com.flurry.sdk.m.1
                @Override // com.flurry.sdk.eb
                public final void a() {
                    m.this.observers.add(oVar);
                }
            });
        }
    }

    public void unsubscribe(final o<T> oVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.m.2
            @Override // com.flurry.sdk.eb
            public final void a() {
                m.this.observers.remove(oVar);
            }
        });
    }
}
