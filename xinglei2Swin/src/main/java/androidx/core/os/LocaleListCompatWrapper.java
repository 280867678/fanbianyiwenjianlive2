package androidx.core.os;

import android.os.Build.VERSION;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

final class LocaleListCompatWrapper implements LocaleListInterface {
    private static final Locale EN_LATN = LocaleListCompat.forLanguageTagCompat("en-Latn");
    private static final Locale LOCALE_AR_XB = new Locale(ArchiveStreamFactory.AR, "XB");
    private static final Locale LOCALE_EN_XA = new Locale("en", "XA");
    private static final Locale[] sEmptyList = new Locale[0];
    private final Locale[] mList;
    @NonNull
    private final String mStringRepresentation;

    @Nullable
    public Object getLocaleList() {
        return null;
    }

    public Locale get(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.mList;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return 0;
    }

    public boolean isEmpty() {
        return this.mList.length == 0;
    }

    public int size() {
        return this.mList.length;
    }

    public int indexOf(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.mList;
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
        obj = ((LocaleListCompatWrapper) obj).mList;
        if (this.mList.length != obj.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr = this.mList;
            if (i >= localeArr.length) {
                return true;
            }
            if (!localeArr[i].equals(obj[i])) {
                return false;
            }
            i++;
        }
    }

    public int hashCode() {
        int i = 1;
        int i2 = 0;
        while (true) {
            Locale[] localeArr = this.mList;
            if (i2 >= localeArr.length) {
                return i;
            }
            i = (i * 31) + localeArr[i2].hashCode();
            i2++;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.mList;
            if (i < localeArr.length) {
                stringBuilder.append(localeArr[i]);
                if (i < this.mList.length - 1) {
                    stringBuilder.append(',');
                }
                i++;
            } else {
                stringBuilder.append("]");
                return stringBuilder.toString();
            }
        }
    }

    public String toLanguageTags() {
        return this.mStringRepresentation;
    }

    LocaleListCompatWrapper(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.mList = sEmptyList;
            this.mStringRepresentation = "";
            return;
        }
        Locale[] localeArr2 = new Locale[localeArr.length];
        HashSet hashSet = new HashSet();
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        while (i < localeArr.length) {
            Locale locale = localeArr[i];
            String str = "list[";
            StringBuilder stringBuilder2;
            if (locale == null) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(i);
                stringBuilder2.append("] is null");
                throw new NullPointerException(stringBuilder2.toString());
            } else if (hashSet.contains(locale)) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(i);
                stringBuilder2.append("] is a repetition");
                throw new IllegalArgumentException(stringBuilder2.toString());
            } else {
                locale = (Locale) locale.clone();
                localeArr2[i] = locale;
                toLanguageTag(stringBuilder, locale);
                if (i < localeArr.length - 1) {
                    stringBuilder.append(',');
                }
                hashSet.add(locale);
                i++;
            }
        }
        this.mList = localeArr2;
        this.mStringRepresentation = stringBuilder.toString();
    }

    @VisibleForTesting
    static void toLanguageTag(StringBuilder stringBuilder, Locale locale) {
        stringBuilder.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            stringBuilder.append('-');
            stringBuilder.append(locale.getCountry());
        }
    }

    private static String getLikelyScript(Locale locale) {
        String str = "";
        if (VERSION.SDK_INT >= 21) {
            locale = locale.getScript();
            if (!locale.isEmpty()) {
                return locale;
            }
        }
        return str;
    }

    private static boolean isPseudoLocale(Locale locale) {
        if (!LOCALE_EN_XA.equals(locale)) {
            if (LOCALE_AR_XB.equals(locale) == null) {
                return null;
            }
        }
        return true;
    }

    @IntRange(from = 0, to = 1)
    private static int matchScore(Locale locale, Locale locale2) {
        int i = 1;
        if (locale.equals(locale2)) {
            return 1;
        }
        if (locale.getLanguage().equals(locale2.getLanguage()) && !isPseudoLocale(locale)) {
            if (!isPseudoLocale(locale2)) {
                String likelyScript = getLikelyScript(locale);
                if (!likelyScript.isEmpty()) {
                    return likelyScript.equals(getLikelyScript(locale2));
                }
                locale = locale.getCountry();
                if (!locale.isEmpty()) {
                    if (locale.equals(locale2.getCountry()) == null) {
                        i = 0;
                    }
                }
                return i;
            }
        }
        return 0;
    }

    private int findFirstMatchIndex(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.mList;
            if (i >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (matchScore(locale, localeArr[i]) > 0) {
                return i;
            }
            i++;
        }
    }

    private int computeFirstMatchIndex(Collection<String> collection, boolean z) {
        Locale[] localeArr = this.mList;
        if (localeArr.length == 1) {
            return 0;
        }
        if (localeArr.length == 0) {
            return -1;
        }
        boolean findFirstMatchIndex;
        if (z) {
            z = findFirstMatchIndex(EN_LATN);
            if (!z) {
                return 0;
            }
            if (z < true) {
                for (String forLanguageTagCompat : collection) {
                    findFirstMatchIndex = findFirstMatchIndex(LocaleListCompat.forLanguageTagCompat(forLanguageTagCompat));
                    if (!findFirstMatchIndex) {
                        return 0;
                    }
                    if (findFirstMatchIndex < z) {
                        z = findFirstMatchIndex;
                    }
                }
                if (!z) {
                    return 0;
                }
                return z;
            }
        }
        z = true;
        while (collection.hasNext()) {
            findFirstMatchIndex = findFirstMatchIndex(LocaleListCompat.forLanguageTagCompat(forLanguageTagCompat));
            if (!findFirstMatchIndex) {
                return 0;
            }
            if (findFirstMatchIndex < z) {
                z = findFirstMatchIndex;
            }
        }
        if (!z) {
            return z;
        }
        return 0;
    }

    private Locale computeFirstMatch(Collection<String> collection, boolean z) {
        collection = computeFirstMatchIndex(collection, z);
        if (collection == true) {
            return null;
        }
        return this.mList[collection];
    }

    public Locale getFirstMatch(@NonNull String[] strArr) {
        return computeFirstMatch(Arrays.asList(strArr), false);
    }
}
