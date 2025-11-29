package tencent.p558r7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import tencent.p465o7.C3745f3;
import tencent.p465o7.C4042z2;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ya */
/* loaded from: classes.dex */
public abstract class AbstractC5063ya {

    /* renamed from: a */
    public final String f19565a;

    /* renamed from: b */
    public final int f19566b;

    /* renamed from: c */
    public Boolean f19567c;

    /* renamed from: d */
    public Boolean f19568d;

    /* renamed from: e */
    public Long f19569e;

    /* renamed from: f */
    public Long f19570f;

    public AbstractC5063ya(String str, int i) {
        this.f19565a = str;
        this.f19566b = i;
    }

    /* renamed from: d */
    public static Boolean m3902d(BigDecimal bigDecimal, C4042z2 z2Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Objects.requireNonNull(z2Var, "null reference");
        if (z2Var.m5498y()) {
            boolean z = true;
            if (z2Var.m5505D() != 1) {
                if (z2Var.m5505D() == 5) {
                    if (!z2Var.m5506C() || !z2Var.m5507B()) {
                        return null;
                    }
                } else if (!z2Var.m5497z()) {
                    return null;
                }
                int D = z2Var.m5505D();
                if (z2Var.m5505D() == 5) {
                    if (C4883ja.m4137L(z2Var.m5500w()) && C4883ja.m4137L(z2Var.m5501v())) {
                        try {
                            bigDecimal2 = new BigDecimal(z2Var.m5500w());
                            bigDecimal3 = new BigDecimal(z2Var.m5501v());
                            bigDecimal4 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                } else if (!C4883ja.m4137L(z2Var.m5502u())) {
                    return null;
                } else {
                    try {
                        bigDecimal4 = new BigDecimal(z2Var.m5502u());
                        bigDecimal2 = null;
                        bigDecimal3 = null;
                    } catch (NumberFormatException unused2) {
                    }
                }
                if (D == 5) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                } else if (bigDecimal4 == null) {
                    return null;
                }
                int i = D - 1;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4 || bigDecimal2 == null) {
                                return null;
                            }
                            if (bigDecimal.compareTo(bigDecimal2) < 0 || bigDecimal.compareTo(bigDecimal3) > 0) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        } else if (bigDecimal4 == null) {
                            return null;
                        } else {
                            if (d != 0.0d) {
                                if (bigDecimal.compareTo(bigDecimal4.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal4.add(new BigDecimal(d).multiply(new BigDecimal(2)))) >= 0) {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                            if (bigDecimal.compareTo(bigDecimal4) != 0) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    } else if (bigDecimal4 == null) {
                        return null;
                    } else {
                        if (bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                } else if (bigDecimal4 == null) {
                    return null;
                } else {
                    if (bigDecimal.compareTo(bigDecimal4) >= 0) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public static Boolean m3901e(String str, C3745f3 f3Var, C5068z3 z3Var) {
        String str2;
        List<String> list;
        Objects.requireNonNull(f3Var, "null reference");
        if (str == null || !f3Var.m6237A() || f3Var.m6236B() == 1) {
            return null;
        }
        if (f3Var.m6236B() == 7) {
            if (f3Var.m6235s() == 0) {
                return null;
            }
        } else if (!f3Var.m6228z()) {
            return null;
        }
        int B = f3Var.m6236B();
        boolean x = f3Var.m6230x();
        if (x || B == 2 || B == 7) {
            str2 = f3Var.m6232v();
        } else {
            str2 = f3Var.m6232v().toUpperCase(Locale.ENGLISH);
        }
        if (f3Var.m6235s() == 0) {
            list = null;
        } else {
            list = f3Var.m6231w();
            if (!x) {
                ArrayList arrayList = new ArrayList(list.size());
                for (String str3 : list) {
                    arrayList.add(str3.toUpperCase(Locale.ENGLISH));
                }
                list = Collections.unmodifiableList(arrayList);
            }
        }
        String str4 = B == 2 ? str2 : null;
        if (B == 7) {
            if (list == 0 || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!x && B != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (B - 1) {
            case 1:
                if (str4 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str4, true != x ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (z3Var == null) {
                        return null;
                    }
                    z3Var.f19581i.m3908b("Invalid regular expression in REGEXP audience filter. expression", str4);
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* renamed from: f */
    public static Boolean m3900f(long j, C4042z2 z2Var) {
        try {
            return m3902d(new BigDecimal(j), z2Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static Boolean m3899g(String str, C4042z2 z2Var) {
        if (!C4883ja.m4137L(str)) {
            return null;
        }
        try {
            return m3902d(new BigDecimal(str), z2Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static Boolean m3898h(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* renamed from: a */
    public abstract int mo3883a();

    /* renamed from: b */
    public abstract boolean mo3882b();

    /* renamed from: c */
    public abstract boolean mo3881c();
}
