package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.AnnotationVisibility;
import com.android.p331dx.rop.annotation.NameValuePair;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstAnnotation;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.file.AnnotationUtils */
/* loaded from: classes.dex */
public final class AnnotationUtils {

    /* renamed from: a */
    public static final CstType f9971a = CstType.m33764b(Type.m33727a("Ldalvik/annotation/AnnotationDefault;"));

    /* renamed from: b */
    public static final CstType f9972b = CstType.m33764b(Type.m33727a("Ldalvik/annotation/EnclosingClass;"));

    /* renamed from: c */
    public static final CstType f9973c = CstType.m33764b(Type.m33727a("Ldalvik/annotation/EnclosingMethod;"));

    /* renamed from: d */
    public static final CstType f9974d = CstType.m33764b(Type.m33727a("Ldalvik/annotation/InnerClass;"));

    /* renamed from: e */
    public static final CstType f9975e = CstType.m33764b(Type.m33727a("Ldalvik/annotation/MemberClasses;"));

    /* renamed from: f */
    public static final CstType f9976f = CstType.m33764b(Type.m33727a("Ldalvik/annotation/Signature;"));

    /* renamed from: g */
    public static final CstType f9977g = CstType.m33764b(Type.m33727a("Ldalvik/annotation/SourceDebugExtension;"));

    /* renamed from: h */
    public static final CstType f9978h = CstType.m33764b(Type.m33727a("Ldalvik/annotation/Throws;"));

    /* renamed from: i */
    public static final CstString f9979i = new CstString("accessFlags");

    /* renamed from: j */
    public static final CstString f9980j = new CstString(VUserManagerService.TAG_NAME);

    /* renamed from: k */
    public static final CstString f9981k = new CstString("value");

    /* renamed from: a */
    public static Annotation m34344a(Annotation annotation) {
        Annotation annotation2 = new Annotation(f9971a, AnnotationVisibility.SYSTEM);
        annotation2.m34074b(new NameValuePair(f9981k, new CstAnnotation(annotation)));
        annotation2.mo33273j();
        return annotation2;
    }

    /* renamed from: b */
    public static Annotation m34337b(TypeList typeList) {
        CstArray a = m34339a(typeList);
        Annotation annotation = new Annotation(f9975e, AnnotationVisibility.SYSTEM);
        annotation.m34074b(new NameValuePair(f9981k, a));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: c */
    public static Annotation m34336c(TypeList typeList) {
        CstArray a = m34339a(typeList);
        Annotation annotation = new Annotation(f9978h, AnnotationVisibility.SYSTEM);
        annotation.m34074b(new NameValuePair(f9981k, a));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: a */
    public static Annotation m34340a(CstType cstType) {
        Annotation annotation = new Annotation(f9972b, AnnotationVisibility.SYSTEM);
        annotation.m34074b(new NameValuePair(f9981k, cstType));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: b */
    public static Annotation m34338b(CstString cstString) {
        Annotation annotation = new Annotation(f9977g, AnnotationVisibility.SYSTEM);
        annotation.m34074b(new NameValuePair(f9981k, cstString));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: a */
    public static Annotation m34343a(CstMethodRef cstMethodRef) {
        Annotation annotation = new Annotation(f9973c, AnnotationVisibility.SYSTEM);
        annotation.m34074b(new NameValuePair(f9981k, cstMethodRef));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: a */
    public static Annotation m34341a(CstString cstString, int i) {
        Annotation annotation = new Annotation(f9974d, AnnotationVisibility.SYSTEM);
        Constant constant = cstString;
        if (cstString == null) {
            constant = CstKnownNull.f10800a;
        }
        annotation.m34074b(new NameValuePair(f9980j, constant));
        annotation.m34074b(new NameValuePair(f9979i, CstInteger.m33817a(i)));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: a */
    public static Annotation m34342a(CstString cstString) {
        Annotation annotation = new Annotation(f9976f, AnnotationVisibility.SYSTEM);
        String j = cstString.m33772j();
        int length = j.length();
        ArrayList arrayList = new ArrayList(20);
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (j.charAt(i) == 'L') {
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    char charAt = j.charAt(i2);
                    if (charAt == ';') {
                        i2++;
                        break;
                    } else if (charAt == '<') {
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                while (i2 < length && j.charAt(i2) != 'L') {
                    i2++;
                }
            }
            arrayList.add(j.substring(i, i2));
            i = i2;
        }
        int size = arrayList.size();
        CstArray.List list = new CstArray.List(size);
        for (int i3 = 0; i3 < size; i3++) {
            list.m33840a(i3, (Constant) new CstString((String) arrayList.get(i3)));
        }
        list.mo33273j();
        annotation.m34074b(new NameValuePair(f9981k, new CstArray(list)));
        annotation.mo33273j();
        return annotation;
    }

    /* renamed from: a */
    public static CstArray m34339a(TypeList typeList) {
        int size = typeList.size();
        CstArray.List list = new CstArray.List(size);
        for (int i = 0; i < size; i++) {
            list.m33840a(i, (Constant) CstType.m33764b(typeList.getType(i)));
        }
        list.mo33273j();
        return new CstArray(list);
    }
}
