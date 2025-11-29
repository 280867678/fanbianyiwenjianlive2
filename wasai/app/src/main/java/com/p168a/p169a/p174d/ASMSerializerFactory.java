package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p171b.ClassWriter;
import com.p168a.p169a.p171b.FieldWriter;
import com.p168a.p169a.p171b.Label;
import com.p168a.p169a.p171b.MethodVisitor;
import com.p168a.p169a.p171b.MethodWriter;
import com.p168a.p169a.p171b.Type;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p177f.ASMClassLoader;
import com.p168a.p169a.p177f.ASMUtils;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.TypeUtils;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import io.agora.rtc.Constants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.d.a */
/* loaded from: classes.dex */
public class ASMSerializerFactory {

    /* renamed from: b */
    static final String f7605b = ASMUtils.m16949b(JSONSerializer.class);

    /* renamed from: c */
    static final String f7606c = ASMUtils.m16949b(ObjectSerializer.class);

    /* renamed from: d */
    static final String f7607d = "L" + f7606c + ";";

    /* renamed from: e */
    static final String f7608e = ASMUtils.m16949b(SerializeWriter.class);

    /* renamed from: f */
    static final String f7609f = "L" + f7608e + ";";

    /* renamed from: g */
    static final String f7610g = ASMUtils.m16949b(JavaBeanSerializer.class);

    /* renamed from: h */
    static final String f7611h = "L" + ASMUtils.m16949b(JavaBeanSerializer.class) + ";";

    /* renamed from: i */
    static final String f7612i = ASMUtils.m16952a(SerialContext.class);

    /* renamed from: j */
    static final String f7613j = ASMUtils.m16952a(SerializeFilterable.class);

    /* renamed from: a */
    protected final ASMClassLoader f7614a = new ASMClassLoader();

    /* renamed from: k */
    private final AtomicLong f7615k = new AtomicLong();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ASMSerializerFactory.java */
    /* renamed from: com.a.a.d.a$a */
    /* loaded from: classes.dex */
    public static class C1722a {

        /* renamed from: a */
        static int f7616a = 6;

        /* renamed from: b */
        static int f7617b = 7;

        /* renamed from: c */
        static int f7618c = 8;

        /* renamed from: d */
        private final FieldInfo[] f7619d;

        /* renamed from: e */
        private final String f7620e;

        /* renamed from: f */
        private final SerializeBeanInfo f7621f;

        /* renamed from: g */
        private final boolean f7622g;

        /* renamed from: h */
        private Map<String, Integer> f7623h = new HashMap();

        /* renamed from: i */
        private int f7624i = 9;

        /* renamed from: j */
        private boolean f7625j;

        public C1722a(FieldInfo[] cVarArr, SerializeBeanInfo awVar, String str, boolean z, boolean z2) {
            this.f7619d = cVarArr;
            this.f7620e = str;
            this.f7621f = awVar;
            this.f7622g = z;
            this.f7625j = z2;
        }

