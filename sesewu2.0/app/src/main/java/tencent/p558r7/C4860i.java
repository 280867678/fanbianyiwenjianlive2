package tencent.p558r7;

import android.os.Bundle;
import java.util.EnumMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i */
/* loaded from: classes.dex */
public final class C4860i {

    /* renamed from: b */
    public static final C4860i f18930b = new C4860i(null, null);

    /* renamed from: a */
    public final EnumMap f18931a;

    public C4860i(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(EnumC4848h.class);
        this.f18931a = enumMap;
        enumMap.put((EnumMap) EnumC4848h.AD_STORAGE, (EnumC4848h) bool);
        enumMap.put((EnumMap) EnumC4848h.ANALYTICS_STORAGE, (EnumC4848h) bool2);
    }

    /* renamed from: a */
    public static C4860i m4190a(Bundle bundle) {
        if (bundle == null) {
            return f18930b;
        }
        EnumMap enumMap = new EnumMap(EnumC4848h.class);
        EnumC4848h[] values = EnumC4848h.values();
        for (int i = 0; i < 2; i++) {
            EnumC4848h hVar = values[i];
            enumMap.put((EnumMap) hVar, (EnumC4848h) m4181j(bundle.getString(hVar.zzd)));
        }
        return new C4860i(enumMap);
    }

    /* renamed from: b */
    public static C4860i m4189b(String str) {
        EnumMap enumMap = new EnumMap(EnumC4848h.class);
        if (str != null) {
            int i = 0;
            while (true) {
                EnumC4848h[] hVarArr = EnumC4848h.f18876c;
                if (i >= 2) {
                    break;
                }
                EnumC4848h hVar = hVarArr[i];
                int i2 = i + 2;
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    Boolean bool = null;
                    if (charAt != '-') {
                        if (charAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (charAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put((EnumMap) hVar, (EnumC4848h) bool);
                }
                i++;
            }
        }
        return new C4860i(enumMap);
    }

    /* renamed from: f */
    public static boolean m4185f(int i, int i2) {
        return i <= i2;
    }

    /* renamed from: i */
    public static final int m4182i(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    /* renamed from: j */
    public static Boolean m4181j(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: c */
    public final C4860i m4188c(C4860i iVar) {
        EnumMap enumMap = new EnumMap(EnumC4848h.class);
        EnumC4848h[] values = EnumC4848h.values();
        for (int i = 0; i < 2; i++) {
            EnumC4848h hVar = values[i];
            Boolean bool = (Boolean) this.f18931a.get(hVar);
            Boolean bool2 = (Boolean) iVar.f18931a.get(hVar);
            if (bool == null) {
                bool = bool2;
            } else if (bool2 != null) {
                bool = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
            }
            enumMap.put((EnumMap) hVar, (EnumC4848h) bool);
        }
        return new C4860i(enumMap);
    }

    /* renamed from: d */
    public final String m4187d() {
        char c;
        StringBuilder sb = new StringBuilder("G1");
        EnumC4848h[] hVarArr = EnumC4848h.f18876c;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.f18931a.get(hVarArr[i]);
            if (bool == null) {
                c = '-';
            } else {
                c = bool.booleanValue() ? '1' : '0';
            }
            sb.append(c);
        }
        return sb.toString();
    }

    /* renamed from: e */
    public final boolean m4186e(EnumC4848h hVar) {
        Boolean bool = (Boolean) this.f18931a.get(hVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4860i)) {
            return false;
        }
        C4860i iVar = (C4860i) obj;
        EnumC4848h[] values = EnumC4848h.values();
        for (int i = 0; i < 2; i++) {
            EnumC4848h hVar = values[i];
            if (m4182i((Boolean) this.f18931a.get(hVar)) != m4182i((Boolean) iVar.f18931a.get(hVar))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m4184g(C4860i iVar) {
        return m4183h(iVar, (EnumC4848h[]) this.f18931a.keySet().toArray(new EnumC4848h[0]));
    }

    /* renamed from: h */
    public final boolean m4183h(C4860i iVar, EnumC4848h... hVarArr) {
        for (EnumC4848h hVar : hVarArr) {
            Boolean bool = (Boolean) this.f18931a.get(hVar);
            Boolean bool2 = (Boolean) iVar.f18931a.get(hVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 17;
        for (Boolean bool : this.f18931a.values()) {
            i = (i * 31) + m4182i(bool);
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        EnumC4848h[] values = EnumC4848h.values();
        for (int i = 0; i < 2; i++) {
            EnumC4848h hVar = values[i];
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(hVar.name());
            sb.append("=");
            Boolean bool = (Boolean) this.f18931a.get(hVar);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public C4860i(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC4848h.class);
        this.f18931a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
