package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzad {

    /* renamed from: a */
    public static final zzad f21072a = new zzad(null, null);

    /* renamed from: b */
    public final Boolean f21073b;

    /* renamed from: c */
    public final Boolean f21074c;

    public zzad(Boolean bool, Boolean bool2) {
        this.f21073b = bool;
        this.f21074c = bool2;
    }

    /* renamed from: a */
    public static int m22770a(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    /* renamed from: a */
    public static boolean m22773a(int i, int i2) {
        return i <= i2;
    }

    /* renamed from: b */
    public static zzad m22766b(Bundle bundle) {
        if (bundle == null) {
            return f21072a;
        }
        return new zzad(m22763b(bundle.getString("ad_storage")), m22763b(bundle.getString("analytics_storage")));
    }

    /* renamed from: c */
    public final boolean m22762c() {
        Boolean bool = this.f21073b;
        return bool == null || bool.booleanValue();
    }

    /* renamed from: d */
    public final Boolean m22760d() {
        return this.f21074c;
    }

    /* renamed from: e */
    public final boolean m22759e() {
        Boolean bool = this.f21074c;
        return bool == null || bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzad)) {
            return false;
        }
        zzad zzadVar = (zzad) obj;
        return m22770a(this.f21073b) == m22770a(zzadVar.f21073b) && m22770a(this.f21074c) == m22770a(zzadVar.f21074c);
    }

    public final int hashCode() {
        return ((m22770a(this.f21073b) + 527) * 31) + m22770a(this.f21074c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentSettings: ");
        sb.append("adStorage=");
        Boolean bool = this.f21073b;
        String str = "granted";
        if (bool == null) {
            sb.append("uninitialized");
        } else {
            sb.append(bool.booleanValue() ? str : "denied");
        }
        sb.append(", analyticsStorage=");
        Boolean bool2 = this.f21074c;
        if (bool2 == null) {
            sb.append("uninitialized");
        } else {
            if (!bool2.booleanValue()) {
                str = "denied";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m22772a(Bundle bundle) {
        String string = bundle.getString("ad_storage");
        if (string != null && m22763b(string) == null) {
            return string;
        }
        String string2 = bundle.getString("analytics_storage");
        if (string2 == null || m22763b(string2) != null) {
            return null;
        }
        return string2;
    }

    /* renamed from: c */
    public final zzad m22761c(zzad zzadVar) {
        Boolean bool = this.f21073b;
        if (bool == null) {
            bool = zzadVar.f21073b;
        }
        Boolean bool2 = this.f21074c;
        if (bool2 == null) {
            bool2 = zzadVar.f21074c;
        }
        return new zzad(bool, bool2);
    }

    /* renamed from: b */
    public static Boolean m22763b(String str) {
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

    /* renamed from: a */
    public static zzad m22768a(String str) {
        Boolean bool;
        Boolean bool2 = null;
        if (str != null) {
            if (str.length() >= 3) {
                bool = m22774a(str.charAt(2));
            } else {
                bool = null;
            }
            if (str.length() >= 4) {
                bool2 = m22774a(str.charAt(3));
            }
        } else {
            bool = null;
        }
        return new zzad(bool, bool2);
    }

    /* renamed from: b */
    public static char m22764b(Boolean bool) {
        if (bool == null) {
            return '-';
        }
        return bool.booleanValue() ? '1' : '0';
    }

    /* renamed from: b */
    public final Boolean m22767b() {
        return this.f21073b;
    }

    /* renamed from: a */
    public static Boolean m22774a(char c) {
        if (c == '-') {
            return null;
        }
        if (c == '0') {
            return Boolean.FALSE;
        }
        if (c != '1') {
            return null;
        }
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public final zzad m22765b(zzad zzadVar) {
        return new zzad(m22769a(this.f21073b, zzadVar.f21073b), m22769a(this.f21074c, zzadVar.f21074c));
    }

    /* renamed from: a */
    public final String m22775a() {
        return "G1" + m22764b(this.f21073b) + m22764b(this.f21074c);
    }

    /* renamed from: a */
    public final boolean m22771a(zzad zzadVar) {
        Boolean bool = this.f21073b;
        Boolean bool2 = Boolean.FALSE;
        if (bool == bool2 && zzadVar.f21073b != bool2) {
            return true;
        }
        Boolean bool3 = this.f21074c;
        Boolean bool4 = Boolean.FALSE;
        return bool3 == bool4 && zzadVar.f21074c != bool4;
    }

    /* renamed from: a */
    public static Boolean m22769a(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return (bool2 == null || bool2.booleanValue()) ? null : false;
        }
        if (bool.booleanValue()) {
            return bool2;
        }
        return false;
    }
}
