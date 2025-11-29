package com.xiaomi.push;

import com.xiaomi.push.C6590ix;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.jh */
/* loaded from: classes2.dex */
public class C6605jh extends C6590ix {

    /* renamed from: b */
    private static int f25720b = 10000;

    /* renamed from: c */
    private static int f25721c = 10000;

    /* renamed from: d */
    private static int f25722d = 10000;

    /* renamed from: e */
    private static int f25723e = 10485760;

    /* renamed from: f */
    private static int f25724f = 104857600;

    /* renamed from: com.xiaomi.push.jh$a */
    /* loaded from: classes2.dex */
    public static class C6606a extends C6590ix.C6591a {
        public C6606a() {
            super(false, true);
        }

        public C6606a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.C6590ix.C6591a, com.xiaomi.push.AbstractC6601jd
        /* renamed from: a */
        public AbstractC6599jb mo948a(AbstractC6610jl jlVar) {
            C6605jh jhVar = new C6605jh(jlVar, this.f25699a, this.f25700b);
            if (this.f25698a != 0) {
                jhVar.m991b(this.f25698a);
            }
            return jhVar;
        }
    }

    public C6605jh(AbstractC6610jl jlVar, boolean z, boolean z2) {
        super(jlVar, z, z2);
    }

    @Override // com.xiaomi.push.C6590ix, com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public C6593iz mo26354a() {
        byte a = mo26354a();
        int a2 = mo26354a();
        if (a2 <= f25721c) {
            return new C6593iz(a, a2);
        }
        throw new C6600jc(3, "Thrift list size " + a2 + " out of range!");
    }

    @Override // com.xiaomi.push.C6590ix, com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public C6598ja mo26354a() {
        byte a = mo26354a();
        byte a2 = mo26354a();
        int a3 = mo26354a();
        if (a3 <= f25720b) {
            return new C6598ja(a, a2, a3);
        }
        throw new C6600jc(3, "Thrift map size " + a3 + " out of range!");
    }

    @Override // com.xiaomi.push.C6590ix, com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public C6603jf mo26354a() {
        byte a = mo26354a();
        int a2 = mo26354a();
        if (a2 <= f25722d) {
            return new C6603jf(a, a2);
        }
        throw new C6600jc(3, "Thrift set size " + a2 + " out of range!");
    }

    @Override // com.xiaomi.push.C6590ix, com.xiaomi.push.AbstractC6599jb
    /* renamed from: a  reason: collision with other method in class */
    public String mo26354a() {
        int a = mo26354a();
        if (a > f25723e) {
            throw new C6600jc(3, "Thrift string size " + a + " out of range!");
        } else if (this.f25714a.mo940b() < a) {
            return mo26351a(a);
        } else {
            try {
                String str = new String(this.f25714a.m944a(), this.f25714a.mo26358a(), a, "UTF-8");
                this.f25714a.mo943a(a);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C6588iv("JVM DOES NOT SUPPORT UTF-8");
            }
        }
    }

    @Override // com.xiaomi.push.C6590ix, com.xiaomi.push.AbstractC6599jb
    /* renamed from: a */
    public ByteBuffer mo26354a() {
        int a = mo26354a();
        if (a <= f25724f) {
            m990c(a);
            if (this.f25714a.mo940b() >= a) {
                ByteBuffer wrap = ByteBuffer.wrap(this.f25714a.m944a(), this.f25714a.mo26358a(), a);
                this.f25714a.mo943a(a);
                return wrap;
            }
            byte[] bArr = new byte[a];
            this.f25714a.mo939b(bArr, 0, a);
            return ByteBuffer.wrap(bArr);
        }
        throw new C6600jc(3, "Thrift binary size " + a + " out of range!");
    }
}
