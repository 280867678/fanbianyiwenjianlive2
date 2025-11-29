package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.internal.C2793aa;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: com.google.android.gms.common.api.internal.da */
/* loaded from: classes.dex */
public class C2672da extends AbstractDialogInterface$OnCancelListenerC2675dc {

    /* renamed from: e */
    private final SparseArray<C2673a> f19102e = new SparseArray<>();

    /* renamed from: b */
    public static C2672da m19586b(C2703j jVar) {
        AbstractC2704k a = m19758a(jVar);
        C2672da daVar = (C2672da) a.mo19347a("AutoManageHelper", C2672da.class);
        return daVar != null ? daVar : new C2672da(a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.da$a */
    /* loaded from: classes.dex */
    public class C2673a implements AbstractC2581i.AbstractC2584c {

        /* renamed from: a */
        public final int f19103a;

        /* renamed from: b */
        public final AbstractC2581i f19104b;

        /* renamed from: c */
        public final AbstractC2581i.AbstractC2584c f19105c;

        public C2673a(int i, AbstractC2581i iVar, AbstractC2581i.AbstractC2584c cVar) {
            this.f19103a = i;
            this.f19104b = iVar;
            this.f19105c = cVar;
            iVar.mo19701a((AbstractC2581i.AbstractC2584c) this);
        }

        @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
        /* renamed from: a */
        public final void mo19465a(@NonNull ConnectionResult connectionResult) {
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("beginFailureResolution for ");
            sb.append(valueOf);
            Log.d("AutoManageHelper", sb.toString());
            C2672da.this.m19576b(connectionResult, this.f19103a);
        }
    }

    private C2672da(AbstractC2704k kVar) {
        super(kVar);
        this.f18916a.mo19348a("AutoManageHelper", this);
    }

    /* renamed from: a */
    public final void m19589a(int i, AbstractC2581i iVar, AbstractC2581i.AbstractC2584c cVar) {
        C2793aa.m19049a(iVar, "GoogleApiClient instance cannot be null");
        boolean z = this.f19102e.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        C2793aa.m19045a(z, sb.toString());
        C2676dd ddVar = this.f19113c.get();
        boolean z2 = this.f19112b;
        String valueOf = String.valueOf(ddVar);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(valueOf);
        Log.d("AutoManageHelper", sb2.toString());
        this.f19102e.put(i, new C2673a(i, iVar, cVar));
        if (this.f19112b && ddVar == null) {
            String valueOf2 = String.valueOf(iVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
            sb3.append("connecting ");
            sb3.append(valueOf2);
            Log.d("AutoManageHelper", sb3.toString());
            iVar.mo19682e();
        }
    }

    /* renamed from: a */
    public final void m19590a(int i) {
        C2673a aVar = this.f19102e.get(i);
        this.f19102e.remove(i);
        if (aVar != null) {
            aVar.f19104b.mo19685c(aVar);
            aVar.f19104b.mo19680g();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo19578b() {
        super.mo19578b();
        boolean z = this.f19112b;
        String valueOf = String.valueOf(this.f19102e);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(valueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.f19113c.get() == null) {
            for (int i = 0; i < this.f19102e.size(); i++) {
                C2673a b = m19587b(i);
                if (b != null) {
                    b.f19104b.mo19682e();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo15596d() {
        super.mo15596d();
        for (int i = 0; i < this.f19102e.size(); i++) {
            C2673a b = m19587b(i);
            if (b != null) {
                b.f19104b.mo19680g();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo19588a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f19102e.size(); i++) {
            C2673a b = m19587b(i);
            if (b != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(b.f19103a);
                printWriter.println(":");
                b.f19104b.mo19689b(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: a */
    public final void mo19580a(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        C2673a aVar = this.f19102e.get(i);
        if (aVar != null) {
            m19590a(i);
            AbstractC2581i.AbstractC2584c cVar = aVar.f19105c;
            if (cVar != null) {
                cVar.mo19465a(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: f */
    protected final void mo19575f() {
        for (int i = 0; i < this.f19102e.size(); i++) {
            C2673a b = m19587b(i);
            if (b != null) {
                b.f19104b.mo19682e();
            }
        }
    }

    @Nullable
    /* renamed from: b */
    private final C2673a m19587b(int i) {
        if (this.f19102e.size() <= i) {
            return null;
        }
        SparseArray<C2673a> sparseArray = this.f19102e;
        return sparseArray.get(sparseArray.keyAt(i));
    }
}
