package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e0;

@KeepForSdk
/* loaded from: classes.dex */
public class d {

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b<R> {
        @KeepForSdk
        void a(Status status);

        @KeepForSdk
        void a(R r);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public static abstract class a<R extends p, A extends a.b> extends BasePendingResult<R> implements b<R> {
        @KeepForSdk
        private final a.c<A> q;
        @KeepForSdk
        private final com.google.android.gms.common.api.a<?> r;

        @KeepForSdk
        @Deprecated
        protected a(@NonNull a.c<A> cVar, @NonNull i iVar) {
            super((i) a0.a(iVar, "GoogleApiClient must not be null"));
            this.q = (a.c) a0.a(cVar);
            this.r = null;
        }

        @Override // com.google.android.gms.common.api.internal.d.b
        @KeepForSdk
        public final void a(@NonNull Status status) {
            a0.a(!status.d0(), "Failed result must not be success");
            R b2 = b(status);
            a((a<R, A>) b2);
            b((a<R, A>) b2);
        }

        @KeepForSdk
        protected abstract void a(@NonNull A a2) throws RemoteException;

        @KeepForSdk
        public final void b(@NonNull A a2) throws DeadObjectException {
            if (a2 instanceof e0) {
                a2 = ((e0) a2).C();
            }
            try {
                a((a<R, A>) a2);
            } catch (DeadObjectException e) {
                a((RemoteException) e);
                throw e;
            } catch (RemoteException e2) {
                a(e2);
            }
        }

        @KeepForSdk
        protected void b(@NonNull R r) {
        }

        @KeepForSdk
        public final com.google.android.gms.common.api.a<?> h() {
            return this.r;
        }

        @KeepForSdk
        public final a.c<A> i() {
            return this.q;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @KeepForSdk
        public a(@NonNull com.google.android.gms.common.api.a<?> aVar, @NonNull i iVar) {
            super((i) a0.a(iVar, "GoogleApiClient must not be null"));
            a0.a(aVar, "Api must not be null");
            this.q = (a.c<A>) aVar.a();
            this.r = aVar;
        }

        @KeepForSdk
        private void a(@NonNull RemoteException remoteException) {
            a(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.common.api.internal.d.b
        @KeepForSdk
        public /* bridge */ /* synthetic */ void a(Object obj) {
            super.a((a<R, A>) ((p) obj));
        }

        @KeepForSdk
        @VisibleForTesting
        protected a(@NonNull BasePendingResult.a<R> aVar) {
            super(aVar);
            this.q = null;
            this.r = null;
        }
    }
}
