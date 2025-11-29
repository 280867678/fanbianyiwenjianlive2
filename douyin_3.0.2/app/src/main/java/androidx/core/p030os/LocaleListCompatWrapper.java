package androidx.core.p030os;

import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: androidx.core.os.g */
/* loaded from: classes.dex */
final class LocaleListCompatWrapper implements LocaleListInterface {

    /* renamed from: c */
    private static final Locale[] f3548c = new Locale[0];

    /* renamed from: d */
    private static final Locale f3549d = new Locale("en", "XA");

    /* renamed from: e */
    private static final Locale f3550e = new Locale("ar", "XB");

    /* renamed from: f */
    private static final Locale f3551f = LocaleListCompat.m35511b("en-Latn");

    /* renamed from: a */
    private final Locale[] f3552a;
    @NonNull

    /* renamed from: b */
    private final String f3553b;

    @Override // androidx.core.p030os.LocaleListInterface
    @Nullable
    /* renamed from: a */
    public Object mo35498a() {
        return null;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public Locale mo35497a(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.f3552a;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return null;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: b */
    public boolean mo35494b() {
        return this.f3552a.length == 0;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: c */
    public int mo35493c() {
        return this.f3552a.length;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public int mo35496a(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f3552a;
            if (i >= localeArr.length) {
                return -1;
            }
            if (localeArr[i].equals(locale)) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocaleListCompatWrapper)) {
            return false;
        }
        Locale[] localeArr = ((LocaleListCompatWrapper) obj).f3552a;
        if (this.f3552a.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.f3552a;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    public int hashCode() {
        int i = 1;
        int i2 = 0;
        while (true) {
            Locale[] localeArr = this.f3552a;
            if (i2 >= localeArr.length) {
                return i;
            }
            i = (i * 31) + localeArr[i2].hashCode();
            i2++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f3552a;
            if (i < localeArr.length) {
                sb.append(localeArr[i]);
                if (i < this.f3552a.length - 1) {
                    sb.append(',');
                }
                i++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: d */
    public String mo35492d() {
        return this.f3553b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocaleListCompatWrapper(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f3552a = f3548c;
            this.f3553b = "";
            return;
        }
        Locale[] localeArr2 = new Locale[localeArr.length];
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < localeArr.length; i++) {
            Locale locale = localeArr[i];
            if (locale == null) {
                throw new NullPointerException("list[" + i + "] is null");
            } else if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                localeArr2[i] = locale2;
                m35505a(sb, locale2);
                if (i < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            } else {
                throw new IllegalArgumentException("list[" + i + "] is a repetition");
            }
        }
        this.f3552a = localeArr2;
        this.f3553b = sb.toString();
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m35505a(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb.append('-');
            sb.append(locale.getCountry());
        }
    }

    /* renamed from: b */
    private static String m35501b(Locale locale) {
        if (Build.VERSION.SDK_INT < 21) {
            return "";
        }
        String script = locale.getScript();
        return !script.isEmpty() ? script : "";
    }

    /* renamed from: c */
    private static boolean m35500c(Locale locale) {
        return f3549d.equals(locale) || f3550e.equals(locale);
    }

    @IntRange(from = 0, m38905to = 1)
    /* renamed from: a */
    private static int m35503a(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || m35500c(locale) || m35500c(locale2)) {
            return 0;
        }
        String b = m35501b(locale);
        if (!b.isEmpty()) {
            return b.equals(m35501b(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        return (country.isEmpty() || country.equals(locale2.getCountry())) ? 1 : 0;
    }

    /* renamed from: d */
    private int m35499d(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f3552a;
            if (i >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (m35503a(locale, localeArr[i]) > 0) {
                return i;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r6 < Integer.MAX_VALUE) goto L_0x0021;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m35504a(java.util.Collection<java.lang.String> r5, boolean r6) {
        /*
            r4 = this;
            java.util.Locale[] r0 = r4.f3552a
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x0008
            return r2
        L_0x0008:
            int r0 = r0.length
            if (r0 != 0) goto L_0x000d
            r5 = -1
            return r5
        L_0x000d:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == 0) goto L_0x001e
            java.util.Locale r6 = androidx.core.p030os.LocaleListCompatWrapper.f3551f
            int r6 = r4.m35499d(r6)
            if (r6 != 0) goto L_0x001b
            return r2
        L_0x001b:
            if (r6 >= r0) goto L_0x001e
            goto L_0x0021
        L_0x001e:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L_0x0021:
            java.util.Iterator r5 = r5.iterator()
        L_0x0025:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0040
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Locale r1 = androidx.core.p030os.LocaleListCompat.m35511b(r1)
            int r1 = r4.m35499d(r1)
            if (r1 != 0) goto L_0x003c
            return r2
        L_0x003c:
            if (r1 >= r6) goto L_0x0025
            r6 = r1
            goto L_0x0025
        L_0x0040:
            if (r6 != r0) goto L_0x0043
            return r2
        L_0x0043:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.p030os.LocaleListCompatWrapper.m35504a(java.util.Collection, boolean):int");
    }

    /* renamed from: b */
    private Locale m35502b(Collection<String> collection, boolean z) {
        int a = m35504a(collection, z);
        if (a == -1) {
            return null;
        }
        return this.f3552a[a];
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public Locale mo35495a(@NonNull String[] strArr) {
        return m35502b(Arrays.asList(strArr), false);
    }
}
