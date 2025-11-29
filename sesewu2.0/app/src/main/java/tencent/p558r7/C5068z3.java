package tencent.p558r7;

import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.z3 */
/* loaded from: classes.dex */
public final class C5068z3 extends AbstractC4807d6 {

    /* renamed from: e */
    public String f19577e;

    /* renamed from: c */
    public char f19575c = 0;

    /* renamed from: d */
    public long f19576d = -1;

    /* renamed from: f */
    public final C5044x3 f19578f = new C5044x3(this, 6, false, false);

    /* renamed from: g */
    public final C5044x3 f19579g = new C5044x3(this, 6, true, false);

    /* renamed from: h */
    public final C5044x3 f19580h = new C5044x3(this, 6, false, true);

    /* renamed from: i */
    public final C5044x3 f19581i = new C5044x3(this, 5, false, false);

    /* renamed from: j */
    public final C5044x3 f19582j = new C5044x3(this, 5, true, false);

    /* renamed from: k */
    public final C5044x3 f19583k = new C5044x3(this, 5, false, true);

    /* renamed from: l */
    public final C5044x3 f19584l = new C5044x3(this, 4, false, false);

    /* renamed from: m */
    public final C5044x3 f19585m = new C5044x3(this, 3, false, false);

    /* renamed from: n */
    public final C5044x3 f19586n = new C5044x3(this, 2, false, false);

    public C5068z3(C4866i5 i5Var) {
        super(i5Var);
    }

    /* renamed from: t */
    public static Object m3890t(String str) {
        if (str == null) {
            return null;
        }
        return new C5056y3(str);
    }

    /* renamed from: u */
    public static String m3889u(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String v = m3888v(z, obj);
        String v2 = m3888v(z, obj2);
        String v3 = m3888v(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(v)) {
            sb.append(str2);
            sb.append(v);
            str2 = str3;
        }
        if (!TextUtils.isEmpty(v2)) {
            sb.append(str2);
            sb.append(v2);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(v3)) {
            sb.append(str3);
            sb.append(v3);
        }
        return sb.toString();
    }

    /* renamed from: v */
    public static String m3888v(boolean z, Object obj) {
        String className;
        String str = "";
        if (obj == null) {
            return str;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            if (obj.toString().charAt(0) == '-') {
                str = "-";
            }
            String valueOf = String.valueOf(Math.abs(l.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            return str + round + "..." + str + round2;
        } else if (obj instanceof Boolean) {
            return obj.toString();
        } else {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
                String y = m3885y(C4866i5.class.getCanonicalName());
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m3885y(className).equals(y)) {
                        sb.append(": ");
                        sb.append(stackTraceElement);
                        break;
                    }
                    i++;
                }
                return sb.toString();
            } else if (obj instanceof C5056y3) {
                return ((C5056y3) obj).f19548a;
            } else {
                return z ? "-" : obj.toString();
            }
        }
    }

    /* renamed from: y */
    public static String m3885y(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: j */
    public final boolean mo3896j() {
        return false;
    }

    /* renamed from: o */
    public final C5044x3 m3895o() {
        return this.f19585m;
    }

    /* renamed from: p */
    public final C5044x3 m3894p() {
        return this.f19578f;
    }

    /* renamed from: q */
    public final C5044x3 m3893q() {
        return this.f19586n;
    }

    /* renamed from: r */
    public final C5044x3 m3892r() {
        return this.f19581i;
    }

    /* renamed from: s */
    public final C5044x3 m3891s() {
        return this.f19583k;
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    /* renamed from: w */
    public final String m3887w() {
        String str;
        synchronized (this) {
            if (this.f19577e == null) {
                C4866i5 i5Var = this.f18755a;
                String str2 = i5Var.f18952d;
                if (str2 != null) {
                    this.f19577e = str2;
                } else {
                    C4776b bVar = i5Var.f18955g.f18755a.f18954f;
                    this.f19577e = "FA";
                }
            }
            Objects.requireNonNull(this.f19577e, "null reference");
            str = this.f19577e;
        }
        return str;
    }

    /* renamed from: x */
    public final void m3886x(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(m3887w(), i)) {
            Log.println(i, m3887w(), m3889u(false, str, obj, obj2, obj3));
        }
        if (!z2 && i >= 5) {
            Objects.requireNonNull(str, "null reference");
            C4830f5 f5Var = this.f18755a.f18958j;
            if (f5Var == null) {
                Log.println(6, m3887w(), "Scheduler not set. Not logging error/warn");
            } else if (!f5Var.m4273n()) {
                Log.println(6, m3887w(), "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i >= 9) {
                    i = 8;
                }
                f5Var.m4262r(new RunnableC5032w3(this, i, str, obj, obj2, obj3));
            }
        }
    }
}
