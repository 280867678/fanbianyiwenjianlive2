package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzca;
import com.google.android.gms.internal.measurement.zzhv;
import com.google.android.gms.internal.measurement.zzig;
import com.google.android.gms.internal.measurement.zzlj;
import com.google.android.gms.internal.measurement.zzmh;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfv extends zzkm implements zzaa {
    @VisibleForTesting

    /* renamed from: d */
    public static int f21496d = 65535;
    @VisibleForTesting

    /* renamed from: e */
    public static int f21497e = 2;

    /* renamed from: f */
    public final Map<String, Map<String, String>> f21498f = new ArrayMap();

    /* renamed from: g */
    public final Map<String, Map<String, Boolean>> f21499g = new ArrayMap();

    /* renamed from: h */
    public final Map<String, Map<String, Boolean>> f21500h = new ArrayMap();

    /* renamed from: i */
    public final Map<String, zzca.zzb> f21501i = new ArrayMap();

    /* renamed from: k */
    public final Map<String, String> f21503k = new ArrayMap();

    /* renamed from: j */
    public final Map<String, Map<String, Integer>> f21502j = new ArrayMap();

    public zzfv(zzkp zzkpVar) {
        super(zzkpVar);
    }

    @WorkerThread
    /* renamed from: a */
    public final zzca.zzb m22432a(String str) {
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        m22417i(str);
        return this.f21501i.get(str);
    }

    @WorkerThread
    /* renamed from: b */
    public final String m22427b(String str) {
        mo22342c();
        return this.f21503k.get(str);
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22425c(String str) {
        mo22342c();
        this.f21503k.put(str, null);
    }

    @WorkerThread
    /* renamed from: d */
    public final void m22423d(String str) {
        mo22342c();
        this.f21501i.remove(str);
    }

    @WorkerThread
    /* renamed from: e */
    public final boolean m22421e(String str) {
        mo22342c();
        zzca.zzb a = m22432a(str);
        if (a == null) {
            return false;
        }
        return a.m24454u();
    }

    @WorkerThread
    /* renamed from: f */
    public final long m22420f(String str) {
        String a = mo22430a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(a)) {
            return 0L;
        }
        try {
            return Long.parseLong(a);
        } catch (NumberFormatException e) {
            mo22086h().m22573v().m22565a("Unable to parse timezone offset. appId", zzex.m22581a(str), e);
            return 0L;
        }
    }

    /* renamed from: g */
    public final boolean m22419g(String str) {
        return "1".equals(mo22430a(str, "measurement.upload.blacklist_internal"));
    }

    /* renamed from: h */
    public final boolean m22418h(String str) {
        return "1".equals(mo22430a(str, "measurement.upload.blacklist_public"));
    }

    @WorkerThread
    /* renamed from: i */
    public final void m22417i(String str) {
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        if (this.f21501i.get(str) == null) {
            byte[] d = m22138p().m22792d(str);
            if (d == null) {
                this.f21498f.put(str, null);
                this.f21499g.put(str, null);
                this.f21500h.put(str, null);
                this.f21501i.put(str, null);
                this.f21503k.put(str, null);
                this.f21502j.put(str, null);
                return;
            }
            zzca.zzb.zza k = m22429a(str, d).m23572k();
            m22431a(str, k);
            this.f21498f.put(str, m22433a((zzca.zzb) k.mo23467z()));
            this.f21501i.put(str, (zzca.zzb) k.mo23467z());
            this.f21503k.put(str, null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    @WorkerThread
    /* renamed from: b */
    public final boolean m22426b(String str, String str2) {
        Boolean bool;
        mo22342c();
        m22417i(str);
        if (m22419g(str) && zzkx.m21971d(str2)) {
            return true;
        }
        if (m22418h(str) && zzkx.m22005a(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f21499g.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    /* renamed from: c */
    public final boolean m22424c(String str, String str2) {
        Boolean bool;
        mo22342c();
        m22417i(str);
        if ("ecommerce_purchase".equals(str2)) {
            return true;
        }
        if (zzmh.m22998a() && m22337l().m21929a(zzat.f21127Ea) && ("purchase".equals(str2) || "refund".equals(str2))) {
            return true;
        }
        Map<String, Boolean> map = this.f21500h.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    /* renamed from: d */
    public final int m22422d(String str, String str2) {
        Integer num;
        mo22342c();
        m22417i(str);
        Map<String, Integer> map = this.f21502j.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    @WorkerThread
    /* renamed from: a */
    public final String mo22430a(String str, String str2) {
        mo22342c();
        m22417i(str);
        Map<String, String> map = this.f21498f.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    /* renamed from: a */
    public static Map<String, String> m22433a(zzca.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzbVar != null) {
            for (zzca.zzc zzcVar : zzbVar.m24457r()) {
                arrayMap.put(zzcVar.m24444b(), zzcVar.m24443o());
            }
        }
        return arrayMap;
    }

    /* renamed from: a */
    public final void m22431a(String str, zzca.zzb.zza zzaVar) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        if (zzaVar != null) {
            for (int i = 0; i < zzaVar.m24447b(); i++) {
                zzca.zza.C5459zza k = zzaVar.m24449a(i).m23572k();
                if (TextUtils.isEmpty(k.m24470b())) {
                    mo22086h().m22573v().m22567a("EventConfig contained null event name");
                } else {
                    String b = k.m24470b();
                    String b2 = zzgy.m22331b(k.m24470b());
                    if (!TextUtils.isEmpty(b2)) {
                        k = k.mo23810a(b2);
                        zzaVar.m24448a(i, k);
                    }
                    if (!zzlj.m23137a() || !m22337l().m21929a(zzat.f21163Wa)) {
                        arrayMap.put(k.m24470b(), Boolean.valueOf(k.m24469l()));
                    } else {
                        arrayMap.put(b, Boolean.valueOf(k.m24469l()));
                    }
                    arrayMap2.put(k.m24470b(), Boolean.valueOf(k.m24468m()));
                    if (k.m24467n()) {
                        if (k.m24466o() < f21497e || k.m24466o() > f21496d) {
                            mo22086h().m22573v().m22565a("Invalid sampling rate. Event name, sample rate", k.m24470b(), Integer.valueOf(k.m24466o()));
                        } else {
                            arrayMap3.put(k.m24470b(), Integer.valueOf(k.m24466o()));
                        }
                    }
                }
            }
        }
        this.f21499g.put(str, arrayMap);
        this.f21500h.put(str, arrayMap2);
        this.f21502j.put(str, arrayMap3);
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22428a(String str, byte[] bArr, String str2) {
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        zzca.zzb.zza k = m22429a(str, bArr).m23572k();
        if (k == null) {
            return false;
        }
        m22431a(str, k);
        this.f21501i.put(str, (zzca.zzb) k.mo23467z());
        this.f21503k.put(str, str2);
        this.f21498f.put(str, m22433a((zzca.zzb) k.mo23467z()));
        m22138p().m22804a(str, new ArrayList(k.m24446l()));
        try {
            k.m24445m();
            bArr = ((zzca.zzb) ((zzhv) k.mo23467z())).m23811h();
        } catch (RuntimeException e) {
            mo22086h().m22573v().m22565a("Unable to serialize reduced-size config. Storing full config instead. appId", zzex.m22581a(str), e);
        }
        zzac p = m22138p();
        Preconditions.m24851b(str);
        p.mo22342c();
        p.m22143s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        try {
            if (p.m22779w().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                p.mo22086h().m22576s().m22566a("Failed to update remote config (got 0). appId", zzex.m22581a(str));
            }
        } catch (SQLiteException e2) {
            p.mo22086h().m22576s().m22565a("Error storing remote config. appId", zzex.m22581a(str), e2);
        }
        this.f21501i.put(str, (zzca.zzb) k.mo23467z());
        return true;
    }

    @WorkerThread
    /* renamed from: a */
    public final zzca.zzb m22429a(String str, byte[] bArr) {
        if (bArr == null) {
            return zzca.zzb.m24452w();
        }
        try {
            zzca.zzb zzbVar = (zzca.zzb) ((zzhv) ((zzca.zzb.zza) zzkt.m22054a(zzca.zzb.m24453v(), bArr)).mo23467z());
            zzez A = mo22086h().m22590A();
            String str2 = null;
            Long valueOf = zzbVar.m24462b() ? Long.valueOf(zzbVar.m24460o()) : null;
            if (zzbVar.m24459p()) {
                str2 = zzbVar.m24458q();
            }
            A.m22565a("Parsed config. version, gmp_app_id", valueOf, str2);
            return zzbVar;
        } catch (zzig e) {
            mo22086h().m22573v().m22565a("Unable to merge remote config. appId", zzex.m22581a(str), e);
            return zzca.zzb.m24452w();
        } catch (RuntimeException e2) {
            mo22086h().m22573v().m22565a("Unable to merge remote config. appId", zzex.m22581a(str), e2);
            return zzca.zzb.m24452w();
        }
    }
}
