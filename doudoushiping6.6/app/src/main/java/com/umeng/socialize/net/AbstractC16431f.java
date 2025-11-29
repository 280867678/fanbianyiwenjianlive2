package com.umeng.socialize.net;

import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p421e.p423b.C16316b;

/* renamed from: com.umeng.socialize.net.f */
/* loaded from: classes5.dex */
public abstract class AbstractC16431f extends URequest {
    public AbstractC16431f(String str) {
        super(str);
    }

    /* renamed from: a */
    public String m22835a(String str, String str2, String str3, String str4) {
        String lowerCase = C16316b.m23250a("" + str + str3 + str4 + "edafw2436ef8a3t4" + str2).toLowerCase();
        String substring = lowerCase.substring(lowerCase.length() + (-6));
        String substring2 = substring.substring(0, 4);
        StringBuilder sb = new StringBuilder();
        sb.append(substring);
        sb.append(substring2);
        String lowerCase2 = C16316b.m23250a(sb.toString().toString()).toLowerCase();
        String substring3 = lowerCase2.substring(lowerCase2.length() - 1);
        return substring + substring3;
    }

    /* renamed from: e */
    public String m22834e() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }
}
