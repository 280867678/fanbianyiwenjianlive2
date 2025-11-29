package androidx.core.p007os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;

/* renamed from: androidx.core.os.LocaleListCompat */
/* loaded from: classes.dex */
public final class LocaleListCompat {

    /* renamed from: a */
    public static final LocaleListCompat f3375a = m39890a(new Locale[0]);

    /* renamed from: b */
    public LocaleListInterface f3376b;

    public LocaleListCompat(LocaleListInterface localeListInterface) {
        this.f3376b = localeListInterface;
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m39892a(@NonNull LocaleList localeList) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(localeList));
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.f3376b.equals(((LocaleListCompat) obj).f3376b);
    }

    public int hashCode() {
        return this.f3376b.hashCode();
    }

    public String toString() {
        return this.f3376b.toString();
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m39890a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return m39892a(new LocaleList(localeArr));
        }
        return new LocaleListCompat(new LocaleListCompatWrapper(localeArr));
    }

    /* renamed from: a */
    public static Locale m39891a(String str) {
        if (str.contains("-")) {
            String[] split = str.split("-", -1);
            if (split.length > 2) {
                return new Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new Locale(split[0]);
            }
        } else if (!str.contains("_")) {
            return new Locale(str);
        } else {
            String[] split2 = str.split("_", -1);
            if (split2.length > 2) {
                return new Locale(split2[0], split2[1], split2[2]);
            }
            if (split2.length > 1) {
                return new Locale(split2[0], split2[1]);
            }
            if (split2.length == 1) {
                return new Locale(split2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }
}
