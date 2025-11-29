package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ig */
/* loaded from: classes.dex */
public final class RunnableC4071ig implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f23247a;

    /* renamed from: b */
    private final /* synthetic */ String f23248b;

    /* renamed from: c */
    private final /* synthetic */ boolean f23249c;

    /* renamed from: d */
    private final /* synthetic */ zzm f23250d;

    /* renamed from: e */
    private final /* synthetic */ AbstractC3771lz f23251e;

    /* renamed from: f */
    private final /* synthetic */ C4055hr f23252f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4071ig(C4055hr hrVar, String str, String str2, boolean z, zzm zzmVar, AbstractC3771lz lzVar) {
        this.f23252f = hrVar;
        this.f23247a = str;
        this.f23248b = str2;
        this.f23249c = z;
        this.f23250d = zzmVar;
        this.f23251e = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        Bundle bundle = new Bundle();
        try {
            doVar = this.f23252f.f23184b;
            if (doVar == null) {
                this.f23252f.mo18276C_().m19035I_().m19012a("Failed to get user properties", this.f23247a, this.f23248b);
                return;
            }
            bundle = C4111js.m18473a(doVar.mo18811a(this.f23247a, this.f23248b, this.f23249c, this.f23250d));
            this.f23252f.m18693J();
        } catch (RemoteException e) {
            this.f23252f.mo18276C_().m19035I_().m19012a("Failed to get user properties", this.f23247a, e);
        } finally {
            this.f23252f.mo18274E_().m18492a(this.f23251e, bundle);
        }
    }
}
