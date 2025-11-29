package com.google.zxing.client.result;

import kotlin.text.Typography;

/* renamed from: com.google.zxing.client.result.v */
/* loaded from: classes.dex */
public final class SMSParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f23844a;

    /* renamed from: b */
    private final String[] f23845b;

    /* renamed from: c */
    private final String f23846c;

    /* renamed from: d */
    private final String f23847d;

    public SMSParsedResult(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f23844a = new String[]{str};
        this.f23845b = new String[]{str2};
        this.f23846c = str3;
        this.f23847d = str4;
    }

    public SMSParsedResult(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f23844a = strArr;
        this.f23845b = strArr2;
        this.f23846c = str;
        this.f23847d = str2;
    }

    /* renamed from: a */
    public String m13150a() {
        StringBuilder sb = new StringBuilder();
        sb.append("sms:");
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f23844a.length; i++) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(',');
            }
            sb.append(this.f23844a[i]);
            String[] strArr = this.f23845b;
            if (!(strArr == null || strArr[i] == null)) {
                sb.append(";via=");
                sb.append(this.f23845b[i]);
            }
        }
        boolean z3 = this.f23847d != null;
        if (this.f23846c != null) {
            z = true;
        }
        if (z3 || z) {
            sb.append('?');
            if (z3) {
                sb.append("body=");
                sb.append(this.f23847d);
            }
            if (z) {
                if (z3) {
                    sb.append(Typography.amp);
                }
                sb.append("subject=");
                sb.append(this.f23846c);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public String[] m13149b() {
        return this.f23844a;
    }

    /* renamed from: c */
    public String[] m13148c() {
        return this.f23845b;
    }

    /* renamed from: d */
    public String m13147d() {
        return this.f23846c;
    }

    /* renamed from: e */
    public String m13146e() {
        return this.f23847d;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(100);
        m13172a(this.f23844a, sb);
        m13173a(this.f23846c, sb);
        m13173a(this.f23847d, sb);
        return sb.toString();
    }
}
