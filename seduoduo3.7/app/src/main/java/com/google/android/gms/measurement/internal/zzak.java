package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzak {

    /* renamed from: a */
    public final String f21087a;

    /* renamed from: b */
    public final String f21088b;

    /* renamed from: c */
    public final String f21089c;

    /* renamed from: d */
    public final long f21090d;

    /* renamed from: e */
    public final long f21091e;

    /* renamed from: f */
    public final zzam f21092f;

    public zzak(zzgb zzgbVar, String str, String str2, String str3, long j, long j2, zzam zzamVar) {
        Preconditions.m24851b(str2);
        Preconditions.m24851b(str3);
        Preconditions.m24858a(zzamVar);
        this.f21087a = str2;
        this.f21088b = str3;
        this.f21089c = TextUtils.isEmpty(str) ? null : str;
        this.f21090d = j;
        this.f21091e = j2;
        long j3 = this.f21091e;
        if (j3 != 0 && j3 > this.f21090d) {
            zzgbVar.mo22086h().m22573v().m22565a("Event created with reverse previous/current timestamps. appId, name", zzex.m22581a(str2), zzex.m22581a(str3));
        }
        this.f21092f = zzamVar;
    }

    /* renamed from: a */
    public final zzak m22749a(zzgb zzgbVar, long j) {
        return new zzak(zzgbVar, this.f21089c, this.f21087a, this.f21088b, this.f21090d, j, this.f21092f);
    }

    public final String toString() {
        String str = this.f21087a;
        String str2 = this.f21088b;
        String valueOf = String.valueOf(this.f21092f);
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

    public zzak(zzgb zzgbVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzam zzamVar;
        Preconditions.m24851b(str2);
        Preconditions.m24851b(str3);
        this.f21087a = str2;
        this.f21088b = str3;
        this.f21089c = TextUtils.isEmpty(str) ? null : str;
        this.f21090d = j;
        this.f21091e = j2;
        long j3 = this.f21091e;
        if (j3 != 0 && j3 > this.f21090d) {
            zzgbVar.mo22086h().m22573v().m22566a("Event created with reverse previous/current timestamps. appId", zzex.m22581a(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzamVar = new zzam(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzgbVar.mo22086h().m22576s().m22567a("Param name can't be null");
                    it.remove();
                } else {
                    Object a = zzgbVar.m22373u().m22000a(next, bundle2.get(next));
                    if (a == null) {
                        zzgbVar.mo22086h().m22573v().m22566a("Param value can't be null", zzgbVar.m22372v().m22593b(next));
                        it.remove();
                    } else {
                        zzgbVar.m22373u().m22018a(bundle2, next, a);
                    }
                }
            }
            zzamVar = new zzam(bundle2);
        }
        this.f21092f = zzamVar;
    }
}
