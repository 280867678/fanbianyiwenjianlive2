package androidx.core.text;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class StringKt {
    public static final String htmlEncode(String str) {
        C1907tw.OooO0o0(str, "<this>");
        String htmlEncode = TextUtils.htmlEncode(str);
        C1907tw.OooO0Oo(htmlEncode, "htmlEncode(this)");
        return htmlEncode;
    }
}