        /* renamed from: a */
        public int m17097a(String str) {
            if (this.f7623h.get(str) == null) {
                Map<String, Integer> map = this.f7623h;
                int i = this.f7624i;
                this.f7624i = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return this.f7623h.get(str).intValue();
        }

        /* renamed from: a */
        public int m17096a(String str, int i) {
            if (this.f7623h.get(str) == null) {
                this.f7623h.put(str, Integer.valueOf(this.f7624i));
                this.f7624i += i;
            }
            return this.f7623h.get(str).intValue();
        }

        /* renamed from: b */
        public int m17094b(String str) {
            int length = this.f7619d.length;
            for (int i = 0; i < length; i++) {
                if (this.f7619d[i].f7797a.equals(str)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: a */
    public JavaBeanSerializer m17120a(SerializeBeanInfo awVar) throws Exception {
        String name;
        boolean z;
        int i;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        boolean z5;
        String str3;
        Class<?> cls = awVar.f7658a;
        if (!cls.isPrimitive()) {
            JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
            FieldInfo[] cVarArr = awVar.f7662e;
            for (FieldInfo cVar : cVarArr) {
                if (cVar.f7799c == null && cVar.f7798b != null && cVar.f7798b.getDeclaringClass().isInterface()) {
                    return new JavaBeanSerializer(cls);
                }
            }
            FieldInfo[] cVarArr2 = awVar.f7663f;
            boolean z6 = awVar.f7663f == awVar.f7662e;
            if (cVarArr2.length > 256) {
                return new JavaBeanSerializer(cls);
            }
            for (FieldInfo cVar2 : cVarArr2) {
                if (!ASMUtils.m16948b(cVar2.m16939b().getName())) {
                    return new JavaBeanSerializer(cls);
                }
            }
            String str4 = "ASMSerializer_" + this.f7615k.incrementAndGet() + "_" + cls.getSimpleName();
            String str5 = name.replace('.', IOUtils.DIR_SEPARATOR_UNIX) + "/" + str4;
            String str6 = ASMSerializerFactory.class.getPackage().getName() + "." + str4;
            ClassWriter bVar = new ClassWriter();
            bVar.m17386a(49, 33, str5, f7610g, new String[]{f7606c});
            int length = cVarArr2.length;
            for (int i2 = 0; i2 < length; i2++) {
                FieldInfo cVar3 = cVarArr2[i2];
                if (cVar3.f7800d.isPrimitive()) {
                    length = length;
                } else if (cVar3.f7800d == String.class) {
                    length = length;
                } else {
                    length = length;
                    new FieldWriter(bVar, 1, cVar3.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;").m17376a();
                    if (List.class.isAssignableFrom(cVar3.f7800d)) {
                        new FieldWriter(bVar, 1, cVar3.f7797a + "_asm_list_item_ser_", f7607d).m17376a();
                    }
                    new FieldWriter(bVar, 1, cVar3.f7797a + "_asm_ser_", f7607d).m17376a();
                }
            }
            MethodWriter gVar = new MethodWriter(bVar, 1, "<init>", "(" + ASMUtils.m16952a(SerializeBeanInfo.class) + ")V", null, null);
            int i3 = 25;
            gVar.mo17357b(25, 0);
            gVar.mo17357b(25, 1);
            gVar.mo17356b(183, f7610g, "<init>", "(" + ASMUtils.m16952a(SerializeBeanInfo.class) + ")V");
            int i4 = 0;
            while (i4 < cVarArr2.length) {
                FieldInfo cVar4 = cVarArr2[i4];
                if (cVar4.f7800d.isPrimitive()) {
                    bVar = bVar;
                } else if (cVar4.f7800d == String.class) {
                    bVar = bVar;
                } else {
                    gVar.mo17357b(i3, 0);
                    if (cVar4.f7798b != null) {
                        gVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cVar4.f7802f)));
                        gVar.mo17359a(cVar4.f7798b.getName());
                        bVar = bVar;
                        gVar.mo17356b(184, ASMUtils.m16949b(ASMUtils.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                    } else {
                        bVar = bVar;
                        gVar.mo17357b(25, 0);
                        gVar.mo17359a(Integer.valueOf(i4));
                        gVar.mo17356b(183, f7610g, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                    }
                    gVar.mo17362a(181, str5, cVar4.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                }
                i4++;
                i3 = 25;
            }
            ClassWriter bVar2 = bVar;
            int i5 = 177;
            gVar.mo17366a(177);
            gVar.mo17354d(4, 4);
            gVar.mo17367a();
            if (dVar != null) {
                for (SerializerFeature bbVar : dVar.m17413e()) {
                    if (bbVar == SerializerFeature.DisableCircularReferenceDetect) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            int i6 = 0;
            while (i6 < 3) {
                if (i6 == 0) {
                    str2 = "write";
                    z4 = z;
                    z5 = true;
                } else if (i6 == 1) {
                    str2 = "writeNormal";
                    z4 = z;
                    z5 = false;
                } else {
                    str2 = "writeDirectNonContext";
                    z5 = true;
                    z4 = true;
                }
                C1722a aVar = new C1722a(cVarArr2, awVar, str5, z5, z4);
                MethodWriter gVar2 = new MethodWriter(bVar2, 1, str2, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V", null, new String[]{"java/io/IOException"});
                Label eVar = new Label();
                gVar2.mo17357b(25, 2);
                gVar2.mo17364a(199, eVar);
                gVar2.mo17357b(25, 1);
                gVar2.mo17356b(182, f7605b, "writeNull", "()V");
                gVar2.mo17366a(i5);
                gVar2.mo17360a(eVar);
                gVar2.mo17357b(25, 1);
                gVar2.mo17362a(180, f7605b, "out", f7609f);
                gVar2.mo17357b(58, aVar.m17097a("out"));
                if (z6) {
                    str3 = str5;
                } else if (aVar.f7622g) {
                    str3 = str5;
                } else if (dVar == null || dVar.m17411g()) {
                    Label eVar2 = new Label();
                    gVar2.mo17357b(25, aVar.m17097a("out"));
                    gVar2.mo17356b(182, f7608e, "isSortField", "()Z");
                    gVar2.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar2);
                    gVar2.mo17357b(25, 0);
                    gVar2.mo17357b(25, 1);
                    gVar2.mo17357b(25, 2);
                    gVar2.mo17357b(25, 3);
                    gVar2.mo17357b(25, 4);
                    gVar2.mo17357b(21, 5);
                    str3 = str5;
                    gVar2.mo17356b(182, str3, "writeUnsorted", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    gVar2.mo17366a(177);
                    gVar2.mo17360a(eVar2);
                } else {
                    str3 = str5;
                }
                if (!aVar.f7622g || z4) {
                    dVar = dVar;
                } else {
                    Label eVar3 = new Label();
                    Label eVar4 = new Label();
                    gVar2.mo17357b(25, 0);
                    gVar2.mo17357b(25, 1);
                    String str7 = f7610g;
                    StringBuilder sb = new StringBuilder();
                    dVar = dVar;
                    sb.append("(L");
                    sb.append(f7605b);
                    sb.append(";)Z");
                    gVar2.mo17356b(182, str7, "writeDirect", sb.toString());
                    gVar2.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar4);
                    gVar2.mo17357b(25, 0);
                    gVar2.mo17357b(25, 1);
                    gVar2.mo17357b(25, 2);
                    gVar2.mo17357b(25, 3);
                    gVar2.mo17357b(25, 4);
                    gVar2.mo17357b(21, 5);
                    gVar2.mo17356b(182, str3, "writeNormal", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    gVar2.mo17366a(177);
                    gVar2.mo17360a(eVar4);
                    gVar2.mo17357b(25, aVar.m17097a("out"));
                    gVar2.mo17359a(Integer.valueOf(SerializerFeature.DisableCircularReferenceDetect.f7740E));
                    gVar2.mo17356b(182, f7608e, "isEnabled", "(I)Z");
                    gVar2.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar3);
                    gVar2.mo17357b(25, 0);
                    gVar2.mo17357b(25, 1);
                    gVar2.mo17357b(25, 2);
                    gVar2.mo17357b(25, 3);
                    gVar2.mo17357b(25, 4);
                    gVar2.mo17357b(21, 5);
                    gVar2.mo17356b(182, str3, "writeDirectNonContext", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    gVar2.mo17366a(177);
                    gVar2.mo17360a(eVar3);
                }
                gVar2.mo17357b(25, 2);
                gVar2.mo17363a(192, ASMUtils.m16949b(cls));
                gVar2.mo17357b(58, aVar.m17097a("entity"));
                m17112b(cls, gVar2, cVarArr2, aVar);
                gVar2.mo17366a(177);
                gVar2.mo17354d(7, aVar.f7624i + 2);
                gVar2.mo17367a();
                i6++;
                str5 = str3;
                bVar2 = bVar2;
                str6 = str6;
                i5 = 177;
            }
            if (!z6) {
                C1722a aVar2 = new C1722a(cVarArr2, awVar, str5, false, z);
                i = 3;
                MethodWriter gVar3 = new MethodWriter(bVar2, 1, "writeUnsorted", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V", null, new String[]{"java/io/IOException"});
                gVar3.mo17357b(25, 1);
                gVar3.mo17362a(180, f7605b, "out", f7609f);
                gVar3.mo17357b(58, aVar2.m17097a("out"));
                gVar3.mo17357b(25, 2);
                gVar3.mo17363a(192, ASMUtils.m16949b(cls));
                gVar3.mo17357b(58, aVar2.m17097a("entity"));
                m17112b(cls, gVar3, cVarArr, aVar2);
                gVar3.mo17366a(177);
                gVar3.mo17354d(7, aVar2.f7624i + 2);
                gVar3.mo17367a();
            } else {
                i = 3;
            }
            int i7 = 0;
            while (i7 < i) {
                if (i7 == 0) {
                    str = "writeAsArray";
                    z2 = z;
                    z3 = true;
                } else if (i7 == 1) {
                    str = "writeAsArrayNormal";
                    z2 = z;
                    z3 = false;
                } else {
                    str = "writeAsArrayNonContext";
                    z3 = true;
                    z2 = true;
                }
                C1722a aVar3 = new C1722a(cVarArr2, awVar, str5, z3, z2);
                MethodWriter gVar4 = new MethodWriter(bVar2, 1, str, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V", null, new String[]{"java/io/IOException"});
                gVar4.mo17357b(25, 1);
                gVar4.mo17362a(180, f7605b, "out", f7609f);
                gVar4.mo17357b(58, aVar3.m17097a("out"));
                gVar4.mo17357b(25, 2);
                gVar4.mo17363a(192, ASMUtils.m16949b(cls));
                gVar4.mo17357b(58, aVar3.m17097a("entity"));
                m17117a(cls, gVar4, cVarArr2, aVar3);
                gVar4.mo17366a(177);
                gVar4.mo17354d(7, aVar3.f7624i + 2);
                gVar4.mo17367a();
                i7++;
                i = 3;
            }
            byte[] a = bVar2.m17387a();
            return (JavaBeanSerializer) this.f7614a.m16953a(str6, a, 0, a.length).getConstructor(SerializeBeanInfo.class).newInstance(awVar);
        }
        throw new JSONException("unsupportd class " + cls.getName());
    }

    /* renamed from: a */
    private void m17117a(Class<?> cls, MethodVisitor fVar, FieldInfo[] cVarArr, C1722a aVar) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        java.lang.reflect.Type type;
        Class<?> cls2;
        int i5;
        int i6;
        int i7;
        int i8;
        Label eVar;
        ASMSerializerFactory aVar2 = this;
        FieldInfo[] cVarArr2 = cVarArr;
        int i9 = 25;
        fVar.mo17357b(25, aVar.m17097a("out"));
        int i10 = 16;
        fVar.mo17357b(16, 91);
        int i11 = 182;
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        int length = cVarArr2.length;
        if (length == 0) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(16, 93);
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            return;
        }
        char c = 0;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 == length + (-1) ? 93 : 44;
            FieldInfo cVar = cVarArr2[i12];
            Class<?> cls3 = cVar.f7800d;
            fVar.mo17359a(cVar.f7797a);
            fVar.mo17357b(58, C1722a.f7616a);
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                aVar2 = aVar2;
                length = length;
                i = i12;
                fVar.mo17357b(25, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                i11 = 182;
                fVar.mo17356b(182, f7608e, "writeInt", "(I)V");
                fVar.mo17357b(16, i13);
                fVar.mo17356b(182, f7608e, "write", "(I)V");
            } else if (cls3 == Long.TYPE) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17356b(i11, f7608e, "writeLong", "(J)V");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "write", "(I)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3 == Float.TYPE) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17366a(4);
                fVar.mo17356b(i11, f7608e, "writeFloat", "(FZ)V");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "write", "(I)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3 == Double.TYPE) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17366a(4);
                fVar.mo17356b(i11, f7608e, "writeDouble", "(DZ)V");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "write", "(I)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3 == Boolean.TYPE) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17356b(i11, f7608e, "write", "(Z)V");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "write", "(I)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3 == Character.TYPE) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17356b(184, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "writeString", "(Ljava/lang/String;C)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3 == String.class) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "writeString", "(Ljava/lang/String;C)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (cls3.isEnum()) {
                fVar.mo17357b(i9, aVar.m17097a("out"));
                fVar.mo17366a(89);
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17356b(i11, f7608e, "writeEnum", "(Ljava/lang/Enum;)V");
                fVar.mo17357b(i10, i13);
                fVar.mo17356b(i11, f7608e, "write", "(I)V");
                aVar2 = aVar2;
                length = length;
                i = i12;
            } else if (List.class.isAssignableFrom(cls3)) {
                java.lang.reflect.Type type2 = cVar.f7801e;
                if (type2 instanceof Class) {
                    type = Object.class;
                } else {
                    type = ((ParameterizedType) type2).getActualTypeArguments()[c];
                }
                if (type instanceof Class) {
                    cls2 = (Class) type;
                    if (cls2 == Object.class) {
                        cls2 = null;
                    }
                } else {
                    cls2 = null;
                }
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17363a(192, "java/util/List");
                fVar.mo17357b(58, aVar.m17097a(TUIKitConstants.Selection.LIST));
                if (cls2 != String.class || !aVar.f7622g) {
                    Label eVar2 = new Label();
                    Label eVar3 = new Label();
                    fVar.mo17357b(i9, aVar.m17097a(TUIKitConstants.Selection.LIST));
                    fVar.mo17364a(199, eVar3);
                    fVar.mo17357b(i9, aVar.m17097a("out"));
                    fVar.mo17356b(i11, f7608e, "writeNull", "()V");
                    fVar.mo17364a(167, eVar2);
                    fVar.mo17360a(eVar3);
                    fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
                    fVar.mo17356b(185, "java/util/List", "size", "()I");
                    fVar.mo17357b(54, aVar.m17097a("size"));
                    fVar.mo17357b(25, aVar.m17097a("out"));
                    fVar.mo17357b(16, 91);
                    fVar.mo17356b(182, f7608e, "write", "(I)V");
                    Label eVar4 = new Label();
                    Label eVar5 = new Label();
                    Label eVar6 = new Label();
                    fVar.mo17366a(3);
                    fVar.mo17357b(54, aVar.m17097a("i"));
                    fVar.mo17360a(eVar4);
                    fVar.mo17357b(21, aVar.m17097a("i"));
                    fVar.mo17357b(21, aVar.m17097a("size"));
                    fVar.mo17364a(162, eVar6);
                    fVar.mo17357b(21, aVar.m17097a("i"));
                    fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar5);
                    fVar.mo17357b(25, aVar.m17097a("out"));
                    fVar.mo17357b(16, 44);
                    length = length;
                    fVar.mo17356b(182, f7608e, "write", "(I)V");
                    fVar.mo17360a(eVar5);
                    fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
                    fVar.mo17357b(21, aVar.m17097a("i"));
                    fVar.mo17356b(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                    fVar.mo17357b(58, aVar.m17097a("list_item"));
                    Label eVar7 = new Label();
                    Label eVar8 = new Label();
                    fVar.mo17357b(25, aVar.m17097a("list_item"));
                    fVar.mo17364a(199, eVar8);
                    fVar.mo17357b(25, aVar.m17097a("out"));
                    i = i12;
                    fVar.mo17356b(182, f7608e, "writeNull", "()V");
                    fVar.mo17364a(167, eVar7);
                    fVar.mo17360a(eVar8);
                    Label eVar9 = new Label();
                    Label eVar10 = new Label();
                    if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                        eVar = eVar2;
                        i5 = i13;
                    } else {
                        fVar.mo17357b(25, aVar.m17097a("list_item"));
                        i5 = i13;
                        fVar.mo17356b(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                        fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                        fVar.mo17364a(166, eVar10);
                        aVar2.m17121a(aVar, fVar, cVar, cls2);
                        fVar.mo17357b(58, aVar.m17097a("list_item_desc"));
                        Label eVar11 = new Label();
                        Label eVar12 = new Label();
                        if (aVar.f7622g) {
                            fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                            fVar.mo17363a(193, f7610g);
                            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar11);
                            fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                            fVar.mo17363a(192, f7610g);
                            fVar.mo17357b(25, 1);
                            fVar.mo17357b(25, aVar.m17097a("list_item"));
                            if (aVar.f7625j) {
                                fVar.mo17366a(1);
                                eVar = eVar2;
                            } else {
                                fVar.mo17357b(21, aVar.m17097a("i"));
                                eVar = eVar2;
                                fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                            }
                            fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                            fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                            String str = f7610g;
                            fVar.mo17356b(182, str, "writeAsArrayNonContext", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                            fVar.mo17364a(167, eVar12);
                            fVar.mo17360a(eVar11);
                        } else {
                            eVar = eVar2;
                        }
                        fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                        fVar.mo17357b(25, 1);
                        fVar.mo17357b(25, aVar.m17097a("list_item"));
                        if (aVar.f7625j) {
                            fVar.mo17366a(1);
                        } else {
                            fVar.mo17357b(21, aVar.m17097a("i"));
                            fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                        }
                        fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                        fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                        String str2 = f7606c;
                        fVar.mo17356b(185, str2, "write", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                        fVar.mo17360a(eVar12);
                        fVar.mo17364a(167, eVar9);
                    }
                    fVar.mo17360a(eVar10);
                    fVar.mo17357b(25, 1);
                    fVar.mo17357b(25, aVar.m17097a("list_item"));
                    if (aVar.f7625j) {
                        fVar.mo17366a(1);
                    } else {
                        fVar.mo17357b(21, aVar.m17097a("i"));
                        fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    }
                    if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                        fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                    } else {
                        fVar.mo17359a(Type.m17352a(ASMUtils.m16952a((Class) type)));
                        fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                        fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    }
                    fVar.mo17360a(eVar9);
                    fVar.mo17360a(eVar7);
                    fVar.mo17355c(aVar.m17097a("i"), 1);
                    fVar.mo17364a(167, eVar4);
                    fVar.mo17360a(eVar6);
                    i7 = 25;
                    fVar.mo17357b(25, aVar.m17097a("out"));
                    i8 = 16;
                    fVar.mo17357b(16, 93);
                    i6 = 182;
                    fVar.mo17356b(182, f7608e, "write", "(I)V");
                    fVar.mo17360a(eVar);
                } else {
                    fVar.mo17357b(i9, aVar.m17097a("out"));
                    fVar.mo17357b(i9, aVar.m17097a(TUIKitConstants.Selection.LIST));
                    fVar.mo17356b(i11, f7608e, "write", "(Ljava/util/List;)V");
                    length = length;
                    i = i12;
                    i5 = i13;
                    i8 = 16;
                    i7 = 25;
                    i6 = 182;
                }
                fVar.mo17357b(i7, aVar.m17097a("out"));
                fVar.mo17357b(i8, i5);
                fVar.mo17356b(i6, f7608e, "write", "(I)V");
                aVar2 = this;
                i11 = 182;
            } else {
                length = length;
                i = i12;
                Label eVar13 = new Label();
                Label eVar14 = new Label();
                aVar2 = this;
                aVar2.m17125a(fVar, aVar, cVar);
                fVar.mo17366a(89);
                fVar.mo17357b(58, aVar.m17097a("field_" + cVar.f7800d.getName()));
                fVar.mo17364a(199, eVar14);
                fVar.mo17357b(25, aVar.m17097a("out"));
                fVar.mo17356b(182, f7608e, "writeNull", "()V");
                fVar.mo17364a(167, eVar13);
                fVar.mo17360a(eVar14);
                Label eVar15 = new Label();
                Label eVar16 = new Label();
                fVar.mo17357b(25, aVar.m17097a("field_" + cVar.f7800d.getName()));
                fVar.mo17356b(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls3)));
                fVar.mo17364a(166, eVar16);
                aVar2.m17122a(aVar, fVar, cVar);
                fVar.mo17357b(58, aVar.m17097a("fied_ser"));
                Label eVar17 = new Label();
                Label eVar18 = new Label();
                if (aVar.f7622g && Modifier.isPublic(cls3.getModifiers())) {
                    fVar.mo17357b(25, aVar.m17097a("fied_ser"));
                    fVar.mo17363a(193, f7610g);
                    fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar17);
                    fVar.mo17357b(25, aVar.m17097a("fied_ser"));
                    fVar.mo17363a(192, f7610g);
                    fVar.mo17357b(25, 1);
                    fVar.mo17357b(25, aVar.m17097a("field_" + cVar.f7800d.getName()));
                    fVar.mo17357b(25, C1722a.f7616a);
                    fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls3)));
                    fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                    String str3 = f7610g;
                    fVar.mo17356b(182, str3, "writeAsArrayNonContext", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    fVar.mo17364a(167, eVar18);
                    fVar.mo17360a(eVar17);
                }
                fVar.mo17357b(25, aVar.m17097a("fied_ser"));
                fVar.mo17357b(25, 1);
                fVar.mo17357b(25, aVar.m17097a("field_" + cVar.f7800d.getName()));
                fVar.mo17357b(25, C1722a.f7616a);
                fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls3)));
                fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                String str4 = f7606c;
                fVar.mo17356b(185, str4, "write", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                fVar.mo17360a(eVar18);
                fVar.mo17364a(167, eVar15);
                fVar.mo17360a(eVar16);
                String e = cVar.m16936e();
                fVar.mo17357b(25, 1);
                fVar.mo17357b(25, aVar.m17097a("field_" + cVar.f7800d.getName()));
                if (e != null) {
                    fVar.mo17359a(e);
                    i2 = 182;
                    fVar.mo17356b(182, f7605b, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                } else {
                    fVar.mo17357b(25, C1722a.f7616a);
                    if (!(cVar.f7801e instanceof Class)) {
                        i4 = 25;
                        i3 = 0;
                    } else if (((Class) cVar.f7801e).isPrimitive()) {
                        fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                        i2 = 182;
                    } else {
                        i4 = 25;
                        i3 = 0;
                    }
                    fVar.mo17357b(i4, i3);
                    String str5 = aVar.f7620e;
                    fVar.mo17362a(180, str5, cVar.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                    fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                    i2 = 182;
                    fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                }
                fVar.mo17360a(eVar15);
                fVar.mo17360a(eVar13);
                fVar.mo17357b(25, aVar.m17097a("out"));
                fVar.mo17357b(16, i13);
                fVar.mo17356b(i2, f7608e, "write", "(I)V");
                i11 = 182;
            }
            i12 = i + 1;
            cVarArr2 = cVarArr;
            i10 = 16;
            i9 = 25;
            c = 0;
        }
    }

    /* renamed from: b */
    private void m17112b(Class<?> cls, MethodVisitor fVar, FieldInfo[] cVarArr, C1722a aVar) throws Exception {
        String str;
        int i;
        int i2;
        Label eVar = new Label();
        int length = cVarArr.length;
        if (!aVar.f7622g) {
            Label eVar2 = new Label();
            Label eVar3 = new Label();
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17359a(Integer.valueOf(SerializerFeature.PrettyFormat.f7740E));
            fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar3);
            boolean z = false;
            for (FieldInfo cVar : cVarArr) {
                if (cVar.f7798b != null) {
                    z = true;
                }
            }
            if (z) {
                fVar.mo17357b(25, aVar.m17097a("out"));
                fVar.mo17359a(Integer.valueOf(SerializerFeature.IgnoreErrorGetter.f7740E));
                fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar2);
            } else {
                fVar.mo17364a(167, eVar2);
            }
            fVar.mo17360a(eVar3);
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 2);
            fVar.mo17357b(25, 3);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(21, 5);
            fVar.mo17356b(183, f7610g, "write", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            fVar.mo17366a(177);
            fVar.mo17360a(eVar2);
        }
        if (!aVar.f7625j) {
            Label eVar4 = new Label();
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 2);
            fVar.mo17357b(21, 5);
            fVar.mo17356b(182, f7610g, "writeReference", "(L" + f7605b + ";Ljava/lang/Object;I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar4);
            fVar.mo17366a(177);
            fVar.mo17360a(eVar4);
        }
        if (aVar.f7622g) {
            str = aVar.f7625j ? "writeAsArrayNonContext" : "writeAsArray";
        } else {
            str = "writeAsArrayNormal";
        }
        if ((aVar.f7621f.f7664g & SerializerFeature.BeanToArray.f7740E) == 0) {
            Label eVar5 = new Label();
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17359a(Integer.valueOf(SerializerFeature.BeanToArray.f7740E));
            fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar5);
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 2);
            fVar.mo17357b(25, 3);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(21, 5);
            fVar.mo17356b(182, aVar.f7620e, str, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            fVar.mo17366a(177);
            fVar.mo17360a(eVar5);
        } else {
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 2);
            fVar.mo17357b(25, 3);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(21, 5);
            fVar.mo17356b(182, aVar.f7620e, str, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            fVar.mo17366a(177);
        }
        if (!aVar.f7625j) {
            fVar.mo17357b(25, 1);
            fVar.mo17356b(182, f7605b, "getContext", "()" + f7612i);
            fVar.mo17357b(58, aVar.m17097a("parent"));
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("parent"));
            fVar.mo17357b(25, 2);
            fVar.mo17357b(25, 3);
            fVar.mo17359a(Integer.valueOf(aVar.f7621f.f7664g));
            fVar.mo17356b(182, f7605b, "setContext", "(" + f7612i + "Ljava/lang/Object;Ljava/lang/Object;I)V");
        }
        if (!aVar.f7622g) {
            Label eVar6 = new Label();
            Label eVar7 = new Label();
            Label eVar8 = new Label();
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(25, 2);
            fVar.mo17356b(182, f7605b, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar7);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(25, 2);
            fVar.mo17356b(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            fVar.mo17364a(165, eVar7);
            fVar.mo17360a(eVar8);
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(16, 123);
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            if (aVar.f7621f.f7660c != null) {
                fVar.mo17359a(aVar.f7621f.f7660c);
                i2 = 2;
            } else {
                fVar.mo17366a(1);
                i2 = 2;
            }
            fVar.mo17357b(25, i2);
            fVar.mo17356b(182, f7610g, "writeClassName", "(L" + f7605b + ";Ljava/lang/String;Ljava/lang/Object;)V");
            fVar.mo17357b(16, 44);
            fVar.mo17364a(167, eVar6);
            fVar.mo17360a(eVar7);
            fVar.mo17357b(16, 123);
            fVar.mo17360a(eVar6);
        } else {
            fVar.mo17357b(16, 123);
        }
        fVar.mo17357b(54, aVar.m17097a("seperator"));
        if (!aVar.f7622g) {
            m17126a(fVar, aVar);
        }
        if (!aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17356b(182, f7608e, "isNotWriteDefaultValue", "()Z");
            fVar.mo17357b(54, aVar.m17097a("notWriteDefaultValue"));
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 0);
            fVar.mo17356b(182, f7605b, "checkValue", "(" + f7613j + ")Z");
            fVar.mo17357b(54, aVar.m17097a("checkValue"));
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 0);
            fVar.mo17356b(182, f7605b, "hasNameFilters", "(" + f7613j + ")Z");
            fVar.mo17357b(54, aVar.m17097a("hasNameFilters"));
        }
        int i3 = 0;
        while (i3 < length) {
            FieldInfo cVar2 = cVarArr[i3];
            Class<?> cls2 = cVar2.f7800d;
            fVar.mo17359a(cVar2.f7797a);
            fVar.mo17357b(58, C1722a.f7616a);
            if (cls2 == Byte.TYPE || cls2 == Short.TYPE || cls2 == Integer.TYPE) {
                i = i3;
                m17118a(cls, fVar, cVar2, aVar, aVar.m17097a(cls2.getName()), 'I');
            } else if (cls2 == Long.TYPE) {
                m17108c(cls, fVar, cVar2, aVar);
                i = i3;
            } else if (cls2 == Float.TYPE) {
                m17105d(cls, fVar, cVar2, aVar);
                i = i3;
            } else if (cls2 == Double.TYPE) {
                m17103e(cls, fVar, cVar2, aVar);
                i = i3;
            } else if (cls2 == Boolean.TYPE) {
                i = i3;
                m17118a(cls, fVar, cVar2, aVar, aVar.m17097a("boolean"), 'Z');
            } else {
                i = i3;
                if (cls2 == Character.TYPE) {
                    m17118a(cls, fVar, cVar2, aVar, aVar.m17097a("char"), 'C');
                } else if (cls2 == String.class) {
                    m17100g(cls, fVar, cVar2, aVar);
                } else if (cls2 == BigDecimal.class) {
                    m17101f(cls, fVar, cVar2, aVar);
                } else if (List.class.isAssignableFrom(cls2)) {
                    m17099h(cls, fVar, cVar2, aVar);
                } else if (cls2.isEnum()) {
                    m17113b(cls, fVar, cVar2, aVar);
                } else {
                    m17119a(cls, fVar, cVar2, aVar);
                }
            }
            i3 = i + 1;
        }
        if (!aVar.f7622g) {
            m17116b(fVar, aVar);
        }
        Label eVar9 = new Label();
        Label eVar10 = new Label();
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17365a(16, 123);
        fVar.mo17364a(160, eVar9);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(16, 123);
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        fVar.mo17360a(eVar9);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(16, 125);
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        fVar.mo17360a(eVar10);
        fVar.mo17360a(eVar);
        if (!aVar.f7625j) {
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("parent"));
            fVar.mo17356b(182, f7605b, "setContext", "(" + f7612i + ")V");
        }
    }

    /* renamed from: a */
    private void m17119a(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(58, aVar.m17097a("object"));
        m17123a(fVar, cVar, aVar, eVar);
        m17106d(fVar, cVar, aVar, eVar);
        fVar.mo17360a(eVar);
    }

    /* renamed from: b */
    private void m17113b(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        m17114b(fVar, cVar, aVar, eVar3);
        m17125a(fVar, aVar, cVar);
        fVar.mo17363a(192, "java/lang/Enum");
        fVar.mo17357b(58, aVar.m17097a("enum"));
        m17123a(fVar, cVar, aVar, eVar3);
        fVar.mo17357b(25, aVar.m17097a("enum"));
        fVar.mo17364a(199, eVar);
        m17110c(fVar, cVar, aVar);
        fVar.mo17364a(167, eVar2);
        fVar.mo17360a(eVar);
        if (aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(21, aVar.m17097a("seperator"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17357b(25, aVar.m17097a("enum"));
            fVar.mo17356b(182, "java/lang/Enum", "name", "()Ljava/lang/String;");
            fVar.mo17356b(182, f7608e, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(21, aVar.m17097a("seperator"));
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17366a(3);
            fVar.mo17356b(182, f7608e, "writeFieldName", "(Ljava/lang/String;Z)V");
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("enum"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cVar.f7800d)));
            fVar.mo17359a(Integer.valueOf(cVar.f7804h));
            fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        }
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar2);
        fVar.mo17360a(eVar3);
    }

    /* renamed from: a */
    private void m17118a(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar, int i, char c) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(54, i);
        m17123a(fVar, cVar, aVar, eVar);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17357b(21, i);
        String str = f7608e;
        fVar.mo17356b(182, str, "writeFieldValue", "(CLjava/lang/String;" + c + ")V");
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar);
    }

    /* renamed from: c */
    private void m17108c(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(55, aVar.m17096a("long", 2));
        m17123a(fVar, cVar, aVar, eVar);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17357b(22, aVar.m17096a("long", 2));
        fVar.mo17356b(182, f7608e, "writeFieldValue", "(CLjava/lang/String;J)V");
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar);
    }

    /* renamed from: d */
    private void m17105d(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(56, aVar.m17097a("float"));
        m17123a(fVar, cVar, aVar, eVar);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17357b(23, aVar.m17097a("float"));
        fVar.mo17356b(182, f7608e, "writeFieldValue", "(CLjava/lang/String;F)V");
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar);
    }

    /* renamed from: e */
    private void m17103e(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(57, aVar.m17096a("double", 2));
        m17123a(fVar, cVar, aVar, eVar);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17357b(24, aVar.m17096a("double", 2));
        fVar.mo17356b(182, f7608e, "writeFieldValue", "(CLjava/lang/String;D)V");
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar);
    }

    /* renamed from: a */
    private void m17125a(MethodVisitor fVar, C1722a aVar, FieldInfo cVar) {
        Method method = cVar.f7798b;
        if (method != null) {
            fVar.mo17357b(25, aVar.m17097a("entity"));
            Class<?> declaringClass = method.getDeclaringClass();
            fVar.mo17356b(declaringClass.isInterface() ? 185 : 182, ASMUtils.m16949b(declaringClass), method.getName(), ASMUtils.m16950a(method));
            if (!method.getReturnType().equals(cVar.f7800d)) {
                fVar.mo17363a(192, ASMUtils.m16949b(cVar.f7800d));
                return;
            }
            return;
        }
        fVar.mo17357b(25, aVar.m17097a("entity"));
        Field field = cVar.f7799c;
        fVar.mo17362a(180, ASMUtils.m16949b(cVar.f7802f), field.getName(), ASMUtils.m16952a(field.getType()));
        if (!field.getType().equals(cVar.f7800d)) {
            fVar.mo17363a(192, ASMUtils.m16949b(cVar.f7800d));
        }
    }

    /* renamed from: f */
    private void m17101f(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(58, aVar.m17097a("decimal"));
        m17123a(fVar, cVar, aVar, eVar);
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        Label eVar4 = new Label();
        fVar.mo17360a(eVar2);
        fVar.mo17357b(25, aVar.m17097a("decimal"));
        fVar.mo17364a(199, eVar3);
        m17110c(fVar, cVar, aVar);
        fVar.mo17364a(167, eVar4);
        fVar.mo17360a(eVar3);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17357b(25, aVar.m17097a("decimal"));
        fVar.mo17356b(182, f7608e, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
        m17107d(fVar, aVar);
        fVar.mo17364a(167, eVar4);
        fVar.mo17360a(eVar4);
        fVar.mo17360a(eVar);
    }

    /* renamed from: g */
    private void m17100g(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        if (cVar.f7797a.equals(aVar.f7621f.f7660c)) {
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 4);
            fVar.mo17357b(25, 2);
            fVar.mo17356b(182, f7605b, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar);
        }
        m17114b(fVar, cVar, aVar, eVar);
        m17125a(fVar, aVar, cVar);
        fVar.mo17357b(58, aVar.m17097a("string"));
        m17123a(fVar, cVar, aVar, eVar);
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        fVar.mo17357b(25, aVar.m17097a("string"));
        fVar.mo17364a(199, eVar2);
        m17110c(fVar, cVar, aVar);
        fVar.mo17364a(167, eVar3);
        fVar.mo17360a(eVar2);
        if (aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(21, aVar.m17097a("seperator"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17357b(25, aVar.m17097a("string"));
            fVar.mo17356b(182, f7608e, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
        } else {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(21, aVar.m17097a("seperator"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17357b(25, aVar.m17097a("string"));
            fVar.mo17356b(182, f7608e, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
        }
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar3);
        fVar.mo17360a(eVar);
    }

    /* renamed from: h */
    private void m17099h(Class<?> cls, MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar;
        Label eVar2;
        Label eVar3;
        int i;
        int i2;
        int i3;
        Label eVar4;
        java.lang.reflect.Type e = TypeUtils.m16870e(cVar.f7801e);
        Class<?> cls2 = e instanceof Class ? (Class) e : null;
        if (cls2 == Object.class || cls2 == Serializable.class) {
            cls2 = null;
        }
        Label eVar5 = new Label();
        Label eVar6 = new Label();
        Label eVar7 = new Label();
        m17114b(fVar, cVar, aVar, eVar5);
        m17125a(fVar, aVar, cVar);
        fVar.mo17363a(192, "java/util/List");
        fVar.mo17357b(58, aVar.m17097a(TUIKitConstants.Selection.LIST));
        m17123a(fVar, cVar, aVar, eVar5);
        fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
        fVar.mo17364a(199, eVar6);
        m17110c(fVar, cVar, aVar);
        fVar.mo17364a(167, eVar7);
        fVar.mo17360a(eVar6);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        m17111c(fVar, aVar);
        fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
        fVar.mo17356b(185, "java/util/List", "size", "()I");
        fVar.mo17357b(54, aVar.m17097a("size"));
        Label eVar8 = new Label();
        Label eVar9 = new Label();
        fVar.mo17357b(21, aVar.m17097a("size"));
        fVar.mo17366a(3);
        fVar.mo17364a(160, eVar8);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17359a("[]");
        fVar.mo17356b(182, f7608e, "write", "(Ljava/lang/String;)V");
        fVar.mo17364a(167, eVar9);
        fVar.mo17360a(eVar8);
        if (!aVar.f7625j) {
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17356b(182, f7605b, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
        }
        if (e != String.class || !aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(16, 91);
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            Label eVar10 = new Label();
            Label eVar11 = new Label();
            Label eVar12 = new Label();
            fVar.mo17366a(3);
            fVar.mo17357b(54, aVar.m17097a("i"));
            fVar.mo17360a(eVar10);
            fVar.mo17357b(21, aVar.m17097a("i"));
            fVar.mo17357b(21, aVar.m17097a("size"));
            fVar.mo17364a(162, eVar12);
            fVar.mo17357b(21, aVar.m17097a("i"));
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar11);
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(16, 44);
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            fVar.mo17360a(eVar11);
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
            fVar.mo17357b(21, aVar.m17097a("i"));
            fVar.mo17356b(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
            fVar.mo17357b(58, aVar.m17097a("list_item"));
            Label eVar13 = new Label();
            Label eVar14 = new Label();
            fVar.mo17357b(25, aVar.m17097a("list_item"));
            fVar.mo17364a(199, eVar14);
            fVar.mo17357b(25, aVar.m17097a("out"));
            eVar3 = eVar5;
            fVar.mo17356b(182, f7608e, "writeNull", "()V");
            fVar.mo17364a(167, eVar13);
            fVar.mo17360a(eVar14);
            Label eVar15 = new Label();
            Label eVar16 = new Label();
            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                eVar = eVar7;
                eVar4 = eVar12;
                eVar2 = eVar9;
            } else {
                fVar.mo17357b(25, aVar.m17097a("list_item"));
                eVar = eVar7;
                fVar.mo17356b(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                fVar.mo17364a(166, eVar16);
                m17121a(aVar, fVar, cVar, cls2);
                fVar.mo17357b(58, aVar.m17097a("list_item_desc"));
                Label eVar17 = new Label();
                Label eVar18 = new Label();
                if (aVar.f7622g) {
                    String str = (!aVar.f7625j || !aVar.f7622g) ? "write" : "writeDirectNonContext";
                    fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                    fVar.mo17363a(193, f7610g);
                    fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar17);
                    fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                    eVar2 = eVar9;
                    fVar.mo17363a(192, f7610g);
                    fVar.mo17357b(25, 1);
                    fVar.mo17357b(25, aVar.m17097a("list_item"));
                    if (aVar.f7625j) {
                        fVar.mo17366a(1);
                        eVar4 = eVar12;
                    } else {
                        fVar.mo17357b(21, aVar.m17097a("i"));
                        eVar4 = eVar12;
                        fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    }
                    fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                    fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                    fVar.mo17356b(182, f7610g, str, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                    fVar.mo17364a(167, eVar18);
                    fVar.mo17360a(eVar17);
                } else {
                    eVar4 = eVar12;
                    eVar2 = eVar9;
                }
                fVar.mo17357b(25, aVar.m17097a("list_item_desc"));
                fVar.mo17357b(25, 1);
                fVar.mo17357b(25, aVar.m17097a("list_item"));
                if (aVar.f7625j) {
                    fVar.mo17366a(1);
                } else {
                    fVar.mo17357b(21, aVar.m17097a("i"));
                    fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                }
                fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls2)));
                fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                fVar.mo17356b(185, f7606c, "write", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                fVar.mo17360a(eVar18);
                fVar.mo17364a(167, eVar15);
            }
            fVar.mo17360a(eVar16);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("list_item"));
            if (aVar.f7625j) {
                fVar.mo17366a(1);
            } else {
                fVar.mo17357b(21, aVar.m17097a("i"));
                fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            }
            if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            } else {
                fVar.mo17359a(Type.m17352a(ASMUtils.m16952a((Class) e)));
                fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            }
            fVar.mo17360a(eVar15);
            fVar.mo17360a(eVar13);
            fVar.mo17355c(aVar.m17097a("i"), 1);
            fVar.mo17364a(167, eVar10);
            fVar.mo17360a(eVar4);
            i2 = 25;
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(16, 93);
            i = 182;
            fVar.mo17356b(182, f7608e, "write", "(I)V");
            i3 = 1;
        } else {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
            fVar.mo17356b(182, f7608e, "write", "(Ljava/util/List;)V");
            eVar3 = eVar5;
            eVar = eVar7;
            eVar2 = eVar9;
            i3 = 1;
            i2 = 25;
            i = 182;
        }
        fVar.mo17357b(i2, i3);
        fVar.mo17356b(i, f7605b, "popContext", "()V");
        fVar.mo17360a(eVar2);
        m17107d(fVar, aVar);
        fVar.mo17360a(eVar);
        fVar.mo17360a(eVar3);
    }

    /* renamed from: a */
    private void m17123a(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        if (cVar.f7808l) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17359a(Integer.valueOf(SerializerFeature.SkipTransientField.f7740E));
            fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar);
        }
        m17104e(fVar, cVar, aVar, eVar);
        if (!aVar.f7622g) {
            m17124a(fVar, cVar, aVar);
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            m17115b(fVar, cVar, aVar);
            m17102f(fVar, cVar, aVar, eVar);
        }
    }

    /* renamed from: b */
    private void m17114b(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        if (!aVar.f7622g) {
            fVar.mo17357b(25, 0);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, 2);
            fVar.mo17357b(25, C1722a.f7616a);
            String str = f7610g;
            fVar.mo17356b(182, str, "applyName", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/String;)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            m17109c(fVar, cVar, aVar, eVar);
        }
        if (cVar.f7799c == null) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17359a(Integer.valueOf(SerializerFeature.IgnoreNonFieldGetter.f7740E));
            fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar);
        }
    }

    /* renamed from: c */
    private void m17109c(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17359a(cVar.f7806j);
        String str = f7610g;
        fVar.mo17356b(182, str, "applyLabel", "(L" + f7605b + ";Ljava/lang/String;)Z");
        fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
    }

    /* renamed from: d */
    private void m17106d(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        String e = cVar.m16936e();
        Class<?> cls = cVar.f7800d;
        Label eVar2 = new Label();
        if (aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("object"));
        } else {
            fVar.mo17357b(25, C1722a.f7618c);
        }
        fVar.mo17366a(89);
        fVar.mo17357b(58, aVar.m17097a("object"));
        fVar.mo17364a(199, eVar2);
        m17110c(fVar, cVar, aVar);
        fVar.mo17364a(167, eVar);
        fVar.mo17360a(eVar2);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        m17111c(fVar, aVar);
        Label eVar3 = new Label();
        Label eVar4 = new Label();
        if (Modifier.isPublic(cls.getModifiers()) && !ParserConfig.m17144a(cls)) {
            fVar.mo17357b(25, aVar.m17097a("object"));
            fVar.mo17356b(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls)));
            fVar.mo17364a(166, eVar4);
            m17122a(aVar, fVar, cVar);
            fVar.mo17357b(58, aVar.m17097a("fied_ser"));
            Label eVar5 = new Label();
            Label eVar6 = new Label();
            fVar.mo17357b(25, aVar.m17097a("fied_ser"));
            fVar.mo17363a(193, f7610g);
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar5);
            boolean z = (cVar.f7804h & SerializerFeature.DisableCircularReferenceDetect.f7740E) != 0;
            boolean z2 = (cVar.f7804h & SerializerFeature.BeanToArray.f7740E) != 0;
            String str = (z || (aVar.f7625j && aVar.f7622g)) ? z2 ? "writeAsArrayNonContext" : "writeDirectNonContext" : z2 ? "writeAsArray" : "write";
            fVar.mo17357b(25, aVar.m17097a("fied_ser"));
            fVar.mo17363a(192, f7610g);
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("object"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17357b(25, 0);
            String str2 = aVar.f7620e;
            fVar.mo17362a(180, str2, cVar.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            fVar.mo17359a(Integer.valueOf(cVar.f7804h));
            String str3 = f7610g;
            fVar.mo17356b(182, str3, str, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            fVar.mo17364a(167, eVar6);
            fVar.mo17360a(eVar5);
            fVar.mo17357b(25, aVar.m17097a("fied_ser"));
            fVar.mo17357b(25, 1);
            fVar.mo17357b(25, aVar.m17097a("object"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17357b(25, 0);
            String str4 = aVar.f7620e;
            fVar.mo17362a(180, str4, cVar.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            fVar.mo17359a(Integer.valueOf(cVar.f7804h));
            String str5 = f7606c;
            fVar.mo17356b(185, str5, "write", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            fVar.mo17360a(eVar6);
            fVar.mo17364a(167, eVar3);
        }
        fVar.mo17360a(eVar4);
        fVar.mo17357b(25, 1);
        if (aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("object"));
        } else {
            fVar.mo17357b(25, C1722a.f7618c);
        }
        if (e != null) {
            fVar.mo17359a(e);
            fVar.mo17356b(182, f7605b, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
        } else {
            fVar.mo17357b(25, C1722a.f7616a);
            if (!(cVar.f7801e instanceof Class) || !((Class) cVar.f7801e).isPrimitive()) {
                if (cVar.f7800d == String.class) {
                    fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(String.class)));
                } else {
                    fVar.mo17357b(25, 0);
                    String str6 = aVar.f7620e;
                    fVar.mo17362a(180, str6, cVar.f7797a + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                }
                fVar.mo17359a(Integer.valueOf(cVar.f7804h));
                fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            } else {
                fVar.mo17356b(182, f7605b, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            }
        }
        fVar.mo17360a(eVar3);
        m17107d(fVar, aVar);
    }

    /* renamed from: a */
    private void m17126a(MethodVisitor fVar, C1722a aVar) {
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 2);
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        String str = f7610g;
        fVar.mo17356b(182, str, "writeBefore", "(L" + f7605b + ";Ljava/lang/Object;C)C");
        fVar.mo17357b(54, aVar.m17097a("seperator"));
    }

    /* renamed from: b */
    private void m17116b(MethodVisitor fVar, C1722a aVar) {
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 2);
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        String str = f7610g;
        fVar.mo17356b(182, str, "writeAfter", "(L" + f7605b + ";Ljava/lang/Object;C)C");
        fVar.mo17357b(54, aVar.m17097a("seperator"));
    }

    /* renamed from: e */
    private void m17104e(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        if (!aVar.f7622g) {
            Label eVar2 = new Label();
            fVar.mo17357b(21, aVar.m17097a("notWriteDefaultValue"));
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar2);
            Class<?> cls = cVar.f7800d;
            if (cls == Boolean.TYPE) {
                fVar.mo17357b(21, aVar.m17097a("boolean"));
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Byte.TYPE) {
                fVar.mo17357b(21, aVar.m17097a("byte"));
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Short.TYPE) {
                fVar.mo17357b(21, aVar.m17097a("short"));
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Integer.TYPE) {
                fVar.mo17357b(21, aVar.m17097a("int"));
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Long.TYPE) {
                fVar.mo17357b(22, aVar.m17097a("long"));
                fVar.mo17366a(9);
                fVar.mo17366a(148);
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Float.TYPE) {
                fVar.mo17357b(23, aVar.m17097a("float"));
                fVar.mo17366a(11);
                fVar.mo17366a(149);
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            } else if (cls == Double.TYPE) {
                fVar.mo17357b(24, aVar.m17097a("double"));
                fVar.mo17366a(14);
                fVar.mo17366a(Constants.ERR_PUBLISH_STREAM_CDN_ERROR);
                fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            }
            fVar.mo17360a(eVar2);
        }
    }

    /* renamed from: a */
    private void m17124a(MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Class<?> cls = cVar.f7800d;
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 2);
        fVar.mo17357b(25, C1722a.f7616a);
        if (cls == Byte.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("byte"));
            fVar.mo17356b(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("short"));
            fVar.mo17356b(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("int"));
            fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("char"));
            fVar.mo17356b(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            fVar.mo17357b(22, aVar.m17096a("long", 2));
            fVar.mo17356b(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            fVar.mo17357b(23, aVar.m17097a("float"));
            fVar.mo17356b(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            fVar.mo17357b(24, aVar.m17096a("double", 2));
            fVar.mo17356b(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("boolean"));
            fVar.mo17356b(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            fVar.mo17357b(25, aVar.m17097a("decimal"));
        } else if (cls == String.class) {
            fVar.mo17357b(25, aVar.m17097a("string"));
        } else if (cls.isEnum()) {
            fVar.mo17357b(25, aVar.m17097a("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
        } else {
            fVar.mo17357b(25, aVar.m17097a("object"));
        }
        String str = f7610g;
        fVar.mo17356b(182, str, TUIKitConstants.Group.MEMBER_APPLY, "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
    }

    /* renamed from: f */
    private void m17102f(MethodVisitor fVar, FieldInfo cVar, C1722a aVar, Label eVar) {
        Label eVar2 = new Label();
        Class<?> cls = cVar.f7800d;
        if (cls.isPrimitive()) {
            Label eVar3 = new Label();
            fVar.mo17357b(21, aVar.m17097a("checkValue"));
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar3);
            fVar.mo17366a(1);
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(58, C1722a.f7618c);
            fVar.mo17364a(167, eVar2);
            fVar.mo17360a(eVar3);
        }
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 0);
        fVar.mo17359a(Integer.valueOf(aVar.m17094b(cVar.f7797a)));
        String str = f7610g;
        fVar.mo17356b(182, str, "getBeanContext", "(I)" + ASMUtils.m16952a(BeanContext.class));
        fVar.mo17357b(25, 2);
        fVar.mo17357b(25, C1722a.f7616a);
        if (cls == Byte.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("byte"));
            fVar.mo17356b(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Short.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("short"));
            fVar.mo17356b(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Integer.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("int"));
            fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Character.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("char"));
            fVar.mo17356b(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Long.TYPE) {
            fVar.mo17357b(22, aVar.m17096a("long", 2));
            fVar.mo17356b(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Float.TYPE) {
            fVar.mo17357b(23, aVar.m17097a("float"));
            fVar.mo17356b(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Double.TYPE) {
            fVar.mo17357b(24, aVar.m17096a("double", 2));
            fVar.mo17356b(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == Boolean.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("boolean"));
            fVar.mo17356b(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
            fVar.mo17366a(89);
            fVar.mo17357b(58, C1722a.f7617b);
        } else if (cls == BigDecimal.class) {
            fVar.mo17357b(25, aVar.m17097a("decimal"));
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(25, C1722a.f7617b);
        } else if (cls == String.class) {
            fVar.mo17357b(25, aVar.m17097a("string"));
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(25, C1722a.f7617b);
        } else if (cls.isEnum()) {
            fVar.mo17357b(25, aVar.m17097a("enum"));
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(25, C1722a.f7617b);
        } else if (List.class.isAssignableFrom(cls)) {
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(25, C1722a.f7617b);
        } else {
            fVar.mo17357b(25, aVar.m17097a("object"));
            fVar.mo17357b(58, C1722a.f7617b);
            fVar.mo17357b(25, C1722a.f7617b);
        }
        String str2 = f7610g;
        fVar.mo17356b(182, str2, "processValue", "(L" + f7605b + ";" + ASMUtils.m16952a(BeanContext.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
        fVar.mo17357b(58, C1722a.f7618c);
        fVar.mo17357b(25, C1722a.f7617b);
        fVar.mo17357b(25, C1722a.f7618c);
        fVar.mo17364a(165, eVar2);
        m17106d(fVar, cVar, aVar, eVar);
        fVar.mo17364a(167, eVar);
        fVar.mo17360a(eVar2);
    }

    /* renamed from: b */
    private void m17115b(MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Label eVar = new Label();
        fVar.mo17357b(21, aVar.m17097a("hasNameFilters"));
        fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
        Class<?> cls = cVar.f7800d;
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 2);
        fVar.mo17357b(25, C1722a.f7616a);
        if (cls == Byte.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("byte"));
            fVar.mo17356b(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        } else if (cls == Short.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("short"));
            fVar.mo17356b(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        } else if (cls == Integer.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("int"));
            fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        } else if (cls == Character.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("char"));
            fVar.mo17356b(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
        } else if (cls == Long.TYPE) {
            fVar.mo17357b(22, aVar.m17096a("long", 2));
            fVar.mo17356b(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        } else if (cls == Float.TYPE) {
            fVar.mo17357b(23, aVar.m17097a("float"));
            fVar.mo17356b(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        } else if (cls == Double.TYPE) {
            fVar.mo17357b(24, aVar.m17096a("double", 2));
            fVar.mo17356b(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        } else if (cls == Boolean.TYPE) {
            fVar.mo17357b(21, aVar.m17097a("boolean"));
            fVar.mo17356b(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
        } else if (cls == BigDecimal.class) {
            fVar.mo17357b(25, aVar.m17097a("decimal"));
        } else if (cls == String.class) {
            fVar.mo17357b(25, aVar.m17097a("string"));
        } else if (cls.isEnum()) {
            fVar.mo17357b(25, aVar.m17097a("enum"));
        } else if (List.class.isAssignableFrom(cls)) {
            fVar.mo17357b(25, aVar.m17097a(TUIKitConstants.Selection.LIST));
        } else {
            fVar.mo17357b(25, aVar.m17097a("object"));
        }
        String str = f7610g;
        fVar.mo17356b(182, str, "processKey", "(L" + f7605b + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
        fVar.mo17357b(58, C1722a.f7616a);
        fVar.mo17360a(eVar);
    }

    /* renamed from: c */
    private void m17110c(MethodVisitor fVar, FieldInfo cVar, C1722a aVar) {
        Class<?> cls = cVar.f7800d;
        Label eVar = new Label();
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        Label eVar4 = new Label();
        fVar.mo17360a(eVar);
        JSONField d = cVar.m16937d();
        int a = d != null ? SerializerFeature.m16997a(d.m17427f()) : 0;
        if ((SerializerFeature.f7712G & a) == 0) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17359a(Integer.valueOf(SerializerFeature.f7712G));
            fVar.mo17356b(182, f7608e, "isEnabled", "(I)Z");
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar2);
        }
        fVar.mo17360a(eVar3);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(21, aVar.m17097a("seperator"));
        fVar.mo17356b(182, f7608e, "write", "(I)V");
        m17111c(fVar, aVar);
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17359a(Integer.valueOf(a));
        if (cls == String.class || cls == Character.class) {
            fVar.mo17359a(Integer.valueOf(SerializerFeature.WriteNullStringAsEmpty.f7740E));
        } else if (Number.class.isAssignableFrom(cls)) {
            fVar.mo17359a(Integer.valueOf(SerializerFeature.WriteNullNumberAsZero.f7740E));
        } else if (cls == Boolean.class) {
            fVar.mo17359a(Integer.valueOf(SerializerFeature.WriteNullBooleanAsFalse.f7740E));
        } else if (Collection.class.isAssignableFrom(cls) || cls.isArray()) {
            fVar.mo17359a(Integer.valueOf(SerializerFeature.WriteNullListAsEmpty.f7740E));
        } else {
            fVar.mo17359a((Object) 0);
        }
        fVar.mo17356b(182, f7608e, "writeNull", "(II)V");
        m17107d(fVar, aVar);
        fVar.mo17364a(167, eVar4);
        fVar.mo17360a(eVar2);
        fVar.mo17360a(eVar4);
    }

    /* renamed from: c */
    private void m17111c(MethodVisitor fVar, C1722a aVar) {
        if (aVar.f7622g) {
            fVar.mo17357b(25, aVar.m17097a("out"));
            fVar.mo17357b(25, C1722a.f7616a);
            fVar.mo17356b(182, f7608e, "writeFieldNameDirect", "(Ljava/lang/String;)V");
            return;
        }
        fVar.mo17357b(25, aVar.m17097a("out"));
        fVar.mo17357b(25, C1722a.f7616a);
        fVar.mo17366a(3);
        fVar.mo17356b(182, f7608e, "writeFieldName", "(Ljava/lang/String;Z)V");
    }

    /* renamed from: d */
    private void m17107d(MethodVisitor fVar, C1722a aVar) {
        fVar.mo17357b(16, 44);
        fVar.mo17357b(54, aVar.m17097a("seperator"));
    }

    /* renamed from: a */
    private void m17121a(C1722a aVar, MethodVisitor fVar, FieldInfo cVar, Class<?> cls) {
        Label eVar = new Label();
        fVar.mo17357b(25, 0);
        String str = aVar.f7620e;
        fVar.mo17362a(180, str, cVar.f7797a + "_asm_list_item_ser_", f7607d);
        fVar.mo17364a(199, eVar);
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cls)));
        String str2 = f7605b;
        fVar.mo17356b(182, str2, "getObjectWriter", "(Ljava/lang/Class;)" + f7607d);
        String str3 = aVar.f7620e;
        fVar.mo17362a(181, str3, cVar.f7797a + "_asm_list_item_ser_", f7607d);
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, 0);
        String str4 = aVar.f7620e;
        fVar.mo17362a(180, str4, cVar.f7797a + "_asm_list_item_ser_", f7607d);
    }

    /* renamed from: a */
    private void m17122a(C1722a aVar, MethodVisitor fVar, FieldInfo cVar) {
        Label eVar = new Label();
        fVar.mo17357b(25, 0);
        String str = aVar.f7620e;
        fVar.mo17362a(180, str, cVar.f7797a + "_asm_ser_", f7607d);
        fVar.mo17364a(199, eVar);
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17359a(Type.m17352a(ASMUtils.m16952a(cVar.f7800d)));
        String str2 = f7605b;
        fVar.mo17356b(182, str2, "getObjectWriter", "(Ljava/lang/Class;)" + f7607d);
        String str3 = aVar.f7620e;
        fVar.mo17362a(181, str3, cVar.f7797a + "_asm_ser_", f7607d);
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, 0);
        String str4 = aVar.f7620e;
        fVar.mo17362a(180, str4, cVar.f7797a + "_asm_ser_", f7607d);
    }
}
