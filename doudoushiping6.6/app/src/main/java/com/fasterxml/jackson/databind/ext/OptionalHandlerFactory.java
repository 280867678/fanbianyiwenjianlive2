package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.deser.AbstractC4884h;
import com.fasterxml.jackson.databind.ser.AbstractC5075l;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class OptionalHandlerFactory implements Serializable {

    /* renamed from: a */
    private static final String f14688a = "javax.xml.";

    /* renamed from: b */
    private static final String f14689b = "com.fasterxml.jackson.databind.ext.CoreXMLSerializers";

    /* renamed from: c */
    private static final String f14690c = "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers";

    /* renamed from: d */
    private static final String f14691d = "com.fasterxml.jackson.databind.ext.DOMSerializer";

    /* renamed from: e */
    private static final String f14692e = "com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";

    /* renamed from: f */
    private static final String f14693f = "com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer";

    /* renamed from: g */
    private static final Class<?> f14694g;

    /* renamed from: h */
    private static final Class<?> f14695h;

    /* renamed from: i */
    private static final AbstractC4922a f14696i;
    public static final OptionalHandlerFactory instance;
    private static final long serialVersionUID = 1;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:5:0x0006
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    static {
        /*
            r0 = 0
            java.lang.Class<org.w3c.dom.Node> r1 = org.w3c.dom.Node.class
            java.lang.Class<org.w3c.dom.Document> r2 = org.w3c.dom.Document.class
            goto L19
        L6:
            r1 = r0
        L7:
            java.lang.Class<com.fasterxml.jackson.databind.ext.OptionalHandlerFactory> r2 = com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.class
            java.lang.String r2 = r2.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            java.util.logging.Level r3 = java.util.logging.Level.INFO
            java.lang.String r4 = "Could not load DOM `Node` and/or `Document` classes: no DOM support"
            r2.log(r3, r4)
            r2 = r0
        L19:
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f14694g = r1
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f14695h = r2
            com.fasterxml.jackson.databind.ext.a r0 = com.fasterxml.jackson.databind.ext.AbstractC4922a.m53568a()     // Catch: java.lang.Throwable -> L21
        L21:
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.f14696i = r0
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory r0 = new com.fasterxml.jackson.databind.ext.OptionalHandlerFactory
            r0.<init>()
            com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.instance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.<clinit>():void");
    }

    protected OptionalHandlerFactory() {
    }

    public AbstractC4926g<?> findSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar) {
        Object a;
        AbstractC4926g<?> b;
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4922a aVar = f14696i;
        if (aVar != null && (b = aVar.mo53562b(rawClass)) != null) {
            return b;
        }
        Class<?> cls = f14694g;
        if (cls != null && cls.isAssignableFrom(rawClass)) {
            return (AbstractC4926g) m53569a(f14691d);
        }
        if ((rawClass.getName().startsWith(f14688a) || m53570a(rawClass, f14688a)) && (a = m53569a(f14689b)) != null) {
            return ((AbstractC5075l) a).findSerializer(serializationConfig, javaType, bVar);
        }
        return null;
    }

    public AbstractC4869d<?> findDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        Object a;
        AbstractC4869d<?> a2;
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4922a aVar = f14696i;
        if (aVar != null && (a2 = aVar.mo53565a(rawClass)) != null) {
            return a2;
        }
        Class<?> cls = f14694g;
        if (cls != null && cls.isAssignableFrom(rawClass)) {
            return (AbstractC4869d) m53569a(f14693f);
        }
        Class<?> cls2 = f14695h;
        if (cls2 != null && cls2.isAssignableFrom(rawClass)) {
            return (AbstractC4869d) m53569a(f14692e);
        }
        if ((rawClass.getName().startsWith(f14688a) || m53570a(rawClass, f14688a)) && (a = m53569a(f14690c)) != null) {
            return ((AbstractC4884h) a).findBeanDeserializer(javaType, deserializationConfig, bVar);
        }
        return null;
    }

    /* renamed from: a */
    private Object m53569a(String str) {
        try {
            return C5105g.m52781b((Class<Object>) Class.forName(str), false);
        } catch (Exception | LinkageError unused) {
            return null;
        }
    }

    /* renamed from: a */
    private boolean m53570a(Class<?> cls, String str) {
        do {
            cls = cls.getSuperclass();
            if (cls == null || cls == Object.class) {
                return false;
            }
        } while (!cls.getName().startsWith(str));
        return true;
    }
}
