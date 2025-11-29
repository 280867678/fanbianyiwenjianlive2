package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.base.o;

@KeepForSdk
/* loaded from: classes.dex */
public final class l<L> {

    /* renamed from: a  reason: collision with root package name */
    private final c f5841a;

    /* renamed from: b  reason: collision with root package name */
    private volatile L f5842b;

    /* renamed from: c  reason: collision with root package name */
    private final a<L> f5843c;

    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a<L> {

        /* renamed from: a  reason: collision with root package name */
        private final L f5844a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5845b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @KeepForSdk
        public a(L l, String str) {
            this.f5844a = l;
            this.f5845b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5844a == aVar.f5844a && this.f5845b.equals(aVar.f5845b);
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f5844a) * 31) + this.f5845b.hashCode();
        }
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b<L> {
        @KeepForSdk
        void a();

        @KeepForSdk
        void a(L l);
    }

    /* loaded from: classes.dex */
    private final class c extends o {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            a0.a(z);
            l.this.b((b) message.obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @KeepForSdk
    public l(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.f5841a = new c(looper);
        this.f5842b = (L) a0.a(l, "Listener must not be null");
        this.f5843c = new a<>(l, a0.b(str));
    }

    @KeepForSdk
    public final void a(b<? super L> bVar) {
        a0.a(bVar, "Notifier must not be null");
        this.f5841a.sendMessage(this.f5841a.obtainMessage(1, bVar));
    }

    @NonNull
    @KeepForSdk
    public final a<L> b() {
        return this.f5843c;
    }

    @KeepForSdk
    public final boolean c() {
        return this.f5842b != null;
    }

    @KeepForSdk
    final void b(b<? super L> bVar) {
        Object obj = (L) this.f5842b;
        if (obj == null) {
            bVar.a();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e) {
            bVar.a();
            throw e;
        }
    }

    @KeepForSdk
    public final void a() {
        this.f5842b = null;
    }
}
