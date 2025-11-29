package androidx.core.p033os;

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
    private static final LocaleListCompat f4920a = m39285a(new Locale[0]);

    /* renamed from: b */
    private LocaleListInterface f4921b;

    private LocaleListCompat(LocaleListInterface hVar) {
        this.f4921b = hVar;
    }

    @RequiresApi(24)
    @Deprecated
    /* renamed from: a */
    public static LocaleListCompat m39289a(Object obj) {
        return m39290a((LocaleList) obj);
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: a */
    public static LocaleListCompat m39290a(@NonNull LocaleList localeList) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(localeList));
    }

    @Nullable
    /* renamed from: a */
    public Object m39292a() {
        return this.f4921b.mo39270a();
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m39285a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return m39290a(new LocaleList(localeArr));
        }
        return new LocaleListCompat(new LocaleListCompatWrapper(localeArr));
    }

    /* renamed from: a */
    public Locale m39291a(int i) {
        return this.f4921b.mo39269a(i);
    }

    /* renamed from: b */
    public boolean m39284b() {
        return this.f4921b.mo39266b();
    }

    @IntRange(from = 0)
    /* renamed from: c */
    public int m39282c() {
        return this.f4921b.mo39265c();
    }

    @IntRange(from = -1)
    /* renamed from: a */
    public int m39287a(Locale locale) {
        return this.f4921b.mo39268a(locale);
    }

    @NonNull
    /* renamed from: d */
    public String m39281d() {
        return this.f4921b.mo39264d();
    }

    @Nullable
    /* renamed from: a */
    public Locale m39286a(@NonNull String[] strArr) {
        return this.f4921b.mo39267a(strArr);
    }

    @NonNull
    /* renamed from: e */
    public static LocaleListCompat m39280e() {
        return f4920a;
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m39288a(@Nullable String str) {
        Locale locale;
        if (str == null || str.isEmpty()) {
            return m39280e();
        }
        String[] split = str.split(",", -1);
        Locale[] localeArr = new Locale[split.length];
        for (int i = 0; i < localeArr.length; i++) {
            if (Build.VERSION.SDK_INT >= 21) {
                locale = Locale.forLanguageTag(split[i]);
            } else {
                locale = m39283b(split[i]);
            }
            localeArr[i] = locale;
        }
        return m39285a(localeArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Locale m39283b(String str) {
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
    public static LocaleListCompat m39279f() {
        return Build.VERSION.SDK_INT >= 24 ? m39290a(LocaleList.getAdjustedDefault()) : m39285a(Locale.getDefault());
    }

    @NonNull
    @Size(min = 1)
    /* renamed from: g */
    public static LocaleListCompat m39278g() {
        return Build.VERSION.SDK_INT >= 24 ? m39290a(LocaleList.getDefault()) : m39285a(Locale.getDefault());
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.f4921b.equals(((LocaleListCompat) obj).f4921b);
    }

    public int hashCode() {
        return this.f4921b.hashCode();
    }

    public String toString() {
        return this.f4921b.toString();
    }
}
