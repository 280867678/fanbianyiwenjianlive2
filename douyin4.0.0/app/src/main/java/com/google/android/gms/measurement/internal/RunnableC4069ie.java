package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3771lz;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ie */
/* loaded from: classes.dex */
public final class RunnableC4069ie implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f23236a;

    /* renamed from: b */
    private final /* synthetic */ String f23237b;

    /* renamed from: c */
    private final /* synthetic */ zzm f23238c;

    /* renamed from: d */
    private final /* synthetic */ AbstractC3771lz f23239d;

    /* renamed from: e */
    private final /* synthetic */ C4055hr f23240e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4069ie(C4055hr hrVar, String str, String str2, zzm zzmVar, AbstractC3771lz lzVar) {
        this.f23240e = hrVar;
        this.f23236a = str;
        this.f23237b = str2;
        this.f23238c = zzmVar;
        this.f23239d = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            doVar = this.f23240e.f23184b;
            if (doVar == null) {
                this.f23240e.mo18276C_().m19035I_().m19012a("Failed to get conditional properties", this.f23236a, this.f23237b);
                return;
            }
            arrayList = C4111js.m18464b(doVar.mo18814a(this.f23236a, this.f23237b, this.f23238c));
            this.f23240e.m18693J();
        } catch (RemoteException e) {
            this.f23240e.mo18276C_().m19035I_().m19011a("Failed to get conditional properties", this.f23236a, this.f23237b, e);
        } finally {
            this.f23240e.mo18274E_().m18490a(this.f23239d, arrayList);
        }
    }
}
