package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.AnnotationVisibility;
import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.annotation.NameValuePair;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstAnnotation;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstBoolean;
import com.android.p331dx.rop.cst.CstByte;
import com.android.p331dx.rop.cst.CstChar;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstEnumRef;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstShort;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import java.io.IOException;

/* renamed from: com.android.dx.cf.direct.AnnotationParser */
/* loaded from: classes.dex */
public final class AnnotationParser {

    /* renamed from: a */
    public final DirectClassFile f9435a;

    /* renamed from: b */
    public final ConstantPool f9436b;

    /* renamed from: c */
    public final ByteArray f9437c;

    /* renamed from: d */
    public final ParseObserver f9438d;

    /* renamed from: e */
    public final ByteArray.MyDataInputStream f9439e;

    /* renamed from: f */
    public int f9440f;

    public AnnotationParser(DirectClassFile directClassFile, int i, int i2, ParseObserver parseObserver) {
        if (directClassFile != null) {
            this.f9435a = directClassFile;
            this.f9436b = directClassFile.m34707e();
            this.f9438d = parseObserver;
            this.f9437c = directClassFile.m34708d().m33353b(i, i2 + i);
            this.f9439e = this.f9437c.m33361a();
            this.f9440f = 0;
            return;
        }
        throw new NullPointerException("cf == null");
    }

