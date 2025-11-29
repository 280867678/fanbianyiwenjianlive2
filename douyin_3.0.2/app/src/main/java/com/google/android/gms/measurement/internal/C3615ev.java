package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.C3083ap;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ev */
/* loaded from: classes.dex */
public final class C3615ev extends AbstractC3736jh implements AbstractC3765ki {
    @VisibleForTesting

    /* renamed from: b */
    private static int f20888b = 65535;
    @VisibleForTesting

    /* renamed from: c */
    private static int f20889c = 2;

    /* renamed from: d */
    private final Map<String, Map<String, String>> f20890d = new ArrayMap();

    /* renamed from: e */
    private final Map<String, Map<String, Boolean>> f20891e = new ArrayMap();

    /* renamed from: f */
    private final Map<String, Map<String, Boolean>> f20892f = new ArrayMap();

    /* renamed from: g */
    private final Map<String, C3083ap.C3086b> f20893g = new ArrayMap();

    /* renamed from: i */
    private final Map<String, String> f20895i = new ArrayMap();

    /* renamed from: h */
    private final Map<String, Map<String, Integer>> f20894h = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3615ev(C3740jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        return false;
    }

    @WorkerThread
    /* renamed from: i */
    private final void m16367i(String str) {
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        if (this.f20893g.get(str) == null) {
            byte[] d = mo15927y_().m16515d(str);
            if (d == null) {
                this.f20890d.put(str, null);
                this.f20891e.put(str, null);
                this.f20892f.put(str, null);
                this.f20893g.put(str, null);
                this.f20895i.put(str, null);
                this.f20894h.put(str, null);
                return;
            }
            C3083ap.C3086b.C3087a al = m16379a(str, d).m17988al();
            m16380a(str, al);
            this.f20890d.put(str, m16382a((C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t())));
            this.f20893g.put(str, (C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t()));
            this.f20895i.put(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final C3083ap.C3086b m16381a(String str) {
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        m16367i(str);
        return this.f20893g.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: b */
    public final String m16377b(String str) {
        mo15665j();
        return this.f20895i.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: c */
    public final void m16375c(String str) {
        mo15665j();
        this.f20895i.put(str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m16373d(String str) {
        mo15665j();
        this.f20893g.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final boolean m16371e(String str) {
        mo15665j();
        C3083ap.C3086b a = m16381a(str);
        if (a == null) {
            return false;
        }
        return a.m18195h();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3765ki
    @WorkerThread
    /* renamed from: a */
    public final String mo15799a(String str, String str2) {
        mo15665j();
        m16367i(str);
        Map<String, String> map = this.f20890d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    /* renamed from: a */
    private static Map<String, String> m16382a(C3083ap.C3086b bVar) {
        ArrayMap aVar = new ArrayMap();
        if (bVar != null) {
            for (C3083ap.C3088c cVar : bVar.m18198e()) {
                aVar.put(cVar.m18185a(), cVar.m18184b());
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private final void m16380a(String str, C3083ap.C3086b.C3087a aVar) {
        ArrayMap aVar2 = new ArrayMap();
        ArrayMap aVar3 = new ArrayMap();
        ArrayMap aVar4 = new ArrayMap();
        if (aVar != null) {
            for (int i = 0; i < aVar.m18190a(); i++) {
                C3083ap.C3084a.C3085a al = aVar.m18189a(i).m17988al();
                if (TextUtils.isEmpty(al.m18212a())) {
                    mo15690D_().m16436e().m16429a("EventConfig contained null event name");
                } else {
                    String b = C3649gb.m16206b(al.m18212a());
                    if (!TextUtils.isEmpty(b)) {
                        al = al.m18211a(b);
                        aVar.m18188a(i, al);
                    }
                    aVar2.put(al.m18212a(), Boolean.valueOf(al.m18210b()));
                    aVar3.put(al.m18212a(), Boolean.valueOf(al.m18209c()));
                    if (al.m18208d()) {
                        if (al.m18207e() < f20889c || al.m18207e() > f20888b) {
                            mo15690D_().m16436e().m16427a("Invalid sampling rate. Event name, sample rate", al.m18212a(), Integer.valueOf(al.m18207e()));
                        } else {
                            aVar4.put(al.m18212a(), Integer.valueOf(al.m18207e()));
                        }
                    }
                }
            }
        }
        this.f20891e.put(str, aVar2);
        this.f20892f.put(str, aVar3);
        this.f20894h.put(str, aVar4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final boolean m16378a(String str, byte[] bArr, String str2) {
        byte[] bArr2;
        boolean z;
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        C3083ap.C3086b.C3087a al = m16379a(str, bArr).m17988al();
        if (al == null) {
            return false;
        }
        m16380a(str, al);
        this.f20893g.put(str, (C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t()));
        this.f20895i.put(str, str2);
        this.f20890d.put(str, m16382a((C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t())));
        C3753jx d = mo15929d();
        ArrayList arrayList = new ArrayList(al.m18187b());
        C2793aa.m19050a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            zzbj.C3438a.C3439a al2 = arrayList.get(i).m17988al();
            if (al2.m17226b() != 0) {
                zzbj.C3438a.C3439a aVar = al2;
                for (int i2 = 0; i2 < aVar.m17226b(); i2++) {
                    zzbj.C3440b.C3441a al3 = aVar.m17225b(i2).m17988al();
                    zzbj.C3440b.C3441a aVar2 = (zzbj.C3440b.C3441a) ((AbstractC3187ed.AbstractC3189b) al3.clone());
                    String b = C3649gb.m16206b(al3.m17206a());
                    if (b != null) {
                        aVar2.m17203a(b);
                        z = true;
                    } else {
                        z = false;
                    }
                    for (int i3 = 0; i3 < al3.m17202b(); i3++) {
                        zzbj.C3442c a = al3.m17205a(i3);
                        String a2 = C3648ga.m16208a(a.m17193g());
                        if (a2 != null) {
                            aVar2.m17204a(i3, (zzbj.C3442c) ((AbstractC3187ed) a.m17988al().m17190a(a2).mo17899t()));
                            z = true;
                        }
                    }
                    if (z) {
                        aVar = aVar.m17228a(i2, aVar2);
                        arrayList.set(i, (zzbj.C3438a) ((AbstractC3187ed) aVar.mo17899t()));
                    }
                }
                al2 = aVar;
            }
            if (al2.m17230a() != 0) {
                zzbj.C3438a.C3439a aVar3 = al2;
                for (int i4 = 0; i4 < aVar3.m17230a(); i4++) {
                    zzbj.C3444d a3 = aVar3.m17229a(i4);
                    String a4 = C3651gd.m16204a(a3.m17185c());
                    if (a4 != null) {
                        aVar3 = aVar3.m17227a(i4, a3.m17988al().m17177a(a4));
                        arrayList.set(i, (zzbj.C3438a) ((AbstractC3187ed) aVar3.mo17899t()));
                    }
                }
            }
        }
        d.mo15927y_().m16529a(str, arrayList);
        try {
            al.m18186c();
            bArr2 = ((C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t())).m18119ah();
        } catch (RuntimeException e) {
            mo15690D_().m16436e().m16427a("Unable to serialize reduced-size config. Storing full config instead. appId", C3589dw.m16443a(str), e);
            bArr2 = bArr;
        }
        C3566d y_ = mo15927y_();
        C2793aa.m19048a(str);
        y_.mo15665j();
        y_.m16022w();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr2);
        try {
            if (y_.m16513e().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                y_.mo15690D_().m16450J_().m16428a("Failed to update remote config (got 0). appId", C3589dw.m16443a(str));
            }
        } catch (SQLiteException e2) {
            y_.mo15690D_().m16450J_().m16427a("Error storing remote config. appId", C3589dw.m16443a(str), e2);
        }
        this.f20893g.put(str, (C3083ap.C3086b) ((AbstractC3187ed) al.mo17899t()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final boolean m16376b(String str, String str2) {
        Boolean bool;
        mo15665j();
        m16367i(str);
        if (m16369g(str) && C3748js.m15869e(str2)) {
            return true;
        }
        if (m16368h(str) && C3748js.m15900a(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f20891e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final boolean m16374c(String str, String str2) {
        Boolean bool;
        mo15665j();
        m16367i(str);
        if (FirebaseAnalytics.C4011a.f22867g.equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f20892f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final int m16372d(String str, String str2) {
        Integer num;
        mo15665j();
        m16367i(str);
        Map<String, Integer> map = this.f20894h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final long m16370f(String str) {
        String a = mo15799a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(a)) {
            return 0L;
        }
        try {
            return Long.parseLong(a);
        } catch (NumberFormatException e) {
            mo15690D_().m16436e().m16427a("Unable to parse timezone offset. appId", C3589dw.m16443a(str), e);
            return 0L;
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final C3083ap.C3086b m16379a(String str, byte[] bArr) {
        if (bArr == null) {
            return C3083ap.C3086b.m18193j();
        }
        try {
            C3083ap.C3086b bVar = (C3083ap.C3086b) ((AbstractC3187ed) ((C3083ap.C3086b.C3087a) C3745jp.m15955a(C3083ap.C3086b.m18194i(), bArr)).mo17899t());
            C3591dy x = mo15690D_().m16431x();
            String str2 = null;
            Long valueOf = bVar.m18206a() ? Long.valueOf(bVar.m18201b()) : null;
            if (bVar.m18200c()) {
                str2 = bVar.m18199d();
            }
            x.m16427a("Parsed config. version, gmp_app_id", valueOf, str2);
            return bVar;
        } catch (zzfo e) {
            mo15690D_().m16436e().m16427a("Unable to merge remote config. appId", C3589dw.m16443a(str), e);
            return C3083ap.C3086b.m18193j();
        } catch (RuntimeException e2) {
            mo15690D_().m16436e().m16427a("Unable to merge remote config. appId", C3589dw.m16443a(str), e2);
            return C3083ap.C3086b.m18193j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final boolean m16369g(String str) {
        return "1".equals(mo15799a(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final boolean m16368h(String str) {
        return "1".equals(mo15799a(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C3745jp mo15926z_() {
        return super.mo15926z_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3753jx mo15929d() {
        return super.mo15929d();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C3566d mo15927y_() {
        return super.mo15927y_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3615ev mo15928x_() {
        return super.mo15928x_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
