package com.xiaomi.push;

import com.xiaomi.push.C17067ix;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.jh */
/* loaded from: classes3.dex */
public class C17079jh extends C17067ix {

    /* renamed from: f */
    private static int f54421f = 10000;

    /* renamed from: g */
    private static int f54422g = 10000;

    /* renamed from: h */
    private static int f54423h = 10000;

    /* renamed from: i */
    private static int f54424i = 10485760;

    /* renamed from: j */
    private static int f54425j = 104857600;

    /* renamed from: com.xiaomi.push.jh$a */
    /* loaded from: classes3.dex */
    public static class C17080a extends C17067ix.C17068a {
        public C17080a() {
            super(false, true);
        }

        public C17080a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.C17067ix.C17068a, com.xiaomi.push.AbstractC17075jd
        /* renamed from: a */
        public AbstractC17015gz mo19629a(AbstractC17061ir irVar) {
            C17079jh jhVar = new C17079jh(irVar, this.f54399a, this.f54400b);
            if (this.f54398a != 0) {
                jhVar.m19676c(this.f54398a);
            }
            return jhVar;
        }
    }

    public C17079jh(AbstractC17061ir irVar, boolean z, boolean z2) {
        super(irVar, z, z2);
    }

    @Override // com.xiaomi.push.C17067ix, com.xiaomi.push.AbstractC17015gz
    /* renamed from: j */
    public C17014gy mo19634j() {
        byte q = mo19664q();
        byte q2 = mo19664q();
        int s = mo19662s();
        if (s <= f54421f) {
            return new C17014gy(q, q2, s);
        }
        throw new C17074jc(3, "Thrift map size " + s + " out of range!");
    }

    @Override // com.xiaomi.push.C17067ix, com.xiaomi.push.AbstractC17015gz
    /* renamed from: l */
    public C17009gw mo19633l() {
        byte q = mo19664q();
        int s = mo19662s();
        if (s <= f54422g) {
            return new C17009gw(q, s);
        }
        throw new C17074jc(3, "Thrift list size " + s + " out of range!");
    }

    @Override // com.xiaomi.push.C17067ix, com.xiaomi.push.AbstractC17015gz
    /* renamed from: n */
    public C17018hb mo19632n() {
        byte q = mo19664q();
        int s = mo19662s();
        if (s <= f54423h) {
            return new C17018hb(q, s);
        }
        throw new C17074jc(3, "Thrift set size " + s + " out of range!");
    }

    @Override // com.xiaomi.push.C17067ix, com.xiaomi.push.AbstractC17015gz
    /* renamed from: v */
    public String mo19631v() {
        int s = mo19662s();
        if (s > f54424i) {
            throw new C17074jc(3, "Thrift string size " + s + " out of range!");
        } else if (this.f53539e.mo19713c() < s) {
            return m19678b(s);
        } else {
            try {
                String str = new String(this.f53539e.mo19718a(), this.f53539e.mo19715b(), s, "UTF-8");
                this.f53539e.mo19717a(s);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new C17065iv("JVM DOES NOT SUPPORT UTF-8");
            }
        }
    }

    @Override // com.xiaomi.push.C17067ix, com.xiaomi.push.AbstractC17015gz
    /* renamed from: w */
    public ByteBuffer mo19630w() {
        int s = mo19662s();
        if (s <= f54425j) {
            m19674d(s);
            if (this.f53539e.mo19713c() >= s) {
                ByteBuffer wrap = ByteBuffer.wrap(this.f53539e.mo19718a(), this.f53539e.mo19715b(), s);
                this.f53539e.mo19717a(s);
                return wrap;
            }
            byte[] bArr = new byte[s];
            this.f53539e.m19712d(bArr, 0, s);
            return ByteBuffer.wrap(bArr);
        }
        throw new C17074jc(3, "Thrift binary size " + s + " out of range!");
    }
}
