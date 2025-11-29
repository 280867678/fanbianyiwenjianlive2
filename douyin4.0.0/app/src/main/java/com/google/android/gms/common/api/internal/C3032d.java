package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3163ae;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.d */
/* loaded from: classes.dex */
public class C3032d {

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC3034b<R> {
        @KeepForSdk
        /* renamed from: a */
        void mo22177a(Status status);

        @KeepForSdk
        /* renamed from: a */
        void mo22176a(R r);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3033a<R extends AbstractC3099p, A extends C2917a.AbstractC2919b> extends BasePendingResult<R> implements AbstractC3034b<R> {
        @KeepForSdk

        /* renamed from: b */
        private final C2917a.C2920c<A> f21126b;
        @KeepForSdk

        /* renamed from: c */
        private final C2917a<?> f21127c;

        @KeepForSdk
        @Deprecated
        protected AbstractC3033a(@NonNull C2917a.C2920c<A> cVar, @NonNull AbstractC2944i iVar) {
            super((AbstractC2944i) C3156aa.m21634a(iVar, "GoogleApiClient must not be null"));
            this.f21126b = (C2917a.C2920c) C3156aa.m21635a(cVar);
            this.f21127c = null;
        }

        @KeepForSdk
        /* renamed from: a */
        protected void m22180a(@NonNull R r) {
        }

        @KeepForSdk
        /* renamed from: b */
        protected abstract void mo21610b(@NonNull A a) throws RemoteException;

        /* JADX INFO: Access modifiers changed from: protected */
        @KeepForSdk
        public AbstractC3033a(@NonNull C2917a<?> aVar, @NonNull AbstractC2944i iVar) {
            super((AbstractC2944i) C3156aa.m21634a(iVar, "GoogleApiClient must not be null"));
            C3156aa.m21634a(aVar, "Api must not be null");
            this.f21126b = (C2917a.C2920c<A>) aVar.m22442c();
            this.f21127c = aVar;
        }

        @KeepForSdk
        @VisibleForTesting
        protected AbstractC3033a(@NonNull BasePendingResult.HandlerC2948a<R> aVar) {
            super(aVar);
            this.f21126b = null;
            this.f21127c = null;
        }

        @KeepForSdk
        /* renamed from: b */
        public final C2917a.C2920c<A> m22179b() {
            return this.f21126b;
        }

        @KeepForSdk
        /* renamed from: c */
        public final C2917a<?> m22178c() {
            return this.f21127c;
        }

        @KeepForSdk
        /* renamed from: a */
        public final void m22181a(@NonNull A a) throws DeadObjectException {
            if (a instanceof C3163ae) {
                a = ((C3163ae) a).m21620C();
            }
            try {
                mo21610b((AbstractC3033a<R, A>) a);
            } catch (DeadObjectException e) {
                m22182a((RemoteException) e);
                throw e;
            } catch (RemoteException e2) {
                m22182a(e2);
            }
        }

        @Override // com.google.android.gms.common.api.internal.C3032d.AbstractC3034b
        @KeepForSdk
        /* renamed from: a */
        public final void mo22177a(@NonNull Status status) {
            C3156aa.m21626b(!status.m22450d(), "Failed result must not be success");
            R b = mo21609b(status);
            m22353b((AbstractC3033a<R, A>) b);
            m22180a((AbstractC3033a<R, A>) b);
        }

        @KeepForSdk
        /* renamed from: a */
        private void m22182a(@NonNull RemoteException remoteException) {
            mo22177a(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.common.api.internal.C3032d.AbstractC3034b
        @KeepForSdk
        /* renamed from: a */
        public /* synthetic */ void mo22176a(Object obj) {
            super.m22353b((AbstractC3033a<R, A>) ((AbstractC3099p) obj));
        }
    }
}
