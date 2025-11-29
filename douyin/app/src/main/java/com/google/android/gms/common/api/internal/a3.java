package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.a0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class a3 extends c3 {
    private final SparseArray<a> t0 = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements i.c {

        /* renamed from: c  reason: collision with root package name */
        public final int f5779c;

        /* renamed from: d  reason: collision with root package name */
        public final i f5780d;
        public final i.c e;

        public a(int i, i iVar, i.c cVar) {
            this.f5779c = i;
            this.f5780d = iVar;
            this.e = cVar;
            iVar.b(this);
        }

        @Override // com.google.android.gms.common.api.i.c
        public final void a(@NonNull ConnectionResult connectionResult) {
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("beginFailureResolution for ");
            sb.append(valueOf);
            Log.d("AutoManageHelper", sb.toString());
            a3.this.b(connectionResult, this.f5779c);
        }
    }

    private a3(k kVar) {
        super(kVar);
        this.o0.a("AutoManageHelper", this);
    }

    public static a3 b(j jVar) {
        k a2 = LifecycleCallback.a(jVar);
        a3 a3Var = (a3) a2.a("AutoManageHelper", a3.class);
        return a3Var != null ? a3Var : new a3(a2);
    }

    public final void a(int i, i iVar, i.c cVar) {
        a0.a(iVar, "GoogleApiClient instance cannot be null");
        boolean z = this.t0.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        a0.b(z, sb.toString());
        d3 d3Var = this.q0.get();
        boolean z2 = this.p0;
        String valueOf = String.valueOf(d3Var);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(valueOf);
        Log.d("AutoManageHelper", sb2.toString());
        this.t0.put(i, new a(i, iVar, cVar));
        if (this.p0 && d3Var == null) {
            String valueOf2 = String.valueOf(iVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
            sb3.append("connecting ");
            sb3.append(valueOf2);
            Log.d("AutoManageHelper", sb3.toString());
            iVar.c();
        }
    }

    @Override // com.google.android.gms.common.api.internal.c3, com.google.android.gms.common.api.internal.LifecycleCallback
    public void d() {
        super.d();
        boolean z = this.p0;
        String valueOf = String.valueOf(this.t0);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(valueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.q0.get() == null) {
            for (int i = 0; i < this.t0.size(); i++) {
                a b2 = b(i);
                if (b2 != null) {
                    b2.f5780d.c();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.c3, com.google.android.gms.common.api.internal.LifecycleCallback
    public void e() {
        super.e();
        for (int i = 0; i < this.t0.size(); i++) {
            a b2 = b(i);
            if (b2 != null) {
                b2.f5780d.d();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.c3
    protected final void f() {
        for (int i = 0; i < this.t0.size(); i++) {
            a b2 = b(i);
            if (b2 != null) {
                b2.f5780d.c();
            }
        }
    }

    @Nullable
    private final a b(int i) {
        if (this.t0.size() <= i) {
            return null;
        }
        SparseArray<a> sparseArray = this.t0;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    public final void a(int i) {
        a aVar = this.t0.get(i);
        this.t0.remove(i);
        if (aVar != null) {
            aVar.f5780d.c(aVar);
            aVar.f5780d.d();
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.t0.size(); i++) {
            a b2 = b(i);
            if (b2 != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(b2.f5779c);
                printWriter.println(":");
                b2.f5780d.a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.c3
    public final void a(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        a aVar = this.t0.get(i);
        if (aVar != null) {
            a(i);
            i.c cVar = aVar.e;
            if (cVar != null) {
                cVar.a(connectionResult);
            }
        }
    }
}
