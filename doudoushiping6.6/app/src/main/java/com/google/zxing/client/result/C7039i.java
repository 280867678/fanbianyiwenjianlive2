package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.zxing.C7107k;
import com.tencent.smtt.sdk.WebView;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.i */
/* loaded from: classes4.dex */
public final class C7039i extends AbstractC7050t {

    /* renamed from: b */
    private static final Pattern f23164b = Pattern.compile(C16737c.f52602r);

    /* renamed from: a */
    public C7038h mo46827b(C7107k kVar) {
        String str;
        String str2;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String str3;
        String c = m46846c(kVar);
        String[] strArr4 = null;
        if (c.startsWith(WebView.SCHEME_MAILTO) || c.startsWith("MAILTO:")) {
            String substring = c.substring(7);
            int indexOf = substring.indexOf(63);
            if (indexOf >= 0) {
                substring = substring.substring(0, indexOf);
            }
            try {
                String e = m46842e(substring);
                String[] split = !e.isEmpty() ? f23164b.split(e) : null;
                Map<String, String> d = m46843d(c);
                if (d != null) {
                    if (split == null && (str3 = d.get("to")) != null) {
                        split = f23164b.split(str3);
                    }
                    String str4 = d.get("cc");
                    String[] split2 = str4 != null ? f23164b.split(str4) : null;
                    String str5 = d.get("bcc");
                    if (str5 != null) {
                        strArr4 = f23164b.split(str5);
                    }
                    str2 = d.get("subject");
                    str = d.get(C6639b.f21507c);
                    strArr3 = split;
                    strArr = strArr4;
                    strArr2 = split2;
                } else {
                    strArr3 = split;
                    strArr2 = null;
                    strArr = null;
                    str2 = null;
                    str = null;
                }
                return new C7038h(strArr3, strArr2, strArr, str2, str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else if (!C7040j.m46889a(c)) {
            return null;
        } else {
            return new C7038h(c);
        }
    }
}
