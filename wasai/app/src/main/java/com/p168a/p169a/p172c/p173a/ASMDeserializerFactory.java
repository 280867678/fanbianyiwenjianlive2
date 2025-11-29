package com.p168a.p169a.p172c.p173a;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.p168a.p169a.p171b.ClassWriter;
import com.p168a.p169a.p171b.FieldWriter;
import com.p168a.p169a.p171b.Label;
import com.p168a.p169a.p171b.MethodVisitor;
import com.p168a.p169a.p171b.MethodWriter;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONLexerBase;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p172c.SymbolTable;
import com.p168a.p169a.p177f.ASMClassLoader;
import com.p168a.p169a.p177f.ASMUtils;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.JavaBeanInfo;
import com.p168a.p169a.p177f.TypeUtils;
import com.tencent.qcloud.core.util.IOUtils;
import io.agora.rtc.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.c.a.a */
/* loaded from: classes.dex */
public class ASMDeserializerFactory {

    /* renamed from: c */
    static final String f7472c = ASMUtils.m16949b(DefaultJSONParser.class);

    /* renamed from: d */
    static final String f7473d = ASMUtils.m16949b(JSONLexerBase.class);

    /* renamed from: a */
    public final ASMClassLoader f7474a;

    /* renamed from: b */
    protected final AtomicLong f7475b = new AtomicLong();

    public ASMDeserializerFactory(ClassLoader classLoader) {
        this.f7474a = classLoader instanceof ASMClassLoader ? (ASMClassLoader) classLoader : new ASMClassLoader(classLoader);
    }

    /* renamed from: a */
    public ObjectDeserializer m17295a(ParserConfig iVar, JavaBeanInfo fVar) throws Exception {
        Class<?> cls;
        String name;
        if (!fVar.f7841a.isPrimitive()) {
            String str = "FastjsonASMDeserializer_" + this.f7475b.incrementAndGet() + "_" + cls.getSimpleName();
            String str2 = name.replace('.', IOUtils.DIR_SEPARATOR_UNIX) + "/" + str;
            String str3 = ASMDeserializerFactory.class.getPackage().getName() + "." + str;
            ClassWriter bVar = new ClassWriter();
            bVar.m17386a(49, 33, str2, ASMUtils.m16949b(JavaBeanDeserializer.class), null);
            m17290c(bVar, new C1721a(str2, iVar, fVar, 3));
            m17287d(bVar, new C1721a(str2, iVar, fVar, 3));
            m17293b(bVar, new C1721a(str2, iVar, fVar, 5));
            m17308a(bVar, new C1721a(str2, iVar, fVar, 4));
            byte[] a = bVar.m17387a();
            return (ObjectDeserializer) m17294a(str3, a, 0, a.length).getConstructor(ParserConfig.class, JavaBeanInfo.class).newInstance(iVar, fVar);
        }
        throw new IllegalArgumentException("not support type :" + cls.getName());
    }

    /* renamed from: a */
    private Class<?> m17294a(String str, byte[] bArr, int i, int i2) {
        return this.f7474a.m16953a(str, bArr, i, i2);
    }

    /* renamed from: a */
    private void m17307a(MethodVisitor fVar, C1721a aVar, int i) {
        String str = "_asm_flag_" + (i / 32);
        fVar.mo17357b(21, aVar.m17281a(str));
        fVar.mo17359a(Integer.valueOf(1 << i));
        fVar.mo17366a(128);
        fVar.mo17357b(54, aVar.m17281a(str));
    }

    /* renamed from: a */
    private void m17306a(MethodVisitor fVar, C1721a aVar, int i, Label eVar) {
        fVar.mo17357b(21, aVar.m17281a("_asm_flag_" + (i / 32)));
        fVar.mo17359a(Integer.valueOf(1 << i));
        fVar.mo17366a(Constants.ERR_WATERMARK_PNG);
        fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
    }

