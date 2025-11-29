package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.attrib.AttBootstrapMethods;
import com.android.p331dx.p332cf.attrib.AttSourceFile;
import com.android.p331dx.p332cf.code.BootstrapMethodsList;
import com.android.p331dx.p332cf.cst.ConstantPoolParser;
import com.android.p331dx.p332cf.iface.Attribute;
import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.ClassFile;
import com.android.p331dx.p332cf.iface.FieldList;
import com.android.p331dx.p332cf.iface.MethodList;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.p332cf.iface.StdAttributeList;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.StdConstantPool;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.cf.direct.DirectClassFile */
/* loaded from: classes.dex */
public class DirectClassFile implements ClassFile {

    /* renamed from: a */
    public final String f9451a;

    /* renamed from: b */
    public final ByteArray f9452b;

    /* renamed from: c */
    public final boolean f9453c;

    /* renamed from: d */
    public StdConstantPool f9454d;

    /* renamed from: e */
    public int f9455e;

    /* renamed from: f */
    public CstType f9456f;

    /* renamed from: g */
    public TypeList f9457g;

    /* renamed from: h */
    public FieldList f9458h;

    /* renamed from: i */
    public MethodList f9459i;

    /* renamed from: j */
    public StdAttributeList f9460j;

    /* renamed from: k */
    public AttributeFactory f9461k;

    /* renamed from: l */
    public ParseObserver f9462l;
    public CstType thisClass;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.direct.DirectClassFile$DcfTypeList */
    /* loaded from: classes.dex */
    public static class DcfTypeList implements TypeList {

        /* renamed from: a */
        public final ByteArray f9463a;

        /* renamed from: b */
        public final int f9464b;

        /* renamed from: c */
        public final StdConstantPool f9465c;

        public DcfTypeList(ByteArray byteArray, int i, int i2, StdConstantPool stdConstantPool, ParseObserver parseObserver) {
            if (i2 >= 0) {
                ByteArray b = byteArray.m33353b(i, (i2 * 2) + i);
                this.f9463a = b;
                this.f9464b = i2;
                this.f9465c = stdConstantPool;
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = i3 * 2;
                    try {
                        CstType cstType = (CstType) stdConstantPool.get(b.m33344h(i4));
                        if (parseObserver != null) {
                            parseObserver.mo34603a(b, i4, 2, "  " + cstType);
                        }
                    } catch (ClassCastException e) {
                        throw new RuntimeException("bogus class cpi", e);
                    }
                }
                return;
            }
            throw new IllegalArgumentException("size < 0");
        }

        @Override // com.android.p331dx.rop.type.TypeList
        /* renamed from: a */
        public TypeList mo33705a(Type type) {
            throw new UnsupportedOperationException("unsupported");
        }

        @Override // com.android.p331dx.rop.type.TypeList
        public Type getType(int i) {
            return ((CstType) this.f9465c.get(this.f9463a.m33344h(i * 2))).m33762i();
        }

        @Override // com.android.p331dx.rop.type.TypeList
        /* renamed from: h */
        public boolean mo33704h() {
            return false;
        }

