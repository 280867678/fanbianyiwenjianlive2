package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.attrib.AttAnnotationDefault;
import com.android.p331dx.p332cf.attrib.AttBootstrapMethods;
import com.android.p331dx.p332cf.attrib.AttCode;
import com.android.p331dx.p332cf.attrib.AttConstantValue;
import com.android.p331dx.p332cf.attrib.AttDeprecated;
import com.android.p331dx.p332cf.attrib.AttEnclosingMethod;
import com.android.p331dx.p332cf.attrib.AttExceptions;
import com.android.p331dx.p332cf.attrib.AttInnerClasses;
import com.android.p331dx.p332cf.attrib.AttLineNumberTable;
import com.android.p331dx.p332cf.attrib.AttLocalVariableTable;
import com.android.p331dx.p332cf.attrib.AttLocalVariableTypeTable;
import com.android.p331dx.p332cf.attrib.AttRuntimeInvisibleAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeInvisibleParameterAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeVisibleAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeVisibleParameterAnnotations;
import com.android.p331dx.p332cf.attrib.AttSignature;
import com.android.p331dx.p332cf.attrib.AttSourceDebugExtension;
import com.android.p331dx.p332cf.attrib.AttSourceFile;
import com.android.p331dx.p332cf.attrib.AttSynthetic;
import com.android.p331dx.p332cf.attrib.InnerClassList;
import com.android.p331dx.p332cf.code.BootstrapMethodArgumentsList;
import com.android.p331dx.p332cf.code.BootstrapMethodsList;
import com.android.p331dx.p332cf.code.ByteCatchList;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.p332cf.code.LineNumberList;
import com.android.p331dx.p332cf.code.LocalVariableList;
import com.android.p331dx.p332cf.iface.Attribute;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.p332cf.iface.StdAttributeList;
import com.android.p331dx.rop.annotation.AnnotationVisibility;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.TypedConstant;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import java.io.IOException;

/* renamed from: com.android.dx.cf.direct.StdAttributeFactory */
/* loaded from: classes.dex */
public class StdAttributeFactory extends AttributeFactory {

    /* renamed from: a */
    public static final StdAttributeFactory f9474a = new StdAttributeFactory();