    /* renamed from: a */
    private void m17308a(ClassWriter bVar, C1721a aVar) {
        MethodWriter gVar = new MethodWriter(bVar, 1, "deserialzeArrayMapping", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", null, null);
        m17304a(aVar, gVar);
        m17292b(aVar, gVar);
        FieldInfo[] cVarArr = aVar.f7479d.f7849i;
        int length = cVarArr.length;
        int i = 0;
        while (i < length) {
            boolean z = i == length + (-1);
            int i2 = z ? 93 : 44;
            FieldInfo cVar = cVarArr[i];
            Class<?> cls = cVar.f7800d;
            Type type = cVar.f7801e;
            if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE) {
                cVarArr = cVarArr;
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanInt", "(C)I");
                gVar.mo17357b(54, aVar.m17281a(cVar.f7797a + "_asm"));
            } else if (cls == Long.TYPE) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanLong", "(C)J");
                gVar.mo17357b(55, aVar.m17280a(cVar.f7797a + "_asm", 2));
                cVarArr = cVarArr;
            } else if (cls == Boolean.TYPE) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanBoolean", "(C)Z");
                gVar.mo17357b(54, aVar.m17281a(cVar.f7797a + "_asm"));
                cVarArr = cVarArr;
            } else if (cls == Float.TYPE) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanFloat", "(C)F");
                gVar.mo17357b(56, aVar.m17281a(cVar.f7797a + "_asm"));
                cVarArr = cVarArr;
            } else if (cls == Double.TYPE) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanDouble", "(C)D");
                gVar.mo17357b(57, aVar.m17280a(cVar.f7797a + "_asm", 2));
                cVarArr = cVarArr;
            } else if (cls == Character.TYPE) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanString", "(C)Ljava/lang/String;");
                gVar.mo17366a(3);
                gVar.mo17356b(182, "java/lang/String", "charAt", "(I)C");
                gVar.mo17357b(54, aVar.m17281a(cVar.f7797a + "_asm"));
                cVarArr = cVarArr;
            } else if (cls == String.class) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanString", "(C)Ljava/lang/String;");
                gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                cVarArr = cVarArr;
            } else if (cls.isEnum()) {
                Label eVar = new Label();
                Label eVar2 = new Label();
                Label eVar3 = new Label();
                Label eVar4 = new Label();
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                cVarArr = cVarArr;
                gVar.mo17356b(182, f7473d, "getCurrent", "()C");
                gVar.mo17366a(89);
                gVar.mo17357b(54, aVar.m17281a("ch"));
                gVar.mo17359a((Object) 110);
                gVar.mo17364a(159, eVar4);
                gVar.mo17357b(21, aVar.m17281a("ch"));
                gVar.mo17359a((Object) 34);
                gVar.mo17364a(160, eVar);
                gVar.mo17360a(eVar4);
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls)));
                gVar.mo17357b(25, 1);
                String str = f7472c;
                gVar.mo17356b(182, str, "getSymbolTable", "()" + ASMUtils.m16952a(SymbolTable.class));
                gVar.mo17357b(16, i2);
                String str2 = f7473d;
                gVar.mo17356b(182, str2, "scanEnum", "(Ljava/lang/Class;" + ASMUtils.m16952a(SymbolTable.class) + "C)Ljava/lang/Enum;");
                gVar.mo17364a(167, eVar3);
                gVar.mo17360a(eVar);
                gVar.mo17357b(21, aVar.m17281a("ch"));
                gVar.mo17359a((Object) 48);
                gVar.mo17364a(161, eVar2);
                gVar.mo17357b(21, aVar.m17281a("ch"));
                gVar.mo17359a((Object) 57);
                gVar.mo17364a(163, eVar2);
                m17288c(aVar, gVar, cVar);
                gVar.mo17363a(192, ASMUtils.m16949b(EnumDeserializer.class));
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                gVar.mo17356b(182, f7473d, "scanInt", "(C)I");
                gVar.mo17356b(182, ASMUtils.m16949b(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
                gVar.mo17364a(167, eVar3);
                gVar.mo17360a(eVar2);
                gVar.mo17357b(25, 0);
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(16, i2);
                String b = ASMUtils.m16949b(JavaBeanDeserializer.class);
                gVar.mo17356b(182, b, "scanEnum", "(L" + f7473d + ";C)Ljava/lang/Enum;");
                gVar.mo17360a(eVar3);
                gVar.mo17363a(192, ASMUtils.m16949b(cls));
                gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
            } else {
                cVarArr = cVarArr;
                if (Collection.class.isAssignableFrom(cls)) {
                    Class<?> f = TypeUtils.m16868f(type);
                    if (f == String.class) {
                        if (cls == List.class || cls == Collections.class || cls == ArrayList.class) {
                            gVar.mo17363a(187, ASMUtils.m16949b(ArrayList.class));
                            gVar.mo17366a(89);
                            gVar.mo17356b(183, ASMUtils.m16949b(ArrayList.class), "<init>", "()V");
                        } else {
                            gVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls)));
                            gVar.mo17356b(184, ASMUtils.m16949b(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                        }
                        gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
                        gVar.mo17357b(16, i2);
                        gVar.mo17356b(182, f7473d, "scanStringArray", "(Ljava/util/Collection;C)V");
                        Label eVar5 = new Label();
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17362a(180, f7473d, "matchStat", "I");
                        gVar.mo17359a((Object) 5);
                        gVar.mo17364a(160, eVar5);
                        gVar.mo17366a(1);
                        gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                        gVar.mo17360a(eVar5);
                    } else {
                        Label eVar6 = new Label();
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
                        gVar.mo17357b(54, aVar.m17281a(JThirdPlatFormInterface.KEY_TOKEN));
                        gVar.mo17357b(21, aVar.m17281a(JThirdPlatFormInterface.KEY_TOKEN));
                        gVar.mo17359a(Integer.valueOf(i == 0 ? 14 : 16));
                        gVar.mo17364a(159, eVar6);
                        gVar.mo17357b(25, 1);
                        gVar.mo17357b(21, aVar.m17281a(JThirdPlatFormInterface.KEY_TOKEN));
                        gVar.mo17356b(182, f7472c, "throwException", "(I)V");
                        gVar.mo17360a(eVar6);
                        Label eVar7 = new Label();
                        Label eVar8 = new Label();
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17356b(182, f7473d, "getCurrent", "()C");
                        gVar.mo17357b(16, 91);
                        gVar.mo17364a(160, eVar7);
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17356b(182, f7473d, "next", "()C");
                        gVar.mo17366a(87);
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17359a((Object) 14);
                        gVar.mo17356b(182, f7473d, "setToken", "(I)V");
                        gVar.mo17364a(167, eVar8);
                        gVar.mo17360a(eVar7);
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17359a((Object) 14);
                        gVar.mo17356b(182, f7473d, "nextToken", "(I)V");
                        gVar.mo17360a(eVar8);
                        m17305a((MethodVisitor) gVar, cls, i, false);
                        gVar.mo17366a(89);
                        gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                        m17298a(aVar, gVar, cVar, f);
                        gVar.mo17357b(25, 1);
                        gVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(f)));
                        gVar.mo17357b(25, 3);
                        String b2 = ASMUtils.m16949b(JavaBeanDeserializer.class);
                        gVar.mo17356b(184, b2, "parseArray", "(Ljava/util/Collection;" + ASMUtils.m16952a(ObjectDeserializer.class) + "L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                    }
                } else if (cls.isArray()) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17359a((Object) 14);
                    gVar.mo17356b(182, f7473d, "nextToken", "(I)V");
                    gVar.mo17357b(25, 1);
                    gVar.mo17357b(25, 0);
                    gVar.mo17359a(Integer.valueOf(i));
                    gVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                    gVar.mo17356b(182, f7472c, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                    gVar.mo17363a(192, ASMUtils.m16949b(cls));
                    gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                } else {
                    Label eVar9 = new Label();
                    Label eVar10 = new Label();
                    if (cls == Date.class) {
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17356b(182, f7473d, "getCurrent", "()C");
                        gVar.mo17359a((Object) 49);
                        gVar.mo17364a(160, eVar9);
                        gVar.mo17363a(187, ASMUtils.m16949b(Date.class));
                        gVar.mo17366a(89);
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17357b(16, i2);
                        gVar.mo17356b(182, f7473d, "scanLong", "(C)J");
                        gVar.mo17356b(183, ASMUtils.m16949b(Date.class), "<init>", "(J)V");
                        gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                        gVar.mo17364a(167, eVar10);
                    }
                    gVar.mo17360a(eVar9);
                    m17303a(aVar, gVar, 14);
                    m17297a(aVar, gVar, cVar, cls, i);
                    gVar.mo17357b(25, 0);
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    if (!z) {
                        gVar.mo17359a((Object) 16);
                    } else {
                        gVar.mo17359a((Object) 15);
                    }
                    String b3 = ASMUtils.m16949b(JavaBeanDeserializer.class);
                    gVar.mo17356b(183, b3, "check", "(" + ASMUtils.m16952a(JSONLexer.class) + "I)V");
                    gVar.mo17360a(eVar10);
                }
            }
            i++;
        }
        m17296a(aVar, (MethodVisitor) gVar, false);
        Label eVar11 = new Label();
        Label eVar12 = new Label();
        Label eVar13 = new Label();
        Label eVar14 = new Label();
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17356b(182, f7473d, "getCurrent", "()C");
        gVar.mo17366a(89);
        gVar.mo17357b(54, aVar.m17281a("ch"));
        gVar.mo17357b(16, 44);
        gVar.mo17364a(160, eVar12);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17356b(182, f7473d, "next", "()C");
        gVar.mo17366a(87);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17359a((Object) 16);
        gVar.mo17356b(182, f7473d, "setToken", "(I)V");
        gVar.mo17364a(167, eVar14);
        gVar.mo17360a(eVar12);
        gVar.mo17357b(21, aVar.m17281a("ch"));
        gVar.mo17357b(16, 93);
        gVar.mo17364a(160, eVar13);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17356b(182, f7473d, "next", "()C");
        gVar.mo17366a(87);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17359a((Object) 15);
        gVar.mo17356b(182, f7473d, "setToken", "(I)V");
        gVar.mo17364a(167, eVar14);
        gVar.mo17360a(eVar13);
        gVar.mo17357b(21, aVar.m17281a("ch"));
        gVar.mo17357b(16, 26);
        gVar.mo17364a(160, eVar11);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17356b(182, f7473d, "next", "()C");
        gVar.mo17366a(87);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17359a((Object) 20);
        gVar.mo17356b(182, f7473d, "setToken", "(I)V");
        gVar.mo17364a(167, eVar14);
        gVar.mo17360a(eVar11);
        gVar.mo17357b(25, aVar.m17281a("lexer"));
        gVar.mo17359a((Object) 16);
        gVar.mo17356b(182, f7473d, "nextToken", "(I)V");
        gVar.mo17360a(eVar14);
        gVar.mo17357b(25, aVar.m17281a("instance"));
        gVar.mo17366a(176);
        gVar.mo17354d(5, aVar.f7476a);
        gVar.mo17367a();
    }

    /* renamed from: b */
    private void m17293b(ClassWriter bVar, C1721a aVar) {
        FieldInfo[] cVarArr;
        int i;
        int i2;
        FieldInfo cVar;
        int i3;
        if (aVar.f7481f.length != 0) {
            for (FieldInfo cVar2 : aVar.f7481f) {
                Class<?> cls = cVar2.f7800d;
                Type type = cVar2.f7801e;
                if (cls == Character.TYPE) {
                    return;
                }
                if (Collection.class.isAssignableFrom(cls) && (!(type instanceof ParameterizedType) || !(((ParameterizedType) type).getActualTypeArguments()[0] instanceof Class))) {
                    return;
                }
            }
            JavaBeanInfo fVar = aVar.f7479d;
            aVar.f7481f = fVar.f7849i;
            MethodWriter gVar = new MethodWriter(bVar, 1, "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
            Label eVar = new Label();
            Label eVar2 = new Label();
            Label eVar3 = new Label();
            Label eVar4 = new Label();
            m17304a(aVar, gVar);
            Label eVar5 = new Label();
            int i4 = 25;
            gVar.mo17357b(25, aVar.m17281a("lexer"));
            gVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
            gVar.mo17359a((Object) 14);
            gVar.mo17364a(160, eVar5);
            if ((fVar.f7850j & Feature.SupportArrayToBean.f7555u) == 0) {
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17357b(21, 4);
                gVar.mo17359a(Integer.valueOf(Feature.SupportArrayToBean.f7555u));
                gVar.mo17356b(182, f7473d, "isEnabled", "(II)Z");
                gVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar5);
            }
            gVar.mo17357b(25, 0);
            gVar.mo17357b(25, 1);
            gVar.mo17357b(25, 2);
            gVar.mo17357b(25, 3);
            gVar.mo17366a(1);
            gVar.mo17356b(183, aVar.f7480e, "deserialzeArrayMapping", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
            gVar.mo17366a(176);
            gVar.mo17360a(eVar5);
            gVar.mo17357b(25, aVar.m17281a("lexer"));
            gVar.mo17359a(Integer.valueOf(Feature.SortFeidFastMatch.f7555u));
            gVar.mo17356b(182, f7473d, "isEnabled", "(I)Z");
            gVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar2);
            gVar.mo17357b(25, aVar.m17281a("lexer"));
            gVar.mo17359a(aVar.f7478c.getName());
            gVar.mo17356b(182, f7473d, "scanType", "(Ljava/lang/String;)I");
            gVar.mo17359a((Object) (-1));
            gVar.mo17364a(159, eVar2);
            gVar.mo17357b(25, 1);
            gVar.mo17356b(182, f7472c, "getContext", "()" + ASMUtils.m16952a(ParseContext.class));
            gVar.mo17357b(58, aVar.m17281a("mark_context"));
            gVar.mo17366a(3);
            gVar.mo17357b(54, aVar.m17281a("matchedCount"));
            m17292b(aVar, gVar);
            gVar.mo17357b(25, 1);
            gVar.mo17356b(182, f7472c, "getContext", "()" + ASMUtils.m16952a(ParseContext.class));
            gVar.mo17357b(58, aVar.m17281a("context"));
            gVar.mo17357b(25, 1);
            gVar.mo17357b(25, aVar.m17281a("context"));
            gVar.mo17357b(25, aVar.m17281a("instance"));
            gVar.mo17357b(25, 3);
            gVar.mo17356b(182, f7472c, "setContext", "(" + ASMUtils.m16952a(ParseContext.class) + "Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.m16952a(ParseContext.class));
            gVar.mo17357b(58, aVar.m17281a("childContext"));
            gVar.mo17357b(25, aVar.m17281a("lexer"));
            gVar.mo17362a(180, f7473d, "matchStat", "I");
            gVar.mo17359a((Object) 4);
            gVar.mo17364a(159, eVar3);
            int i5 = 3;
            gVar.mo17366a(3);
            gVar.mo17365a(54, aVar.m17281a("matchStat"));
            int length = aVar.f7481f.length;
            int i6 = 0;
            while (i6 < length) {
                gVar.mo17366a(i5);
                gVar.mo17357b(54, aVar.m17281a("_asm_flag_" + (i6 / 32)));
                i6 += 32;
                i5 = 3;
            }
            gVar.mo17357b(25, aVar.m17281a("lexer"));
            gVar.mo17359a(Integer.valueOf(Feature.InitStringFieldAsEmpty.f7555u));
            gVar.mo17356b(182, f7473d, "isEnabled", "(I)Z");
            gVar.mo17365a(54, aVar.m17281a("initStringFieldAsEmpty"));
            int i7 = 0;
            while (i7 < length) {
                Class<?> cls2 = aVar.f7481f[i7].f7800d;
                if (cls2 == Boolean.TYPE || cls2 == Byte.TYPE || cls2 == Short.TYPE) {
                    eVar2 = eVar2;
                    i3 = 3;
                } else if (cls2 == Integer.TYPE) {
                    eVar2 = eVar2;
                    i3 = 3;
                } else {
                    if (cls2 == Long.TYPE) {
                        gVar.mo17366a(9);
                        gVar.mo17357b(55, aVar.m17280a(cVar.f7797a + "_asm", 2));
                        eVar2 = eVar2;
                    } else if (cls2 == Float.TYPE) {
                        gVar.mo17366a(11);
                        gVar.mo17357b(56, aVar.m17281a(cVar.f7797a + "_asm"));
                        eVar2 = eVar2;
                    } else if (cls2 == Double.TYPE) {
                        gVar.mo17366a(14);
                        gVar.mo17357b(57, aVar.m17280a(cVar.f7797a + "_asm", 2));
                        eVar2 = eVar2;
                    } else {
                        if (cls2 == String.class) {
                            Label eVar6 = new Label();
                            Label eVar7 = new Label();
                            gVar.mo17357b(21, aVar.m17281a("initStringFieldAsEmpty"));
                            gVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar7);
                            m17307a(gVar, aVar, i7);
                            gVar.mo17357b(i4, aVar.m17281a("lexer"));
                            eVar2 = eVar2;
                            gVar.mo17356b(182, f7473d, "stringDefaultValue", "()Ljava/lang/String;");
                            gVar.mo17364a(167, eVar6);
                            gVar.mo17360a(eVar7);
                            gVar.mo17366a(1);
                            gVar.mo17360a(eVar6);
                        } else {
                            eVar2 = eVar2;
                            gVar.mo17366a(1);
                        }
                        gVar.mo17363a(192, ASMUtils.m16949b(cls2));
                        gVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
                    }
                    i7++;
                    i4 = 25;
                }
                gVar.mo17366a(i3);
                gVar.mo17357b(54, aVar.m17281a(cVar.f7797a + "_asm"));
                i7++;
                i4 = 25;
            }
            for (int i8 = 0; i8 < length; i8++) {
                FieldInfo cVar3 = aVar.f7481f[i8];
                Class<?> cls3 = cVar3.f7800d;
                Type type2 = cVar3.f7801e;
                Label eVar8 = new Label();
                if (cls3 == Boolean.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldBoolean", "([C)Z");
                    gVar.mo17357b(54, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == Byte.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldInt", "([C)I");
                    gVar.mo17357b(54, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == Short.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldInt", "([C)I");
                    gVar.mo17357b(54, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == Integer.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldInt", "([C)I");
                    gVar.mo17357b(54, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == Long.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldLong", "([C)J");
                    gVar.mo17357b(55, aVar.m17280a(cVar3.f7797a + "_asm", 2));
                } else if (cls3 == Float.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldFloat", "([C)F");
                    gVar.mo17357b(56, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == Double.TYPE) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldDouble", "([C)D");
                    gVar.mo17357b(57, aVar.m17280a(cVar3.f7797a + "_asm", 2));
                } else if (cls3 == String.class) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldString", "([C)Ljava/lang/String;");
                    gVar.mo17357b(58, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == int[].class) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldIntArray", "([C)[I");
                    gVar.mo17357b(58, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == float[].class) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldFloatArray", "([C)[F");
                    gVar.mo17357b(58, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3 == float[][].class) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    gVar.mo17356b(182, f7473d, "scanFieldFloatArray2", "([C)[[F");
                    gVar.mo17357b(58, aVar.m17281a(cVar3.f7797a + "_asm"));
                } else if (cls3.isEnum()) {
                    gVar.mo17357b(25, 0);
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17357b(25, 0);
                    gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                    m17288c(aVar, gVar, cVar3);
                    gVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "scanEnum", "(L" + f7473d + ";[C" + ASMUtils.m16952a(ObjectDeserializer.class) + ")Ljava/lang/Enum;");
                    gVar.mo17363a(192, ASMUtils.m16949b(cls3));
                    StringBuilder sb = new StringBuilder();
                    sb.append(cVar3.f7797a);
                    sb.append("_asm");
                    gVar.mo17357b(58, aVar.m17281a(sb.toString()));
                } else {
                    if (Collection.class.isAssignableFrom(cls3)) {
                        gVar.mo17357b(25, aVar.m17281a("lexer"));
                        gVar.mo17357b(25, 0);
                        gVar.mo17362a(180, aVar.f7480e, cVar3.f7797a + "_asm_prefix__", "[C");
                        Class<?> f = TypeUtils.m16868f(type2);
                        if (f == String.class) {
                            gVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls3)));
                            gVar.mo17356b(182, f7473d, "scanFieldStringArray", "([CLjava/lang/Class;)" + ASMUtils.m16952a(Collection.class));
                            gVar.mo17357b(58, aVar.m17281a(cVar3.f7797a + "_asm"));
                        } else {
                            length = length;
                            gVar = gVar;
                            m17300a(aVar, gVar, eVar, cVar3, cls3, f, i8);
                            if (i8 == length - 1) {
                                m17302a(aVar, gVar, eVar);
                            }
                        }
                    } else {
                        length = length;
                        gVar = gVar;
                        m17301a(aVar, gVar, eVar, cVar3, cls3, i8);
                        if (i8 == length - 1) {
                            m17302a(aVar, gVar, eVar);
                        }
                    }
                }
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17362a(180, f7473d, "matchStat", "I");
                Label eVar9 = new Label();
                gVar.mo17364a(158, eVar9);
                m17307a(gVar, aVar, i8);
                gVar.mo17360a(eVar9);
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17362a(180, f7473d, "matchStat", "I");
                gVar.mo17366a(89);
                gVar.mo17357b(54, aVar.m17281a("matchStat"));
                gVar.mo17359a((Object) (-1));
                gVar.mo17364a(159, eVar);
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17362a(180, f7473d, "matchStat", "I");
                gVar.mo17364a(158, eVar8);
                gVar.mo17357b(21, aVar.m17281a("matchedCount"));
                gVar.mo17366a(4);
                gVar.mo17366a(96);
                gVar.mo17357b(54, aVar.m17281a("matchedCount"));
                gVar.mo17357b(25, aVar.m17281a("lexer"));
                gVar.mo17362a(180, f7473d, "matchStat", "I");
                gVar.mo17359a((Object) 4);
                gVar.mo17364a(159, eVar4);
                gVar.mo17360a(eVar8);
                if (i8 == length - 1) {
                    gVar.mo17357b(25, aVar.m17281a("lexer"));
                    gVar.mo17362a(180, f7473d, "matchStat", "I");
                    gVar.mo17359a((Object) 4);
                    gVar.mo17364a(160, eVar);
                    length = length;
                    gVar = gVar;
                } else {
                    length = length;
                    gVar = gVar;
                }
            }
            gVar.mo17360a(eVar4);
            if (!aVar.f7478c.isInterface() && !Modifier.isAbstract(aVar.f7478c.getModifiers())) {
                m17289c(aVar, gVar);
            }
            gVar.mo17360a(eVar3);
            m17286d(aVar, gVar);
            gVar.mo17357b(25, aVar.m17281a("instance"));
            Method method = aVar.f7479d.f7846f;
            if (method != null) {
                gVar.mo17356b(182, ASMUtils.m16949b(aVar.m17284a()), method.getName(), "()" + ASMUtils.m16952a(method.getReturnType()));
                i = 176;
            } else {
                i = 176;
            }
            gVar.mo17366a(i);
            gVar.mo17360a(eVar);
            m17289c(aVar, gVar);
            gVar.mo17357b(25, 0);
            gVar.mo17357b(25, 1);
            gVar.mo17357b(25, 2);
            gVar.mo17357b(25, 3);
            gVar.mo17357b(25, aVar.m17281a("instance"));
            gVar.mo17357b(21, 4);
            int i9 = length / 32;
            if (length == 0 || length % 32 == 0) {
                i2 = 1;
            } else {
                i9++;
                i2 = 1;
            }
            if (i9 == i2) {
                gVar.mo17366a(4);
            } else {
                gVar.mo17365a(16, i9);
            }
            gVar.mo17365a(188, 10);
            for (int i10 = 0; i10 < i9; i10++) {
                gVar.mo17366a(89);
                if (i10 == 0) {
                    gVar.mo17366a(3);
                } else if (i10 == 1) {
                    gVar.mo17366a(4);
                } else {
                    gVar.mo17365a(16, i10);
                }
                gVar.mo17357b(21, aVar.m17281a("_asm_flag_" + i10));
                gVar.mo17366a(79);
            }
            gVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "parseRest", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;");
            gVar.mo17363a(192, ASMUtils.m16949b(aVar.f7478c));
            gVar.mo17366a(176);
            gVar.mo17360a(eVar2);
            gVar.mo17357b(25, 0);
            gVar.mo17357b(25, 1);
            gVar.mo17357b(25, 2);
            gVar.mo17357b(25, 3);
            gVar.mo17357b(21, 4);
            gVar.mo17356b(183, ASMUtils.m16949b(JavaBeanDeserializer.class), "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
            gVar.mo17366a(176);
            gVar.mo17354d(10, aVar.f7476a);
            gVar.mo17367a();
        }
    }

    /* renamed from: a */
    private void m17304a(C1721a aVar, MethodVisitor fVar) {
        fVar.mo17357b(25, 1);
        fVar.mo17362a(180, f7472c, "lexer", ASMUtils.m16952a(JSONLexer.class));
        fVar.mo17363a(192, f7473d);
        fVar.mo17357b(58, aVar.m17281a("lexer"));
    }

    /* renamed from: b */
    private void m17292b(C1721a aVar, MethodVisitor fVar) {
        Constructor<?> constructor = aVar.f7479d.f7843c;
        if (Modifier.isPublic(constructor.getModifiers())) {
            fVar.mo17363a(187, ASMUtils.m16949b(aVar.m17284a()));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(constructor.getDeclaringClass()), "<init>", "()V");
            fVar.mo17357b(58, aVar.m17281a("instance"));
            return;
        }
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, 0);
        fVar.mo17362a(180, ASMUtils.m16949b(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
        String b = ASMUtils.m16949b(JavaBeanDeserializer.class);
        fVar.mo17356b(183, b, "createInstance", "(L" + f7472c + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        fVar.mo17363a(192, ASMUtils.m16949b(aVar.m17284a()));
        fVar.mo17357b(58, aVar.m17281a("instance"));
    }

    /* renamed from: c */
    private void m17289c(C1721a aVar, MethodVisitor fVar) {
        m17296a(aVar, fVar, true);
    }

    /* renamed from: a */
    private void m17296a(C1721a aVar, MethodVisitor fVar, boolean z) {
        int length = aVar.f7481f.length;
        for (int i = 0; i < length; i++) {
            Label eVar = new Label();
            if (z) {
                m17306a(fVar, aVar, i, eVar);
            }
            m17299a(aVar, fVar, aVar.f7481f[i]);
            if (z) {
                fVar.mo17360a(eVar);
            }
        }
    }

    /* renamed from: a */
    private void m17299a(C1721a aVar, MethodVisitor fVar, FieldInfo cVar) {
        Class<?> cls = cVar.f7800d;
        Type type = cVar.f7801e;
        if (cls == Boolean.TYPE) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(21, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        } else if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(21, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        } else if (cls == Long.TYPE) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(22, aVar.m17280a(cVar.f7797a + "_asm", 2));
            if (cVar.f7798b != null) {
                fVar.mo17356b(182, ASMUtils.m16949b(aVar.m17284a()), cVar.f7798b.getName(), ASMUtils.m16950a(cVar.f7798b));
                if (!cVar.f7798b.getReturnType().equals(Void.TYPE)) {
                    fVar.mo17366a(87);
                    return;
                }
                return;
            }
            fVar.mo17362a(181, ASMUtils.m16949b(cVar.f7802f), cVar.f7799c.getName(), ASMUtils.m16952a(cVar.f7800d));
        } else if (cls == Float.TYPE) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(23, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        } else if (cls == Double.TYPE) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(24, aVar.m17280a(cVar.f7797a + "_asm", 2));
            m17291b(aVar, fVar, cVar);
        } else if (cls == String.class) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        } else if (cls.isEnum()) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        } else if (Collection.class.isAssignableFrom(cls)) {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            if (TypeUtils.m16868f(type) == String.class) {
                fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
                fVar.mo17363a(192, ASMUtils.m16949b(cls));
            } else {
                fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
            }
            m17291b(aVar, fVar, cVar);
        } else {
            fVar.mo17357b(25, aVar.m17281a("instance"));
            fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
            m17291b(aVar, fVar, cVar);
        }
    }

    /* renamed from: b */
    private void m17291b(C1721a aVar, MethodVisitor fVar, FieldInfo cVar) {
        Method method = cVar.f7798b;
        if (method != null) {
            fVar.mo17356b(method.getDeclaringClass().isInterface() ? 185 : 182, ASMUtils.m16949b(cVar.f7802f), method.getName(), ASMUtils.m16950a(method));
            if (!cVar.f7798b.getReturnType().equals(Void.TYPE)) {
                fVar.mo17366a(87);
                return;
            }
            return;
        }
        fVar.mo17362a(181, ASMUtils.m16949b(cVar.f7802f), cVar.f7799c.getName(), ASMUtils.m16952a(cVar.f7800d));
    }

    /* renamed from: d */
    private void m17286d(C1721a aVar, MethodVisitor fVar) {
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, aVar.m17281a("context"));
        String str = f7472c;
        fVar.mo17356b(182, str, "setContext", "(" + ASMUtils.m16952a(ParseContext.class) + ")V");
        Label eVar = new Label();
        fVar.mo17357b(25, aVar.m17281a("childContext"));
        fVar.mo17364a(198, eVar);
        fVar.mo17357b(25, aVar.m17281a("childContext"));
        fVar.mo17357b(25, aVar.m17281a("instance"));
        fVar.mo17362a(181, ASMUtils.m16949b(ParseContext.class), "object", "Ljava/lang/Object;");
        fVar.mo17360a(eVar);
    }

    /* renamed from: a */
    private void m17302a(C1721a aVar, MethodVisitor fVar, Label eVar) {
        fVar.mo17365a(21, aVar.m17281a("matchedCount"));
        fVar.mo17364a(158, eVar);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 13);
        fVar.mo17364a(160, eVar);
        m17285e(aVar, fVar);
    }

    /* renamed from: a */
    private void m17300a(C1721a aVar, MethodVisitor fVar, Label eVar, FieldInfo cVar, Class<?> cls, Class<?> cls2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Label eVar2 = new Label();
        fVar.mo17356b(182, f7473d, "matchField", "([C)Z");
        fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar2);
        m17307a(fVar, aVar, i);
        Label eVar3 = new Label();
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 8);
        fVar.mo17364a(160, eVar3);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 16);
        fVar.mo17356b(182, f7473d, "nextToken", "(I)V");
        fVar.mo17364a(167, eVar2);
        fVar.mo17360a(eVar3);
        Label eVar4 = new Label();
        Label eVar5 = new Label();
        Label eVar6 = new Label();
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 21);
        fVar.mo17364a(160, eVar5);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 14);
        fVar.mo17356b(182, f7473d, "nextToken", "(I)V");
        m17305a(fVar, cls, i, true);
        fVar.mo17364a(167, eVar4);
        fVar.mo17360a(eVar5);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 14);
        fVar.mo17364a(159, eVar6);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 12);
        fVar.mo17364a(160, eVar);
        m17305a(fVar, cls, i, false);
        fVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
        m17298a(aVar, fVar, cVar, cls2);
        fVar.mo17357b(25, 1);
        fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls2)));
        fVar.mo17366a(3);
        fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String b = ASMUtils.m16949b(ObjectDeserializer.class);
        fVar.mo17356b(185, b, "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        fVar.mo17357b(58, aVar.m17281a("list_item_value"));
        fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17357b(25, aVar.m17281a("list_item_value"));
        if (cls.isInterface()) {
            fVar.mo17356b(185, ASMUtils.m16949b(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            fVar.mo17356b(182, ASMUtils.m16949b(cls), "add", "(Ljava/lang/Object;)Z");
        }
        fVar.mo17366a(87);
        fVar.mo17364a(167, eVar2);
        fVar.mo17360a(eVar6);
        m17305a(fVar, cls, i, false);
        fVar.mo17360a(eVar4);
        fVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
        boolean a = ParserConfig.m17144a(cVar.f7800d);
        m17298a(aVar, fVar, cVar, cls2);
        if (a) {
            fVar.mo17356b(185, ASMUtils.m16949b(ObjectDeserializer.class), "getFastMatchToken", "()I");
            fVar.mo17357b(54, aVar.m17281a("fastMatchToken"));
            fVar.mo17357b(25, aVar.m17281a("lexer"));
            fVar.mo17357b(21, aVar.m17281a("fastMatchToken"));
            fVar.mo17356b(182, f7473d, "nextToken", "(I)V");
            i3 = 25;
            i2 = 1;
        } else {
            fVar.mo17366a(87);
            fVar.mo17359a((Object) 12);
            fVar.mo17357b(54, aVar.m17281a("fastMatchToken"));
            m17303a(aVar, fVar, 12);
            i3 = 25;
            i2 = 1;
        }
        fVar.mo17357b(i3, i2);
        String str = f7472c;
        fVar.mo17356b(182, str, "getContext", "()" + ASMUtils.m16952a(ParseContext.class));
        fVar.mo17357b(58, aVar.m17281a("listContext"));
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17359a(cVar.f7797a);
        String str2 = f7472c;
        fVar.mo17356b(182, str2, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.m16952a(ParseContext.class));
        fVar.mo17366a(87);
        Label eVar7 = new Label();
        Label eVar8 = new Label();
        fVar.mo17366a(3);
        fVar.mo17357b(54, aVar.m17281a("i"));
        fVar.mo17360a(eVar7);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 15);
        fVar.mo17364a(159, eVar8);
        fVar.mo17357b(25, 0);
        String str3 = aVar.f7480e;
        fVar.mo17362a(180, str3, cVar.f7797a + "_asm_list_item_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
        fVar.mo17357b(25, 1);
        fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls2)));
        fVar.mo17357b(21, aVar.m17281a("i"));
        fVar.mo17356b(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String b2 = ASMUtils.m16949b(ObjectDeserializer.class);
        fVar.mo17356b(185, b2, "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        fVar.mo17357b(58, aVar.m17281a("list_item_value"));
        fVar.mo17355c(aVar.m17281a("i"), 1);
        fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17357b(25, aVar.m17281a("list_item_value"));
        if (cls.isInterface()) {
            fVar.mo17356b(185, ASMUtils.m16949b(cls), "add", "(Ljava/lang/Object;)Z");
            i4 = 87;
        } else {
            fVar.mo17356b(182, ASMUtils.m16949b(cls), "add", "(Ljava/lang/Object;)Z");
            i4 = 87;
        }
        fVar.mo17366a(i4);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17356b(182, f7472c, "checkListResolve", "(Ljava/util/Collection;)V");
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 16);
        fVar.mo17364a(160, eVar7);
        if (a) {
            fVar.mo17357b(25, aVar.m17281a("lexer"));
            fVar.mo17357b(21, aVar.m17281a("fastMatchToken"));
            fVar.mo17356b(182, f7473d, "nextToken", "(I)V");
            i5 = 167;
        } else {
            m17303a(aVar, fVar, 12);
            i5 = 167;
        }
        fVar.mo17364a(i5, eVar7);
        fVar.mo17360a(eVar8);
        fVar.mo17357b(25, 1);
        fVar.mo17357b(25, aVar.m17281a("listContext"));
        String str4 = f7472c;
        fVar.mo17356b(182, str4, "setContext", "(" + ASMUtils.m16952a(ParseContext.class) + ")V");
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, JThirdPlatFormInterface.KEY_TOKEN, "()I");
        fVar.mo17359a((Object) 15);
        fVar.mo17364a(160, eVar);
        m17285e(aVar, fVar);
        fVar.mo17360a(eVar2);
    }

    /* renamed from: a */
    private void m17303a(C1721a aVar, MethodVisitor fVar, int i) {
        Label eVar = new Label();
        Label eVar2 = new Label();
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "getCurrent", "()C");
        if (i == 12) {
            fVar.mo17357b(16, 123);
        } else if (i == 14) {
            fVar.mo17357b(16, 91);
        } else {
            throw new IllegalStateException();
        }
        fVar.mo17364a(160, eVar);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "next", "()C");
        fVar.mo17366a(87);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a(Integer.valueOf(i));
        fVar.mo17356b(182, f7473d, "setToken", "(I)V");
        fVar.mo17364a(167, eVar2);
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a(Integer.valueOf(i));
        fVar.mo17356b(182, f7473d, "nextToken", "(I)V");
        fVar.mo17360a(eVar2);
    }

    /* renamed from: e */
    private void m17285e(C1721a aVar, MethodVisitor fVar) {
        Label eVar = new Label();
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        Label eVar4 = new Label();
        Label eVar5 = new Label();
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "getCurrent", "()C");
        fVar.mo17366a(89);
        fVar.mo17357b(54, aVar.m17281a("ch"));
        fVar.mo17357b(16, 44);
        fVar.mo17364a(160, eVar2);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "next", "()C");
        fVar.mo17366a(87);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 16);
        fVar.mo17356b(182, f7473d, "setToken", "(I)V");
        fVar.mo17364a(167, eVar5);
        fVar.mo17360a(eVar2);
        fVar.mo17357b(21, aVar.m17281a("ch"));
        fVar.mo17357b(16, 125);
        fVar.mo17364a(160, eVar3);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "next", "()C");
        fVar.mo17366a(87);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 13);
        fVar.mo17356b(182, f7473d, "setToken", "(I)V");
        fVar.mo17364a(167, eVar5);
        fVar.mo17360a(eVar3);
        fVar.mo17357b(21, aVar.m17281a("ch"));
        fVar.mo17357b(16, 93);
        fVar.mo17364a(160, eVar4);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "next", "()C");
        fVar.mo17366a(87);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 15);
        fVar.mo17356b(182, f7473d, "setToken", "(I)V");
        fVar.mo17364a(167, eVar5);
        fVar.mo17360a(eVar4);
        fVar.mo17357b(21, aVar.m17281a("ch"));
        fVar.mo17357b(16, 26);
        fVar.mo17364a(160, eVar);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17359a((Object) 20);
        fVar.mo17356b(182, f7473d, "setToken", "(I)V");
        fVar.mo17364a(167, eVar5);
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17356b(182, f7473d, "nextToken", "()V");
        fVar.mo17360a(eVar5);
    }

    /* renamed from: a */
    private void m17298a(C1721a aVar, MethodVisitor fVar, FieldInfo cVar, Class<?> cls) {
        Label eVar = new Label();
        fVar.mo17357b(25, 0);
        String str = aVar.f7480e;
        fVar.mo17362a(180, str, cVar.f7797a + "_asm_list_item_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
        fVar.mo17364a(199, eVar);
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        String str2 = f7472c;
        fVar.mo17356b(182, str2, "getConfig", "()" + ASMUtils.m16952a(ParserConfig.class));
        fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cls)));
        String b = ASMUtils.m16949b(ParserConfig.class);
        fVar.mo17356b(182, b, "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.m16952a(ObjectDeserializer.class));
        String str3 = aVar.f7480e;
        fVar.mo17362a(181, str3, cVar.f7797a + "_asm_list_item_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, 0);
        String str4 = aVar.f7480e;
        fVar.mo17362a(180, str4, cVar.f7797a + "_asm_list_item_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
    }

    /* renamed from: a */
    private void m17305a(MethodVisitor fVar, Class<?> cls, int i, boolean z) {
        if (cls.isAssignableFrom(ArrayList.class) && !z) {
            fVar.mo17363a(187, "java/util/ArrayList");
            fVar.mo17366a(89);
            fVar.mo17356b(183, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z) {
            fVar.mo17363a(187, ASMUtils.m16949b(LinkedList.class));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            fVar.mo17363a(187, ASMUtils.m16949b(HashSet.class));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            fVar.mo17363a(187, ASMUtils.m16949b(TreeSet.class));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            fVar.mo17363a(187, ASMUtils.m16949b(LinkedHashSet.class));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(LinkedHashSet.class), "<init>", "()V");
        } else if (z) {
            fVar.mo17363a(187, ASMUtils.m16949b(HashSet.class));
            fVar.mo17366a(89);
            fVar.mo17356b(183, ASMUtils.m16949b(HashSet.class), "<init>", "()V");
        } else {
            fVar.mo17357b(25, 0);
            fVar.mo17359a(Integer.valueOf(i));
            fVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            fVar.mo17356b(184, ASMUtils.m16949b(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        fVar.mo17363a(192, ASMUtils.m16949b(cls));
    }

    /* renamed from: a */
    private void m17301a(C1721a aVar, MethodVisitor fVar, Label eVar, FieldInfo cVar, Class<?> cls, int i) {
        Label eVar2 = new Label();
        Label eVar3 = new Label();
        fVar.mo17357b(25, aVar.m17281a("lexer"));
        fVar.mo17357b(25, 0);
        String str = aVar.f7480e;
        fVar.mo17362a(180, str, cVar.f7797a + "_asm_prefix__", "[C");
        fVar.mo17356b(182, f7473d, "matchField", "([C)Z");
        fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, eVar2);
        fVar.mo17366a(1);
        fVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17364a(167, eVar3);
        fVar.mo17360a(eVar2);
        m17307a(fVar, aVar, i);
        fVar.mo17357b(21, aVar.m17281a("matchedCount"));
        fVar.mo17366a(4);
        fVar.mo17366a(96);
        fVar.mo17357b(54, aVar.m17281a("matchedCount"));
        m17297a(aVar, fVar, cVar, cls, i);
        fVar.mo17357b(25, 1);
        fVar.mo17356b(182, f7472c, "getResolveStatus", "()I");
        fVar.mo17359a((Object) 1);
        fVar.mo17364a(160, eVar3);
        fVar.mo17357b(25, 1);
        String str2 = f7472c;
        fVar.mo17356b(182, str2, "getLastResolveTask", "()" + ASMUtils.m16952a(DefaultJSONParser.C1720a.class));
        fVar.mo17357b(58, aVar.m17281a("resolveTask"));
        fVar.mo17357b(25, aVar.m17281a("resolveTask"));
        fVar.mo17357b(25, 1);
        String str3 = f7472c;
        fVar.mo17356b(182, str3, "getContext", "()" + ASMUtils.m16952a(ParseContext.class));
        fVar.mo17362a(181, ASMUtils.m16949b(DefaultJSONParser.C1720a.class), "ownerContext", ASMUtils.m16952a(ParseContext.class));
        fVar.mo17357b(25, aVar.m17281a("resolveTask"));
        fVar.mo17357b(25, 0);
        fVar.mo17359a(cVar.f7797a);
        String b = ASMUtils.m16949b(JavaBeanDeserializer.class);
        fVar.mo17356b(182, b, "getFieldDeserializer", "(Ljava/lang/String;)" + ASMUtils.m16952a(FieldDeserializer.class));
        fVar.mo17362a(181, ASMUtils.m16949b(DefaultJSONParser.C1720a.class), "fieldDeserializer", ASMUtils.m16952a(FieldDeserializer.class));
        fVar.mo17357b(25, 1);
        fVar.mo17359a((Object) 0);
        fVar.mo17356b(182, f7472c, "setResolveStatus", "(I)V");
        fVar.mo17360a(eVar3);
    }

    /* renamed from: a */
    private void m17297a(C1721a aVar, MethodVisitor fVar, FieldInfo cVar, Class<?> cls, int i) {
        m17288c(aVar, fVar, cVar);
        Label eVar = new Label();
        Label eVar2 = new Label();
        if ((cVar.f7805i & Feature.SupportArrayToBean.f7555u) != 0) {
            fVar.mo17366a(89);
            fVar.mo17363a(193, ASMUtils.m16949b(JavaBeanDeserializer.class));
            fVar.mo17364a(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, eVar);
            fVar.mo17363a(192, ASMUtils.m16949b(JavaBeanDeserializer.class));
            fVar.mo17357b(25, 1);
            if (cVar.f7801e instanceof Class) {
                fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cVar.f7800d)));
            } else {
                fVar.mo17357b(25, 0);
                fVar.mo17359a(Integer.valueOf(i));
                fVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            fVar.mo17359a(cVar.f7797a);
            fVar.mo17359a(Integer.valueOf(cVar.f7805i));
            String b = ASMUtils.m16949b(JavaBeanDeserializer.class);
            fVar.mo17356b(182, b, "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
            fVar.mo17363a(192, ASMUtils.m16949b(cls));
            fVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
            fVar.mo17364a(167, eVar2);
            fVar.mo17360a(eVar);
        }
        fVar.mo17357b(25, 1);
        if (cVar.f7801e instanceof Class) {
            fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cVar.f7800d)));
        } else {
            fVar.mo17357b(25, 0);
            fVar.mo17359a(Integer.valueOf(i));
            fVar.mo17356b(182, ASMUtils.m16949b(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        fVar.mo17359a(cVar.f7797a);
        String b2 = ASMUtils.m16949b(ObjectDeserializer.class);
        fVar.mo17356b(185, b2, "deserialze", "(L" + f7472c + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        fVar.mo17363a(192, ASMUtils.m16949b(cls));
        fVar.mo17357b(58, aVar.m17281a(cVar.f7797a + "_asm"));
        fVar.mo17360a(eVar2);
    }

    /* renamed from: c */
    private void m17288c(C1721a aVar, MethodVisitor fVar, FieldInfo cVar) {
        Label eVar = new Label();
        fVar.mo17357b(25, 0);
        String str = aVar.f7480e;
        fVar.mo17362a(180, str, cVar.f7797a + "_asm_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
        fVar.mo17364a(199, eVar);
        fVar.mo17357b(25, 0);
        fVar.mo17357b(25, 1);
        String str2 = f7472c;
        fVar.mo17356b(182, str2, "getConfig", "()" + ASMUtils.m16952a(ParserConfig.class));
        fVar.mo17359a(com.p168a.p169a.p171b.Type.m17352a(ASMUtils.m16952a(cVar.f7800d)));
        String b = ASMUtils.m16949b(ParserConfig.class);
        fVar.mo17356b(182, b, "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.m16952a(ObjectDeserializer.class));
        String str3 = aVar.f7480e;
        fVar.mo17362a(181, str3, cVar.f7797a + "_asm_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
        fVar.mo17360a(eVar);
        fVar.mo17357b(25, 0);
        String str4 = aVar.f7480e;
        fVar.mo17362a(180, str4, cVar.f7797a + "_asm_deser__", ASMUtils.m16952a(ObjectDeserializer.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ASMDeserializerFactory.java */
    /* renamed from: com.a.a.c.a.a$a */
    /* loaded from: classes.dex */
    public static class C1721a {

        /* renamed from: a */
        private int f7476a;

        /* renamed from: b */
        private final Map<String, Integer> f7477b = new HashMap();

        /* renamed from: c */
        private final Class<?> f7478c;

        /* renamed from: d */
        private final JavaBeanInfo f7479d;

        /* renamed from: e */
        private final String f7480e;

        /* renamed from: f */
        private FieldInfo[] f7481f;

        public C1721a(String str, ParserConfig iVar, JavaBeanInfo fVar, int i) {
            this.f7476a = -1;
            this.f7480e = str;
            this.f7478c = fVar.f7841a;
            this.f7476a = i;
            this.f7479d = fVar;
            this.f7481f = fVar.f7848h;
        }

        /* renamed from: a */
        public Class<?> m17284a() {
            Class<?> cls = this.f7479d.f7842b;
            return cls == null ? this.f7478c : cls;
        }

        /* renamed from: a */
        public int m17280a(String str, int i) {
            if (this.f7477b.get(str) == null) {
                this.f7477b.put(str, Integer.valueOf(this.f7476a));
                this.f7476a += i;
            }
            return this.f7477b.get(str).intValue();
        }

        /* renamed from: a */
        public int m17281a(String str) {
            if (this.f7477b.get(str) == null) {
                Map<String, Integer> map = this.f7477b;
                int i = this.f7476a;
                this.f7476a = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return this.f7477b.get(str).intValue();
        }
    }

    /* renamed from: c */
    private void m17290c(ClassWriter bVar, C1721a aVar) {
        int length = aVar.f7481f.length;
        for (int i = 0; i < length; i++) {
            FieldInfo cVar = aVar.f7481f[i];
            new FieldWriter(bVar, 1, cVar.f7797a + "_asm_prefix__", "[C").m17376a();
        }
        int length2 = aVar.f7481f.length;
        for (int i2 = 0; i2 < length2; i2++) {
            FieldInfo cVar2 = aVar.f7481f[i2];
            Class<?> cls = cVar2.f7800d;
            if (!cls.isPrimitive()) {
                if (Collection.class.isAssignableFrom(cls)) {
                    new FieldWriter(bVar, 1, cVar2.f7797a + "_asm_list_item_deser__", ASMUtils.m16952a(ObjectDeserializer.class)).m17376a();
                } else {
                    new FieldWriter(bVar, 1, cVar2.f7797a + "_asm_deser__", ASMUtils.m16952a(ObjectDeserializer.class)).m17376a();
                }
            }
        }
        MethodWriter gVar = new MethodWriter(bVar, 1, "<init>", "(" + ASMUtils.m16952a(ParserConfig.class) + ASMUtils.m16952a(JavaBeanInfo.class) + ")V", null, null);
        gVar.mo17357b(25, 0);
        gVar.mo17357b(25, 1);
        gVar.mo17357b(25, 2);
        String b = ASMUtils.m16949b(JavaBeanDeserializer.class);
        gVar.mo17356b(183, b, "<init>", "(" + ASMUtils.m16952a(ParserConfig.class) + ASMUtils.m16952a(JavaBeanInfo.class) + ")V");
        int length3 = aVar.f7481f.length;
        for (int i3 = 0; i3 < length3; i3++) {
            FieldInfo cVar3 = aVar.f7481f[i3];
            gVar.mo17357b(25, 0);
            gVar.mo17359a("\"" + cVar3.f7797a + "\":");
            gVar.mo17356b(182, "java/lang/String", "toCharArray", "()[C");
            String str = aVar.f7480e;
            gVar.mo17362a(181, str, cVar3.f7797a + "_asm_prefix__", "[C");
        }
        gVar.mo17366a(177);
        gVar.mo17354d(4, 4);
        gVar.mo17367a();
    }

    /* renamed from: d */
    private void m17287d(ClassWriter bVar, C1721a aVar) {
        if (Modifier.isPublic(aVar.f7479d.f7843c.getModifiers())) {
            MethodWriter gVar = new MethodWriter(bVar, 1, "createInstance", "(L" + f7472c + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;", null, null);
            gVar.mo17363a(187, ASMUtils.m16949b(aVar.m17284a()));
            gVar.mo17366a(89);
            gVar.mo17356b(183, ASMUtils.m16949b(aVar.m17284a()), "<init>", "()V");
            gVar.mo17366a(176);
            gVar.mo17354d(3, 3);
            gVar.mo17367a();
        }
    }
}
