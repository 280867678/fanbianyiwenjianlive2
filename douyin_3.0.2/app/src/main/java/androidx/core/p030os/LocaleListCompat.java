package androidx.core.p030os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import java.util.Locale;

/* renamed from: androidx.core.os.f */
/* loaded from: classes.dex */
public final class LocaleListCompat {

    /* renamed from: a */
    private static final LocaleListCompat f3546a = m35513a(new Locale[0]);

    /* renamed from: b */
    private LocaleListInterface f3547b;

    private LocaleListCompat(LocaleListInterface hVar) {
        this.f3547b = hVar;
    }

    @RequiresApi(24)
    @Deprecated
    /* renamed from: a */
    public static LocaleListCompat m35517a(Object obj) {
        return m35518a((LocaleList) obj);
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: a */
    public static LocaleListCompat m35518a(@NonNull LocaleList localeList) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(localeList));
    }

    @Nullable
    /* renamed from: a */
    public Object m35520a() {
        return this.f3547b.mo35498a();
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m35513a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return m35518a(new LocaleList(localeArr));
        }
        return new LocaleListCompat(new LocaleListCompatWrapper(localeArr));
    }

    /* renamed from: a */
    public Locale m35519a(int i) {
        return this.f3547b.mo35497a(i);
    }

    /* renamed from: b */
    public boolean m35512b() {
        return this.f3547b.mo35494b();
    }

    @IntRange(from = 0)
    /* renamed from: c */
    public int m35510c() {
        return this.f3547b.mo35493c();
    }

    @IntRange(from = -1)
    /* renamed from: a */
    public int m35515a(Locale locale) {
        return this.f3547b.mo35496a(locale);
    }

    @NonNull
    /* renamed from: d */
    public String m35509d() {
        return this.f3547b.mo35492d();
    }

    @Nullable
    /* renamed from: a */
    public Locale m35514a(@NonNull String[] strArr) {
        return this.f3547b.mo35495a(strArr);
    }

    @NonNull
    /* renamed from: e */
    public static LocaleListCompat m35508e() {
        return f3546a;
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m35516a(@Nullable String str) {
        Locale locale;
        if (str == null || str.isEmpty()) {
            return m35508e();
        }
        String[] split = str.split(",", -1);
        Locale[] localeArr = new Locale[split.length];
        for (int i = 0; i < localeArr.length; i++) {
            if (Build.VERSION.SDK_INT >= 21) {
                locale = Locale.forLanguageTag(split[i]);
            } else {
                locale = m35511b(split[i]);
            }
            localeArr[i] = locale;
        }
        return m35513a(localeArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Locale m35511b(String str) {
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

    @NonNull
    @Size(min = 1)
    /* renamed from: f */
    public static LocaleListCompat m35507f() {
        return Build.VERSION.SDK_INT >= 24 ? m35518a(LocaleList.getAdjustedDefault()) : m35513a(Locale.getDefault());
    }

    @NonNull
    @Size(min = 1)
    /* renamed from: g */
    public static LocaleListCompat m35506g() {
        return Build.VERSION.SDK_INT >= 24 ? m35518a(LocaleList.getDefault()) : m35513a(Locale.getDefault());
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.f3547b.equals(((LocaleListCompat) obj).f3547b);
    }

    public int hashCode() {
        return this.f3547b.hashCode();
    }

    public String toString() {
        return this.f3547b.toString();
    }
}
