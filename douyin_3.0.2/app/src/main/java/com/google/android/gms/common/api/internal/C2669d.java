package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2800ae;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.d */
/* loaded from: classes.dex */
public class C2669d {

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC2671b<R> {
        @KeepForSdk
        /* renamed from: a */
        void mo19592a(Status status);

        @KeepForSdk
        /* renamed from: a */
        void mo19591a(R r);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2670a<R extends AbstractC2736p, A extends C2554a.AbstractC2556b> extends BasePendingResult<R> implements AbstractC2671b<R> {
        @KeepForSdk

        /* renamed from: b */
        private final C2554a.C2557c<A> f19100b;
        @KeepForSdk

        /* renamed from: c */
        private final C2554a<?> f19101c;

        @KeepForSdk
        @Deprecated
        protected AbstractC2670a(@NonNull C2554a.C2557c<A> cVar, @NonNull AbstractC2581i iVar) {
            super((AbstractC2581i) C2793aa.m19049a(iVar, "GoogleApiClient must not be null"));
            this.f19100b = (C2554a.C2557c) C2793aa.m19050a(cVar);
            this.f19101c = null;
        }

        @KeepForSdk
        /* renamed from: a */
        protected void m19595a(@NonNull R r) {
        }

        @KeepForSdk
        /* renamed from: b */
        protected abstract void mo19025b(@NonNull A a) throws RemoteException;

        /* JADX INFO: Access modifiers changed from: protected */
        @KeepForSdk
        public AbstractC2670a(@NonNull C2554a<?> aVar, @NonNull AbstractC2581i iVar) {
            super((AbstractC2581i) C2793aa.m19049a(iVar, "GoogleApiClient must not be null"));
            C2793aa.m19049a(aVar, "Api must not be null");
            this.f19100b = (C2554a.C2557c<A>) aVar.m19857c();
            this.f19101c = aVar;
        }

        @KeepForSdk
        @VisibleForTesting
        protected AbstractC2670a(@NonNull BasePendingResult.HandlerC2585a<R> aVar) {
            super(aVar);
            this.f19100b = null;
            this.f19101c = null;
        }

        @KeepForSdk
        /* renamed from: b */
        public final C2554a.C2557c<A> m19594b() {
            return this.f19100b;
        }

        @KeepForSdk
        /* renamed from: c */
        public final C2554a<?> m19593c() {
            return this.f19101c;
        }

        @KeepForSdk
        /* renamed from: a */
        public final void m19596a(@NonNull A a) throws DeadObjectException {
            if (a instanceof C2800ae) {
                a = ((C2800ae) a).m19035C();
            }
            try {
                mo19025b((AbstractC2670a<R, A>) a);
            } catch (DeadObjectException e) {
                m19597a((RemoteException) e);
                throw e;
            } catch (RemoteException e2) {
                m19597a(e2);
            }
        }

        @Override // com.google.android.gms.common.api.internal.C2669d.AbstractC2671b
        @KeepForSdk
        /* renamed from: a */
        public final void mo19592a(@NonNull Status status) {
            C2793aa.m19041b(!status.m19865d(), "Failed result must not be success");
            R b = mo19024b(status);
            m19768b((AbstractC2670a<R, A>) b);
            m19595a((AbstractC2670a<R, A>) b);
        }

        @KeepForSdk
        /* renamed from: a */
        private void m19597a(@NonNull RemoteException remoteException) {
            mo19592a(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.common.api.internal.C2669d.AbstractC2671b
        @KeepForSdk
        /* renamed from: a */
        public /* synthetic */ void mo19591a(Object obj) {
            super.m19768b((AbstractC2670a<R, A>) ((AbstractC2736p) obj));
        }
    }
}
