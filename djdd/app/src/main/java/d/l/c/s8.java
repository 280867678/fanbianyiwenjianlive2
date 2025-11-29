package d.l.c;

import d.l.c.h8;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class s8 extends h8 {
    private static int o = 10000;
    private static int p = 10000;
    private static int q = 10000;
    private static int r = 10485760;
    private static int s = 104857600;

    /* loaded from: classes.dex */
    public static class a extends h8.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i2) {
            super(z, z2, i2);
        }

        @Override // d.l.c.h8.a, d.l.c.o8
        public m8 a(w8 w8Var) {
            s8 s8Var = new s8(w8Var, this.f10320a, this.f10321b);
            int i2 = this.f10322c;
            if (i2 != 0) {
                s8Var.b(i2);
            }
            return s8Var;
        }
    }

    public s8(w8 w8Var, boolean z, boolean z2) {
        super(w8Var, z, z2);
    }

    @Override // d.l.c.h8, d.l.c.m8
    /* renamed from: a */
    public k8 mo5928a() {
        byte a2 = mo5928a();
        int a3 = mo5928a();
        if (a3 <= p) {
            return new k8(a2, a3);
        }
        throw new n8(3, "Thrift list size " + a3 + " out of range!");
    }

    @Override // d.l.c.h8, d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public l8 mo5928a() {
        byte a2 = mo5928a();
        byte a3 = mo5928a();
        int a4 = mo5928a();
        if (a4 <= o) {
            return new l8(a2, a3, a4);
        }
        throw new n8(3, "Thrift map size " + a4 + " out of range!");
    }

    @Override // d.l.c.h8, d.l.c.m8
    /* renamed from: a */
    public q8 mo5928a() {
        byte a2 = mo5928a();
        int a3 = mo5928a();
        if (a3 <= q) {
            return new q8(a2, a3);
        }
        throw new n8(3, "Thrift set size " + a3 + " out of range!");
    }

    @Override // d.l.c.h8, d.l.c.m8
    /* renamed from: a  reason: collision with other method in class */
    public String mo5928a() {
        int a2 = mo5928a();
        if (a2 > r) {
            throw new n8(3, "Thrift string size " + a2 + " out of range!");
        } else if (this.f10649a.b() < a2) {
            return mo5728a(a2);
        } else {
            try {
                String str = new String(this.f10649a.a(), this.f10649a.mo5960a(), a2, "UTF-8");
                this.f10649a.a(a2);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new f8("JVM DOES NOT SUPPORT UTF-8");
            }
        }
    }

    @Override // d.l.c.h8, d.l.c.m8
    /* renamed from: a */
    public ByteBuffer mo5928a() {
        int a2 = mo5928a();
        if (a2 <= s) {
            c(a2);
            if (this.f10649a.b() >= a2) {
                ByteBuffer wrap = ByteBuffer.wrap(this.f10649a.a(), this.f10649a.mo5960a(), a2);
                this.f10649a.a(a2);
                return wrap;
            }
            byte[] bArr = new byte[a2];
            this.f10649a.b(bArr, 0, a2);
            return ByteBuffer.wrap(bArr);
        }
        throw new n8(3, "Thrift binary size " + a2 + " out of range!");
    }
}
