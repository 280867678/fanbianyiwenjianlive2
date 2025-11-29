package com.google.zxing.client.result;

import kotlin.text.C19749ac;

/* renamed from: com.google.zxing.client.result.v */
/* loaded from: classes4.dex */
public final class C7052v extends AbstractC7047q {

    /* renamed from: a */
    private final String[] f23198a;

    /* renamed from: b */
    private final String[] f23199b;

    /* renamed from: c */
    private final String f23200c;

    /* renamed from: d */
    private final String f23201d;

    public C7052v(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f23198a = new String[]{str};
        this.f23199b = new String[]{str2};
        this.f23200c = str3;
        this.f23201d = str4;
    }

    public C7052v(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f23198a = strArr;
        this.f23199b = strArr2;
        this.f23200c = str;
        this.f23201d = str2;
    }

    /* renamed from: a */
    public String m46839a() {
        StringBuilder sb = new StringBuilder();
        sb.append("sms:");
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f23198a.length; i++) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(',');
            }
            sb.append(this.f23198a[i]);
            String[] strArr = this.f23199b;
            if (!(strArr == null || strArr[i] == null)) {
                sb.append(";via=");
                sb.append(this.f23199b[i]);
            }
        }
        boolean z3 = this.f23201d != null;
        if (this.f23200c != null) {
            z = true;
        }
        if (z3 || z) {
            sb.append('?');
            if (z3) {
                sb.append("body=");
                sb.append(this.f23201d);
            }
            if (z) {
                if (z3) {
                    sb.append(C19749ac.f60353c);
                }
                sb.append("subject=");
                sb.append(this.f23200c);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public String[] m46838b() {
        return this.f23198a;
    }

    /* renamed from: c */
    public String[] m46837c() {
        return this.f23199b;
    }

    /* renamed from: d */
    public String m46836d() {
        return this.f23200c;
    }

    /* renamed from: e */
    public String m46835e() {
        return this.f23201d;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(100);
        m46861a(this.f23198a, sb);
        m46862a(this.f23200c, sb);
        m46862a(this.f23201d, sb);
        return sb.toString();
    }
}
