package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzmh;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzev extends zzgx {

    /* renamed from: c */
    public static final AtomicReference<String[]> f21345c = new AtomicReference<>();

    /* renamed from: d */
    public static final AtomicReference<String[]> f21346d = new AtomicReference<>();

    /* renamed from: e */
    public static final AtomicReference<String[]> f21347e = new AtomicReference<>();

    public zzev(zzgb zzgbVar) {
        super(zzgbVar);
    }

    @Nullable
    /* renamed from: a */
    public final String m22596a(String str) {
        if (str == null) {
            return null;
        }
        return !m22591s() ? str : m22595a(str, zzgy.f21610c, zzgy.f21608a, f21345c);
    }

    @Nullable
    /* renamed from: b */
    public final String m22593b(String str) {
        if (str == null) {
            return null;
        }
        return !m22591s() ? str : m22595a(str, zzhb.f21617b, zzhb.f21616a, f21346d);
    }

    @Nullable
    /* renamed from: c */
    public final String m22592c(String str) {
        if (str == null) {
            return null;
        }
        if (!m22591s()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m22595a(str, zzha.f21615b, zzha.f21614a, f21347e);
        }
        return "experiment_id(" + str + ")";
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        return false;
    }

    /* renamed from: s */
    public final boolean m22591s() {
        return this.f21601a.m22370x() && this.f21601a.mo22086h().m22587a(3);
    }

    @Nullable
    /* renamed from: a */
    public static String m22595a(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Preconditions.m24858a(strArr);
        Preconditions.m24858a(strArr2);
        Preconditions.m24858a(atomicReference);
        Preconditions.m24854a(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (zzkx.m21972c(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i] == null) {
                        strArr3[i] = strArr2[i] + "(" + strArr[i] + ")";
                    }
                    str2 = strArr3[i];
                }
                return str2;
            }
        }
        return str;
    }

    @Nullable
    /* renamed from: a */
    public final String m22597a(zzar zzarVar) {
        String str = null;
        if (zzarVar == null) {
            return null;
        }
        if (!m22591s()) {
            return zzarVar.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(zzarVar.f21115c);
        sb.append(",name=");
        sb.append(m22596a(zzarVar.f21113a));
        sb.append(",params=");
        zzam zzamVar = zzarVar.f21114b;
        if (zzamVar != null) {
            if (!m22591s()) {
                str = zzamVar.toString();
            } else {
                str = m22598a(zzamVar.m22736l());
            }
        }
        sb.append(str);
        return sb.toString();
    }

    @Nullable
    /* renamed from: a */
    public final String m22598a(Bundle bundle) {
        String str;
        if (bundle == null) {
            return null;
        }
        if (!m22591s()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str2 : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(m22593b(str2));
            sb.append("=");
            if (!zzmh.m22998a() || !m22337l().m21929a(zzat.f21218za)) {
                sb.append(bundle.get(str2));
            } else {
                Object obj = bundle.get(str2);
                if (obj instanceof Bundle) {
                    str = m22594a(new Object[]{obj});
                } else if (obj instanceof Object[]) {
                    str = m22594a((Object[]) obj);
                } else if (obj instanceof ArrayList) {
                    str = m22594a(((ArrayList) obj).toArray());
                } else {
                    str = String.valueOf(obj);
                }
                sb.append(str);
            }
        }
        sb.append("}]");
        return sb.toString();
    }

    @Nullable
    /* renamed from: a */
    public final String m22594a(Object[] objArr) {
        String str;
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            if (obj instanceof Bundle) {
                str = m22598a((Bundle) obj);
            } else {
                str = String.valueOf(obj);
            }
            if (str != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(str);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
