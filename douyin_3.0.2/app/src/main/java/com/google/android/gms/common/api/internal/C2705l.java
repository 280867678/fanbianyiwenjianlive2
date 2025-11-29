package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.internal.base.HandlerC3051o;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.l */
/* loaded from: classes.dex */
public final class C2705l<L> {

    /* renamed from: a */
    private final HandlerC2708c f19223a;

    /* renamed from: b */
    private volatile L f19224b;

    /* renamed from: c */
    private final C2706a<L> f19225c;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.l$b */
    /* loaded from: classes.dex */
    public interface AbstractC2707b<L> {
        @KeepForSdk
        /* renamed from: a */
        void mo19399a();

        @KeepForSdk
        /* renamed from: a */
        void mo19398a(L l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @KeepForSdk
    public C2705l(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.f19223a = new HandlerC2708c(looper);
        this.f19224b = (L) C2793aa.m19049a(l, "Listener must not be null");
        this.f19225c = new C2706a<>(l, C2793aa.m19048a(str));
    }

    /* renamed from: com.google.android.gms.common.api.internal.l$c */
    /* loaded from: classes.dex */
    private final class HandlerC2708c extends HandlerC3051o {
        public HandlerC2708c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            C2793aa.m19042b(z);
            C2705l.this.m19401b((AbstractC2707b) message.obj);
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.l$a */
    /* loaded from: classes.dex */
    public static final class C2706a<L> {

        /* renamed from: a */
        private final L f19226a;

        /* renamed from: b */
        private final String f19227b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @KeepForSdk
        public C2706a(L l, String str) {
            this.f19226a = l;
            this.f19227b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2706a)) {
                return false;
            }
            C2706a aVar = (C2706a) obj;
            return this.f19226a == aVar.f19226a && this.f19227b.equals(aVar.f19227b);
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f19226a) * 31) + this.f19227b.hashCode();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m19403a(AbstractC2707b<? super L> bVar) {
        C2793aa.m19049a(bVar, "Notifier must not be null");
        this.f19223a.sendMessage(this.f19223a.obtainMessage(1, bVar));
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m19404a() {
        return this.f19224b != null;
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m19402b() {
        this.f19224b = null;
    }

    @NonNull
    @KeepForSdk
    /* renamed from: c */
    public final C2706a<L> m19400c() {
        return this.f19225c;
    }

    @KeepForSdk
    /* renamed from: b */
    final void m19401b(AbstractC2707b<? super L> bVar) {
        Object obj = (L) this.f19224b;
        if (obj == null) {
            bVar.mo19399a();
            return;
        }
        try {
            bVar.mo19398a(obj);
        } catch (RuntimeException e) {
            bVar.mo19399a();
            throw e;
        }
    }
}
