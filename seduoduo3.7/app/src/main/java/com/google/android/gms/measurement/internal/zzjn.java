package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzw;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21844a;

    /* renamed from: b */
    public final /* synthetic */ String f21845b;

    /* renamed from: c */
    public final /* synthetic */ zzn f21846c;

    /* renamed from: d */
    public final /* synthetic */ zzw f21847d;

    /* renamed from: e */
    public final /* synthetic */ zziv f21848e;

    public zzjn(zziv zzivVar, String str, String str2, zzn zznVar, zzw zzwVar) {
        this.f21848e = zzivVar;
        this.f21844a = str;
        this.f21845b = str2;
        this.f21846c = zznVar;
        this.f21847d = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            zzepVar = this.f21848e.f21771d;
            if (zzepVar == null) {
                this.f21848e.mo22086h().m22576s().m22565a("Failed to get conditional properties; not connected to service", this.f21844a, this.f21845b);
                return;
            }
            arrayList = zzkx.m21976b(zzepVar.mo22354a(this.f21844a, this.f21845b, this.f21846c));
            this.f21848e.m22230J();
        } catch (RemoteException e) {
            this.f21848e.mo22086h().m22576s().m22564a("Failed to get conditional properties; remote exception", this.f21844a, this.f21845b, e);
        } finally {
            this.f21848e.m22339j().m22012a(this.f21847d, arrayList);
        }
    }
}
