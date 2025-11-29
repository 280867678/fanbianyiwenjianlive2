package com.amazonaws.services.s3.model;

/* loaded from: classes.dex */
public class SSECustomerKey {
    private final String a = null;
    private String b;
    private String c;

    private SSECustomerKey() {
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public static SSECustomerKey c(String str) {
        if (str != null) {
            SSECustomerKey sSECustomerKey = new SSECustomerKey();
            sSECustomerKey.b(str);
            return sSECustomerKey;
        }
        throw new IllegalArgumentException();
    }

    public void a(String str) {
        this.c = str;
    }

    public SSECustomerKey b(String str) {
        a(str);
        return this;
    }
}
