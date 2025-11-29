package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* compiled from: URIParsedResult.java */
/* loaded from: classes.dex */
public final class b0 extends q {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f7312d = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: b  reason: collision with root package name */
    private final String f7313b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7314c;

    public b0(String str, String str2) {
        super(ParsedResultType.URI);
        this.f7313b = a(str);
        this.f7314c = str2;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(30);
        q.a(this.f7314c, sb);
        q.a(this.f7313b, sb);
        return sb.toString();
    }

    public String c() {
        return this.f7314c;
    }

    public String d() {
        return this.f7313b;
    }

    public boolean e() {
        return f7312d.matcher(this.f7313b).find();
    }

    private static String a(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(58);
        return (indexOf < 0 || a(trim, indexOf)) ? "http://".concat(String.valueOf(trim)) : trim;
    }

    private static boolean a(String str, int i) {
        int i2 = i + 1;
        int indexOf = str.indexOf(47, i2);
        if (indexOf < 0) {
            indexOf = str.length();
        }
        return t.a(str, i2, indexOf - i2);
    }
}
