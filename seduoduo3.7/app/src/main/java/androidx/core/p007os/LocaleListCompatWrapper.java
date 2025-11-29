package androidx.core.p007os;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: androidx.core.os.LocaleListCompatWrapper */
/* loaded from: classes.dex */
public final class LocaleListCompatWrapper implements LocaleListInterface {

    /* renamed from: a */
    public static final Locale[] f3377a = new Locale[0];

    /* renamed from: b */
    public static final Locale f3378b = new Locale("en", "XA");

    /* renamed from: c */
    public static final Locale f3379c = new Locale("ar", "XB");

    /* renamed from: d */
    public static final Locale f3380d = LocaleListCompat.m39891a("en-Latn");

    /* renamed from: e */
    public final Locale[] f3381e;
    @NonNull

    /* renamed from: f */
    public final String f3382f;

    public LocaleListCompatWrapper(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f3381e = f3377a;
            this.f3382f = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < localeArr.length; i++) {
            Locale locale = localeArr[i];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    m39889a(sb, locale2);
                    if (i < localeArr.length - 1) {
                        sb.append(',');
                    }
                    hashSet.add(locale2);
                }
            } else {
                throw new NullPointerException("list[" + i + "] is null");
            }
        }
        this.f3381e = (Locale[]) arrayList.toArray(new Locale[arrayList.size()]);
        this.f3382f = sb.toString();
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m39889a(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb.append('-');
            sb.append(locale.getCountry());
        }
    }

    @Override // androidx.core.p007os.LocaleListInterface
    @Nullable
    /* renamed from: a */
    public Object mo39888a() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocaleListCompatWrapper)) {
            return false;
        }
        Locale[] localeArr = ((LocaleListCompatWrapper) obj).f3381e;
        if (this.f3381e.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.f3381e;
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
            Locale[] localeArr = this.f3381e;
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
            Locale[] localeArr = this.f3381e;
            if (i < localeArr.length) {
                sb.append(localeArr[i]);
                if (i < this.f3381e.length - 1) {
                    sb.append(',');
                }
                i++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
