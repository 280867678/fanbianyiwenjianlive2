package android.support.p019v4.p021os;

import android.support.annotation.RestrictTo;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Locale;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.v4.os.LocaleHelper */
/* loaded from: classes3.dex */
final class LocaleHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Locale forLanguageTag(String str) {
        if (str.contains(C16737c.f52603s)) {
            String[] split = str.split(C16737c.f52603s, -1);
            if (split.length > 2) {
                return new Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new Locale(split[0]);
            }
        } else if (!str.contains(AbstractC17582d.f55805a)) {
            return new Locale(str);
        } else {
            String[] split2 = str.split(AbstractC17582d.f55805a, -1);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String toLanguageTag(Locale locale) {
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb.append(C16737c.f52603s);
            sb.append(locale.getCountry());
        }
        return sb.toString();
    }

    private LocaleHelper() {
    }
}
