package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zznf;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzim extends zzg {

    /* renamed from: c */
    public volatile zzin f21734c;

    /* renamed from: d */
    public zzin f21735d;
    @VisibleForTesting

    /* renamed from: e */
    public zzin f21736e;

    /* renamed from: g */
    public Activity f21738g;

    /* renamed from: h */
    public volatile boolean f21739h;

    /* renamed from: i */
    public volatile zzin f21740i;

    /* renamed from: j */
    public zzin f21741j;

    /* renamed from: k */
    public boolean f21742k;

    /* renamed from: m */
    public zzin f21744m;

    /* renamed from: n */
    public String f21745n;

    /* renamed from: l */
    public final Object f21743l = new Object();

    /* renamed from: f */
    public final Map<Activity, zzin> f21737f = new ConcurrentHashMap();

    public zzim(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: A */
    public final zzin m22261A() {
        return this.f21734c;
    }

    @WorkerThread
    /* renamed from: a */
    public final zzin m22244a(boolean z) {
        m22412v();
        mo22342c();
        if (!m22337l().m21929a(zzat.f21216ya) || !z) {
            return this.f21736e;
        }
        zzin zzinVar = this.f21736e;
        return zzinVar != null ? zzinVar : this.f21741j;
    }

    @MainThread
    /* renamed from: b */
    public final void m22243b(Activity activity) {
        if (m22337l().m21929a(zzat.f21216ya)) {
            synchronized (this.f21743l) {
                this.f21742k = false;
                this.f21739h = true;
            }
        }
        long a = mo22132a().mo24757a();
        if (!m22337l().m21929a(zzat.f21214xa) || m22337l().m21905q().booleanValue()) {
            zzin d = m22240d(activity);
            this.f21735d = this.f21734c;
            this.f21734c = null;
            mo22087g().m22446a(new zzit(this, d, a));
            return;
        }
        this.f21734c = null;
        mo22087g().m22446a(new zziq(this, a));
    }

    @MainThread
    /* renamed from: c */
    public final void m22241c(Activity activity) {
        synchronized (this.f21743l) {
            if (activity == this.f21738g) {
                this.f21738g = null;
            }
        }
        if (m22337l().m21905q().booleanValue()) {
            this.f21737f.remove(activity);
        }
    }

    @MainThread
    /* renamed from: d */
    public final zzin m22240d(@NonNull Activity activity) {
        Preconditions.m24858a(activity);
        zzin zzinVar = this.f21737f.get(activity);
        if (zzinVar == null) {
            zzin zzinVar2 = new zzin(null, m22246a(activity.getClass().getCanonicalName()), m22339j().m21962s());
            this.f21737f.put(activity, zzinVar2);
            zzinVar = zzinVar2;
        }
        return (m22337l().m21929a(zzat.f21216ya) && this.f21740i != null) ? this.f21740i : zzinVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return false;
    }

    /* renamed from: a */
    public final void m22256a(Bundle bundle, long j) {
        String str;
        if (!m22337l().m21929a(zzat.f21216ya)) {
            mo22086h().m22571x().m22567a("Manual screen reporting is disabled.");
            return;
        }
        synchronized (this.f21743l) {
            if (!this.f21742k) {
                mo22086h().m22571x().m22567a("Cannot log screen view event when the app is in the background.");
                return;
            }
            String str2 = null;
            if (bundle != null) {
                String string = bundle.getString("screen_name");
                if (string == null || (string.length() > 0 && string.length() <= 100)) {
                    String string2 = bundle.getString("screen_class");
                    if (string2 == null || (string2.length() > 0 && string2.length() <= 100)) {
                        str = string;
                        str2 = string2;
                    } else {
                        mo22086h().m22571x().m22566a("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                        return;
                    }
                } else {
                    mo22086h().m22571x().m22566a("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
            } else {
                str = null;
            }
            if (str2 == null) {
                str2 = this.f21738g != null ? m22246a(this.f21738g.getClass().getCanonicalName()) : "Activity";
            }
            String str3 = str2;
            if (this.f21739h && this.f21734c != null) {
                this.f21739h = false;
                boolean c = zzkx.m21972c(this.f21734c.f21747b, str3);
                boolean c2 = zzkx.m21972c(this.f21734c.f21746a, str);
                if (c && c2) {
                    mo22086h().m22571x().m22567a("Ignoring call to log screen view event with duplicate parameters.");
                    return;
                }
            }
            mo22086h().m22590A().m22565a("Logging screen view with name, class", str == null ? "null" : str, str3 == null ? "null" : str3);
            zzin zzinVar = this.f21734c == null ? this.f21735d : this.f21734c;
            zzin zzinVar2 = new zzin(str, str3, m22339j().m21962s(), true, j);
            this.f21734c = zzinVar2;
            this.f21735d = zzinVar;
            this.f21740i = zzinVar2;
            mo22087g().m22446a(new zzip(this, bundle, zzinVar2, zzinVar, mo22132a().mo24757a()));
        }
    }

    @MainThread
    /* renamed from: b */
    public final void m22242b(Activity activity, Bundle bundle) {
        zzin zzinVar;
        if (m22337l().m21905q().booleanValue() && bundle != null && (zzinVar = this.f21737f.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong(VUserManagerService.ATTR_ID, zzinVar.f21748c);
            bundle2.putString(VUserManagerService.TAG_NAME, zzinVar.f21746a);
            bundle2.putString("referrer_name", zzinVar.f21747b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22255a(Bundle bundle, @NonNull zzin zzinVar, zzin zzinVar2, long j) {
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove("screen_class");
        }
        m22248a(zzinVar, zzinVar2, j, true, m22339j().m21996a((String) null, "screen_view", bundle, (List<String>) null, true, true));
    }

    @MainThread
    @Deprecated
    /* renamed from: a */
    public final void m22257a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (!m22337l().m21905q().booleanValue()) {
            mo22086h().m22571x().m22567a("setCurrentScreen cannot be called while screen reporting is disabled.");
        } else if (this.f21734c == null) {
            mo22086h().m22571x().m22567a("setCurrentScreen cannot be called while no activity active");
        } else if (this.f21737f.get(activity) == null) {
            mo22086h().m22571x().m22567a("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = m22246a(activity.getClass().getCanonicalName());
            }
            boolean c = zzkx.m21972c(this.f21734c.f21747b, str2);
            boolean c2 = zzkx.m21972c(this.f21734c.f21746a, str);
            if (c && c2) {
                mo22086h().m22571x().m22567a("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > 100)) {
                mo22086h().m22571x().m22566a("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            } else if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                mo22086h().m22590A().m22565a("Setting current screen to name, class", str == null ? "null" : str, str2);
                zzin zzinVar = new zzin(str, str2, m22339j().m21962s());
                this.f21737f.put(activity, zzinVar);
                m22258a(activity, zzinVar, true);
            } else {
                mo22086h().m22571x().m22566a("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public final void m22258a(Activity activity, zzin zzinVar, boolean z) {
        zzin zzinVar2;
        zzin zzinVar3 = this.f21734c == null ? this.f21735d : this.f21734c;
        if (zzinVar.f21747b == null) {
            zzinVar2 = new zzin(zzinVar.f21746a, activity != null ? m22246a(activity.getClass().getCanonicalName()) : null, zzinVar.f21748c, zzinVar.f21750e, zzinVar.f21751f);
        } else {
            zzinVar2 = zzinVar;
        }
        this.f21735d = this.f21734c;
        this.f21734c = zzinVar2;
        mo22087g().m22446a(new zzio(this, zzinVar2, zzinVar3, mo22132a().mo24757a(), z));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22248a(zzin zzinVar, zzin zzinVar2, long j, boolean z, Bundle bundle) {
        boolean z2;
        long j2;
        zzin zzinVar3;
        mo22342c();
        boolean z3 = false;
        if (m22337l().m21929a(zzat.f21160V)) {
            z2 = z && this.f21736e != null;
            if (z2) {
                m22247a(this.f21736e, true, j);
            }
        } else {
            if (z && (zzinVar3 = this.f21736e) != null) {
                m22247a(zzinVar3, true, j);
            }
            z2 = false;
        }
        if (zzinVar2 == null || zzinVar2.f21748c != zzinVar.f21748c || !zzkx.m21972c(zzinVar2.f21747b, zzinVar.f21747b) || !zzkx.m21972c(zzinVar2.f21746a, zzinVar.f21746a)) {
            z3 = true;
        }
        if (z3) {
            Bundle bundle2 = new Bundle();
            if (m22337l().m21929a(zzat.f21216ya)) {
                bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            }
            Bundle bundle3 = bundle2;
            m22249a(zzinVar, bundle3, true);
            if (zzinVar2 != null) {
                String str = zzinVar2.f21746a;
                if (str != null) {
                    bundle3.putString("_pn", str);
                }
                String str2 = zzinVar2.f21747b;
                if (str2 != null) {
                    bundle3.putString("_pc", str2);
                }
                bundle3.putLong("_pi", zzinVar2.f21748c);
            }
            if (m22337l().m21929a(zzat.f21160V) && z2) {
                if (!zznf.m22955a() || !m22337l().m21929a(zzat.f21164X)) {
                    j2 = m22627t().f21879e.m22160b();
                } else {
                    j2 = m22627t().m22175a(j);
                }
                if (j2 > 0) {
                    m22339j().m22020a(bundle3, j2);
                }
            }
            String str3 = "auto";
            if (m22337l().m21929a(zzat.f21216ya)) {
                if (!m22337l().m21905q().booleanValue()) {
                    bundle3.putLong("_mst", 1L);
                }
                if (zzinVar.f21750e) {
                    str3 = ServiceManagerNative.APP;
                }
            }
            String str4 = str3;
            if (m22337l().m21929a(zzat.f21216ya)) {
                long j3 = mo22132a().mo24756b();
                if (zzinVar.f21750e) {
                    long j4 = zzinVar.f21751f;
                    if (j4 != 0) {
                        j3 = j4;
                        m22632o().m22297a(str4, "_vs", j3, bundle3);
                    }
                }
                m22632o().m22297a(str4, "_vs", j3, bundle3);
            } else {
                m22632o().m22281b(str4, "_vs", bundle3);
            }
        }
        this.f21736e = zzinVar;
        if (m22337l().m21929a(zzat.f21216ya) && zzinVar.f21750e) {
            this.f21741j = zzinVar;
        }
        m22630q().m22217a(zzinVar);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22247a(zzin zzinVar, boolean z, long j) {
        m22633n().m22853a(mo22132a().mo24757a());
        if (m22627t().m22172a(zzinVar != null && zzinVar.f21749d, z, j) && zzinVar != null) {
            zzinVar.f21749d = false;
        }
    }

    /* renamed from: a */
    public static void m22249a(zzin zzinVar, Bundle bundle, boolean z) {
        if (bundle != null && zzinVar != null && (!bundle.containsKey("_sc") || z)) {
            String str = zzinVar.f21746a;
            if (str != null) {
                bundle.putString("_sn", str);
            } else {
                bundle.remove("_sn");
            }
            String str2 = zzinVar.f21747b;
            if (str2 != null) {
                bundle.putString("_sc", str2);
            } else {
                bundle.remove("_sc");
            }
            bundle.putLong("_si", zzinVar.f21748c);
        } else if (bundle != null && zzinVar == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22245a(String str, zzin zzinVar) {
        mo22342c();
        synchronized (this) {
            if (this.f21745n == null || this.f21745n.equals(str) || zzinVar != null) {
                this.f21745n = str;
                this.f21744m = zzinVar;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static String m22246a(String str) {
        String[] split = str.split("\\.");
        String str2 = split.length > 0 ? split[split.length - 1] : "";
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    @MainThread
    /* renamed from: a */
    public final void m22259a(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (m22337l().m21905q().booleanValue() && bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f21737f.put(activity, new zzin(bundle2.getString(VUserManagerService.TAG_NAME), bundle2.getString("referrer_name"), bundle2.getLong(VUserManagerService.ATTR_ID)));
        }
    }

    @MainThread
    /* renamed from: a */
    public final void m22260a(Activity activity) {
        if (m22337l().m21929a(zzat.f21216ya)) {
            synchronized (this.f21743l) {
                this.f21742k = true;
                if (activity != this.f21738g) {
                    synchronized (this.f21743l) {
                        this.f21738g = activity;
                        this.f21739h = false;
                    }
                    if (m22337l().m21929a(zzat.f21214xa) && m22337l().m21905q().booleanValue()) {
                        this.f21740i = null;
                        mo22087g().m22446a(new zzis(this));
                    }
                }
            }
        }
        if (!m22337l().m21929a(zzat.f21214xa) || m22337l().m21905q().booleanValue()) {
            m22258a(activity, m22240d(activity), false);
            zza n = m22633n();
            n.mo22087g().m22446a(new zze(n, n.mo22132a().mo24757a()));
            return;
        }
        this.f21734c = this.f21740i;
        mo22087g().m22446a(new zzir(this));
    }
}
