package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzex extends zzgx {

    /* renamed from: e */
    public String f21356e;

    /* renamed from: c */
    public char f21354c = 0;

    /* renamed from: d */
    public long f21355d = -1;

    /* renamed from: f */
    public final zzez f21357f = new zzez(this, 6, false, false);

    /* renamed from: g */
    public final zzez f21358g = new zzez(this, 6, true, false);

    /* renamed from: h */
    public final zzez f21359h = new zzez(this, 6, false, true);

    /* renamed from: i */
    public final zzez f21360i = new zzez(this, 5, false, false);

    /* renamed from: j */
    public final zzez f21361j = new zzez(this, 5, true, false);

    /* renamed from: k */
    public final zzez f21362k = new zzez(this, 5, false, true);

    /* renamed from: l */
    public final zzez f21363l = new zzez(this, 4, false, false);

    /* renamed from: m */
    public final zzez f21364m = new zzez(this, 3, false, false);

    /* renamed from: n */
    public final zzez f21365n = new zzez(this, 2, false, false);

    public zzex(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: a */
    public static Object m22581a(String str) {
        if (str == null) {
            return null;
        }
        return new zzey(str);
    }

    /* renamed from: b */
    public static String m22577b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    /* renamed from: A */
    public final zzez m22590A() {
        return this.f21365n;
    }

    /* renamed from: B */
    public final String m22589B() {
        Pair<String, Long> a = m22338k().f21432e.m22464a();
        if (a == null || a == zzfj.f21426c) {
            return null;
        }
        String valueOf = String.valueOf(a.second);
        String str = (String) a.first;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @VisibleForTesting
    /* renamed from: C */
    public final String m22588C() {
        String str;
        synchronized (this) {
            if (this.f21356e == null) {
                this.f21356e = this.f21601a.m22408A() != null ? this.f21601a.m22408A() : "FA";
            }
            str = this.f21356e;
        }
        return str;
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        return false;
    }

    /* renamed from: s */
    public final zzez m22576s() {
        return this.f21357f;
    }

    /* renamed from: t */
    public final zzez m22575t() {
        return this.f21358g;
    }

    /* renamed from: u */
    public final zzez m22574u() {
        return this.f21359h;
    }

    /* renamed from: v */
    public final zzez m22573v() {
        return this.f21360i;
    }

    /* renamed from: w */
    public final zzez m22572w() {
        return this.f21361j;
    }

    /* renamed from: x */
    public final zzez m22571x() {
        return this.f21362k;
    }

    /* renamed from: y */
    public final zzez m22570y() {
        return this.f21363l;
    }

    /* renamed from: z */
    public final zzez m22569z() {
        return this.f21364m;
    }

    /* renamed from: a */
    public final void m22585a(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && m22587a(i)) {
            m22586a(i, m22579a(false, str, obj, obj2, obj3));
        }
        if (!z2 && i >= 5) {
            Preconditions.m24858a(str);
            zzfu s = this.f21601a.m22375s();
            if (s == null) {
                m22586a(6, "Scheduler not set. Not logging error/warn");
            } else if (!s.m22333r()) {
                m22586a(6, "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i < 0) {
                    i = 0;
                }
                s.m22446a(new zzew(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final boolean m22587a(int i) {
        return Log.isLoggable(m22588C(), i);
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m22586a(int i, String str) {
        Log.println(i, m22588C(), str);
    }

    /* renamed from: a */
    public static String m22579a(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String a = m22580a(z, obj);
        String a2 = m22580a(z, obj2);
        String a3 = m22580a(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(a)) {
            sb.append(str2);
            sb.append(a);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(a2)) {
            sb.append(str2);
            sb.append(a2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(a3)) {
            sb.append(str2);
            sb.append(a3);
        }
        return sb.toString();
    }

    @VisibleForTesting
    /* renamed from: a */
    public static String m22580a(boolean z, Object obj) {
        String str;
        String className;
        String str2 = "";
        if (obj == null) {
            return str2;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str2 = "-";
            }
            String valueOf = String.valueOf(Math.abs(l.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str2.length() + 43 + str2.length());
            sb.append(str2);
            sb.append(round);
            sb.append("...");
            sb.append(str2);
            sb.append(round2);
            return sb.toString();
        } else if (obj instanceof Boolean) {
            return String.valueOf(obj);
        } else {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
                String b = m22577b(zzgb.class.getCanonicalName());
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m22577b(className).equals(b)) {
                        sb2.append(": ");
                        sb2.append(stackTraceElement);
                        break;
                    }
                    i++;
                }
                return sb2.toString();
            } else if (!(obj instanceof zzey)) {
                return z ? "-" : String.valueOf(obj);
            } else {
                str = ((zzey) obj).f21366a;
                return str;
            }
        }
    }
}
