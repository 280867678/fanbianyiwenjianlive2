package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.hy */
/* loaded from: classes5.dex */
public class C1480hy {
    public static final <T> void OooO00o(Appendable appendable, T t, AbstractC2015wv<? super T, ? extends CharSequence> wvVar) {
        C1907tw.OooO0o0(appendable, "$this$appendElement");
        if (wvVar != null) {
            appendable.append(wvVar.invoke(t));
            return;
        }
        if (t != null ? t instanceof CharSequence : true) {
            appendable.append((CharSequence) t);
        } else if (t instanceof Character) {
            appendable.append(((Character) t).charValue());
        } else {
            appendable.append(String.valueOf(t));
        }
    }
}
