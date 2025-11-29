package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.Executor;

@GwtIncompatible
/* loaded from: classes.dex */
public final class RemovalListeners {

    /* renamed from: com.google.common.cache.RemovalListeners$1 */
    /* loaded from: classes.dex */
    public final class C35221 implements RemovalListener<K, V> {

        /* renamed from: a */
        public final /* synthetic */ Executor f24742a;

        /* renamed from: b */
        public final /* synthetic */ RemovalListener f24743b;

        @Override // com.google.common.cache.RemovalListener
        /* renamed from: a */
        public void mo18765a(final RemovalNotification<K, V> removalNotification) {
            this.f24742a.execute(new Runnable() { // from class: com.google.common.cache.RemovalListeners.1.1
                @Override // java.lang.Runnable
                public void run() {
                    C35221.this.f24743b.mo18765a(removalNotification);
                }
            });
        }
    }
}
