package android.support.p019v4.p021os;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0250x;
import android.support.annotation.RestrictTo;
import java.util.Locale;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.v4.os.LocaleListInterface */
/* loaded from: classes3.dex */
interface LocaleListInterface {
    boolean equals(Object obj);

    Locale get(int i);

    @AbstractC0209ag
    Locale getFirstMatch(String[] strArr);

    Object getLocaleList();

    int hashCode();

    @AbstractC0250x(m72204a = -1)
    int indexOf(Locale locale);

    boolean isEmpty();

    void setLocaleList(@AbstractC0208af Locale... localeArr);

    @AbstractC0250x(m72204a = 0)
    int size();

    String toLanguageTags();

    String toString();
}
