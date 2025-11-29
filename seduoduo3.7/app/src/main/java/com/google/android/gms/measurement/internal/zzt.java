package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzcd;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzt {

    /* renamed from: a */
    public zzcd.zzc f22009a;

    /* renamed from: b */
    public Long f22010b;

    /* renamed from: c */
    public long f22011c;

    /* renamed from: d */
    public final /* synthetic */ zzo f22012d;

    public zzt(zzo zzoVar) {
        this.f22012d = zzoVar;
    }

    /* renamed from: a */
    public final zzcd.zzc m21943a(String str, zzcd.zzc zzcVar) {
        Object obj;
        String p = zzcVar.m24389p();
        List<zzcd.zze> b = zzcVar.m24395b();
        Long l = (Long) this.f22012d.m22141m().m22037b(zzcVar, "_eid");
        boolean z = l != null;
        if (z && p.equals("_ep")) {
            p = (String) this.f22012d.m22141m().m22037b(zzcVar, "_en");
            if (TextUtils.isEmpty(p)) {
                this.f22012d.mo22086h().m22575t().m22566a("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.f22009a == null || this.f22010b == null || l.longValue() != this.f22010b.longValue()) {
                Pair<zzcd.zzc, Long> a = this.f22012d.m22138p().m22808a(str, l);
                if (a == null || (obj = a.first) == null) {
                    this.f22012d.mo22086h().m22575t().m22565a("Extra parameter without existing main event. eventName, eventId", p, l);
                    return null;
                }
                this.f22009a = (zzcd.zzc) obj;
                this.f22011c = ((Long) a.second).longValue();
                this.f22010b = (Long) this.f22012d.m22141m().m22037b(this.f22009a, "_eid");
            }
            this.f22011c--;
            if (this.f22011c <= 0) {
                zzac p2 = this.f22012d.m22138p();
                p2.mo22342c();
                p2.mo22086h().m22590A().m22566a("Clearing complex main event info. appId", str);
                try {
                    p2.m22779w().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e) {
                    p2.mo22086h().m22576s().m22566a("Error clearing complex main event", e);
                }
            } else {
                this.f22012d.m22138p().m22807a(str, l, this.f22011c, this.f22009a);
            }
            ArrayList arrayList = new ArrayList();
            for (zzcd.zze zzeVar : this.f22009a.m24395b()) {
                this.f22012d.m22141m();
                if (zzkt.m22059a(zzcVar, zzeVar.m24332o()) == null) {
                    arrayList.add(zzeVar);
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList.addAll(b);
                b = arrayList;
            } else {
                this.f22012d.mo22086h().m22575t().m22566a("No unique parameters in main event. eventName", p);
            }
        } else if (z) {
            this.f22010b = l;
            this.f22009a = zzcVar;
            r2 = 0L;
            long b2 = this.f22012d.m22141m().m22037b(zzcVar, "_epc");
            if (b2 == null) {
            }
            this.f22011c = ((Long) b2).longValue();
            if (this.f22011c <= 0) {
                this.f22012d.mo22086h().m22575t().m22566a("Complex event with zero extra param count. eventName", p);
            } else {
                this.f22012d.m22138p().m22807a(str, l, this.f22011c, zzcVar);
            }
        }
        return (zzcd.zzc) zzcVar.m23572k().mo23810a(p).m24368m().m24373a(b).mo23467z();
    }

    public /* synthetic */ zzt(zzo zzoVar, zzr zzrVar) {
        this(zzoVar);
    }
}
