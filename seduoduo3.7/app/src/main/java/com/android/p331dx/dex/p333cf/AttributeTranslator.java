package com.android.p331dx.dex.p333cf;

import com.android.p331dx.dex.file.AnnotationUtils;
import com.android.p331dx.p332cf.attrib.AttAnnotationDefault;
import com.android.p331dx.p332cf.attrib.AttEnclosingMethod;
import com.android.p331dx.p332cf.attrib.AttExceptions;
import com.android.p331dx.p332cf.attrib.AttInnerClasses;
import com.android.p331dx.p332cf.attrib.AttRuntimeInvisibleAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeInvisibleParameterAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeVisibleAnnotations;
import com.android.p331dx.p332cf.attrib.AttRuntimeVisibleParameterAnnotations;
import com.android.p331dx.p332cf.attrib.AttSignature;
import com.android.p331dx.p332cf.attrib.AttSourceDebugExtension;
import com.android.p331dx.p332cf.attrib.InnerClassList;
import com.android.p331dx.p332cf.direct.DirectClassFile;
import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.p332cf.iface.MethodList;
import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.AnnotationVisibility;
import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.annotation.NameValuePair;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.Warning;
import java.io.PrintStream;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.cf.AttributeTranslator */
/* loaded from: classes.dex */
public class AttributeTranslator {
    /* renamed from: a */
    public static TypeList m34594a(Method method) {
        AttExceptions attExceptions = (AttExceptions) method.getAttributes().mo34648a("Exceptions");
        if (attExceptions == null) {
            return StdTypeList.f10859c;
        }
        return attExceptions.m35033b();
    }

    /* renamed from: b */
    public static Annotations m34591b(Method method) {
        Annotations a = m34595a(method.getAttributes());
        TypeList a2 = m34594a(method);
        return a2.size() != 0 ? Annotations.m34069a(a, AnnotationUtils.m34336c(a2)) : a;
    }

    /* renamed from: c */
    public static Annotation m34590c(AttributeList attributeList) {
        AttSignature attSignature = (AttSignature) attributeList.mo34648a("Signature");
        if (attSignature == null) {
            return null;
        }
        return AnnotationUtils.m34342a(attSignature.m35030b());
    }

    /* renamed from: d */
    public static Annotation m34588d(AttributeList attributeList) {
        AttSourceDebugExtension attSourceDebugExtension = (AttSourceDebugExtension) attributeList.mo34648a("SourceDebugExtension");
        if (attSourceDebugExtension == null) {
            return null;
        }
        return AnnotationUtils.m34338b(attSourceDebugExtension.m35029b());
    }

    /* renamed from: e */
    public static Annotation m34587e(AttributeList attributeList) {
        AttEnclosingMethod attEnclosingMethod = (AttEnclosingMethod) attributeList.mo34648a("EnclosingMethod");
        if (attEnclosingMethod == null) {
            return null;
        }
        CstType b = attEnclosingMethod.m35035b();
        CstNat c = attEnclosingMethod.m35034c();
        if (c == null) {
            return AnnotationUtils.m34340a(b);
        }
        return AnnotationUtils.m34343a(new CstMethodRef(b, c));
    }

    /* renamed from: c */
    public static AnnotationsList m34589c(Method method) {
        AttributeList attributes = method.getAttributes();
        AttRuntimeVisibleParameterAnnotations attRuntimeVisibleParameterAnnotations = (AttRuntimeVisibleParameterAnnotations) attributes.mo34648a("RuntimeVisibleParameterAnnotations");
        AttRuntimeInvisibleParameterAnnotations attRuntimeInvisibleParameterAnnotations = (AttRuntimeInvisibleParameterAnnotations) attributes.mo34648a("RuntimeInvisibleParameterAnnotations");
        if (attRuntimeVisibleParameterAnnotations == null) {
            if (attRuntimeInvisibleParameterAnnotations == null) {
                return AnnotationsList.f10474c;
            }
            return attRuntimeInvisibleParameterAnnotations.m35025b();
        } else if (attRuntimeInvisibleParameterAnnotations == null) {
            return attRuntimeVisibleParameterAnnotations.m35025b();
        } else {
            return AnnotationsList.m34064a(attRuntimeVisibleParameterAnnotations.m35025b(), attRuntimeInvisibleParameterAnnotations.m35025b());
        }
    }

    /* renamed from: a */
    public static Annotations m34595a(AttributeList attributeList) {
        Annotations b = m34592b(attributeList);
        Annotation c = m34590c(attributeList);
        Annotation d = m34588d(attributeList);
        if (c != null) {
            b = Annotations.m34069a(b, c);
        }
        return d != null ? Annotations.m34069a(b, d) : b;
    }

