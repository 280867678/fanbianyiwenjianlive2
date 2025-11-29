package androidx.core.os;

import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: LocaleListCompatWrapper.java */
/* loaded from: classes.dex */
final class g implements h {

    /* renamed from: c  reason: collision with root package name */
    private static final Locale[] f997c = new Locale[0];

    /* renamed from: d  reason: collision with root package name */
    private static final Locale f998d = new Locale("en", "XA");
    private static final Locale e = new Locale("ar", "XB");
    private static final Locale f = f.a("en-Latn");

    /* renamed from: a  reason: collision with root package name */
    private final Locale[] f999a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f1000b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f999a = f997c;
            this.f1000b = "";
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
                a(sb, locale2);
                if (i < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            } else {
                throw new IllegalArgumentException("list[" + i + "] is a repetition");
            }
        }
        this.f999a = localeArr2;
        this.f1000b = sb.toString();
    }

    private int b(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f999a;
            if (i >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (a(locale, localeArr[i]) > 0) {
                return i;
            }
            i++;
        }
    }

    private static String c(Locale locale) {
        if (Build.VERSION.SDK_INT >= 21) {
            String script = locale.getScript();
            if (!script.isEmpty()) {
                return script;
            }
        }
        return "";
    }

    private static boolean d(Locale locale) {
        return f998d.equals(locale) || e.equals(locale);
    }

    @Override // androidx.core.os.h
    public int a(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f999a;
            if (i >= localeArr.length) {
                return -1;
            }
            if (localeArr[i].equals(locale)) {
                return i;
            }
            i++;
        }
    }

    @Override // androidx.core.os.h
    @Nullable
    public Object b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        Locale[] localeArr = ((g) obj).f999a;
        if (this.f999a.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.f999a;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    @Override // androidx.core.os.h
    public Locale get(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.f999a;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return null;
    }

    public int hashCode() {
        int i = 1;
        int i2 = 0;
        while (true) {
            Locale[] localeArr = this.f999a;
            if (i2 >= localeArr.length) {
                return i;
            }
            i = (i * 31) + localeArr[i2].hashCode();
            i2++;
        }
    }

    @Override // androidx.core.os.h
    public boolean isEmpty() {
        return this.f999a.length == 0;
    }

    @Override // androidx.core.os.h
    public int size() {
        return this.f999a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.f999a;
            if (i < localeArr.length) {
                sb.append(localeArr[i]);
                if (i < this.f999a.length - 1) {
                    sb.append(',');
                }
                i++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r6 < Integer.MAX_VALUE) goto L_0x0021;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int b(java.util.Collection<java.lang.String> r5, boolean r6) {
        /*
            r4 = this;
            java.util.Locale[] r0 = r4.f999a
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
            java.util.Locale r6 = androidx.core.os.g.f
            int r6 = r4.b(r6)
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
            java.util.Locale r1 = androidx.core.os.f.a(r1)
            int r1 = r4.b(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.g.b(java.util.Collection, boolean):int");
    }

    @Override // androidx.core.os.h
    public String a() {
        return this.f1000b;
    }

    @VisibleForTesting
    static void a(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb.append('-');
            sb.append(locale.getCountry());
        }
    }

    @IntRange(from = 0, to = 1)
    private static int a(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || d(locale) || d(locale2)) {
            return 0;
        }
        String c2 = c(locale);
        if (!c2.isEmpty()) {
            return c2.equals(c(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        return (country.isEmpty() || country.equals(locale2.getCountry())) ? 1 : 0;
    }

    private Locale a(Collection<String> collection, boolean z) {
        int b2 = b(collection, z);
        if (b2 == -1) {
            return null;
        }
        return this.f999a[b2];
    }

    @Override // androidx.core.os.h
    public Locale a(@NonNull String[] strArr) {
        return a((Collection<String>) Arrays.asList(strArr), false);
    }
}