        @Override // com.android.p331dx.rop.type.TypeList
        public int size() {
            return this.f9464b;
        }
    }

    public DirectClassFile(ByteArray byteArray, String str, boolean z) {
        if (byteArray == null) {
            throw new NullPointerException("bytes == null");
        } else if (str != null) {
            this.f9451a = str;
            this.f9452b = byteArray;
            this.f9453c = z;
            this.f9455e = -1;
        } else {
            throw new NullPointerException("filePath == null");
        }
    }

    /* renamed from: a */
    public static String m34712a(Object obj) {
        return obj == null ? "(none)" : obj.toString();
    }

    /* renamed from: a */
    public final boolean m34715a(int i) {
        return i == -889275714;
    }

    /* renamed from: a */
    public final boolean m34714a(int i, int i2) {
        if (i >= 0) {
            return i2 == 53 ? i <= 0 : i2 < 53 && i2 >= 45;
        }
        return false;
    }

    /* renamed from: b */
    public AttributeList m34711b() {
        m34694s();
        return this.f9460j;
    }

    /* renamed from: c */
    public BootstrapMethodsList m34709c() {
        AttBootstrapMethods attBootstrapMethods = (AttBootstrapMethods) m34711b().mo34648a("BootstrapMethods");
        if (attBootstrapMethods != null) {
            return attBootstrapMethods.m35042b();
        }
        return BootstrapMethodsList.f9322c;
    }

    /* renamed from: d */
    public ByteArray m34708d() {
        return this.f9452b;
    }

    /* renamed from: e */
    public ConstantPool m34707e() {
        m34693t();
        return this.f9454d;
    }

    /* renamed from: f */
    public FieldList m34706f() {
        m34694s();
        return this.f9458h;
    }

    @Override // com.android.p331dx.p332cf.iface.ClassFile
    /* renamed from: g */
    public CstString mo34652g() {
        Attribute a = m34711b().mo34648a("SourceFile");
        if (a instanceof AttSourceFile) {
            return ((AttSourceFile) a).m35028b();
        }
        return null;
    }

    /* renamed from: h */
    public String m34705h() {
        return this.f9451a;
    }

    /* renamed from: i */
    public TypeList m34704i() {
        m34693t();
        return this.f9457g;
    }

    /* renamed from: j */
    public int m34703j() {
        m34693t();
        return m34702k();
    }

    /* renamed from: k */
    public int m34702k() {
        return this.f9452b.m33350c(0);
    }

    /* renamed from: l */
    public int m34701l() {
        return this.f9452b.m33344h(6);
    }

    /* renamed from: m */
    public MethodList m34700m() {
        m34694s();
        return this.f9459i;
    }

    /* renamed from: n */
    public int m34699n() {
        return this.f9452b.m33344h(4);
    }

    /* renamed from: o */
    public CstType m34698o() {
        m34693t();
        return this.f9456f;
    }

    /* renamed from: p */
    public CstType m34697p() {
        m34693t();
        return this.thisClass;
    }

    /* renamed from: q */
    public final void m34696q() {
        try {
            m34695r();
        } catch (ParseException e) {
            e.m35148a("...while parsing " + this.f9451a);
            throw e;
        } catch (RuntimeException e2) {
            ParseException parseException = new ParseException(e2);
            parseException.m35148a("...while parsing " + this.f9451a);
            throw parseException;
        }
    }

    /* renamed from: r */
    public final void m34695r() {
        if (this.f9452b.m33351c() >= 10) {
            ParseObserver parseObserver = this.f9462l;
            if (parseObserver != null) {
                parseObserver.mo34603a(this.f9452b, 0, 0, "begin classfile");
                ParseObserver parseObserver2 = this.f9462l;
                ByteArray byteArray = this.f9452b;
                parseObserver2.mo34603a(byteArray, 0, 4, "magic: " + Hex.m33305h(m34702k()));
                ParseObserver parseObserver3 = this.f9462l;
                ByteArray byteArray2 = this.f9452b;
                parseObserver3.mo34603a(byteArray2, 4, 2, "minor_version: " + Hex.m33308e(m34699n()));
                ParseObserver parseObserver4 = this.f9462l;
                ByteArray byteArray3 = this.f9452b;
                parseObserver4.mo34603a(byteArray3, 6, 2, "major_version: " + Hex.m33308e(m34701l()));
            }
            if (this.f9453c) {
                if (!m34715a(m34702k())) {
                    throw new ParseException("bad class file magic (" + Hex.m33305h(m34702k()) + ")");
                } else if (!m34714a(m34699n(), m34701l())) {
                    throw new ParseException("unsupported class file version " + m34701l() + "." + m34699n());
                }
            }
            ConstantPoolParser constantPoolParser = new ConstantPoolParser(this.f9452b);
            constantPoolParser.m34757a(this.f9462l);
            this.f9454d = constantPoolParser.m34754c();
            this.f9454d.mo33273j();
            int b = constantPoolParser.m34756b();
            int h = this.f9452b.m33344h(b);
            int i = b + 2;
            this.thisClass = (CstType) this.f9454d.get(this.f9452b.m33344h(i));
            int i2 = b + 4;
            this.f9456f = (CstType) this.f9454d.mo33756b(this.f9452b.m33344h(i2));
            int i3 = b + 6;
            int h2 = this.f9452b.m33344h(i3);
            ParseObserver parseObserver5 = this.f9462l;
            if (parseObserver5 != null) {
                ByteArray byteArray4 = this.f9452b;
                parseObserver5.mo34603a(byteArray4, b, 2, "access_flags: " + AccessFlags.m34060a(h));
                ParseObserver parseObserver6 = this.f9462l;
                ByteArray byteArray5 = this.f9452b;
                parseObserver6.mo34603a(byteArray5, i, 2, "this_class: " + this.thisClass);
                ParseObserver parseObserver7 = this.f9462l;
                ByteArray byteArray6 = this.f9452b;
                parseObserver7.mo34603a(byteArray6, i2, 2, "super_class: " + m34712a(this.f9456f));
                ParseObserver parseObserver8 = this.f9462l;
                ByteArray byteArray7 = this.f9452b;
                parseObserver8.mo34603a(byteArray7, i3, 2, "interfaces_count: " + Hex.m33308e(h2));
                if (h2 != 0) {
                    this.f9462l.mo34603a(this.f9452b, b + 8, 0, "interfaces:");
                }
            }
            int i4 = b + 8;
            this.f9457g = m34710b(i4, h2);
            int i5 = i4 + (h2 * 2);
            if (this.f9453c) {
                String i6 = this.thisClass.m33762i().m33722i();
                if (!this.f9451a.endsWith(".class") || !this.f9451a.startsWith(i6) || this.f9451a.length() != i6.length() + 6) {
                    throw new ParseException("class name (" + i6 + ") does not match path (" + this.f9451a + ")");
                }
            }
            this.f9455e = h;
            FieldListParser fieldListParser = new FieldListParser(this, this.thisClass, i5, this.f9461k);
            fieldListParser.m34691a(this.f9462l);
            this.f9458h = fieldListParser.m34692h();
            MethodListParser methodListParser = new MethodListParser(this, this.thisClass, fieldListParser.m34688d(), this.f9461k);
            methodListParser.m34691a(this.f9462l);
            this.f9459i = methodListParser.m34681h();
            AttributeListParser attributeListParser = new AttributeListParser(this, 0, methodListParser.m34688d(), this.f9461k);
            attributeListParser.m34737a(this.f9462l);
            this.f9460j = attributeListParser.m34736b();
            this.f9460j.mo33273j();
            int a = attributeListParser.m34738a();
            if (a == this.f9452b.m33351c()) {
                ParseObserver parseObserver9 = this.f9462l;
                if (parseObserver9 != null) {
                    parseObserver9.mo34603a(this.f9452b, a, 0, "end classfile");
                    return;
                }
                return;
            }
            throw new ParseException("extra bytes at end of class file, at offset " + Hex.m33305h(a));
        }
        throw new ParseException("severely truncated class file");
    }

    /* renamed from: s */
    public final void m34694s() {
        if (this.f9460j == null) {
            m34696q();
        }
    }

    /* renamed from: t */
    public final void m34693t() {
        if (this.f9455e == -1) {
            m34696q();
        }
    }

    /* renamed from: a */
    public void m34713a(AttributeFactory attributeFactory) {
        if (attributeFactory != null) {
            this.f9461k = attributeFactory;
            return;
        }
        throw new NullPointerException("attributeFactory == null");
    }

    /* renamed from: b */
    public TypeList m34710b(int i, int i2) {
        if (i2 == 0) {
            return StdTypeList.f10859c;
        }
        StdConstantPool stdConstantPool = this.f9454d;
        if (stdConstantPool != null) {
            return new DcfTypeList(this.f9452b, i, i2, stdConstantPool, this.f9462l);
        }
        throw new IllegalStateException("pool not yet initialized");
    }

    @Override // com.android.p331dx.p332cf.iface.ClassFile
    /* renamed from: a */
    public int mo34653a() {
        m34693t();
        return this.f9455e;
    }

    public DirectClassFile(byte[] bArr, String str, boolean z) {
        this(new ByteArray(bArr), str, z);
    }
}
