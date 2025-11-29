package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import java.util.Locale;

/* compiled from: LocaleListCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    private static final f f995b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    private h f996a;

    private f(h hVar) {
        this.f996a = hVar;
    }

    @RequiresApi(24)
    @Deprecated
    public static f a(Object obj) {
        return a((LocaleList) obj);
    }

    @NonNull
    @Size(min = 1)
    public static f e() {
        return Build.VERSION.SDK_INT >= 24 ? a(LocaleList.getAdjustedDefault()) : a(Locale.getDefault());
    }

    @NonNull
    @Size(min = 1)
    public static f f() {
        return Build.VERSION.SDK_INT >= 24 ? a(LocaleList.getDefault()) : a(Locale.getDefault());
    }

    @NonNull
    public static f g() {
        return f995b;
    }

    @IntRange(from = 0)
    public int b() {
        return this.f996a.size();
    }

    @NonNull
    public String c() {
        return this.f996a.a();
    }

    @Nullable
    public Object d() {
        return this.f996a.b();
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && this.f996a.equals(((f) obj).f996a);
    }

    public int hashCode() {
        return this.f996a.hashCode();
    }

    public String toString() {
        return this.f996a.toString();
    }

    @NonNull
    @RequiresApi(24)
    public static f a(@NonNull LocaleList localeList) {
        return new f(new i(localeList));
    }

    @NonNull
    public static f b(@Nullable String str) {
        Locale locale;
        if (str == null || str.isEmpty()) {
            return g();
        }
        String[] split = str.split(",", -1);
        Locale[] localeArr = new Locale[split.length];
        for (int i = 0; i < localeArr.length; i++) {
            if (Build.VERSION.SDK_INT >= 21) {
                locale = Locale.forLanguageTag(split[i]);
            } else {
                locale = a(split[i]);
            }
            localeArr[i] = locale;
        }
        return a(localeArr);
    }

    @NonNull
    public static f a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a(new LocaleList(localeArr));
        }
        return new f(new g(localeArr));
    }

    public Locale a(int i) {
        return this.f996a.get(i);
    }

    public boolean a() {
        return this.f996a.isEmpty();
    }

    @IntRange(from = -1)
    public int a(Locale locale) {
        return this.f996a.a(locale);
    }

    @Nullable
    public Locale a(@NonNull String[] strArr) {
        return this.f996a.a(strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Locale a(String str) {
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
