package com.huawei.hms.p329g;

import java.nio.charset.Charset;

/* renamed from: com.huawei.hms.g.az */
/* loaded from: classes.dex */
public final class C3355az {

    /* renamed from: a */
    public static final Charset f15841a = Charset.forName("UTF-8");

    /* renamed from: b */
    private static C3355az f15842b;

    /* renamed from: c */
    private AbstractC3362bd f15843c;

    /* renamed from: com.huawei.hms.g.az$a */
    /* loaded from: classes.dex */
    public enum EnumC3357a {
        AES(16),
        RSA(128),
        HMCSHA256(16),
        OTHER(0);
        

        /* renamed from: e */
        private int f15850e;

        EnumC3357a(int i) {
            this.f15850e = i;
        }

        /* renamed from: a */
        public int m8598a() {
            return this.f15850e;
        }
    }

    private C3355az() {
    }

    /* renamed from: a */
    public static C3355az m8605a() {
        if (f15842b == null) {
            m8601b();
        }
        return f15842b;
    }

    /* renamed from: b */
    private static synchronized void m8601b() {
        synchronized (C3355az.class) {
            if (f15842b == null) {
                f15842b = new C3355az();
            }
        }
    }

    /* renamed from: a */
    public AbstractC3362bd m8604a(EnumC3357a aVar) {
        AbstractC3362bd bdVar;
        switch (aVar) {
            case AES:
                bdVar = new C3354ay();
                this.f15843c = bdVar;
                break;
            case HMCSHA256:
                bdVar = new C3361bc();
                this.f15843c = bdVar;
                break;
            case RSA:
                bdVar = new C3363be();
                this.f15843c = bdVar;
                break;
            default:
                C3385g.m8415b("CryptFactory", "crypt type is other");
                break;
        }
        return this.f15843c;
    }

    /* renamed from: a */
    public String m8603a(String str) {
        return C3359ba.m8595a(str);
    }

    /* renamed from: a */
    public String m8602a(char[] cArr, byte[] bArr) {
        return C3359ba.m8594a(cArr, bArr);
    }

    /* renamed from: b */
    public String m8600b(EnumC3357a aVar) {
        return AbstractC3360bb.m8591a(aVar.m8598a());
    }

    /* renamed from: b */
    public byte[] m8599b(String str) {
        return AbstractC3360bb.m8590a(str);
    }
}
