package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.internal.base.HandlerC3414o;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.l */
/* loaded from: classes.dex */
public final class C3068l<L> {

    /* renamed from: a */
    private final HandlerC3071c f21249a;

    /* renamed from: b */
    private volatile L f21250b;

    /* renamed from: c */
    private final C3069a<L> f21251c;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.l$b */
    /* loaded from: classes.dex */
    public interface AbstractC3070b<L> {
        @KeepForSdk
        /* renamed from: a */
        void mo21984a();

        @KeepForSdk
        /* renamed from: a */
        void mo21983a(L l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @KeepForSdk
    public C3068l(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.f21249a = new HandlerC3071c(looper);
        this.f21250b = (L) C3156aa.m21634a(l, "Listener must not be null");
        this.f21251c = new C3069a<>(l, C3156aa.m21633a(str));
    }

    /* renamed from: com.google.android.gms.common.api.internal.l$c */
    /* loaded from: classes.dex */
    private final class HandlerC3071c extends HandlerC3414o {
        public HandlerC3071c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            C3156aa.m21627b(z);
            C3068l.this.m21986b((AbstractC3070b) message.obj);
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.l$a */
    /* loaded from: classes.dex */
    public static final class C3069a<L> {

        /* renamed from: a */
        private final L f21252a;

        /* renamed from: b */
        private final String f21253b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @KeepForSdk
        public C3069a(L l, String str) {
            this.f21252a = l;
            this.f21253b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3069a)) {
                return false;
            }
            C3069a aVar = (C3069a) obj;
            return this.f21252a == aVar.f21252a && this.f21253b.equals(aVar.f21253b);
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f21252a) * 31) + this.f21253b.hashCode();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m21988a(AbstractC3070b<? super L> bVar) {
        C3156aa.m21634a(bVar, "Notifier must not be null");
        this.f21249a.sendMessage(this.f21249a.obtainMessage(1, bVar));
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m21989a() {
        return this.f21250b != null;
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m21987b() {
        this.f21250b = null;
    }

    @NonNull
    @KeepForSdk
    /* renamed from: c */
    public final C3069a<L> m21985c() {
        return this.f21251c;
    }

    @KeepForSdk
    /* renamed from: b */
    final void m21986b(AbstractC3070b<? super L> bVar) {
        Object obj = (L) this.f21250b;
        if (obj == null) {
            bVar.mo21984a();
            return;
        }
        try {
            bVar.mo21983a(obj);
        } catch (RuntimeException e) {
            bVar.mo21984a();
            throw e;
        }
    }
}
