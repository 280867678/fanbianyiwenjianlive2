package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzw;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zziv extends zzg {

    /* renamed from: d */
    public zzep f21771d;

    /* renamed from: e */
    public volatile Boolean f21772e;

    /* renamed from: f */
    public final zzaj f21773f;

    /* renamed from: g */
    public final zzki f21774g;

    /* renamed from: i */
    public final zzaj f21776i;

    /* renamed from: h */
    public final List<Runnable> f21775h = new ArrayList();

    /* renamed from: c */
    public final zzjp f21770c = new zzjp(this);

    public zziv(zzgb zzgbVar) {
        super(zzgbVar);
        this.f21774g = new zzki(zzgbVar.mo22132a());
        this.f21773f = new zziu(this, zzgbVar);
        this.f21776i = new zzje(this, zzgbVar);
    }

    @WorkerThread
    /* renamed from: A */
    public final boolean m22239A() {
        mo22342c();
        m22412v();
        return this.f21771d != null;
    }

    @WorkerThread
    /* renamed from: B */
    public final void m22238B() {
        mo22342c();
        m22412v();
        m22211a(new zzjg(this, m22204b(true)));
    }

    @WorkerThread
    /* renamed from: C */
    public final void m22237C() {
        mo22342c();
        m22412v();
        zzn b = m22204b(false);
        m22628s().m22613A();
        m22211a(new zziy(this, b));
    }

    @WorkerThread
    /* renamed from: D */
    public final void m22236D() {
        mo22342c();
        m22412v();
        zzn b = m22204b(true);
        m22628s().m22612B();
        m22211a(new zzjd(this, b));
    }

    @WorkerThread
    /* renamed from: E */
    public final void m22235E() {
        mo22342c();
        m22412v();
        if (!m22239A()) {
            if (m22229K()) {
                this.f21770c.m22194b();
            } else if (!m22337l().m21900v()) {
                List<ResolveInfo> queryIntentServices = mo22088f().getPackageManager().queryIntentServices(new Intent().setClassName(mo22088f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (queryIntentServices != null && queryIntentServices.size() > 0) {
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    intent.setComponent(new ComponentName(mo22088f(), "com.google.android.gms.measurement.AppMeasurementService"));
                    this.f21770c.m22198a(intent);
                    return;
                }
                mo22086h().m22576s().m22567a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            }
        }
    }

    /* renamed from: F */
    public final Boolean m22234F() {
        return this.f21772e;
    }

    @WorkerThread
    /* renamed from: G */
    public final void m22233G() {
        mo22342c();
        m22412v();
        this.f21770c.m22200a();
        try {
            ConnectionTracker.m24775a().m24773a(mo22088f(), this.f21770c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f21771d = null;
    }

    @WorkerThread
    /* renamed from: H */
    public final boolean m22232H() {
        mo22342c();
        m22412v();
        return !m22229K() || m22339j().m21959v() >= 200900;
    }

    @WorkerThread
    /* renamed from: I */
    public final boolean m22231I() {
        mo22342c();
        m22412v();
        if (!m22337l().m21929a(zzat.f21155Sa)) {
            return false;
        }
        return !m22229K() || m22339j().m21959v() >= zzat.f21157Ta.m22624a(null).intValue();
    }

    @WorkerThread
    /* renamed from: J */
    public final void m22230J() {
        mo22342c();
        this.f21774g.m22156a();
        this.f21773f.m22754a(zzat.f21138K.m22624a(null).longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    @androidx.annotation.WorkerThread
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m22229K() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zziv.m22229K():boolean");
    }

    @WorkerThread
    /* renamed from: L */
    public final void m22228L() {
        mo22342c();
        if (m22239A()) {
            mo22086h().m22590A().m22567a("Inactivity, disconnecting from the service");
            m22233G();
        }
    }

    @WorkerThread
    /* renamed from: M */
    public final void m22227M() {
        mo22342c();
        mo22086h().m22590A().m22566a("Processing queued up service tasks", Integer.valueOf(this.f21775h.size()));
        for (Runnable runnable : this.f21775h) {
            try {
                runnable.run();
            } catch (Exception e) {
                mo22086h().m22576s().m22566a("Task exception while flushing queue", e);
            }
        }
        this.f21775h.clear();
        this.f21776i.m22751c();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22206a(boolean z) {
        if (zzmb.m23010a() && m22337l().m21929a(zzat.f21153Ra)) {
            mo22342c();
            m22412v();
            if (z) {
                m22628s().m22613A();
            }
            if (m22231I()) {
                m22211a(new zzjj(this, m22204b(false)));
            }
        }
    }

    @Nullable
    @WorkerThread
    /* renamed from: b */
    public final zzn m22204b(boolean z) {
        return m22631p().m22614a(z ? mo22086h().m22589B() : null);
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m22218a(zzep zzepVar, AbstractSafeParcelable abstractSafeParcelable, zzn zznVar) {
        int i;
        mo22342c();
        m22412v();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> a = m22628s().m22608a(100);
            if (a != null) {
                arrayList.addAll(a);
                i = a.size();
            } else {
                i = 0;
            }
            if (abstractSafeParcelable != null && i < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzar) {
                    try {
                        zzepVar.mo22365a((zzar) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e) {
                        mo22086h().m22576s().m22566a("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkw) {
                    try {
                        zzepVar.mo22361a((zzkw) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e2) {
                        mo22086h().m22576s().m22566a("Failed to send user property to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzw) {
                    try {
                        zzepVar.mo22356a((zzw) abstractSafeParcelable2, zznVar);
                    } catch (RemoteException e3) {
                        mo22086h().m22576s().m22566a("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    mo22086h().m22576s().m22567a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = i;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22220a(zzar zzarVar, String str) {
        Preconditions.m24858a(zzarVar);
        mo22342c();
        m22412v();
        m22211a(new zzji(this, true, m22628s().m22605a(zzarVar), zzarVar, m22204b(true), str));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22212a(zzw zzwVar) {
        Preconditions.m24858a(zzwVar);
        mo22342c();
        m22412v();
        m22211a(new zzjl(this, true, m22628s().m22603a(zzwVar), new zzw(zzwVar), m22204b(true), zzwVar));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22209a(AtomicReference<List<zzw>> atomicReference, String str, String str2, String str3) {
        mo22342c();
        m22412v();
        m22211a(new zzjk(this, atomicReference, str, str2, str3, m22204b(false)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22222a(zzw zzwVar, String str, String str2) {
        mo22342c();
        m22412v();
        m22211a(new zzjn(this, str, str2, m22204b(false), zzwVar));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22208a(AtomicReference<List<zzkw>> atomicReference, String str, String str2, String str3, boolean z) {
        mo22342c();
        m22412v();
        m22211a(new zzjm(this, atomicReference, str, str2, str3, z, m22204b(false)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22221a(zzw zzwVar, String str, String str2, boolean z) {
        mo22342c();
        m22412v();
        m22211a(new zzix(this, str, str2, z, m22204b(false), zzwVar));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22213a(zzkw zzkwVar) {
        mo22342c();
        m22412v();
        m22211a(new zziw(this, m22628s().m22604a(zzkwVar), zzkwVar, m22204b(true)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22207a(AtomicReference<List<zzkw>> atomicReference, boolean z) {
        mo22342c();
        m22412v();
        m22211a(new zziz(this, atomicReference, m22204b(false), z));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22210a(AtomicReference<String> atomicReference) {
        mo22342c();
        m22412v();
        m22211a(new zzjb(this, atomicReference, m22204b(false)));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22224a(zzw zzwVar) {
        mo22342c();
        m22412v();
        m22211a(new zzja(this, m22204b(false), zzwVar));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22217a(zzin zzinVar) {
        mo22342c();
        m22412v();
        m22211a(new zzjc(this, zzinVar));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22225a(Bundle bundle) {
        mo22342c();
        m22412v();
        m22211a(new zzjf(this, bundle, m22204b(false)));
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m22219a(zzep zzepVar) {
        mo22342c();
        Preconditions.m24858a(zzepVar);
        this.f21771d = zzepVar;
        m22230J();
        m22227M();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22226a(ComponentName componentName) {
        mo22342c();
        if (this.f21771d != null) {
            this.f21771d = null;
            mo22086h().m22590A().m22566a("Disconnected from device MeasurementService", componentName);
            mo22342c();
            m22235E();
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22211a(Runnable runnable) throws IllegalStateException {
        mo22342c();
        if (m22239A()) {
            runnable.run();
        } else if (this.f21775h.size() >= 1000) {
            mo22086h().m22576s().m22567a("Discarding data. Max runnable queue size reached");
        } else {
            this.f21775h.add(runnable);
            this.f21776i.m22754a(60000L);
            m22235E();
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22223a(zzw zzwVar, zzar zzarVar, String str) {
        mo22342c();
        m22412v();
        if (m22339j().m22032a(GooglePlayServicesUtilLight.f19885a) != 0) {
            mo22086h().m22573v().m22567a("Not bundling data. Service unavailable or out of date");
            m22339j().m22010a(zzwVar, new byte[0]);
            return;
        }
        m22211a(new zzjh(this, zzarVar, str, zzwVar));
    }
}
