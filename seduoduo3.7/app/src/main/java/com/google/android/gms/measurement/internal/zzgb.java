package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.internal.GoogleServices;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzae;
import com.google.android.gms.internal.measurement.zzdc;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmn;
import com.google.android.gms.internal.measurement.zznr;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public class zzgb implements zzgw {

    /* renamed from: a */
    public static volatile zzgb f21516a;

    /* renamed from: A */
    public long f21517A;

    /* renamed from: B */
    public volatile Boolean f21518B;
    @VisibleForTesting

    /* renamed from: C */
    public Boolean f21519C;
    @VisibleForTesting

    /* renamed from: D */
    public Boolean f21520D;

    /* renamed from: F */
    public int f21522F;
    @VisibleForTesting

    /* renamed from: H */
    public final long f21524H;

    /* renamed from: b */
    public final Context f21525b;

    /* renamed from: c */
    public final String f21526c;

    /* renamed from: d */
    public final String f21527d;

    /* renamed from: e */
    public final String f21528e;

    /* renamed from: f */
    public final boolean f21529f;

    /* renamed from: g */
    public final zzx f21530g;

    /* renamed from: h */
    public final zzy f21531h;

    /* renamed from: i */
    public final zzfj f21532i;

    /* renamed from: j */
    public final zzex f21533j;

    /* renamed from: k */
    public final zzfu f21534k;

    /* renamed from: l */
    public final zzkb f21535l;

    /* renamed from: m */
    public final zzkx f21536m;

    /* renamed from: n */
    public final zzev f21537n;

    /* renamed from: o */
    public final Clock f21538o;

    /* renamed from: p */
    public final zzim f21539p;

    /* renamed from: q */
    public final zzhe f21540q;

    /* renamed from: r */
    public final zza f21541r;

    /* renamed from: s */
    public final zzih f21542s;

    /* renamed from: t */
    public zzet f21543t;

    /* renamed from: u */
    public zziv f21544u;

    /* renamed from: v */
    public zzal f21545v;

    /* renamed from: w */
    public zzeq f21546w;

    /* renamed from: x */
    public zzfo f21547x;

    /* renamed from: z */
    public Boolean f21549z;

    /* renamed from: y */
    public boolean f21548y = false;

    /* renamed from: G */
    public AtomicInteger f21523G = new AtomicInteger(0);

    /* renamed from: E */
    public volatile boolean f21521E = true;

    public zzgb(zzhf zzhfVar) {
        long j;
        Bundle bundle;
        boolean z = false;
        Preconditions.m24858a(zzhfVar);
        this.f21530g = new zzx(zzhfVar.f21633a);
        zzen.f21329a = this.f21530g;
        this.f21525b = zzhfVar.f21633a;
        this.f21526c = zzhfVar.f21634b;
        this.f21527d = zzhfVar.f21635c;
        this.f21528e = zzhfVar.f21636d;
        this.f21529f = zzhfVar.f21640h;
        this.f21518B = zzhfVar.f21637e;
        zzae zzaeVar = zzhfVar.f21639g;
        if (!(zzaeVar == null || (bundle = zzaeVar.f20176g) == null)) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f21519C = (Boolean) obj;
            }
            Object obj2 = zzaeVar.f20176g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f21520D = (Boolean) obj2;
            }
        }
        zzdc.m23931a(this.f21525b);
        this.f21538o = DefaultClock.m24754d();
        Long l = zzhfVar.f21641i;
        if (l != null) {
            j = l.longValue();
        } else {
            j = this.f21538o.mo24756b();
        }
        this.f21524H = j;
        this.f21531h = new zzy(this);
        zzfj zzfjVar = new zzfj(this);
        zzfjVar.m22335o();
        this.f21532i = zzfjVar;
        zzex zzexVar = new zzex(this);
        zzexVar.m22335o();
        this.f21533j = zzexVar;
        zzkx zzkxVar = new zzkx(this);
        zzkxVar.m22335o();
        this.f21536m = zzkxVar;
        zzev zzevVar = new zzev(this);
        zzevVar.m22335o();
        this.f21537n = zzevVar;
        this.f21541r = new zza(this);
        zzim zzimVar = new zzim(this);
        zzimVar.m22411w();
        this.f21539p = zzimVar;
        zzhe zzheVar = new zzhe(this);
        zzheVar.m22411w();
        this.f21540q = zzheVar;
        zzkb zzkbVar = new zzkb(this);
        zzkbVar.m22411w();
        this.f21535l = zzkbVar;
        zzih zzihVar = new zzih(this);
        zzihVar.m22335o();
        this.f21542s = zzihVar;
        zzfu zzfuVar = new zzfu(this);
        zzfuVar.m22335o();
        this.f21534k = zzfuVar;
        zzae zzaeVar2 = zzhfVar.f21639g;
        if (!(zzaeVar2 == null || zzaeVar2.f20171b == 0)) {
            z = true;
        }
        boolean z2 = !z;
        if (this.f21525b.getApplicationContext() instanceof Application) {
            zzhe t = m22374t();
            if (t.mo22088f().getApplicationContext() instanceof Application) {
                Application application = (Application) t.mo22088f().getApplicationContext();
                if (t.f21620c == null) {
                    t.f21620c = new zzic(t, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(t.f21620c);
                    application.registerActivityLifecycleCallbacks(t.f21620c);
                    t.mo22086h().m22590A().m22567a("Registered activity lifecycle callback");
                }
            }
        } else {
            mo22086h().m22573v().m22567a("Application context is not an Application");
        }
        this.f21534k.m22446a(new zzgd(this, zzhfVar));
    }

    /* renamed from: A */
    public final String m22408A() {
        return this.f21528e;
    }

    /* renamed from: B */
    public final boolean m22407B() {
        return this.f21529f;
    }

    /* renamed from: C */
    public final zzim m22406C() {
        m22390b(this.f21539p);
        return this.f21539p;
    }

    /* renamed from: D */
    public final zziv m22405D() {
        m22390b(this.f21544u);
        return this.f21544u;
    }

    /* renamed from: E */
    public final zzal m22404E() {
        m22389b(this.f21545v);
        return this.f21545v;
    }

    /* renamed from: F */
    public final zzeq m22403F() {
        m22390b(this.f21546w);
        return this.f21546w;
    }

    /* renamed from: G */
    public final zza m22402G() {
        zza zzaVar = this.f21541r;
        if (zzaVar != null) {
            return zzaVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @WorkerThread
    /* renamed from: H */
    public final boolean m22401H() {
        return this.f21518B != null && this.f21518B.booleanValue();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22394a(zzhf zzhfVar) {
        String str;
        zzez zzezVar;
        mo22087g().mo22342c();
        zzal zzalVar = new zzal(this);
        zzalVar.m22335o();
        this.f21545v = zzalVar;
        zzeq zzeqVar = new zzeq(this, zzhfVar.f21638f);
        zzeqVar.m22411w();
        this.f21546w = zzeqVar;
        zzet zzetVar = new zzet(this);
        zzetVar.m22411w();
        this.f21543t = zzetVar;
        zziv zzivVar = new zziv(this);
        zzivVar.m22411w();
        this.f21544u = zzivVar;
        this.f21536m.m22334p();
        this.f21532i.m22334p();
        this.f21547x = new zzfo(this);
        this.f21546w.m22410x();
        mo22086h().m22570y().m22566a("App measurement initialized, version", 31049L);
        mo22086h().m22570y().m22567a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String A = zzeqVar.m22622A();
        if (TextUtils.isEmpty(this.f21526c)) {
            if (m22373u().m21970e(A)) {
                str = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                zzezVar = mo22086h().m22570y();
            } else {
                zzezVar = mo22086h().m22570y();
                String valueOf = String.valueOf(A);
                str = valueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(valueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
            }
            zzezVar.m22567a(str);
        }
        mo22086h().m22569z().m22567a("Debug-level message logging enabled");
        if (this.f21522F != this.f21523G.get()) {
            mo22086h().m22576s().m22565a("Not all components initialized", Integer.valueOf(this.f21522F), Integer.valueOf(this.f21523G.get()));
        }
        this.f21548y = true;
    }

    /* renamed from: b */
    public final zzy m22391b() {
        return this.f21531h;
    }

    @WorkerThread
    /* renamed from: c */
    public final boolean m22387c() {
        return m22386d() == 0;
    }

    @WorkerThread
    /* renamed from: d */
    public final int m22386d() {
        mo22087g().mo22342c();
        if (this.f21531h.m21907o()) {
            return 1;
        }
        Boolean bool = this.f21520D;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        if (zzmb.m23010a() && this.f21531h.m21929a(zzat.f21153Ra) && !m22385e()) {
            return 8;
        }
        Boolean x = m22379o().m22472x();
        if (x != null) {
            return x.booleanValue() ? 0 : 3;
        }
        Boolean f = this.f21531h.m21915f("firebase_analytics_collection_enabled");
        if (f != null) {
            return f.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f21519C;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        if (GoogleServices.m24948b()) {
            return 6;
        }
        return (!this.f21531h.m21929a(zzat.f21158U) || this.f21518B == null || this.f21518B.booleanValue()) ? 0 : 7;
    }

    @WorkerThread
    /* renamed from: e */
    public final boolean m22385e() {
        mo22087g().mo22342c();
        return this.f21521E;
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: f */
    public final Context mo22088f() {
        return this.f21525b;
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: g */
    public final zzfu mo22087g() {
        m22389b(this.f21534k);
        return this.f21534k;
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: h */
    public final zzex mo22086h() {
        m22389b(this.f21533j);
        return this.f21533j;
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: i */
    public final zzx mo22085i() {
        return this.f21530g;
    }

    /* renamed from: j */
    public final void m22384j() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* renamed from: k */
    public final void m22383k() {
        this.f21523G.incrementAndGet();
    }

    @WorkerThread
    /* renamed from: l */
    public final boolean m22382l() {
        if (this.f21548y) {
            mo22087g().mo22342c();
            Boolean bool = this.f21549z;
            if (bool == null || this.f21517A == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.f21538o.mo24757a() - this.f21517A) > 1000)) {
                this.f21517A = this.f21538o.mo24757a();
                boolean z = true;
                this.f21549z = Boolean.valueOf(m22373u().m21974c("android.permission.INTERNET") && m22373u().m21974c("android.permission.ACCESS_NETWORK_STATE") && (Wrappers.m24714a(this.f21525b).m24721a() || this.f21531h.m21900v() || (zzft.m22451a(this.f21525b) && zzkx.m22026a(this.f21525b, false))));
                if (this.f21549z.booleanValue()) {
                    if (!m22373u().m21995a(m22403F().m22621B(), m22403F().m22620C(), m22403F().m22619D()) && TextUtils.isEmpty(m22403F().m22620C())) {
                        z = false;
                    }
                    this.f21549z = Boolean.valueOf(z);
                }
            }
            return this.f21549z.booleanValue();
        }
        throw new IllegalStateException("AppMeasurement is not initialized");
    }

    @WorkerThread
    /* renamed from: m */
    public final void m22381m() {
        mo22087g().mo22342c();
        m22389b(m22380n());
        String A = m22403F().m22622A();
        Pair<String, Boolean> a = m22379o().m22483a(A);
        if (!this.f21531h.m21906p().booleanValue() || ((Boolean) a.second).booleanValue() || TextUtils.isEmpty((CharSequence) a.first)) {
            mo22086h().m22569z().m22567a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
        } else if (!m22380n().m22268s()) {
            mo22086h().m22573v().m22567a("Network is not available for Deferred Deep Link request. Skipping");
        } else {
            zzkx u = m22373u();
            m22403F();
            URL a2 = u.m22028a(31049L, A, (String) a.first, m22379o().f21453z.m22460a() - 1);
            zzih n = m22380n();
            zzig zzgaVar = new zzig(this) { // from class: com.google.android.gms.measurement.internal.zzga

                /* renamed from: a */
                public final zzgb f21515a;

                {
                    this.f21515a = this;
                }

                @Override // com.google.android.gms.measurement.internal.zzig
                /* renamed from: a */
                public final void mo22272a(String str, int i, Throwable th, byte[] bArr, Map map) {
                    this.f21515a.m22393a(str, i, th, bArr, map);
                }
            };
            n.mo22342c();
            n.m22336n();
            Preconditions.m24858a(a2);
            Preconditions.m24858a(zzgaVar);
            n.mo22087g().m22438c(new zzij(n, A, a2, null, null, zzgaVar));
        }
    }

    /* renamed from: n */
    public final zzih m22380n() {
        m22389b(this.f21542s);
        return this.f21542s;
    }

    /* renamed from: o */
    public final zzfj m22379o() {
        m22396a((zzgu) this.f21532i);
        return this.f21532i;
    }

    /* renamed from: p */
    public final zzex m22378p() {
        zzex zzexVar = this.f21533j;
        if (zzexVar == null || !zzexVar.m22333r()) {
            return null;
        }
        return this.f21533j;
    }

    /* renamed from: q */
    public final zzkb m22377q() {
        m22390b(this.f21535l);
        return this.f21535l;
    }

    /* renamed from: r */
    public final zzfo m22376r() {
        return this.f21547x;
    }

    /* renamed from: s */
    public final zzfu m22375s() {
        return this.f21534k;
    }

    /* renamed from: t */
    public final zzhe m22374t() {
        m22390b(this.f21540q);
        return this.f21540q;
    }

    /* renamed from: u */
    public final zzkx m22373u() {
        m22396a((zzgu) this.f21536m);
        return this.f21536m;
    }

    /* renamed from: v */
    public final zzev m22372v() {
        m22396a((zzgu) this.f21537n);
        return this.f21537n;
    }

    /* renamed from: w */
    public final zzet m22371w() {
        m22390b(this.f21543t);
        return this.f21543t;
    }

    /* renamed from: x */
    public final boolean m22370x() {
        return TextUtils.isEmpty(this.f21526c);
    }

    /* renamed from: y */
    public final String m22369y() {
        return this.f21526c;
    }

    /* renamed from: z */
    public final String m22368z() {
        return this.f21527d;
    }

    /* renamed from: b */
    public static void m22389b(zzgx zzgxVar) {
        if (zzgxVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!zzgxVar.m22333r()) {
            String valueOf = String.valueOf(zzgxVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: b */
    public static void m22390b(zzg zzgVar) {
        if (zzgVar == null) {
            throw new IllegalStateException("Component not created");
        } else if (!zzgVar.m22413u()) {
            String valueOf = String.valueOf(zzgVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22388b(boolean z) {
        mo22087g().mo22342c();
        this.f21521E = z;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22399a(zzae zzaeVar) {
        mo22087g().mo22342c();
        if (zzmb.m23010a() && this.f21531h.m21929a(zzat.f21153Ra)) {
            zzad zzadVar = m22379o().m22470z();
            if (!(zzaeVar == null || zzaeVar.f20176g == null || !m22379o().m22487a(30))) {
                zzadVar = zzad.m22766b(zzaeVar.f20176g);
                if (!zzadVar.equals(zzad.f21072a)) {
                    m22374t().m22309a(zzadVar, 30, this.f21524H);
                    m22374t().m22310a(zzadVar);
                }
            }
            m22374t().m22310a(zzadVar);
        }
        if (m22379o().f21433f.m22460a() == 0) {
            m22379o().f21433f.m22459a(this.f21538o.mo24756b());
        }
        if (Long.valueOf(m22379o().f21438k.m22460a()).longValue() == 0) {
            mo22086h().m22590A().m22566a("Persisting first open", Long.valueOf(this.f21524H));
            m22379o().f21438k.m22459a(this.f21524H);
        }
        if (this.f21531h.m21929a(zzat.f21145Na)) {
            m22374t().f21631n.m21950b();
        }
        if (m22382l()) {
            if (!TextUtils.isEmpty(m22403F().m22621B()) || !TextUtils.isEmpty(m22403F().m22620C())) {
                m22373u();
                if (zzkx.m21992a(m22403F().m22621B(), m22379o().m22476t(), m22403F().m22620C(), m22379o().m22475u())) {
                    mo22086h().m22570y().m22567a("Rechecking which service to use due to a GMP App Id change");
                    m22379o().m22473w();
                    m22371w().m22613A();
                    this.f21544u.m22233G();
                    this.f21544u.m22235E();
                    m22379o().f21438k.m22459a(this.f21524H);
                    m22379o().f21440m.m22454a(null);
                }
                m22379o().m22480b(m22403F().m22621B());
                m22379o().m22478c(m22403F().m22620C());
            }
            if (zzmb.m23010a() && this.f21531h.m21929a(zzat.f21153Ra) && !m22379o().m22470z().m22759e()) {
                m22379o().f21440m.m22454a(null);
            }
            m22374t().m22299a(m22379o().f21440m.m22455a());
            if (zzmn.m22982a() && this.f21531h.m21929a(zzat.f21204sa) && !m22373u().m21958w() && !TextUtils.isEmpty(m22379o().f21427A.m22455a())) {
                mo22086h().m22573v().m22567a("Remote config removed with active feature rollouts");
                m22379o().f21427A.m22454a(null);
            }
            if (!TextUtils.isEmpty(m22403F().m22621B()) || !TextUtils.isEmpty(m22403F().m22620C())) {
                boolean c = m22387c();
                if (!m22379o().m22488B() && !this.f21531h.m21907o()) {
                    m22379o().m22479b(!c);
                }
                if (c) {
                    m22374t().m22318H();
                }
                m22377q().f21878d.m22153a();
                m22405D().m22210a(new AtomicReference<>());
                if (zznr.m22941a() && this.f21531h.m21929a(zzat.f21137Ja)) {
                    m22405D().m22225a(m22379o().f21430D.m22469a());
                }
            }
        } else if (m22387c()) {
            if (!m22373u().m21974c("android.permission.INTERNET")) {
                mo22086h().m22576s().m22567a("App is missing INTERNET permission");
            }
            if (!m22373u().m21974c("android.permission.ACCESS_NETWORK_STATE")) {
                mo22086h().m22576s().m22567a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!Wrappers.m24714a(this.f21525b).m24721a() && !this.f21531h.m21900v()) {
                if (!zzft.m22451a(this.f21525b)) {
                    mo22086h().m22576s().m22567a("AppMeasurementReceiver not registered/enabled");
                }
                if (!zzkx.m22026a(this.f21525b, false)) {
                    mo22086h().m22576s().m22567a("AppMeasurementService not registered/enabled");
                }
            }
            mo22086h().m22576s().m22567a("Uploading is not possible. App measurement disabled");
        }
        m22379o().f21448u.m22465a(this.f21531h.m21929a(zzat.f21168aa));
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: a */
    public final Clock mo22132a() {
        return this.f21538o;
    }

    /* renamed from: a */
    public static zzgb m22400a(Context context, zzae zzaeVar, Long l) {
        Bundle bundle;
        if (zzaeVar != null && (zzaeVar.f20174e == null || zzaeVar.f20175f == null)) {
            zzaeVar = new zzae(zzaeVar.f20170a, zzaeVar.f20171b, zzaeVar.f20172c, zzaeVar.f20173d, null, null, zzaeVar.f20176g);
        }
        Preconditions.m24858a(context);
        Preconditions.m24858a(context.getApplicationContext());
        if (f21516a == null) {
            synchronized (zzgb.class) {
                if (f21516a == null) {
                    f21516a = new zzgb(new zzhf(context, zzaeVar, l));
                }
            }
        } else if (!(zzaeVar == null || (bundle = zzaeVar.f20176g) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            f21516a.m22392a(zzaeVar.f20176g.getBoolean("dataCollectionDefaultEnabled"));
        }
        return f21516a;
    }

    /* renamed from: a */
    public static void m22396a(zzgu zzguVar) {
        if (zzguVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22392a(boolean z) {
        this.f21518B = Boolean.valueOf(z);
    }

    /* renamed from: a */
    public final void m22395a(zzgx zzgxVar) {
        this.f21522F++;
    }

    /* renamed from: a */
    public final void m22398a(zzg zzgVar) {
        this.f21522F++;
    }

    /* renamed from: a */
    public final /* synthetic */ void m22393a(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        boolean z = true;
        if (!((i == 200 || i == 204 || i == 304) && th == null)) {
            mo22086h().m22573v().m22565a("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        m22379o().f21452y.m22465a(true);
        if (bArr.length == 0) {
            mo22086h().m22569z().m22567a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String optString = jSONObject.optString("deeplink", "");
            String optString2 = jSONObject.optString("gclid", "");
            double optDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(optString)) {
                mo22086h().m22569z().m22567a("Deferred Deep Link is empty.");
                return;
            }
            zzkx u = m22373u();
            if (TextUtils.isEmpty(optString) || (queryIntentActivities = u.mo22088f().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                z = false;
            }
            if (!z) {
                mo22086h().m22573v().m22565a("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", optString2);
            bundle.putString("_cis", "ddp");
            this.f21540q.m22294a("auto", "_cmp", bundle);
            zzkx u2 = m22373u();
            if (!TextUtils.isEmpty(optString) && u2.m22004a(optString, optDouble)) {
                u2.mo22088f().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
            }
        } catch (JSONException e) {
            mo22086h().m22576s().m22566a("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
