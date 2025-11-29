package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzlj;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmt;
import com.google.android.gms.internal.measurement.zzne;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhe extends zzg {
    @VisibleForTesting

    /* renamed from: c */
    public zzic f21620c;

    /* renamed from: d */
    public zzhd f21621d;

    /* renamed from: f */
    public boolean f21623f;

    /* renamed from: n */
    public final zzp f21631n;

    /* renamed from: e */
    public final Set<zzhc> f21622e = new CopyOnWriteArraySet();

    /* renamed from: h */
    public final Object f21625h = new Object();
    @VisibleForTesting

    /* renamed from: o */
    public boolean f21632o = true;

    /* renamed from: g */
    public final AtomicReference<String> f21624g = new AtomicReference<>();

    /* renamed from: i */
    public zzad f21626i = new zzad(null, null);

    /* renamed from: j */
    public int f21627j = 100;

    /* renamed from: l */
    public long f21629l = -1;

    /* renamed from: m */
    public int f21630m = 100;

    /* renamed from: k */
    public final AtomicLong f21628k = new AtomicLong(0);

    public zzhe(zzgb zzgbVar) {
        super(zzgbVar);
        this.f21631n = new zzp(zzgbVar);
    }

    /* renamed from: A */
    public final void m22325A() {
        if (mo22088f().getApplicationContext() instanceof Application) {
            ((Application) mo22088f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f21620c);
        }
    }

    /* renamed from: B */
    public final Boolean m22324B() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) mo22087g().m22444a(atomicReference, 15000L, "boolean test flag value", new zzhj(this, atomicReference));
    }

    /* renamed from: C */
    public final String m22323C() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) mo22087g().m22444a(atomicReference, 15000L, "String test flag value", new zzht(this, atomicReference));
    }

    /* renamed from: D */
    public final Long m22322D() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) mo22087g().m22444a(atomicReference, 15000L, "long test flag value", new zzhx(this, atomicReference));
    }

    /* renamed from: E */
    public final Integer m22321E() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) mo22087g().m22444a(atomicReference, 15000L, "int test flag value", new zzhw(this, atomicReference));
    }

    /* renamed from: F */
    public final Double m22320F() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) mo22087g().m22444a(atomicReference, 15000L, "double test flag value", new zzhz(this, atomicReference));
    }

    @Nullable
    /* renamed from: G */
    public final String m22319G() {
        return this.f21624g.get();
    }

    @WorkerThread
    /* renamed from: H */
    public final void m22318H() {
        mo22342c();
        m22412v();
        if (this.f21601a.m22382l()) {
            if (m22337l().m21929a(zzat.f21178fa)) {
                Boolean f = m22337l().m21915f("google_analytics_deferred_deep_link_enabled");
                if (f != null && f.booleanValue()) {
                    mo22086h().m22569z().m22567a("Deferred Deep Link feature enabled.");
                    mo22087g().m22446a(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzhg

                        /* renamed from: a */
                        public final zzhe f21642a;

                        {
                            this.f21642a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhe zzheVar = this.f21642a;
                            zzheVar.mo22342c();
                            if (zzheVar.m22338k().f21452y.m22466a()) {
                                zzheVar.mo22086h().m22569z().m22567a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a = zzheVar.m22338k().f21453z.m22460a();
                            zzheVar.m22338k().f21453z.m22459a(1 + a);
                            if (a >= 5) {
                                zzheVar.mo22086h().m22573v().m22567a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzheVar.m22338k().f21452y.m22465a(true);
                                return;
                            }
                            zzheVar.f21601a.m22381m();
                        }
                    });
                }
            }
            m22630q().m22236D();
            this.f21632o = false;
            String A = m22338k().m22489A();
            if (!TextUtils.isEmpty(A)) {
                m22341d().m22336n();
                if (!A.equals(Build.VERSION.RELEASE)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", A);
                    m22294a("auto", "_ou", bundle);
                }
            }
        }
    }

    @Nullable
    /* renamed from: I */
    public final String m22317I() {
        zzin A = this.f21601a.m22406C().m22261A();
        if (A != null) {
            return A.f21746a;
        }
        return null;
    }

    @Nullable
    /* renamed from: J */
    public final String m22316J() {
        zzin A = this.f21601a.m22406C().m22261A();
        if (A != null) {
            return A.f21747b;
        }
        return null;
    }

    @Nullable
    /* renamed from: K */
    public final String m22315K() {
        if (this.f21601a.m22369y() != null) {
            return this.f21601a.m22369y();
        }
        try {
            return zzik.m22265a(mo22088f(), "google_app_id");
        } catch (IllegalStateException e) {
            this.f21601a.mo22086h().m22576s().m22566a("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    @WorkerThread
    /* renamed from: L */
    public final void m22314L() {
        mo22342c();
        String a = m22338k().f21447t.m22455a();
        if (a != null) {
            if ("unset".equals(a)) {
                m22292a(ServiceManagerNative.APP, "_npa", (Object) null, mo22132a().mo24756b());
            } else {
                m22292a(ServiceManagerNative.APP, "_npa", Long.valueOf("true".equals(a) ? 1L : 0L), mo22132a().mo24756b());
            }
        }
        if (!this.f21601a.m22387c() || !this.f21632o) {
            mo22086h().m22569z().m22567a("Updating Scion state (FE)");
            m22630q().m22238B();
            return;
        }
        mo22086h().m22569z().m22567a("Recording app launch after enabling measurement for the first time (FE)");
        m22318H();
        if (zzne.m22957a() && m22337l().m21929a(zzat.f21206ta)) {
            m22627t().f21878d.m22153a();
        }
        if (zzmt.m22973a() && m22337l().m21929a(zzat.f21212wa)) {
            if (!(this.f21601a.m22376r().f21474a.m22379o().f21439l.m22460a() > 0)) {
                zzfo r = this.f21601a.m22376r();
                r.m22457a(r.f21474a.mo22088f().getPackageName());
            }
        }
        if (m22337l().m21929a(zzat.f21145Na)) {
            mo22087g().m22446a(new zzhi(this));
        }
    }

    /* renamed from: a */
    public final void m22301a(@Nullable Boolean bool) {
        m22412v();
        mo22087g().m22446a(new zzhy(this, bool));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22281b(String str, String str2, Bundle bundle) {
        mo22342c();
        m22297a(str, str2, mo22132a().mo24756b(), bundle);
    }

    /* renamed from: c */
    public final void m22276c(String str, String str2, Bundle bundle) {
        m22279b((String) null, str, str2, bundle);
    }

    @WorkerThread
    /* renamed from: d */
    public final void m22275d(Bundle bundle) {
        mo22342c();
        m22412v();
        Preconditions.m24858a(bundle);
        Preconditions.m24851b(bundle.getString(VUserManagerService.TAG_NAME));
        if (!this.f21601a.m22387c()) {
            mo22086h().m22590A().m22567a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            m22630q().m22212a(new zzw(bundle.getString("app_id"), bundle.getString("origin"), new zzkw(bundle.getString(VUserManagerService.TAG_NAME), 0L, null, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), m22339j().m21997a(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), bundle.getLong("creation_timestamp"), true, false, zzlj.m23137a() && m22337l().m21929a(zzat.f21159Ua))));
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return false;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22277c(Bundle bundle) {
        mo22342c();
        m22412v();
        Preconditions.m24858a(bundle);
        Preconditions.m24851b(bundle.getString(VUserManagerService.TAG_NAME));
        Preconditions.m24851b(bundle.getString("origin"));
        Preconditions.m24858a(bundle.get("value"));
        if (!this.f21601a.m22387c()) {
            mo22086h().m22590A().m22567a("Conditional property not set since app measurement is disabled");
            return;
        }
        try {
            m22630q().m22212a(new zzw(bundle.getString("app_id"), bundle.getString("origin"), new zzkw(bundle.getString(VUserManagerService.TAG_NAME), bundle.getLong("triggered_timestamp"), bundle.get("value"), bundle.getString("origin")), bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), m22339j().m21997a(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), bundle.getString("origin"), 0L, true, false, zzlj.m23137a() && m22337l().m21929a(zzat.f21159Ua)), bundle.getLong("trigger_timeout"), m22339j().m21997a(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), bundle.getString("origin"), 0L, true, false, zzlj.m23137a() && m22337l().m21929a(zzat.f21159Ua)), bundle.getLong("time_to_live"), m22339j().m21997a(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), 0L, true, false, zzlj.m23137a() && m22337l().m21929a(zzat.f21159Ua))));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: b */
    public final void m22283b(zzhc zzhcVar) {
        m22412v();
        Preconditions.m24858a(zzhcVar);
        if (!this.f21622e.remove(zzhcVar)) {
            mo22086h().m22573v().m22567a("OnEventListener had not been registered");
        }
    }

    /* renamed from: a */
    public final void m22309a(zzad zzadVar, int i, long j) {
        boolean z;
        zzad zzadVar2;
        boolean z2;
        boolean z3;
        if (zzmb.m23010a() && m22337l().m21929a(zzat.f21153Ra)) {
            m22412v();
            if (zzadVar.m22767b() == null && zzadVar.m22760d() == null) {
                mo22086h().m22571x().m22567a("Discarding empty consent settings");
                return;
            }
            synchronized (this.f21625h) {
                z = true;
                boolean z4 = false;
                if (zzad.m22773a(i, this.f21627j)) {
                    z2 = zzadVar.m22771a(this.f21626i);
                    if (zzadVar.m22759e() && !this.f21626i.m22759e()) {
                        z4 = true;
                    }
                    zzad c = zzadVar.m22761c(this.f21626i);
                    this.f21626i = c;
                    z3 = z4;
                    zzadVar2 = c;
                } else {
                    zzadVar2 = zzadVar;
                    z3 = false;
                    z2 = false;
                    z = false;
                }
            }
            if (!z) {
                mo22086h().m22570y().m22566a("Ignoring lower-priority consent settings, proposed settings", zzadVar2);
                return;
            }
            long andIncrement = this.f21628k.getAndIncrement();
            if (z2) {
                m22299a((String) null);
                mo22087g().m22441b(new zzib(this, zzadVar2, j, i, andIncrement, z3));
                return;
            }
            mo22087g().m22446a(new zzia(this, zzadVar2, i, andIncrement, z3));
        }
    }

    /* renamed from: b */
    public final void m22285b(Bundle bundle) {
        Preconditions.m24858a(bundle);
        Preconditions.m24851b(bundle.getString("app_id"));
        m22634m();
        m22284b(new Bundle(bundle), mo22132a().mo24756b());
    }

    /* renamed from: b */
    public final void m22284b(Bundle bundle, long j) {
        Preconditions.m24858a(bundle);
        zzgz.m22329a(bundle, "app_id", String.class, null);
        zzgz.m22329a(bundle, "origin", String.class, null);
        zzgz.m22329a(bundle, VUserManagerService.TAG_NAME, String.class, null);
        zzgz.m22329a(bundle, "value", Object.class, null);
        zzgz.m22329a(bundle, "trigger_event_name", String.class, null);
        zzgz.m22329a(bundle, "trigger_timeout", Long.class, 0L);
        zzgz.m22329a(bundle, "timed_out_event_name", String.class, null);
        zzgz.m22329a(bundle, "timed_out_event_params", Bundle.class, null);
        zzgz.m22329a(bundle, "triggered_event_name", String.class, null);
        zzgz.m22329a(bundle, "triggered_event_params", Bundle.class, null);
        zzgz.m22329a(bundle, "time_to_live", Long.class, 0L);
        zzgz.m22329a(bundle, "expired_event_name", String.class, null);
        zzgz.m22329a(bundle, "expired_event_params", Bundle.class, null);
        Preconditions.m24851b(bundle.getString(VUserManagerService.TAG_NAME));
        Preconditions.m24851b(bundle.getString("origin"));
        Preconditions.m24858a(bundle.get("value"));
        bundle.putLong("creation_timestamp", j);
        String string = bundle.getString(VUserManagerService.TAG_NAME);
        Object obj = bundle.get("value");
        if (m22339j().m21980b(string) != 0) {
            mo22086h().m22576s().m22566a("Invalid conditional user property name", m22340e().m22592c(string));
        } else if (m22339j().m21979b(string, obj) != 0) {
            mo22086h().m22576s().m22565a("Invalid conditional user property value", m22340e().m22592c(string), obj);
        } else {
            Object c = m22339j().m21973c(string, obj);
            if (c == null) {
                mo22086h().m22576s().m22565a("Unable to normalize conditional user property value", m22340e().m22592c(string), obj);
                return;
            }
            zzgz.m22330a(bundle, c);
            long j2 = bundle.getLong("trigger_timeout");
            if (TextUtils.isEmpty(bundle.getString("trigger_event_name")) || (j2 <= 15552000000L && j2 >= 1)) {
                long j3 = bundle.getLong("time_to_live");
                if (j3 > 15552000000L || j3 < 1) {
                    mo22086h().m22576s().m22565a("Invalid conditional user property time to live", m22340e().m22592c(string), Long.valueOf(j3));
                } else {
                    mo22087g().m22446a(new zzhq(this, bundle));
                }
            } else {
                mo22086h().m22576s().m22565a("Invalid conditional user property timeout", m22340e().m22592c(string), Long.valueOf(j2));
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22310a(zzad zzadVar) {
        mo22342c();
        boolean z = (zzadVar.m22759e() && zzadVar.m22762c()) || m22630q().m22231I();
        if (z != this.f21601a.m22385e()) {
            this.f21601a.m22388b(z);
            Boolean y = m22338k().m22471y();
            if (!z || y == null || y.booleanValue()) {
                m22300a(Boolean.valueOf(z), false);
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22300a(@Nullable Boolean bool, boolean z) {
        mo22342c();
        m22412v();
        mo22086h().m22569z().m22566a("Setting app measurement enabled (FE)", bool);
        m22338k().m22484a(bool);
        if (zzmb.m23010a() && m22337l().m21929a(zzat.f21153Ra) && z) {
            m22338k().m22481b(bool);
        }
        if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21153Ra) || this.f21601a.m22385e() || !bool.booleanValue()) {
            m22314L();
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22308a(zzad zzadVar, int i, long j, boolean z, boolean z2) {
        mo22342c();
        m22412v();
        if (j <= this.f21629l && zzad.m22773a(this.f21630m, i)) {
            mo22086h().m22570y().m22566a("Dropped out-of-date consent setting, proposed settings", zzadVar);
        } else if (m22338k().m22485a(zzadVar, i)) {
            this.f21629l = j;
            this.f21630m = i;
            m22630q().m22206a(z);
            if (z2) {
                m22630q().m22210a(new AtomicReference<>());
            }
        } else {
            mo22086h().m22570y().m22566a("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public final void m22294a(String str, String str2, Bundle bundle) {
        m22293a(str, str2, bundle, true, true, mo22132a().mo24756b());
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22297a(String str, String str2, long j, Bundle bundle) {
        mo22342c();
        m22296a(str, str2, j, bundle, true, this.f21621d == null || zzkx.m21971d(str2), false, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0148, code lost:
        r6 = 13;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0152  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22296a(java.lang.String r27, java.lang.String r28, long r29, android.os.Bundle r31, boolean r32, boolean r33, boolean r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhe.m22296a(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    /* renamed from: b */
    public final void m22279b(String str, String str2, String str3, Bundle bundle) {
        long b = mo22132a().mo24756b();
        Preconditions.m24851b(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString("app_id", str);
        }
        bundle2.putString(VUserManagerService.TAG_NAME, str2);
        bundle2.putLong("creation_timestamp", b);
        if (str3 != null) {
            bundle2.putString("expired_event_name", str3);
            bundle2.putBundle("expired_event_params", bundle);
        }
        mo22087g().m22446a(new zzhs(this, bundle2));
    }

    @VisibleForTesting
    /* renamed from: b */
    public final ArrayList<Bundle> m22280b(String str, String str2, String str3) {
        if (mo22087g().m22435s()) {
            mo22086h().m22576s().m22567a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        } else if (zzx.m21931a()) {
            mo22086h().m22576s().m22567a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            this.f21601a.mo22087g().m22444a(atomicReference, 5000L, "get conditional user properties", new zzhv(this, atomicReference, str, str2, str3));
            List list = (List) atomicReference.get();
            if (list != null) {
                return zzkx.m21976b((List<zzw>) list);
            }
            mo22086h().m22576s().m22566a("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public final Map<String, Object> m22278b(String str, String str2, String str3, boolean z) {
        if (mo22087g().m22435s()) {
            mo22086h().m22576s().m22567a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        } else if (zzx.m21931a()) {
            mo22086h().m22576s().m22567a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            this.f21601a.mo22087g().m22444a(atomicReference, 5000L, "get user properties", new zzhu(this, atomicReference, str, str2, str3, z));
            List<zzkw> list = (List) atomicReference.get();
            if (list == null) {
                mo22086h().m22576s().m22566a("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
                return Collections.emptyMap();
            }
            ArrayMap arrayMap = new ArrayMap(list.size());
            for (zzkw zzkwVar : list) {
                arrayMap.put(zzkwVar.f21944b, zzkwVar.m22033b());
            }
            return arrayMap;
        }
    }

    /* renamed from: a */
    public final void m22293a(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        boolean z3;
        String str3 = str == null ? ServiceManagerNative.APP : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (m22337l().m21929a(zzat.f21216ya) && zzkx.m21972c(str2, "screen_view")) {
            m22629r().m22256a(bundle2, j);
            return;
        }
        if (z2 && this.f21621d != null && !zzkx.m21971d(str2)) {
            z3 = false;
            mo22087g().m22446a(new zzhn(this, str3, str2, j, zzkx.m21983b(bundle2), z2, z3, !z, null));
        }
        z3 = true;
        mo22087g().m22446a(new zzhn(this, str3, str2, j, zzkx.m21983b(bundle2), z2, z3, !z, null));
    }

    /* renamed from: a */
    public final void m22291a(String str, String str2, Object obj, boolean z) {
        m22290a(str, str2, obj, true, mo22132a().mo24756b());
    }

    /* renamed from: a */
    public final void m22290a(String str, String str2, Object obj, boolean z, long j) {
        if (str == null) {
            str = ServiceManagerNative.APP;
        }
        String str3 = str;
        int i = 6;
        int i2 = 0;
        if (z) {
            i = m22339j().m21980b(str2);
        } else {
            zzkx j2 = m22339j();
            if (j2.m21999a("user property", str2)) {
                if (!j2.m21989a("user property", zzha.f21614a, str2)) {
                    i = 15;
                } else if (j2.m22003a("user property", 24, str2)) {
                    i = 0;
                }
            }
        }
        if (i != 0) {
            m22339j();
            String a = zzkx.m22001a(str2, 24, true);
            if (str2 != null) {
                i2 = str2.length();
            }
            this.f21601a.m22373u().m22030a(i, "_ev", a, i2);
        } else if (obj != null) {
            int b = m22339j().m21979b(str2, obj);
            if (b != 0) {
                m22339j();
                String a2 = zzkx.m22001a(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i2 = String.valueOf(obj).length();
                }
                this.f21601a.m22373u().m22030a(b, "_ev", a2, i2);
                return;
            }
            Object c = m22339j().m21973c(str2, obj);
            if (c != null) {
                m22295a(str3, str2, j, c);
            }
        } else {
            m22295a(str3, str2, j, (Object) null);
        }
    }

    /* renamed from: a */
    public final void m22295a(String str, String str2, long j, Object obj) {
        mo22087g().m22446a(new zzhm(this, str, str2, obj, j));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22292a(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.Preconditions.m24851b(r9)
            com.google.android.gms.common.internal.Preconditions.m24851b(r10)
            r8.mo22342c()
            r8.m22412v()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L60
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L50
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L50
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r10 = r0.toLowerCase(r10)
            java.lang.String r11 = "false"
            boolean r10 = r11.equals(r10)
            r2 = 1
            if (r10 == 0) goto L35
            r4 = r2
            goto L37
        L35:
            r4 = 0
        L37:
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.zzfj r0 = r8.m22338k()
            com.google.android.gms.measurement.internal.zzfp r0 = r0.f21447t
            long r4 = r10.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L4b
            java.lang.String r11 = "true"
        L4b:
            r0.m22454a(r11)
            r6 = r10
            goto L5e
        L50:
            if (r11 != 0) goto L60
            com.google.android.gms.measurement.internal.zzfj r10 = r8.m22338k()
            com.google.android.gms.measurement.internal.zzfp r10 = r10.f21447t
            java.lang.String r0 = "unset"
            r10.m22454a(r0)
            r6 = r11
        L5e:
            r3 = r1
            goto L62
        L60:
            r3 = r10
            r6 = r11
        L62:
            com.google.android.gms.measurement.internal.zzgb r10 = r8.f21601a
            boolean r10 = r10.m22387c()
            if (r10 != 0) goto L78
            com.google.android.gms.measurement.internal.zzex r9 = r8.mo22086h()
            com.google.android.gms.measurement.internal.zzez r9 = r9.m22590A()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.m22567a(r10)
            return
        L78:
            com.google.android.gms.measurement.internal.zzgb r10 = r8.f21601a
            boolean r10 = r10.m22382l()
            if (r10 != 0) goto L81
            return
        L81:
            com.google.android.gms.measurement.internal.zzkw r10 = new com.google.android.gms.measurement.internal.zzkw
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.zziv r9 = r8.m22630q()
            r9.m22213a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhe.m22292a(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* renamed from: a */
    public final void m22299a(@Nullable String str) {
        this.f21624g.set(str);
    }

    /* renamed from: a */
    public final void m22313a(long j, boolean z) {
        mo22342c();
        m22412v();
        mo22086h().m22569z().m22567a("Resetting analytics data (FE)");
        zzkb t = m22627t();
        t.mo22342c();
        t.f21879e.m22164a();
        boolean c = this.f21601a.m22387c();
        zzfj k = m22338k();
        k.f21438k.m22459a(j);
        if (!TextUtils.isEmpty(k.m22338k().f21427A.m22455a())) {
            k.f21427A.m22454a(null);
        }
        if (zzne.m22957a() && k.m22337l().m21929a(zzat.f21206ta)) {
            k.f21449v.m22459a(0L);
        }
        if (!k.m22337l().m21907o()) {
            k.m22479b(!c);
        }
        k.f21428B.m22454a(null);
        k.f21429C.m22459a(0L);
        k.f21430D.m22468a(null);
        if (z) {
            m22630q().m22237C();
        }
        if (zzne.m22957a() && m22337l().m21929a(zzat.f21206ta)) {
            m22627t().f21878d.m22153a();
        }
        this.f21632o = !c;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22306a(zzhd zzhdVar) {
        zzhd zzhdVar2;
        mo22342c();
        m22412v();
        if (!(zzhdVar == null || zzhdVar == (zzhdVar2 = this.f21621d))) {
            Preconditions.m24849b(zzhdVar2 == null, "EventInterceptor already set.");
        }
        this.f21621d = zzhdVar;
    }

    /* renamed from: a */
    public final void m22307a(zzhc zzhcVar) {
        m22412v();
        Preconditions.m24858a(zzhcVar);
        if (!this.f21622e.add(zzhcVar)) {
            mo22086h().m22573v().m22567a("OnEventListener already registered");
        }
    }

    /* renamed from: a */
    public final void m22312a(Bundle bundle) {
        m22311a(bundle, mo22132a().mo24756b());
    }

    /* renamed from: a */
    public final void m22311a(Bundle bundle, long j) {
        Preconditions.m24858a(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            mo22086h().m22573v().m22567a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        m22284b(bundle2, j);
    }

    /* renamed from: a */
    public final void m22288a(String str, String str2, String str3, Bundle bundle) {
        Preconditions.m24851b(str);
        m22634m();
        m22279b(str, str2, str3, bundle);
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m22298a(String str, String str2) {
        return m22280b((String) null, str, str2);
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m22289a(String str, String str2, String str3) {
        Preconditions.m24851b(str);
        m22634m();
        return m22280b(str, str2, str3);
    }

    /* renamed from: a */
    public final Map<String, Object> m22286a(String str, String str2, boolean z) {
        return m22278b((String) null, str, str2, z);
    }

    /* renamed from: a */
    public final Map<String, Object> m22287a(String str, String str2, String str3, boolean z) {
        Preconditions.m24851b(str);
        m22634m();
        return m22278b(str, str2, str3, z);
    }
}
