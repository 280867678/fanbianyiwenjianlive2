package androidx.core.text;

import android.text.Spanned;
import android.text.SpannedString;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class SpannedStringKt {
    public static final /* synthetic */ <T> T[] getSpans(Spanned spanned, int i, int i2) {
        C1907tw.OooO0o0(spanned, "<this>");
        C1907tw.OooO(4, "T");
        throw null;
    }

    public static /* synthetic */ Object[] getSpans$default(Spanned spanned, int i, int i2, int i3, Object obj) {
        int i4 = i3 & 1;
        if ((i3 & 2) != 0) {
            spanned.length();
        }
        C1907tw.OooO0o0(spanned, "<this>");
        C1907tw.OooO(4, "T");
        throw null;
    }

    public static final Spanned toSpanned(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "<this>");
        SpannedString valueOf = SpannedString.valueOf(charSequence);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }
}
