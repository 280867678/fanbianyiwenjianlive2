package com.google.zxing.client.result;

/* compiled from: EmailAddressParsedResult.java */
/* loaded from: classes.dex */
public final class h extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String[] f7324b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f7325c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f7326d;
    private final String e;
    private final String f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(30);
        q.a(this.f7324b, sb);
        q.a(this.f7325c, sb);
        q.a(this.f7326d, sb);
        q.a(this.e, sb);
        q.a(this.f, sb);
        return sb.toString();
    }

    public String[] c() {
        return this.f7326d;
    }

    public String d() {
        return this.f;
    }

    public String[] e() {
        return this.f7325c;
    }

    @Deprecated
    public String f() {
        String[] strArr = this.f7324b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    public String g() {
        return "mailto:";
    }

    public String h() {
        return this.e;
    }

    public String[] i() {
        return this.f7324b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f7324b = strArr;
        this.f7325c = strArr2;
        this.f7326d = strArr3;
        this.e = str;
        this.f = str2;
    }
}
