package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ab */
/* loaded from: classes4.dex */
public final class C7023ab extends AbstractC7047q {

    /* renamed from: a */
    private final String f23094a;

    /* renamed from: b */
    private final String f23095b;

    public C7023ab(String str, String str2) {
        super(ParsedResultType.URI);
        this.f23094a = m46987a(str);
        this.f23095b = str2;
    }

    /* renamed from: a */
    public String m46988a() {
        return this.f23094a;
    }

    /* renamed from: b */
    public String m46985b() {
        return this.f23095b;
    }

    @Deprecated
    /* renamed from: c */
    public boolean m46984c() {
        return C7024ac.m46982a(this.f23094a);
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(30);
        m46862a(this.f23095b, sb);
        m46862a(this.f23094a, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static String m46987a(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(58);
        return (indexOf < 0 || m46986a(trim, indexOf)) ? "http://".concat(String.valueOf(trim)) : trim;
    }

    /* renamed from: a */
    private static boolean m46986a(String str, int i) {
        int i2 = i + 1;
        int indexOf = str.indexOf(47, i2);
        if (indexOf < 0) {
            indexOf = str.length();
        }
        return AbstractC7050t.m46854a(str, i2, indexOf - i2);
    }
}
