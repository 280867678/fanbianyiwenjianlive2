package androidx.core.text;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class CharSequenceKt {
    public static final boolean isDigitsOnly(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "<this>");
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "<this>");
        return TextUtils.getTrimmedLength(charSequence);
    }
}
