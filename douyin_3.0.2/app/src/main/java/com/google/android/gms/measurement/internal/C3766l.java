package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.l */
/* loaded from: classes.dex */
public final class C3766l {

    /* renamed from: a */
    final String f21385a;

    /* renamed from: b */
    final String f21386b;

    /* renamed from: c */
    final long f21387c;

    /* renamed from: d */
    final long f21388d;

    /* renamed from: e */
    final zzam f21389e;

    /* renamed from: f */
    private final String f21390f;

    private C3766l(C3622fb fbVar, String str, String str2, String str3, long j, long j2, zzam zzamVar) {
        C2793aa.m19048a(str2);
        C2793aa.m19048a(str3);
        C2793aa.m19050a(zzamVar);
        this.f21385a = str2;
        this.f21386b = str3;
        this.f21390f = TextUtils.isEmpty(str) ? null : str;
        this.f21387c = j;
        this.f21388d = j2;
        long j3 = this.f21388d;
        if (j3 != 0 && j3 > this.f21387c) {
            fbVar.mo15690D_().m16436e().m16427a("Event created with reverse previous/current timestamps. appId, name", C3589dw.m16443a(str2), C3589dw.m16443a(str3));
        }
        this.f21389e = zzamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3766l(C3622fb fbVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzam zzamVar;
        C2793aa.m19048a(str2);
        C2793aa.m19048a(str3);
        this.f21385a = str2;
        this.f21386b = str3;
        this.f21390f = TextUtils.isEmpty(str) ? null : str;
        this.f21387c = j;
        this.f21388d = j2;
        long j3 = this.f21388d;
        if (j3 != 0 && j3 > this.f21387c) {
            fbVar.mo15690D_().m16436e().m16428a("Event created with reverse previous/current timestamps. appId", C3589dw.m16443a(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzamVar = new zzam(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    fbVar.mo15690D_().m16450J_().m16429a("Param name can't be null");
                    it.remove();
                } else {
                    Object a = fbVar.m16320i().m15895a(next, bundle2.get(next));
                    if (a == null) {
                        fbVar.mo15690D_().m16436e().m16428a("Param value can't be null", fbVar.m16319j().m16454b(next));
                        it.remove();
                    } else {
                        fbVar.m16320i().m15911a(bundle2, next, a);
                    }
                }
            }
            zzamVar = new zzam(bundle2);
        }
        this.f21389e = zzamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3766l m15798a(C3622fb fbVar, long j) {
        return new C3766l(fbVar, this.f21390f, this.f21385a, this.f21386b, this.f21387c, j, this.f21389e);
    }

    public final String toString() {
        String str = this.f21385a;
        String str2 = this.f21386b;
        String valueOf = String.valueOf(this.f21389e);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(str2).length() + String.valueOf(valueOf).length());
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(valueOf);
        sb.append('}');
        return sb.toString();
    }
}
