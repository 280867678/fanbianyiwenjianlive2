package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.p332cf.iface.StdAttributeList;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.direct.MemberListParser */
/* loaded from: classes.dex */
public abstract class MemberListParser {

    /* renamed from: a */
    public final DirectClassFile f9467a;

    /* renamed from: b */
    public final CstType f9468b;

    /* renamed from: c */
    public final int f9469c;

    /* renamed from: d */
    public final AttributeFactory f9470d;

    /* renamed from: e */
    public int f9471e;

    /* renamed from: f */
    public ParseObserver f9472f;

    public MemberListParser(DirectClassFile directClassFile, CstType cstType, int i, AttributeFactory attributeFactory) {
        if (directClassFile == null) {
            throw new NullPointerException("cf == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("offset < 0");
        } else if (attributeFactory != null) {
            this.f9467a = directClassFile;
            this.f9468b = cstType;
            this.f9469c = i;
            this.f9470d = attributeFactory;
            this.f9471e = -1;
        } else {
            throw new NullPointerException("attributeFactory == null");
        }
    }

    /* renamed from: a */
    public abstract int mo34685a();

    /* renamed from: a */
    public abstract Member mo34683a(int i, int i2, CstNat cstNat, AttributeList attributeList);

    /* renamed from: a */
    public abstract String mo34684a(int i);

    /* renamed from: a */
    public final void m34691a(ParseObserver parseObserver) {
        this.f9472f = parseObserver;
    }

    /* renamed from: b */
    public final int m34690b() {
        return this.f9467a.m34708d().m33344h(this.f9469c);
    }

    /* renamed from: c */
    public final CstType m34689c() {
        return this.f9468b;
    }

    /* renamed from: d */
    public int m34688d() {
        m34686g();
        return this.f9471e;
    }

    /* renamed from: e */
    public abstract String mo34682e();

    /* renamed from: f */
    public final void m34687f() {
        ConstantPool constantPool;
        int i;
        int i2;
        int a = mo34685a();
        int b = m34690b();
        int i3 = this.f9469c + 2;
        ByteArray d = this.f9467a.m34708d();
        ConstantPool e = this.f9467a.m34707e();
        ParseObserver parseObserver = this.f9472f;
        if (parseObserver != null) {
            int i4 = this.f9469c;
            parseObserver.mo34603a(d, i4, 2, mo34682e() + "s_count: " + Hex.m33308e(b));
        }
        int i5 = 0;
        while (i5 < b) {
            try {
                int h = d.m33344h(i3);
                int i6 = i3 + 2;
                int h2 = d.m33344h(i6);
                int i7 = i3 + 4;
                int h3 = d.m33344h(i7);
                CstString cstString = (CstString) e.get(h2);
                CstString cstString2 = (CstString) e.get(h3);
                if (this.f9472f != null) {
                    i = b;
                    constantPool = e;
                    this.f9472f.mo34602a(d, i3, cstString.m33772j(), cstString2.m33772j());
                    ParseObserver parseObserver2 = this.f9472f;
                    parseObserver2.mo34603a(d, i3, 0, "\n" + mo34682e() + "s[" + i5 + "]:\n");
                    this.f9472f.mo34604a(1);
                    ParseObserver parseObserver3 = this.f9472f;
                    StringBuilder sb = new StringBuilder();
                    sb.append("access_flags: ");
                    sb.append(mo34684a(h));
                    parseObserver3.mo34603a(d, i3, 2, sb.toString());
                    ParseObserver parseObserver4 = this.f9472f;
                    parseObserver4.mo34603a(d, i6, 2, "name: " + cstString.mo33264c());
                    ParseObserver parseObserver5 = this.f9472f;
                    parseObserver5.mo34603a(d, i7, 2, "descriptor: " + cstString2.mo33264c());
                } else {
                    i = b;
                    constantPool = e;
                }
                AttributeListParser attributeListParser = new AttributeListParser(this.f9467a, a, i3 + 6, this.f9470d);
                attributeListParser.m34737a(this.f9472f);
                int a2 = attributeListParser.m34738a();
                StdAttributeList b2 = attributeListParser.m34736b();
                b2.mo33273j();
                Member a3 = mo34683a(i5, h, new CstNat(cstString, cstString2), b2);
                if (this.f9472f != null) {
                    this.f9472f.mo34604a(-1);
                    ParseObserver parseObserver6 = this.f9472f;
                    parseObserver6.mo34603a(d, a2, 0, "end " + mo34682e() + "s[" + i5 + "]\n");
                    ParseObserver parseObserver7 = this.f9472f;
                    String j = cstString.m33772j();
                    String j2 = cstString2.m33772j();
                    i2 = a2;
                    parseObserver7.mo34600a(d, a2, j, j2, a3);
                } else {
                    i2 = a2;
                }
                i5++;
                i3 = i2;
                b = i;
                e = constantPool;
            } catch (ParseException e2) {
                e2.m35148a("...while parsing " + mo34682e() + "s[" + i5 + "]");
                throw e2;
            } catch (RuntimeException e3) {
                ParseException parseException = new ParseException(e3);
                parseException.m35148a("...while parsing " + mo34682e() + "s[" + i5 + "]");
                throw parseException;
            }
        }
        this.f9471e = i3;
    }

    /* renamed from: g */
    public final void m34686g() {
        if (this.f9471e < 0) {
            m34687f();
        }
    }
}
