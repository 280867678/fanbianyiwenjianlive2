package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.a0;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    final String f6539a;

    /* renamed from: b  reason: collision with root package name */
    final String f6540b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6541c;

    /* renamed from: d  reason: collision with root package name */
    final long f6542d;
    final long e;
    final zzam f;

    private l(b5 b5Var, String str, String str2, String str3, long j, long j2, zzam zzamVar) {
        a0.b(str2);
        a0.b(str3);
        a0.a(zzamVar);
        this.f6539a = str2;
        this.f6540b = str3;
        this.f6541c = TextUtils.isEmpty(str) ? null : str;
        this.f6542d = j;
        this.e = j2;
        long j3 = this.e;
        if (j3 != 0 && j3 > this.f6542d) {
            b5Var.b().x().a("Event created with reverse previous/current timestamps. appId, name", w3.a(str2), w3.a(str3));
        }
        this.f = zzamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final l a(b5 b5Var, long j) {
        return new l(b5Var, this.f6541c, this.f6539a, this.f6540b, this.f6542d, j, this.f);
    }

    public final String toString() {
        String str = this.f6539a;
        String str2 = this.f6540b;
        String valueOf = String.valueOf(this.f);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(b5 b5Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzam zzamVar;
        a0.b(str2);
        a0.b(str3);
        this.f6539a = str2;
        this.f6540b = str3;
        this.f6541c = TextUtils.isEmpty(str) ? null : str;
        this.f6542d = j;
        this.e = j2;
        long j3 = this.e;
        if (j3 != 0 && j3 > this.f6542d) {
            b5Var.b().x().a("Event created with reverse previous/current timestamps. appId", w3.a(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzamVar = new zzam(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    b5Var.b().u().a("Param name can't be null");
                    it.remove();
                } else {
                    Object a2 = b5Var.v().a(next, bundle2.get(next));
                    if (a2 == null) {
                        b5Var.b().x().a("Param value can't be null", b5Var.w().b(next));
                        it.remove();
                    } else {
                        b5Var.v().a(bundle2, next, a2);
                    }
                }
            }
            zzamVar = new zzam(bundle2);
        }
        this.f = zzamVar;
    }
}
