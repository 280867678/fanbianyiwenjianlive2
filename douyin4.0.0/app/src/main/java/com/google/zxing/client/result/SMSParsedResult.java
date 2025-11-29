package com.google.zxing.client.result;

import kotlin.text.Typography;

/* renamed from: com.google.zxing.client.result.v */
/* loaded from: classes2.dex */
public final class SMSParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f25870a;

    /* renamed from: b */
    private final String[] f25871b;

    /* renamed from: c */
    private final String f25872c;

    /* renamed from: d */
    private final String f25873d;

    public SMSParsedResult(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f25870a = new String[]{str};
        this.f25871b = new String[]{str2};
        this.f25872c = str3;
        this.f25873d = str4;
    }

    public SMSParsedResult(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f25870a = strArr;
        this.f25871b = strArr2;
        this.f25872c = str;
        this.f25873d = str2;
    }

    /* renamed from: a */
    public String m15735a() {
        StringBuilder sb = new StringBuilder();
        sb.append("sms:");
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f25870a.length; i++) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(',');
            }
            sb.append(this.f25870a[i]);
            String[] strArr = this.f25871b;
            if (!(strArr == null || strArr[i] == null)) {
                sb.append(";via=");
                sb.append(this.f25871b[i]);
            }
        }
        boolean z3 = this.f25873d != null;
        if (this.f25872c != null) {
            z = true;
        }
        if (z3 || z) {
            sb.append('?');
            if (z3) {
                sb.append("body=");
                sb.append(this.f25873d);
            }
            if (z) {
                if (z3) {
                    sb.append(Typography.amp);
                }
                sb.append("subject=");
                sb.append(this.f25872c);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public String[] m15734b() {
        return this.f25870a;
    }

    /* renamed from: c */
    public String[] m15733c() {
        return this.f25871b;
    }

    /* renamed from: d */
    public String m15732d() {
        return this.f25872c;
    }

    /* renamed from: e */
    public String m15731e() {
        return this.f25873d;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(100);
        m15757a(this.f25870a, sb);
        m15758a(this.f25872c, sb);
        m15758a(this.f25873d, sb);
        return sb.toString();
    }
}