    /* renamed from: b */
    public static Annotations m34592b(AttributeList attributeList) {
        AttRuntimeVisibleAnnotations attRuntimeVisibleAnnotations = (AttRuntimeVisibleAnnotations) attributeList.mo34648a("RuntimeVisibleAnnotations");
        AttRuntimeInvisibleAnnotations attRuntimeInvisibleAnnotations = (AttRuntimeInvisibleAnnotations) attributeList.mo34648a("RuntimeInvisibleAnnotations");
        if (attRuntimeVisibleAnnotations == null) {
            if (attRuntimeInvisibleAnnotations == null) {
                return Annotations.f10472b;
            }
            return attRuntimeInvisibleAnnotations.m35027b();
        } else if (attRuntimeInvisibleAnnotations == null) {
            return attRuntimeVisibleAnnotations.m35027b();
        } else {
            return Annotations.m34068a(attRuntimeVisibleAnnotations.m35027b(), attRuntimeInvisibleAnnotations.m35027b());
        }
    }

    /* renamed from: a */
    public static Annotations m34596a(DirectClassFile directClassFile, CfOptions cfOptions) {
        Annotation a;
        CstType p = directClassFile.m34697p();
        AttributeList b = directClassFile.m34711b();
        Annotations a2 = m34595a(b);
        Annotation e = m34587e(b);
        try {
            Annotations a3 = m34593a(p, b, e == null);
            if (a3 != null) {
                a2 = Annotations.m34068a(a2, a3);
            }
        } catch (Warning e2) {
            PrintStream printStream = cfOptions.f9600h;
            printStream.println("warning: " + e2.getMessage());
        }
        if (e != null) {
            a2 = Annotations.m34069a(a2, e);
        }
        return (!AccessFlags.m34055e(directClassFile.mo34653a()) || (a = m34597a(directClassFile)) == null) ? a2 : Annotations.m34069a(a2, a);
    }

    /* renamed from: a */
    public static Annotations m34593a(CstType cstType, AttributeList attributeList, boolean z) {
        AttInnerClasses attInnerClasses = (AttInnerClasses) attributeList.mo34648a("InnerClasses");
        if (attInnerClasses == null) {
            return null;
        }
        InnerClassList b = attInnerClasses.m35032b();
        int size = b.size();
        ArrayList arrayList = new ArrayList();
        InnerClassList.Item item = null;
        for (int i = 0; i < size; i++) {
            InnerClassList.Item item2 = b.get(i);
            CstType b2 = item2.m35022b();
            if (b2.equals(cstType)) {
                item = item2;
            } else if (cstType.equals(item2.m35020d())) {
                arrayList.add(b2.m33762i());
            }
        }
        int size2 = arrayList.size();
        if (item == null && size2 == 0) {
            return null;
        }
        Annotations annotations = new Annotations();
        if (item != null) {
            annotations.m34071a(AnnotationUtils.m34341a(item.m35021c(), item.m35023a()));
            if (z) {
                if (item.m35020d() != null) {
                    annotations.m34071a(AnnotationUtils.m34340a(item.m35020d()));
                } else {
                    throw new Warning("Ignoring InnerClasses attribute for an anonymous inner class\n(" + cstType.mo33264c() + ") that doesn't come with an\nassociated EnclosingMethod attribute. This class was probably produced by a\ncompiler that did not target the modern .class file format. The recommended\nsolution is to recompile the class from source, using an up-to-date compiler\nand without specifying any \"-target\" type options. The consequence of ignoring\nthis warning is that reflective operations on this class will incorrectly\nindicate that it is *not* an inner class.");
                }
            }
        }
        if (size2 != 0) {
            StdTypeList stdTypeList = new StdTypeList(size2);
            for (int i2 = 0; i2 < size2; i2++) {
                stdTypeList.m33741a(i2, (Type) arrayList.get(i2));
            }
            stdTypeList.mo33273j();
            annotations.m34071a(AnnotationUtils.m34337b(stdTypeList));
        }
        annotations.mo33273j();
        return annotations;
    }

    /* renamed from: a */
    public static Annotation m34597a(DirectClassFile directClassFile) {
        CstType p = directClassFile.m34697p();
        MethodList m = directClassFile.m34700m();
        int size = m.size();
        Annotation annotation = new Annotation(p, AnnotationVisibility.EMBEDDED);
        boolean z = false;
        for (int i = 0; i < size; i++) {
            Method method = m.get(i);
            AttAnnotationDefault attAnnotationDefault = (AttAnnotationDefault) method.getAttributes().mo34648a("AnnotationDefault");
            if (attAnnotationDefault != null) {
                annotation.m34075a(new NameValuePair(method.mo34643c().m33784k(), attAnnotationDefault.m35043b()));
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        annotation.mo33273j();
        return AnnotationUtils.m34344a(annotation);
    }
}
