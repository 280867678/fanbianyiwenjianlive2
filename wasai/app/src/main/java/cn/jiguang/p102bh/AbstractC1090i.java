package cn.jiguang.p102bh;

import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.bh.i */
/* loaded from: classes.dex */
public abstract class AbstractC1090i implements Serializable, Cloneable, Comparable {

    /* renamed from: e */
    private static final DecimalFormat f5780e = new DecimalFormat();

    /* renamed from: a */
    protected C1088g f5781a;

    /* renamed from: b */
    protected int f5782b;

    /* renamed from: c */
    protected int f5783c;

    /* renamed from: d */
    protected long f5784d;

    static {
        f5780e.setMinimumIntegerDigits(3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC1090i m20047a(C1083b bVar, int i) {
        C1088g gVar = new C1088g(bVar);
        int g = bVar.m20118g();
        int g2 = bVar.m20118g();
        return i == 0 ? m20044a(gVar, g, g2) : m20042a(gVar, g, g2, bVar.m20117h(), bVar.m20118g(), bVar);
    }

    /* renamed from: a */
    public static AbstractC1090i m20044a(C1088g gVar, int i, int i2) {
        return m20043a(gVar, i, i2, 0L);
    }

    /* renamed from: a */
    public static AbstractC1090i m20043a(C1088g gVar, int i, int i2, long j) {
        if (gVar.m20080a()) {
            return m20041a(gVar, i, i2, j, false);
        }
        throw new C1091j(gVar);
    }

    /* renamed from: a */
    private static AbstractC1090i m20042a(C1088g gVar, int i, int i2, long j, int i3, C1083b bVar) {
        AbstractC1090i a = m20041a(gVar, i, i2, j, bVar != null);
        if (bVar != null) {
            if (bVar.m20125b() >= i3) {
                bVar.m20127a(i3);
                a.mo20010a(bVar);
                if (bVar.m20125b() <= 0) {
                    bVar.m20123c();
                } else {
                    throw new IOException("invalid record length");
                }
            } else {
                throw new IOException("truncated record");
            }
        }
        return a;
    }

    /* renamed from: a */
    private static final AbstractC1090i m20041a(C1088g gVar, int i, int i2, long j, boolean z) {
        C1095m mVar = new C1095m();
        mVar.f5781a = gVar;
        mVar.f5782b = i;
        mVar.f5783c = i2;
        mVar.f5784d = j;
        return mVar;
    }

    /* renamed from: a */
    private void m20045a(C1084c cVar, boolean z) {
        this.f5781a.m20077a(cVar);
        cVar.m20107c(this.f5782b);
        cVar.m20107c(this.f5783c);
        cVar.m20113a(z ? 0L : this.f5784d);
        int a = cVar.m20116a();
        cVar.m20107c(0);
        mo20009a(cVar, (C1080a) null, true);
        cVar.m20114a((cVar.m20116a() - a) - 2, a);
    }

    /* renamed from: a */
    private byte[] m20039a(boolean z) {
        C1084c cVar = new C1084c();
        m20045a(cVar, z);
        return cVar.m20109b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20048a(long j) {
        this.f5784d = j;
    }

    /* renamed from: a */
    abstract void mo20010a(C1083b bVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20046a(C1084c cVar, int i, C1080a aVar) {
        this.f5781a.m20076a(cVar, aVar);
        cVar.m20107c(this.f5782b);
        cVar.m20107c(this.f5783c);
    }

    /* renamed from: a */
    abstract void mo20009a(C1084c cVar, C1080a aVar, boolean z);

    /* renamed from: a */
    public boolean m20040a(AbstractC1090i iVar) {
        return m20035f() == iVar.m20035f() && this.f5783c == iVar.f5783c && this.f5781a.equals(iVar.f5781a);
    }

    /* renamed from: a */
    public byte[] m20049a() {
        C1084c cVar = new C1084c();
        mo20009a(cVar, (C1080a) null, true);
        return cVar.m20109b();
    }

    /* renamed from: b */
    abstract String mo20008b();

    /* renamed from: c */
    public String m20038c() {
        return mo20008b();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        AbstractC1090i iVar = (AbstractC1090i) obj;
        if (this == iVar) {
            return 0;
        }
        int compareTo = this.f5781a.compareTo(iVar.f5781a);
        if (compareTo != 0) {
            return compareTo;
        }
        int i = this.f5783c - iVar.f5783c;
        if (i != 0) {
            return i;
        }
        int i2 = this.f5782b - iVar.f5782b;
        if (i2 != 0) {
            return i2;
        }
        byte[] a = m20049a();
        byte[] a2 = iVar.m20049a();
        for (int i3 = 0; i3 < a.length && i3 < a2.length; i3++) {
            int i4 = (a[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) - (a2[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (i4 != 0) {
                return i4;
            }
        }
        return a.length - a2.length;
    }

    /* renamed from: d */
    public C1088g m20037d() {
        return this.f5781a;
    }

    /* renamed from: e */
    public int m20036e() {
        return this.f5782b;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof AbstractC1090i)) {
            AbstractC1090i iVar = (AbstractC1090i) obj;
            if (this.f5782b == iVar.f5782b && this.f5783c == iVar.f5783c && this.f5781a.equals(iVar.f5781a)) {
                return Arrays.equals(m20049a(), iVar.m20049a());
            }
        }
        return false;
    }

    /* renamed from: f */
    public int m20035f() {
        return this.f5782b;
    }

    /* renamed from: g */
    public int m20034g() {
        return this.f5783c;
    }

    /* renamed from: h */
    public long m20033h() {
        return this.f5784d;
    }

    public int hashCode() {
        int i = 0;
        for (byte b : m20039a(true)) {
            i += (i << 3) + (b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public AbstractC1090i m20032i() {
        try {
            return (AbstractC1090i) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f5781a);
        if (stringBuffer.length() < 8) {
            stringBuffer.append("\t");
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append("\t");
        }
        stringBuffer.append("\t");
        String b = mo20008b();
        if (!b.equals("")) {
            stringBuffer.append("\t");
            stringBuffer.append(b);
        }
        return stringBuffer.toString();
    }
}
