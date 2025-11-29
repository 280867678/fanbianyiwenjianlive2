package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C3156aa;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.l */
/* loaded from: classes.dex */
public final class C4129l {

    /* renamed from: a */
    final String f23411a;

    /* renamed from: b */
    final String f23412b;

    /* renamed from: c */
    final long f23413c;

    /* renamed from: d */
    final long f23414d;

    /* renamed from: e */
    final zzam f23415e;

    /* renamed from: f */
    private final String f23416f;

    private C4129l(C3985fb fbVar, String str, String str2, String str3, long j, long j2, zzam zzamVar) {
        C3156aa.m21633a(str2);
        C3156aa.m21633a(str3);
        C3156aa.m21635a(zzamVar);
        this.f23411a = str2;
        this.f23412b = str3;
        this.f23416f = TextUtils.isEmpty(str) ? null : str;
        this.f23413c = j;
        this.f23414d = j2;
        long j3 = this.f23414d;
        if (j3 != 0 && j3 > this.f23413c) {
            fbVar.mo18276C_().m19021e().m19012a("Event created with reverse previous/current timestamps. appId, name", C3952dw.m19028a(str2), C3952dw.m19028a(str3));
        }
        this.f23415e = zzamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4129l(C3985fb fbVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzam zzamVar;
        C3156aa.m21633a(str2);
        C3156aa.m21633a(str3);
        this.f23411a = str2;
        this.f23412b = str3;
        this.f23416f = TextUtils.isEmpty(str) ? null : str;
        this.f23413c = j;
        this.f23414d = j2;
        long j3 = this.f23414d;
        if (j3 != 0 && j3 > this.f23413c) {
            fbVar.mo18276C_().m19021e().m19013a("Event created with reverse previous/current timestamps. appId", C3952dw.m19028a(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzamVar = new zzam(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    fbVar.mo18276C_().m19035I_().m19014a("Param name can't be null");
                    it.remove();
                } else {
                    Object a = fbVar.m18905i().m18480a(next, bundle2.get(next));
                    if (a == null) {
                        fbVar.mo18276C_().m19021e().m19013a("Param value can't be null", fbVar.m18904j().m19039b(next));
                        it.remove();
                    } else {
                        fbVar.m18905i().m18496a(bundle2, next, a);
                    }
                }
            }
            zzamVar = new zzam(bundle2);
        }
        this.f23415e = zzamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C4129l m18383a(C3985fb fbVar, long j) {
        return new C4129l(fbVar, this.f23416f, this.f23411a, this.f23412b, this.f23413c, j, this.f23415e);
    }

    public final String toString() {
        String str = this.f23411a;
        String str2 = this.f23412b;
        String valueOf = String.valueOf(this.f23415e);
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
