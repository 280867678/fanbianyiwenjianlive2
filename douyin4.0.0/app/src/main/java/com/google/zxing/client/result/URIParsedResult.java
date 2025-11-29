package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ab */
/* loaded from: classes2.dex */
public final class URIParsedResult extends ParsedResult {

    /* renamed from: a */
    private static final Pattern f25768a = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: b */
    private final String f25769b;

    /* renamed from: c */
    private final String f25770c;

    public URIParsedResult(String str, String str2) {
        super(ParsedResultType.URI);
        this.f25769b = m15884a(str);
        this.f25770c = str2;
    }

    /* renamed from: a */
    public String m15885a() {
        return this.f25769b;
    }

    /* renamed from: b */
    public String m15882b() {
        return this.f25770c;
    }

    /* renamed from: c */
    public boolean m15881c() {
        return f25768a.matcher(this.f25769b).find();
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(30);
        m15758a(this.f25770c, sb);
        m15758a(this.f25769b, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static String m15884a(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(58);
        return (indexOf < 0 || m15883a(trim, indexOf)) ? "http://".concat(String.valueOf(trim)) : trim;
    }

    /* renamed from: a */
    private static boolean m15883a(String str, int i) {
        int i2 = i + 1;
        int indexOf = str.indexOf(47, i2);
        if (indexOf < 0) {
            indexOf = str.length();
        }
        return ResultParser.m15750a(str, i2, indexOf - i2);
    }
}
