package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.internal.C3156aa;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: com.google.android.gms.common.api.internal.da */
/* loaded from: classes.dex */
public class C3035da extends AbstractDialogInterface$OnCancelListenerC3038dc {

    /* renamed from: e */
    private final SparseArray<C3036a> f21128e = new SparseArray<>();

    /* renamed from: b */
    public static C3035da m22171b(C3066j jVar) {
        AbstractC3067k a = m22343a(jVar);
        C3035da daVar = (C3035da) a.mo21932a("AutoManageHelper", C3035da.class);
        return daVar != null ? daVar : new C3035da(a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.da$a */
    /* loaded from: classes.dex */
    public class C3036a implements AbstractC2944i.AbstractC2947c {

        /* renamed from: a */
        public final int f21129a;

        /* renamed from: b */
        public final AbstractC2944i f21130b;

        /* renamed from: c */
        public final AbstractC2944i.AbstractC2947c f21131c;

        public C3036a(int i, AbstractC2944i iVar, AbstractC2944i.AbstractC2947c cVar) {
            this.f21129a = i;
            this.f21130b = iVar;
            this.f21131c = cVar;
            iVar.mo22286a((AbstractC2944i.AbstractC2947c) this);
        }

        @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
        /* renamed from: a */
        public final void mo22050a(@NonNull ConnectionResult connectionResult) {
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("beginFailureResolution for ");
            sb.append(valueOf);
            Log.d("AutoManageHelper", sb.toString());
            C3035da.this.m22161b(connectionResult, this.f21129a);
        }
    }

    private C3035da(AbstractC3067k kVar) {
        super(kVar);
        this.f20942a.mo21933a("AutoManageHelper", this);
    }

    /* renamed from: a */
    public final void m22174a(int i, AbstractC2944i iVar, AbstractC2944i.AbstractC2947c cVar) {
        C3156aa.m21634a(iVar, "GoogleApiClient instance cannot be null");
        boolean z = this.f21128e.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        C3156aa.m21630a(z, sb.toString());
        C3039dd ddVar = this.f21139c.get();
        boolean z2 = this.f21138b;
        String valueOf = String.valueOf(ddVar);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(valueOf);
        Log.d("AutoManageHelper", sb2.toString());
        this.f21128e.put(i, new C3036a(i, iVar, cVar));
        if (this.f21138b && ddVar == null) {
            String valueOf2 = String.valueOf(iVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
            sb3.append("connecting ");
            sb3.append(valueOf2);
            Log.d("AutoManageHelper", sb3.toString());
            iVar.mo22267e();
        }
    }

    /* renamed from: a */
    public final void m22175a(int i) {
        C3036a aVar = this.f21128e.get(i);
        this.f21128e.remove(i);
        if (aVar != null) {
            aVar.f21130b.mo22270c(aVar);
            aVar.f21130b.mo22265g();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo22163b() {
        super.mo22163b();
        boolean z = this.f21138b;
        String valueOf = String.valueOf(this.f21128e);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(valueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.f21139c.get() == null) {
            for (int i = 0; i < this.f21128e.size(); i++) {
                C3036a b = m22172b(i);
                if (b != null) {
                    b.f21130b.mo22267e();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo18181d() {
        super.mo18181d();
        for (int i = 0; i < this.f21128e.size(); i++) {
            C3036a b = m22172b(i);
            if (b != null) {
                b.f21130b.mo22265g();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo22173a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f21128e.size(); i++) {
            C3036a b = m22172b(i);
            if (b != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(b.f21129a);
                printWriter.println(":");
                b.f21130b.mo22274b(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: a */
    public final void mo22165a(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        C3036a aVar = this.f21128e.get(i);
        if (aVar != null) {
            m22175a(i);
            AbstractC2944i.AbstractC2947c cVar = aVar.f21131c;
            if (cVar != null) {
                cVar.mo22050a(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: f */
    protected final void mo22160f() {
        for (int i = 0; i < this.f21128e.size(); i++) {
            C3036a b = m22172b(i);
            if (b != null) {
                b.f21130b.mo22267e();
            }
        }
    }

    @Nullable
    /* renamed from: b */
    private final C3036a m22172b(int i) {
        if (this.f21128e.size() <= i) {
            return null;
        }
        SparseArray<C3036a> sparseArray = this.f21128e;
        return sparseArray.get(sparseArray.keyAt(i));
    }
}
