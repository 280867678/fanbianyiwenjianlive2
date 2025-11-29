package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.C3446ap;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ev */
/* loaded from: classes.dex */
public final class C3978ev extends AbstractC4099jh implements AbstractC4128ki {
    @VisibleForTesting

    /* renamed from: b */
    private static int f22914b = 65535;
    @VisibleForTesting

    /* renamed from: c */
    private static int f22915c = 2;

    /* renamed from: d */
    private final Map<String, Map<String, String>> f22916d = new ArrayMap();

    /* renamed from: e */
    private final Map<String, Map<String, Boolean>> f22917e = new ArrayMap();

    /* renamed from: f */
    private final Map<String, Map<String, Boolean>> f22918f = new ArrayMap();

    /* renamed from: g */
    private final Map<String, C3446ap.C3449b> f22919g = new ArrayMap();

    /* renamed from: i */
    private final Map<String, String> f22921i = new ArrayMap();

    /* renamed from: h */
    private final Map<String, Map<String, Integer>> f22920h = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3978ev(C4103jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4099jh
    /* renamed from: a */
    protected final boolean mo18446a() {
        return false;
    }

    @WorkerThread
    /* renamed from: i */
    private final void m18952i(String str) {
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        if (this.f22919g.get(str) == null) {
            byte[] d = mo18512x_().m19100d(str);
            if (d == null) {
                this.f22916d.put(str, null);
                this.f22917e.put(str, null);
                this.f22918f.put(str, null);
                this.f22919g.put(str, null);
                this.f22921i.put(str, null);
                this.f22920h.put(str, null);
                return;
            }
            C3446ap.C3449b.C3450a al = m18964a(str, d).m20573al();
            m18965a(str, al);
            this.f22916d.put(str, m18967a((C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t())));
            this.f22919g.put(str, (C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t()));
            this.f22921i.put(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final C3446ap.C3449b m18966a(String str) {
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        m18952i(str);
        return this.f22919g.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: b */
    public final String m18962b(String str) {
        mo18251j();
        return this.f22921i.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: c */
    public final void m18960c(String str) {
        mo18251j();
        this.f22921i.put(str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m18958d(String str) {
        mo18251j();
        this.f22919g.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final boolean m18956e(String str) {
        mo18251j();
        C3446ap.C3449b a = m18966a(str);
        if (a == null) {
            return false;
        }
        return a.m20780h();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4128ki
    @WorkerThread
    /* renamed from: a */
    public final String mo18384a(String str, String str2) {
        mo18251j();
        m18952i(str);
        Map<String, String> map = this.f22916d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    /* renamed from: a */
    private static Map<String, String> m18967a(C3446ap.C3449b bVar) {
        ArrayMap aVar = new ArrayMap();
        if (bVar != null) {
            for (C3446ap.C3451c cVar : bVar.m20783e()) {
                aVar.put(cVar.m20770a(), cVar.m20769b());
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private final void m18965a(String str, C3446ap.C3449b.C3450a aVar) {
        ArrayMap aVar2 = new ArrayMap();
        ArrayMap aVar3 = new ArrayMap();
        ArrayMap aVar4 = new ArrayMap();
        if (aVar != null) {
            for (int i = 0; i < aVar.m20775a(); i++) {
                C3446ap.C3447a.C3448a al = aVar.m20774a(i).m20573al();
                if (TextUtils.isEmpty(al.m20797a())) {
                    mo18276C_().m19021e().m19014a("EventConfig contained null event name");
                } else {
                    String b = C4012gb.m18791b(al.m20797a());
                    if (!TextUtils.isEmpty(b)) {
                        al = al.m20796a(b);
                        aVar.m20773a(i, al);
                    }
                    aVar2.put(al.m20797a(), Boolean.valueOf(al.m20795b()));
                    aVar3.put(al.m20797a(), Boolean.valueOf(al.m20794c()));
                    if (al.m20793d()) {
                        if (al.m20792e() < f22915c || al.m20792e() > f22914b) {
                            mo18276C_().m19021e().m19012a("Invalid sampling rate. Event name, sample rate", al.m20797a(), Integer.valueOf(al.m20792e()));
                        } else {
                            aVar4.put(al.m20797a(), Integer.valueOf(al.m20792e()));
                        }
                    }
                }
            }
        }
        this.f22917e.put(str, aVar2);
        this.f22918f.put(str, aVar3);
        this.f22920h.put(str, aVar4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final boolean m18963a(String str, byte[] bArr, String str2) {
        byte[] bArr2;
        boolean z;
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        C3446ap.C3449b.C3450a al = m18964a(str, bArr).m20573al();
        if (al == null) {
            return false;
        }
        m18965a(str, al);
        this.f22919g.put(str, (C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t()));
        this.f22921i.put(str, str2);
        this.f22916d.put(str, m18967a((C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t())));
        C4116jx d = mo18514d();
        ArrayList arrayList = new ArrayList(al.m20772b());
        C3156aa.m21635a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            zzbj.C3801a.C3802a al2 = arrayList.get(i).m20573al();
            if (al2.m19811b() != 0) {
                zzbj.C3801a.C3802a aVar = al2;
                for (int i2 = 0; i2 < aVar.m19811b(); i2++) {
                    zzbj.C3803b.C3804a al3 = aVar.m19810b(i2).m20573al();
                    zzbj.C3803b.C3804a aVar2 = (zzbj.C3803b.C3804a) ((AbstractC3550ed.AbstractC3552b) al3.clone());
                    String b = C4012gb.m18791b(al3.m19791a());
                    if (b != null) {
                        aVar2.m19788a(b);
                        z = true;
                    } else {
                        z = false;
                    }
                    for (int i3 = 0; i3 < al3.m19787b(); i3++) {
                        zzbj.C3805c a = al3.m19790a(i3);
                        String a2 = C4011ga.m18793a(a.m19778g());
                        if (a2 != null) {
                            aVar2.m19789a(i3, (zzbj.C3805c) ((AbstractC3550ed) a.m20573al().m19775a(a2).mo20484t()));
                            z = true;
                        }
                    }
                    if (z) {
                        aVar = aVar.m19813a(i2, aVar2);
                        arrayList.set(i, (zzbj.C3801a) ((AbstractC3550ed) aVar.mo20484t()));
                    }
                }
                al2 = aVar;
            }
            if (al2.m19815a() != 0) {
                zzbj.C3801a.C3802a aVar3 = al2;
                for (int i4 = 0; i4 < aVar3.m19815a(); i4++) {
                    zzbj.C3807d a3 = aVar3.m19814a(i4);
                    String a4 = C4014gd.m18789a(a3.m19770c());
                    if (a4 != null) {
                        aVar3 = aVar3.m19812a(i4, a3.m20573al().m19762a(a4));
                        arrayList.set(i, (zzbj.C3801a) ((AbstractC3550ed) aVar3.mo20484t()));
                    }
                }
            }
        }
        d.mo18512x_().m19114a(str, arrayList);
        try {
            al.m20771c();
            bArr2 = ((C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t())).m20704ah();
        } catch (RuntimeException e) {
            mo18276C_().m19021e().m19012a("Unable to serialize reduced-size config. Storing full config instead. appId", C3952dw.m19028a(str), e);
            bArr2 = bArr;
        }
        C3929d x_ = mo18512x_();
        C3156aa.m21633a(str);
        x_.mo18251j();
        x_.m18607w();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr2);
        try {
            if (x_.m19098e().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                x_.mo18276C_().m19035I_().m19013a("Failed to update remote config (got 0). appId", C3952dw.m19028a(str));
            }
        } catch (SQLiteException e2) {
            x_.mo18276C_().m19035I_().m19012a("Error storing remote config. appId", C3952dw.m19028a(str), e2);
        }
        this.f22919g.put(str, (C3446ap.C3449b) ((AbstractC3550ed) al.mo20484t()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final boolean m18961b(String str, String str2) {
        Boolean bool;
        mo18251j();
        m18952i(str);
        if (m18954g(str) && C4111js.m18454e(str2)) {
            return true;
        }
        if (m18953h(str) && C4111js.m18485a(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f22917e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final boolean m18959c(String str, String str2) {
        Boolean bool;
        mo18251j();
        m18952i(str);
        if (FirebaseAnalytics.C4374a.f24893g.equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f22918f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final int m18957d(String str, String str2) {
        Integer num;
        mo18251j();
        m18952i(str);
        Map<String, Integer> map = this.f22920h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final long m18955f(String str) {
        String a = mo18384a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(a)) {
            return 0L;
        }
        try {
            return Long.parseLong(a);
        } catch (NumberFormatException e) {
            mo18276C_().m19021e().m19012a("Unable to parse timezone offset. appId", C3952dw.m19028a(str), e);
            return 0L;
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final C3446ap.C3449b m18964a(String str, byte[] bArr) {
        if (bArr == null) {
            return C3446ap.C3449b.m20778j();
        }
        try {
            C3446ap.C3449b bVar = (C3446ap.C3449b) ((AbstractC3550ed) ((C3446ap.C3449b.C3450a) C4108jp.m18540a(C3446ap.C3449b.m20779i(), bArr)).mo20484t());
            C3954dy x = mo18276C_().m19016x();
            String str2 = null;
            Long valueOf = bVar.m20791a() ? Long.valueOf(bVar.m20786b()) : null;
            if (bVar.m20785c()) {
                str2 = bVar.m20784d();
            }
            x.m19012a("Parsed config. version, gmp_app_id", valueOf, str2);
            return bVar;
        } catch (zzfo e) {
            mo18276C_().m19021e().m19012a("Unable to merge remote config. appId", C3952dw.m19028a(str), e);
            return C3446ap.C3449b.m20778j();
        } catch (RuntimeException e2) {
            mo18276C_().m19021e().m19012a("Unable to merge remote config. appId", C3952dw.m19028a(str), e2);
            return C3446ap.C3449b.m20778j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final boolean m18954g(String str) {
        return "1".equals(mo18384a(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final boolean m18953h(String str) {
        return "1".equals(mo18384a(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C4108jp mo18511y_() {
        return super.mo18511y_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4116jx mo18514d() {
        return super.mo18514d();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3929d mo18512x_() {
        return super.mo18512x_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: w_ */
    public final /* bridge */ /* synthetic */ C3978ev mo18513w_() {
        return super.mo18513w_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
