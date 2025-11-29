package com.google.zxing.client.result;

import com.tencent.smtt.sdk.WebView;

/* renamed from: com.google.zxing.client.result.h */
/* loaded from: classes4.dex */
public final class C7038h extends AbstractC7047q {

    /* renamed from: a */
    private final String[] f23159a;

    /* renamed from: b */
    private final String[] f23160b;

    /* renamed from: c */
    private final String[] f23161c;

    /* renamed from: d */
    private final String f23162d;

    /* renamed from: e */
    private final String f23163e;

    @Deprecated
    /* renamed from: g */
    public String m46892g() {
        return WebView.SCHEME_MAILTO;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7038h(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7038h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f23159a = strArr;
        this.f23160b = strArr2;
        this.f23161c = strArr3;
        this.f23162d = str;
        this.f23163e = str2;
    }

    @Deprecated
    /* renamed from: a */
    public String m46898a() {
        String[] strArr = this.f23159a;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    /* renamed from: b */
    public String[] m46897b() {
        return this.f23159a;
    }

    /* renamed from: c */
    public String[] m46896c() {
        return this.f23160b;
    }

    /* renamed from: d */
    public String[] m46895d() {
        return this.f23161c;
    }

    /* renamed from: e */
    public String m46894e() {
        return this.f23162d;
    }

    /* renamed from: f */
    public String m46893f() {
        return this.f23163e;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(30);
        m46861a(this.f23159a, sb);
        m46861a(this.f23160b, sb);
        m46861a(this.f23161c, sb);
        m46862a(this.f23162d, sb);
        m46862a(this.f23163e, sb);
        return sb.toString();
    }
}
