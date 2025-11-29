package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.ttml.b;
import com.google.zxing.k;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: EmailAddressResultParser.java */
/* loaded from: classes.dex */
public final class i extends t {
    private static final Pattern f = Pattern.compile(",");

    @Override // com.google.zxing.client.result.t
    public h a(k kVar) {
        String str;
        String str2;
        String[] strArr;
        String str3;
        String b2 = t.b(kVar);
        String[] strArr2 = null;
        if (b2.startsWith("mailto:") || b2.startsWith("MAILTO:")) {
            String substring = b2.substring(7);
            int indexOf = substring.indexOf(63);
            if (indexOf >= 0) {
                substring = substring.substring(0, indexOf);
            }
            try {
                String d2 = t.d(substring);
                String[] split = !d2.isEmpty() ? f.split(d2) : null;
                Map<String, String> b3 = t.b(b2);
                if (b3 != null) {
                    if (split == null && (str3 = b3.get("to")) != null) {
                        split = f.split(str3);
                    }
                    String str4 = b3.get("cc");
                    strArr = str4 != null ? f.split(str4) : null;
                    String str5 = b3.get("bcc");
                    if (str5 != null) {
                        strArr2 = f.split(str5);
                    }
                    str2 = b3.get("subject");
                    str = b3.get(b.n);
                } else {
                    split = split;
                    strArr = null;
                    strArr2 = null;
                    str2 = null;
                    str = null;
                }
                return new h(split, strArr, strArr2, str2, str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else if (!j.e(b2)) {
            return null;
        } else {
            return new h(b2);
        }
    }
}
