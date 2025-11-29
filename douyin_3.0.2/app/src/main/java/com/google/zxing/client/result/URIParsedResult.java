package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ab */
/* loaded from: classes.dex */
public final class URIParsedResult extends ParsedResult {

    /* renamed from: a */
    private static final Pattern f23742a = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: b */
    private final String f23743b;

    /* renamed from: c */
    private final String f23744c;

    public URIParsedResult(String str, String str2) {
        super(ParsedResultType.URI);
        this.f23743b = m13299a(str);
        this.f23744c = str2;
    }

    /* renamed from: a */
    public String m13300a() {
        return this.f23743b;
    }

    /* renamed from: b */
    public String m13297b() {
        return this.f23744c;
    }

    /* renamed from: c */
    public boolean m13296c() {
        return f23742a.matcher(this.f23743b).find();
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(30);
        m13173a(this.f23744c, sb);
        m13173a(this.f23743b, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static String m13299a(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(58);
        return (indexOf < 0 || m13298a(trim, indexOf)) ? "http://".concat(String.valueOf(trim)) : trim;
    }

    /* renamed from: a */
    private static boolean m13298a(String str, int i) {
        int i2 = i + 1;
        int indexOf = str.indexOf(47, i2);
        if (indexOf < 0) {
            indexOf = str.length();
        }
        return ResultParser.m13165a(str, i2, indexOf - i2);
    }
}