    @Override // com.android.p331dx.p332cf.direct.AttributeFactory
    /* renamed from: a */
    public Attribute mo34678a(DirectClassFile directClassFile, int i, String str, int i2, int i3, ParseObserver parseObserver) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (str == "LineNumberTable") {
                            return m34666j(directClassFile, i2, i3, parseObserver);
                        }
                        if (str == "LocalVariableTable") {
                            return m34665k(directClassFile, i2, i3, parseObserver);
                        }
                        if (str == "LocalVariableTypeTable") {
                            return m34664l(directClassFile, i2, i3, parseObserver);
                        }
                    }
                } else if (str == "AnnotationDefault") {
                    return m34674b(directClassFile, i2, i3, parseObserver);
                } else {
                    if (str == "Code") {
                        return m34672d(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "Deprecated") {
                        return m34670f(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "Exceptions") {
                        return m34668h(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "RuntimeInvisibleAnnotations") {
                        return m34663m(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "RuntimeVisibleAnnotations") {
                        return m34661o(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "RuntimeInvisibleParameterAnnotations") {
                        return m34662n(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "RuntimeVisibleParameterAnnotations") {
                        return m34660p(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "Signature") {
                        return m34659q(directClassFile, i2, i3, parseObserver);
                    }
                    if (str == "Synthetic") {
                        return m34656t(directClassFile, i2, i3, parseObserver);
                    }
                }
            } else if (str == "ConstantValue") {
                return m34671e(directClassFile, i2, i3, parseObserver);
            } else {
                if (str == "Deprecated") {
                    return m34670f(directClassFile, i2, i3, parseObserver);
                }
                if (str == "RuntimeInvisibleAnnotations") {
                    return m34663m(directClassFile, i2, i3, parseObserver);
                }
                if (str == "RuntimeVisibleAnnotations") {
                    return m34661o(directClassFile, i2, i3, parseObserver);
                }
                if (str == "Signature") {
                    return m34659q(directClassFile, i2, i3, parseObserver);
                }
                if (str == "Synthetic") {
                    return m34656t(directClassFile, i2, i3, parseObserver);
                }
            }
        } else if (str == "BootstrapMethods") {
            return m34673c(directClassFile, i2, i3, parseObserver);
        } else {
            if (str == "Deprecated") {
                return m34670f(directClassFile, i2, i3, parseObserver);
            }
            if (str == "EnclosingMethod") {
                return m34669g(directClassFile, i2, i3, parseObserver);
            }
            if (str == "InnerClasses") {
                return m34667i(directClassFile, i2, i3, parseObserver);
            }
            if (str == "RuntimeInvisibleAnnotations") {
                return m34663m(directClassFile, i2, i3, parseObserver);
            }
            if (str == "RuntimeVisibleAnnotations") {
                return m34661o(directClassFile, i2, i3, parseObserver);
            }
            if (str == "Synthetic") {
                return m34656t(directClassFile, i2, i3, parseObserver);
            }
            if (str == "Signature") {
                return m34659q(directClassFile, i2, i3, parseObserver);
            }
            if (str == "SourceDebugExtension") {
                return m34658r(directClassFile, i2, i3, parseObserver);
            }
            if (str == "SourceFile") {
                return m34657s(directClassFile, i2, i3, parseObserver);
            }
        }
        return super.mo34678a(directClassFile, i, str, i2, i3, parseObserver);
    }

    /* renamed from: b */
    public final Attribute m34674b(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            return new AttAnnotationDefault(new AnnotationParser(directClassFile, i, i2, parseObserver).m34742d(), i2);
        }
        m34680a();
        throw null;
    }

    /* renamed from: c */
    public final Attribute m34673c(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "num_boostrap_methods: " + Hex.m33308e(h));
            }
            return new AttBootstrapMethods(m34676a(d, directClassFile.m34707e(), directClassFile.m34697p(), h, i + 2, i2 - 2, parseObserver));
        }
        m34680a();
        throw null;
    }

    /* renamed from: d */
    public final Attribute m34672d(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 12) {
            ByteArray d = directClassFile.m34708d();
            ConstantPool e = directClassFile.m34707e();
            int h = d.m33344h(i);
            int i3 = i + 2;
            int h2 = d.m33344h(i3);
            int i4 = i + 4;
            int c = d.m33350c(i4);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "max_stack: " + Hex.m33308e(h));
                parseObserver.mo34603a(d, i3, 2, "max_locals: " + Hex.m33308e(h2));
                parseObserver.mo34603a(d, i4, 4, "code_length: " + Hex.m33305h(c));
            }
            int i5 = i + 8;
            int i6 = i2 - 8;
            if (i6 >= c + 4) {
                int i7 = i5 + c;
                int i8 = i6 - c;
                BytecodeArray bytecodeArray = new BytecodeArray(d.m33353b(i5, i7), e);
                if (parseObserver != null) {
                    bytecodeArray.m34969a(new CodeObserver(bytecodeArray.m34967b(), parseObserver));
                }
                int h3 = d.m33344h(i7);
                ByteCatchList byteCatchList = h3 == 0 ? ByteCatchList.f9331c : new ByteCatchList(h3);
                if (parseObserver != null) {
                    parseObserver.mo34603a(d, i7, 2, "exception_table_length: " + Hex.m33308e(h3));
                }
                int i9 = i7 + 2;
                int i10 = i8 - 2;
                if (i10 >= (h3 * 8) + 2) {
                    for (int i11 = 0; i11 < h3; i11++) {
                        if (parseObserver != null) {
                            parseObserver.mo34604a(1);
                        }
                        int h4 = d.m33344h(i9);
                        int h5 = d.m33344h(i9 + 2);
                        int h6 = d.m33344h(i9 + 4);
                        CstType cstType = (CstType) e.mo33756b(d.m33344h(i9 + 6));
                        byteCatchList.m34984a(i11, h4, h5, h6, cstType);
                        if (parseObserver != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(Hex.m33308e(h4));
                            sb.append("..");
                            sb.append(Hex.m33308e(h5));
                            sb.append(" -> ");
                            sb.append(Hex.m33308e(h6));
                            sb.append(" ");
                            sb.append(cstType == null ? "<any>" : cstType.mo33264c());
                            parseObserver.mo34603a(d, i9, 8, sb.toString());
                        }
                        i9 += 8;
                        i10 -= 8;
                        if (parseObserver != null) {
                            parseObserver.mo34604a(-1);
                        }
                    }
                    byteCatchList.mo33273j();
                    AttributeListParser attributeListParser = new AttributeListParser(directClassFile, 3, i9, this);
                    attributeListParser.m34737a(parseObserver);
                    StdAttributeList b = attributeListParser.m34736b();
                    b.mo33273j();
                    int a = attributeListParser.m34738a() - i9;
                    if (a == i10) {
                        return new AttCode(h, h2, bytecodeArray, byteCatchList, b);
                    }
                    m34679a(a + (i9 - i));
                    throw null;
                }
                m34675b();
                throw null;
            }
            m34675b();
            throw null;
        }
        m34680a();
        throw null;
    }

    /* renamed from: e */
    public final Attribute m34671e(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 2) {
            ByteArray d = directClassFile.m34708d();
            TypedConstant typedConstant = (TypedConstant) directClassFile.m34707e().get(d.m33344h(i));
            AttConstantValue attConstantValue = new AttConstantValue(typedConstant);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "value: " + typedConstant);
            }
            return attConstantValue;
        }
        m34679a(2);
        throw null;
    }

    /* renamed from: f */
    public final Attribute m34670f(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 0) {
            return new AttDeprecated();
        }
        m34679a(0);
        throw null;
    }

    /* renamed from: g */
    public final Attribute m34669g(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 4) {
            ByteArray d = directClassFile.m34708d();
            ConstantPool e = directClassFile.m34707e();
            CstType cstType = (CstType) e.get(d.m33344h(i));
            int i3 = i + 2;
            CstNat cstNat = (CstNat) e.mo33756b(d.m33344h(i3));
            AttEnclosingMethod attEnclosingMethod = new AttEnclosingMethod(cstType, cstNat);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "class: " + cstType);
                parseObserver.mo34603a(d, i3, 2, "method: " + DirectClassFile.m34712a(cstNat));
            }
            return attEnclosingMethod;
        }
        m34679a(4);
        throw null;
    }

    /* renamed from: h */
    public final Attribute m34668h(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "number_of_exceptions: " + Hex.m33308e(h));
            }
            int i3 = i + 2;
            int i4 = h * 2;
            if (i2 - 2 == i4) {
                return new AttExceptions(directClassFile.m34710b(i3, h));
            }
            m34679a(i4 + 2);
            throw null;
        }
        m34680a();
        throw null;
    }

    /* renamed from: i */
    public final Attribute m34667i(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            ConstantPool e = directClassFile.m34707e();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "number_of_classes: " + Hex.m33308e(h));
            }
            int i3 = i + 2;
            int i4 = h * 8;
            if (i2 - 2 == i4) {
                InnerClassList innerClassList = new InnerClassList(h);
                for (int i5 = 0; i5 < h; i5++) {
                    int h2 = d.m33344h(i3);
                    int i6 = i3 + 2;
                    int h3 = d.m33344h(i6);
                    int i7 = i3 + 4;
                    int h4 = d.m33344h(i7);
                    int i8 = i3 + 6;
                    int h5 = d.m33344h(i8);
                    CstType cstType = (CstType) e.get(h2);
                    CstType cstType2 = (CstType) e.mo33756b(h3);
                    CstString cstString = (CstString) e.mo33756b(h4);
                    innerClassList.m35024a(i5, cstType, cstType2, cstString, h5);
                    if (parseObserver != null) {
                        parseObserver.mo34603a(d, i3, 2, "inner_class: " + DirectClassFile.m34712a(cstType));
                        parseObserver.mo34603a(d, i6, 2, "  outer_class: " + DirectClassFile.m34712a(cstType2));
                        parseObserver.mo34603a(d, i7, 2, "  name: " + DirectClassFile.m34712a(cstString));
                        parseObserver.mo34603a(d, i8, 2, "  access_flags: " + AccessFlags.m34057c(h5));
                    }
                    i3 += 8;
                }
                innerClassList.mo33273j();
                return new AttInnerClasses(innerClassList);
            }
            m34679a(i4 + 2);
            throw null;
        }
        m34680a();
        throw null;
    }

    /* renamed from: j */
    public final Attribute m34666j(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "line_number_table_length: " + Hex.m33308e(h));
            }
            int i3 = i + 2;
            int i4 = h * 4;
            if (i2 - 2 == i4) {
                LineNumberList lineNumberList = new LineNumberList(h);
                for (int i5 = 0; i5 < h; i5++) {
                    int h2 = d.m33344h(i3);
                    int h3 = d.m33344h(i3 + 2);
                    lineNumberList.m34922a(i5, h2, h3);
                    if (parseObserver != null) {
                        parseObserver.mo34603a(d, i3, 4, Hex.m33308e(h2) + " " + h3);
                    }
                    i3 += 4;
                }
                lineNumberList.mo33273j();
                return new AttLineNumberTable(lineNumberList);
            }
            m34679a(i4 + 2);
            throw null;
        }
        m34680a();
        throw null;
    }

    /* renamed from: k */
    public final Attribute m34665k(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "local_variable_table_length: " + Hex.m33308e(h));
            }
            return new AttLocalVariableTable(m34677a(d.m33353b(i + 2, i + i2), directClassFile.m34707e(), parseObserver, h, false));
        }
        m34680a();
        throw null;
    }

    /* renamed from: l */
    public final Attribute m34664l(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            ByteArray d = directClassFile.m34708d();
            int h = d.m33344h(i);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "local_variable_type_table_length: " + Hex.m33308e(h));
            }
            return new AttLocalVariableTypeTable(m34677a(d.m33353b(i + 2, i + i2), directClassFile.m34707e(), parseObserver, h, true));
        }
        m34680a();
        throw null;
    }

    /* renamed from: m */
    public final Attribute m34663m(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            return new AttRuntimeInvisibleAnnotations(new AnnotationParser(directClassFile, i, i2, parseObserver).m34745b(AnnotationVisibility.BUILD), i2);
        }
        m34680a();
        throw null;
    }

    /* renamed from: n */
    public final Attribute m34662n(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            return new AttRuntimeInvisibleParameterAnnotations(new AnnotationParser(directClassFile, i, i2, parseObserver).m34740e(AnnotationVisibility.BUILD), i2);
        }
        m34680a();
        throw null;
    }

    /* renamed from: o */
    public final Attribute m34661o(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            return new AttRuntimeVisibleAnnotations(new AnnotationParser(directClassFile, i, i2, parseObserver).m34745b(AnnotationVisibility.RUNTIME), i2);
        }
        m34680a();
        throw null;
    }

    /* renamed from: p */
    public final Attribute m34660p(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 >= 2) {
            return new AttRuntimeVisibleParameterAnnotations(new AnnotationParser(directClassFile, i, i2, parseObserver).m34740e(AnnotationVisibility.RUNTIME), i2);
        }
        m34680a();
        throw null;
    }

    /* renamed from: q */
    public final Attribute m34659q(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 2) {
            ByteArray d = directClassFile.m34708d();
            CstString cstString = (CstString) directClassFile.m34707e().get(d.m33344h(i));
            AttSignature attSignature = new AttSignature(cstString);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "signature: " + cstString);
            }
            return attSignature;
        }
        m34679a(2);
        throw null;
    }

    /* renamed from: r */
    public final Attribute m34658r(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        ByteArray b = directClassFile.m34708d().m33353b(i, i + i2);
        CstString cstString = new CstString(b);
        AttSourceDebugExtension attSourceDebugExtension = new AttSourceDebugExtension(cstString);
        if (parseObserver != null) {
            String j = cstString.m33772j();
            parseObserver.mo34603a(b, i, i2, "sourceDebugExtension: " + j);
        }
        return attSourceDebugExtension;
    }

    /* renamed from: s */
    public final Attribute m34657s(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 2) {
            ByteArray d = directClassFile.m34708d();
            CstString cstString = (CstString) directClassFile.m34707e().get(d.m33344h(i));
            AttSourceFile attSourceFile = new AttSourceFile(cstString);
            if (parseObserver != null) {
                parseObserver.mo34603a(d, i, 2, "source: " + cstString);
            }
            return attSourceFile;
        }
        m34679a(2);
        throw null;
    }

    /* renamed from: t */
    public final Attribute m34656t(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (i2 == 0) {
            return new AttSynthetic();
        }
        m34679a(0);
        throw null;
    }

    /* renamed from: b */
    public static Attribute m34675b() {
        throw new ParseException("truncated attribute");
    }

    /* renamed from: a */
    public final LocalVariableList m34677a(ByteArray byteArray, ConstantPool constantPool, ParseObserver parseObserver, int i, boolean z) {
        CstString cstString;
        CstString cstString2;
        int i2 = i * 10;
        if (byteArray.m33351c() == i2) {
            ByteArray.MyDataInputStream a = byteArray.m33361a();
            LocalVariableList localVariableList = new LocalVariableList(i);
            for (int i3 = 0; i3 < i; i3++) {
                try {
                    int readUnsignedShort = a.readUnsignedShort();
                    int readUnsignedShort2 = a.readUnsignedShort();
                    int readUnsignedShort3 = a.readUnsignedShort();
                    int readUnsignedShort4 = a.readUnsignedShort();
                    int readUnsignedShort5 = a.readUnsignedShort();
                    CstString cstString3 = (CstString) constantPool.get(readUnsignedShort3);
                    CstString cstString4 = (CstString) constantPool.get(readUnsignedShort4);
                    if (z) {
                        cstString2 = null;
                        cstString = cstString4;
                    } else {
                        cstString = null;
                        cstString2 = cstString4;
                    }
                    localVariableList.m34915a(i3, readUnsignedShort, readUnsignedShort2, cstString3, cstString2, cstString, readUnsignedShort5);
                    if (parseObserver != null) {
                        parseObserver.mo34603a(byteArray, i3 * 10, 10, Hex.m33308e(readUnsignedShort) + ".." + Hex.m33308e(readUnsignedShort + readUnsignedShort2) + " " + Hex.m33308e(readUnsignedShort5) + " " + cstString3.mo33264c() + " " + cstString4.mo33264c());
                    }
                } catch (IOException e) {
                    throw new RuntimeException("shouldn't happen", e);
                }
            }
            localVariableList.mo33273j();
            return localVariableList;
        }
        m34679a(i2 + 2);
        throw null;
    }

    /* renamed from: a */
    public static Attribute m34680a() {
        throw new ParseException("severely truncated attribute");
    }

    /* renamed from: a */
    public static Attribute m34679a(int i) {
        throw new ParseException("bad attribute length; expected length " + Hex.m33305h(i));
    }

    /* renamed from: a */
    public final BootstrapMethodsList m34676a(ByteArray byteArray, ConstantPool constantPool, CstType cstType, int i, int i2, int i3, ParseObserver parseObserver) throws ParseException {
        BootstrapMethodsList bootstrapMethodsList = new BootstrapMethodsList(i);
        int i4 = i2;
        int i5 = i3;
        int i6 = 0;
        while (i6 < i) {
            if (i5 >= 4) {
                int h = byteArray.m33344h(i4);
                int i7 = i4 + 2;
                int h2 = byteArray.m33344h(i7);
                if (parseObserver != null) {
                    parseObserver.mo34603a(byteArray, i4, 2, "bootstrap_method_ref: " + Hex.m33308e(h));
                    parseObserver.mo34603a(byteArray, i7, 2, "num_bootstrap_arguments: " + Hex.m33308e(h2));
                }
                i4 += 4;
                int i8 = i5 - 4;
                if (i8 >= h2 * 2) {
                    BootstrapMethodArgumentsList bootstrapMethodArgumentsList = new BootstrapMethodArgumentsList(h2);
                    int i9 = i8;
                    int i10 = 0;
                    while (i10 < h2) {
                        int h3 = byteArray.m33344h(i4);
                        if (parseObserver != null) {
                            parseObserver.mo34603a(byteArray, i4, 2, "bootstrap_arguments[" + i10 + "]" + Hex.m33308e(h3));
                        }
                        bootstrapMethodArgumentsList.m34996a(i10, constantPool.get(h3));
                        i10++;
                        i4 += 2;
                        i9 -= 2;
                    }
                    bootstrapMethodArgumentsList.mo33273j();
                    bootstrapMethodsList.m34994a(i6, cstType, (CstMethodHandle) constantPool.get(h), bootstrapMethodArgumentsList);
                    i6++;
                    i5 = i9;
                } else {
                    m34675b();
                    throw null;
                }
            } else {
                m34675b();
                throw null;
            }
        }
        bootstrapMethodsList.mo33273j();
        if (i5 == 0) {
            return bootstrapMethodsList;
        }
        m34679a(i5);
        throw null;
    }
}
