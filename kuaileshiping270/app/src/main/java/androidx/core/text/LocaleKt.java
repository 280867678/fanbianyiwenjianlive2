package androidx.core.text;

import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class LocaleKt {
    @RequiresApi(17)
    public static final int getLayoutDirection(Locale locale) {
        C1907tw.OooO0o0(locale, "<this>");
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