    /* renamed from: a */
    public final Annotation m34748a(AnnotationVisibility annotationVisibility) throws IOException {
        m34746b(4);
        int readUnsignedShort = this.f9439e.readUnsignedShort();
        int readUnsignedShort2 = this.f9439e.readUnsignedShort();
        CstType cstType = new CstType(Type.m33727a(((CstString) this.f9436b.get(readUnsignedShort)).m33772j()));
        if (this.f9438d != null) {
            m34749a(2, "type: " + cstType.mo33264c());
            m34749a(2, "num_elements: " + readUnsignedShort2);
        }
        Annotation annotation = new Annotation(cstType, annotationVisibility);
        for (int i = 0; i < readUnsignedShort2; i++) {
            if (this.f9438d != null) {
                m34749a(0, "elements[" + i + "]:");
                m34750a(1);
            }
            annotation.m34075a(m34747b());
            if (this.f9438d != null) {
                m34750a(-1);
            }
        }
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: b */
    public Annotations m34745b(AnnotationVisibility annotationVisibility) {
        try {
            Annotations c = m34743c(annotationVisibility);
            if (this.f9439e.available() == 0) {
                return c;
            }
            throw new ParseException("extra data in attribute");
        } catch (IOException e) {
            throw new RuntimeException("shouldn't happen", e);
        }
    }

    /* renamed from: c */
    public final Annotations m34743c(AnnotationVisibility annotationVisibility) throws IOException {
        int readUnsignedShort = this.f9439e.readUnsignedShort();
        if (this.f9438d != null) {
            m34749a(2, "num_annotations: " + Hex.m33308e(readUnsignedShort));
        }
        Annotations annotations = new Annotations();
        for (int i = 0; i < readUnsignedShort; i++) {
            if (this.f9438d != null) {
                m34749a(0, "annotations[" + i + "]:");
                m34750a(1);
            }
            annotations.m34071a(m34748a(annotationVisibility));
            ParseObserver parseObserver = this.f9438d;
            if (parseObserver != null) {
                parseObserver.mo34604a(-1);
            }
        }
        annotations.mo33273j();
        return annotations;
    }

    /* renamed from: d */
    public Constant m34742d() {
        try {
            Constant c = m34744c();
            if (this.f9439e.available() == 0) {
                return c;
            }
            throw new ParseException("extra data in attribute");
        } catch (IOException e) {
            throw new RuntimeException("shouldn't happen", e);
        }
    }

    /* renamed from: e */
    public AnnotationsList m34740e(AnnotationVisibility annotationVisibility) {
        try {
            AnnotationsList d = m34741d(annotationVisibility);
            if (this.f9439e.available() == 0) {
                return d;
            }
            throw new ParseException("extra data in attribute");
        } catch (IOException e) {
            throw new RuntimeException("shouldn't happen", e);
        }
    }

    /* renamed from: b */
    public final NameValuePair m34747b() throws IOException {
        m34746b(5);
        CstString cstString = (CstString) this.f9436b.get(this.f9439e.readUnsignedShort());
        if (this.f9438d != null) {
            m34749a(2, "element_name: " + cstString.mo33264c());
            m34749a(0, "value: ");
            m34750a(1);
        }
        Constant c = m34744c();
        if (this.f9438d != null) {
            m34750a(-1);
        }
        return new NameValuePair(cstString, c);
    }

    /* renamed from: d */
    public final AnnotationsList m34741d(AnnotationVisibility annotationVisibility) throws IOException {
        int readUnsignedByte = this.f9439e.readUnsignedByte();
        if (this.f9438d != null) {
            m34749a(1, "num_parameters: " + Hex.m33309d(readUnsignedByte));
        }
        AnnotationsList annotationsList = new AnnotationsList(readUnsignedByte);
        for (int i = 0; i < readUnsignedByte; i++) {
            if (this.f9438d != null) {
                m34749a(0, "parameter_annotations[" + i + "]:");
                m34750a(1);
            }
            annotationsList.m34065a(i, m34743c(annotationVisibility));
            ParseObserver parseObserver = this.f9438d;
            if (parseObserver != null) {
                parseObserver.mo34604a(-1);
            }
        }
        annotationsList.mo33273j();
        return annotationsList;
    }

    /* renamed from: c */
    public final Constant m34744c() throws IOException {
        int readUnsignedByte = this.f9439e.readUnsignedByte();
        if (this.f9438d != null) {
            CstString cstString = new CstString(Character.toString((char) readUnsignedByte));
            m34749a(1, "tag: " + cstString.m33769q());
        }
        if (readUnsignedByte == 64) {
            return new CstAnnotation(m34748a(AnnotationVisibility.EMBEDDED));
        }
        if (readUnsignedByte == 70) {
            return (CstFloat) m34751a();
        }
        if (readUnsignedByte == 83) {
            return CstShort.m33779a(((CstInteger) m34751a()).m33816r());
        }
        if (readUnsignedByte == 99) {
            Type c = Type.m33724c(((CstString) this.f9436b.get(this.f9439e.readUnsignedShort())).m33772j());
            if (this.f9438d != null) {
                m34749a(2, "class_info: " + c.mo33264c());
            }
            return new CstType(c);
        } else if (readUnsignedByte == 101) {
            m34746b(4);
            int readUnsignedShort = this.f9439e.readUnsignedShort();
            int readUnsignedShort2 = this.f9439e.readUnsignedShort();
            CstString cstString2 = (CstString) this.f9436b.get(readUnsignedShort);
            CstString cstString3 = (CstString) this.f9436b.get(readUnsignedShort2);
            if (this.f9438d != null) {
                m34749a(2, "type_name: " + cstString2.mo33264c());
                m34749a(2, "const_name: " + cstString3.mo33264c());
            }
            return new CstEnumRef(new CstNat(cstString3, cstString2));
        } else if (readUnsignedByte == 115) {
            return m34751a();
        } else {
            if (readUnsignedByte == 73) {
                return (CstInteger) m34751a();
            }
            if (readUnsignedByte == 74) {
                return (CstLong) m34751a();
            }
            if (readUnsignedByte == 90) {
                return CstBoolean.m33832a(((CstInteger) m34751a()).m33816r());
            }
            if (readUnsignedByte != 91) {
                switch (readUnsignedByte) {
                    case 66:
                        return CstByte.m33828a(((CstInteger) m34751a()).m33816r());
                    case 67:
                        CstInteger cstInteger = (CstInteger) m34751a();
                        cstInteger.m33816r();
                        return CstChar.m33822a(cstInteger.m33816r());
                    case 68:
                        return (CstDouble) m34751a();
                    default:
                        throw new ParseException("unknown annotation tag: " + Hex.m33309d(readUnsignedByte));
                }
            } else {
                m34746b(2);
                int readUnsignedShort3 = this.f9439e.readUnsignedShort();
                CstArray.List list = new CstArray.List(readUnsignedShort3);
                if (this.f9438d != null) {
                    m34749a(2, "num_values: " + readUnsignedShort3);
                    m34750a(1);
                }
                for (int i = 0; i < readUnsignedShort3; i++) {
                    if (this.f9438d != null) {
                        m34750a(-1);
                        m34749a(0, "element_value[" + i + "]:");
                        m34750a(1);
                    }
                    list.m33840a(i, m34744c());
                }
                if (this.f9438d != null) {
                    m34750a(-1);
                }
                list.mo33273j();
                return new CstArray(list);
            }
        }
    }

    /* renamed from: b */
    public final void m34746b(int i) throws IOException {
        if (this.f9439e.available() < i) {
            throw new ParseException("truncated annotation attribute");
        }
    }

    /* renamed from: a */
    public final Constant m34751a() throws IOException {
        String str;
        Constant constant = this.f9436b.get(this.f9439e.readUnsignedShort());
        if (this.f9438d != null) {
            if (constant instanceof CstString) {
                str = ((CstString) constant).m33769q();
            } else {
                str = constant.mo33264c();
            }
            m34749a(2, "constant_value: " + str);
        }
        return constant;
    }

    /* renamed from: a */
    public final void m34749a(int i, String str) {
        this.f9438d.mo34603a(this.f9437c, this.f9440f, i, str);
        this.f9440f += i;
    }

    /* renamed from: a */
    public final void m34750a(int i) {
        this.f9438d.mo34604a(i);
    }
}
