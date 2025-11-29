package tencent.p558r7;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.u3 */
/* loaded from: classes.dex */
public final class C5008u3 {

    /* renamed from: b */
    public static final AtomicReference f19452b = new AtomicReference();

    /* renamed from: c */
    public static final AtomicReference f19453c = new AtomicReference();

    /* renamed from: d */
    public static final AtomicReference f19454d = new AtomicReference();

    /* renamed from: a */
    public final C4879j6 f19455a;

    public C5008u3(C4879j6 j6Var) {
        this.f19455a = j6Var;
    }

    /* renamed from: g */
    public static final String m3920g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        Objects.requireNonNull(atomicReference, "null reference");
        C5817h0.m2454h(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (C4943oa.m4013Z(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = (String[]) atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    str2 = strArr3[i];
                    if (str2 == null) {
                        str2 = strArr2[i] + "(" + strArr[i] + ")";
                        strArr3[i] = str2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* renamed from: a */
    public final String m3926a(Object[] objArr) {
        String str;
        if (objArr == null) {
            return "[]";
        }
        StringBuilder T = outline.m3646T("[");
        for (Object obj : objArr) {
            if (obj instanceof Bundle) {
                str = m3925b((Bundle) obj);
            } else {
                str = String.valueOf(obj);
            }
            if (str != null) {
                if (T.length() != 1) {
                    T.append(", ");
                }
                T.append(str);
            }
        }
        T.append("]");
        return T.toString();
    }

    /* renamed from: b */
    public final String m3925b(Bundle bundle) {
        String str;
        if (bundle == null) {
            return null;
        }
        if (!this.f19455a.m4149a()) {
            return bundle.toString();
        }
        StringBuilder T = outline.m3646T("Bundle[{");
        for (String str2 : bundle.keySet()) {
            if (T.length() != 8) {
                T.append(", ");
            }
            T.append(m3922e(str2));
            T.append("=");
            Object obj = bundle.get(str2);
            if (obj instanceof Bundle) {
                str = m3926a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                str = m3926a((Object[]) obj);
            } else if (obj instanceof ArrayList) {
                str = m3926a(((ArrayList) obj).toArray());
            } else {
                str = String.valueOf(obj);
            }
            T.append(str);
        }
        T.append("}]");
        return T.toString();
    }

    /* renamed from: c */
    public final String m3924c(C5016v vVar) {
        String str;
        if (!this.f19455a.m4149a()) {
            return vVar.toString();
        }
        StringBuilder T = outline.m3646T("origin=");
        T.append(vVar.f19474c);
        T.append(",name=");
        T.append(m3923d(vVar.f19472a));
        T.append(",params=");
        C4992t tVar = vVar.f19473b;
        if (tVar == null) {
            str = null;
        } else if (!this.f19455a.m4149a()) {
            str = tVar.toString();
        } else {
            str = m3925b(tVar.m3940w());
        }
        T.append(str);
        return T.toString();
    }

    /* renamed from: d */
    public final String m3923d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f19455a.m4149a() ? str : m3920g(str, C4831f6.f18840c, C4831f6.f18838a, f19452b);
    }

    /* renamed from: e */
    public final String m3922e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f19455a.m4149a() ? str : m3920g(str, C4843g6.f18860b, C4843g6.f18859a, f19453c);
    }

    /* renamed from: f */
    public final String m3921f(String str) {
        if (str == null) {
            return null;
        }
        return !this.f19455a.m4149a() ? str : str.startsWith("_exp_") ? outline.m3661E("experiment_id(", str, ")") : m3920g(str, C4855h6.f18888b, C4855h6.f18887a, f19454d);
    }
}
