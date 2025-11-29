package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.zxing.Result;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.i */
/* loaded from: classes.dex */
public final class EmailAddressResultParser extends ResultParser {

    /* renamed from: a */
    private static final Pattern f23811a = Pattern.compile(",");

    /* renamed from: a */
    public EmailAddressParsedResult mo13138b(Result kVar) {
        String str;
        String str2;
        String[] strArr;
        String str3;
        String c = m13157c(kVar);
        String[] strArr2 = null;
        if (c.startsWith("mailto:") || c.startsWith("MAILTO:")) {
            String substring = c.substring(7);
            int indexOf = substring.indexOf(63);
            if (indexOf >= 0) {
                substring = substring.substring(0, indexOf);
            }
            try {
                String e = m13153e(substring);
                String[] split = !e.isEmpty() ? f23811a.split(e) : null;
                Map<String, String> d = m13154d(c);
                if (d != null) {
                    if (split == null && (str3 = d.get("to")) != null) {
                        split = f23811a.split(str3);
                    }
                    String str4 = d.get("cc");
                    strArr = str4 != null ? f23811a.split(str4) : null;
                    String str5 = d.get("bcc");
                    if (str5 != null) {
                        strArr2 = f23811a.split(str5);
                    }
                    str2 = d.get("subject");
                    str = d.get(TtmlNode.f17436c);
                } else {
                    split = split;
                    strArr = null;
                    strArr2 = null;
                    str2 = null;
                    str = null;
                }
                return new EmailAddressParsedResult(split, strArr, strArr2, str2, str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else if (!EmailDoCoMoResultParser.m13202a(c)) {
            return null;
        } else {
            return new EmailAddressParsedResult(c);
        }
    }
}
