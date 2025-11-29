package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzhv;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zznr;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzil extends zzkm {
    public zzil(zzkp zzkpVar) {
        super(zzkpVar);
    }

    @WorkerThread
    /* renamed from: a */
    public final byte[] m22263a(@NonNull zzar zzarVar, @Size(min = 1) String str) {
        zzky zzkyVar;
        Bundle bundle;
        zzcd.zzf.zza zzaVar;
        zzcd.zzg.zza zzaVar2;
        zzf zzfVar;
        byte[] bArr;
        Bundle bundle2;
        zzan zzanVar;
        long j;
        mo22342c();
        this.f21601a.m22384j();
        Preconditions.m24858a(zzarVar);
        Preconditions.m24851b(str);
        if (!m22337l().m21916e(str, zzat.f21165Y)) {
            mo22086h().m22569z().m22566a("Generating ScionPayload disabled. packageName", str);
            return new byte[0];
        } else if ("_iap".equals(zzarVar.f21113a) || "_iapx".equals(zzarVar.f21113a)) {
            zzcd.zzf.zza o = zzcd.zzf.m24307o();
            m22138p().m22834I();
            try {
                zzf b = m22138p().m22799b(str);
                if (b == null) {
                    mo22086h().m22569z().m22566a("Log and bundle not available. package_name", str);
                    return new byte[0];
                } else if (!b.m22563A()) {
                    mo22086h().m22569z().m22566a("Log and bundle disabled. package_name", str);
                    return new byte[0];
                } else {
                    zzcd.zzg.zza a = zzcd.zzg.m24271Y().m24120a(1).mo23810a("android");
                    if (!TextUtils.isEmpty(b.m22518l())) {
                        a.m24091f(b.m22518l());
                    }
                    if (!TextUtils.isEmpty(b.m22502w())) {
                        a.m24094e(b.m22502w());
                    }
                    if (!TextUtils.isEmpty(b.m22504u())) {
                        a.m24088g(b.m22504u());
                    }
                    if (b.m22503v() != -2147483648L) {
                        a.m24087h((int) b.m22503v());
                    }
                    a.m24092f(b.m22501x()).m24079k(b.m22499z());
                    if (!zznq.m22943a() || !m22337l().m21916e(b.m22518l(), zzat.f21190la)) {
                        if (!TextUtils.isEmpty(b.m22514n())) {
                            a.m24078k(b.m22514n());
                        } else if (!TextUtils.isEmpty(b.m22512o())) {
                            a.m24069o(b.m22512o());
                        }
                    } else if (!TextUtils.isEmpty(b.m22514n())) {
                        a.m24078k(b.m22514n());
                    } else if (!TextUtils.isEmpty(b.m22510p())) {
                        a.m24067p(b.m22510p());
                    } else if (!TextUtils.isEmpty(b.m22512o())) {
                        a.m24069o(b.m22512o());
                    }
                    zzad a2 = this.f21903b.m22111a(str);
                    a.m24086h(b.m22500y());
                    if (this.f21601a.m22387c() && m22337l().m21913h(a.m24062t())) {
                        if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21155Sa)) {
                            a.m24062t();
                            if (!TextUtils.isEmpty(null)) {
                                a.m24071n(null);
                            }
                        } else if (a2.m22762c() && !TextUtils.isEmpty(null)) {
                            a.m24071n(null);
                        }
                    }
                    if (zzmb.m23010a() && m22337l().m21929a(zzat.f21155Sa)) {
                        a.m24065q(a2.m22775a());
                    }
                    if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21155Sa) || a2.m22762c()) {
                        Pair<String, Boolean> a3 = m22140n().m22181a(b.m22518l(), a2);
                        if (b.m22531g() && a3 != null && !TextUtils.isEmpty((CharSequence) a3.first)) {
                            m22262a((String) a3.first, Long.toString(zzarVar.f21116d));
                            throw null;
                        }
                    }
                    m22341d().m22336n();
                    zzcd.zzg.zza c = a.m24101c(Build.MODEL);
                    m22341d().m22336n();
                    c.m24106b(Build.VERSION.RELEASE).m24093f((int) m22341d().m22747s()).m24097d(m22341d().m22746t());
                    if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21155Sa) || a2.m22759e()) {
                        m22262a(b.m22516m(), Long.toString(zzarVar.f21116d));
                        throw null;
                    }
                    if (!TextUtils.isEmpty(b.m22507r())) {
                        a.m24075l(b.m22507r());
                    }
                    String l = b.m22518l();
                    List<zzky> a4 = m22138p().m22813a(l);
                    Iterator<zzky> it = a4.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zzkyVar = null;
                            break;
                        }
                        zzkyVar = it.next();
                        if ("_lte".equals(zzkyVar.f21959c)) {
                            break;
                        }
                    }
                    if (zzkyVar == null || zzkyVar.f21961e == null) {
                        zzky zzkyVar2 = new zzky(l, "auto", "_lte", mo22132a().mo24756b(), 0L);
                        a4.add(zzkyVar2);
                        m22138p().m22815a(zzkyVar2);
                    }
                    zzkt m = m22141m();
                    m.mo22086h().m22590A().m22567a("Checking account type status for ad personalization signals");
                    if (m.m22341d().m22743w()) {
                        String l2 = b.m22518l();
                        if (b.m22531g() && m.m22137q().m22421e(l2)) {
                            m.mo22086h().m22569z().m22567a("Turning off ad personalization due to account type");
                            Iterator<zzky> it2 = a4.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                } else if ("_npa".equals(it2.next().f21959c)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            a4.add(new zzky(l2, "auto", "_npa", m.mo22132a().mo24756b(), 1L));
                        }
                    }
                    zzcd.zzk[] zzkVarArr = new zzcd.zzk[a4.size()];
                    for (int i = 0; i < a4.size(); i++) {
                        zzcd.zzk.zza a5 = zzcd.zzk.m23973w().mo23810a(a4.get(i).f21959c).m23969a(a4.get(i).f21960d);
                        m22141m().m22055a(a5, a4.get(i).f21961e);
                        zzkVarArr[i] = (zzcd.zzk) ((zzhv) a5.mo23467z());
                    }
                    a.m24107b(Arrays.asList(zzkVarArr));
                    if (!zznr.m22941a() || !m22337l().m21929a(zzat.f21139Ka) || !m22337l().m21929a(zzat.f21141La)) {
                        bundle = zzarVar.f21114b.m22736l();
                    } else {
                        zzfb a6 = zzfb.m22493a(zzarVar);
                        m22339j().m22019a(a6.f21408d, m22138p().m22782i(str));
                        m22339j().m22008a(a6, m22337l().m21927a(str));
                        bundle = a6.f21408d;
                    }
                    Bundle bundle3 = bundle;
                    bundle3.putLong("_c", 1L);
                    mo22086h().m22569z().m22567a("Marking in-app purchase as real-time");
                    bundle3.putLong("_r", 1L);
                    bundle3.putString("_o", zzarVar.f21115c);
                    if (m22339j().m21970e(a.m24062t())) {
                        m22339j().m22018a(bundle3, "_dbg", (Object) 1L);
                        m22339j().m22018a(bundle3, "_r", (Object) 1L);
                    }
                    zzan a7 = m22138p().m22806a(str, zzarVar.f21113a);
                    if (a7 == null) {
                        zzfVar = b;
                        zzaVar2 = a;
                        zzaVar = o;
                        bundle2 = bundle3;
                        bArr = null;
                        zzanVar = new zzan(str, zzarVar.f21113a, 0L, 0L, zzarVar.f21116d, 0L, null, null, null, null);
                        j = 0;
                    } else {
                        zzfVar = b;
                        zzaVar2 = a;
                        zzaVar = o;
                        bundle2 = bundle3;
                        bArr = null;
                        j = a7.f21105f;
                        zzanVar = a7.m22735a(zzarVar.f21116d);
                    }
                    m22138p().m22817a(zzanVar);
                    zzak zzakVar = new zzak(this.f21601a, zzarVar.f21115c, str, zzarVar.f21113a, zzarVar.f21116d, j, bundle2);
                    zzcd.zzc.zza b2 = zzcd.zzc.m24382w().m24376a(zzakVar.f21090d).mo23810a(zzakVar.f21088b).m24370b(zzakVar.f21091e);
                    Iterator<String> it3 = zzakVar.f21092f.iterator();
                    while (it3.hasNext()) {
                        String next = it3.next();
                        zzcd.zze.zza a8 = zzcd.zze.m24356A().mo23810a(next);
                        m22141m().m22058a(a8, zzakVar.f21092f.m22741a(next));
                        b2.m24375a(a8);
                    }
                    zzcd.zzg.zza zzaVar3 = zzaVar2;
                    zzaVar3.m24116a(b2).m24115a(zzcd.zzh.m24054b().m24050a(zzcd.zzd.m24359b().m24357a(zzanVar.f21102c).mo23810a(zzarVar.f21113a)));
                    zzaVar3.m24102c(m22139o().m21954a(zzfVar.m22518l(), Collections.emptyList(), zzaVar3.m24072n(), Long.valueOf(b2.m24365p()), Long.valueOf(b2.m24365p())));
                    if (b2.m24366o()) {
                        zzaVar3.m24108b(b2.m24365p()).m24103c(b2.m24365p());
                    }
                    long t = zzfVar.m22505t();
                    int i2 = (t > 0L ? 1 : (t == 0L ? 0 : -1));
                    if (i2 != 0) {
                        zzaVar3.m24095e(t);
                    }
                    long s = zzfVar.m22506s();
                    if (s != 0) {
                        zzaVar3.m24099d(s);
                    } else if (i2 != 0) {
                        zzaVar3.m24099d(t);
                    }
                    zzfVar.m22559E();
                    zzaVar3.m24090g((int) zzfVar.m22562B()).m24089g(31049L).m24117a(mo22132a().mo24756b()).m24105b(Boolean.TRUE.booleanValue());
                    zzcd.zzf.zza zzaVar4 = zzaVar;
                    zzaVar4.m24304a(zzaVar3);
                    zzf zzfVar2 = zzfVar;
                    zzfVar2.m22553a(zzaVar3.m24068p());
                    zzfVar2.m22547b(zzaVar3.m24066q());
                    m22138p().m22816a(zzfVar2);
                    m22138p().m22780v();
                    try {
                        return m22141m().m22035c(((zzcd.zzf) ((zzhv) zzaVar4.mo23467z())).m23811h());
                    } catch (IOException e) {
                        mo22086h().m22576s().m22565a("Data loss. Failed to bundle and serialize. appId", zzex.m22581a(str), e);
                        return bArr;
                    }
                }
            } catch (SecurityException e2) {
                mo22086h().m22569z().m22566a("app instance id encryption failed", e2.getMessage());
                return new byte[0];
            } catch (SecurityException e3) {
                mo22086h().m22569z().m22566a("Resettable device id encryption failed", e3.getMessage());
                return new byte[0];
            } finally {
                m22138p().m22833J();
            }
        } else {
            mo22086h().m22569z().m22565a("Generating a payload for this event is not available. package_name, event_name", str, zzarVar.f21113a);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    /* renamed from: a */
    public static String m22262a(String str, String str2) {
        throw new SecurityException("This implementation should not be used.");
    }
}
