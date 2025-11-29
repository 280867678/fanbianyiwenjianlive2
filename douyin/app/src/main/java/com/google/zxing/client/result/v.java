package com.google.zxing.client.result;

import kotlin.text.Typography;

/* compiled from: SMSParsedResult.java */
/* loaded from: classes.dex */
public final class v extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String[] f7344b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f7345c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7346d;
    private final String e;

    public v(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f7344b = new String[]{str};
        this.f7345c = new String[]{str2};
        this.f7346d = str3;
        this.e = str4;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(100);
        q.a(this.f7344b, sb);
        q.a(this.f7346d, sb);
        q.a(this.e, sb);
        return sb.toString();
    }

    public String c() {
        return this.e;
    }

    public String[] d() {
        return this.f7344b;
    }

    public String e() {
        StringBuilder sb = new StringBuilder();
        sb.append("sms:");
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f7344b.length; i++) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(',');
            }
            sb.append(this.f7344b[i]);
            String[] strArr = this.f7345c;
            if (!(strArr == null || strArr[i] == null)) {
                sb.append(";via=");
                sb.append(this.f7345c[i]);
            }
        }
        boolean z3 = this.e != null;
        if (this.f7346d != null) {
            z = true;
        }
        if (z3 || z) {
            sb.append('?');
            if (z3) {
                sb.append("body=");
                sb.append(this.e);
            }
            if (z) {
                if (z3) {
                    sb.append(Typography.amp);
                }
                sb.append("subject=");
                sb.append(this.f7346d);
            }
        }
        return sb.toString();
    }

    public String f() {
        return this.f7346d;
    }

    public String[] g() {
        return this.f7345c;
    }

    public v(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f7344b = strArr;
        this.f7345c = strArr2;
        this.f7346d = str;
        this.e = str2;
    }
}
