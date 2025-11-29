package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.p172c.ParserConfig;
import java.lang.reflect.Constructor;

/* renamed from: com.a.a.c.a.y */
/* loaded from: classes.dex */
public class ThrowableDeserializer extends JavaBeanDeserializer {
    @Override // com.p168a.p169a.p172c.p173a.JavaBeanDeserializer, com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    public ThrowableDeserializer(ParserConfig iVar, Class<?> cls) {
        super(iVar, cls, cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (java.lang.Throwable.class.isAssignableFrom(r13) != false) goto L_0x0035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ea, code lost:
        if (r3 != null) goto L_0x00f2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ec, code lost:
        r12 = (T) new java.lang.Exception(r4, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f8, code lost:
        if (java.lang.Throwable.class.isAssignableFrom(r3) == false) goto L_0x013c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fa, code lost:
        r12 = (T) m17234a(r4, r13, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fe, code lost:
        if (r12 != null) goto L_0x0105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0100, code lost:
        r12 = (T) new java.lang.Exception(r4, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0105, code lost:
        if (r5 == null) goto L_0x010a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0107, code lost:
        ((java.lang.Throwable) r12).setStackTrace(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010a, code lost:
        r13 = r0.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0116, code lost:
        if (r13.hasNext() == false) goto L_0x0132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0118, code lost:
        r14 = (java.util.Map.Entry) r13.next();
        r14 = r14.getValue();
        r0 = m17251a((java.lang.String) r14.getKey());
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012c, code lost:
        if (r0 == null) goto L_0x0112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012e, code lost:
        r0.mo17236a(r12, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0132, code lost:
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0133, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013b, code lost:
        throw new com.p168a.p169a.JSONException("create instance error", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0156, code lost:
        throw new com.p168a.p169a.JSONException("type not match, not Throwable. " + r3.getName());
     */
    @Override // com.p168a.p169a.p172c.p173a.JavaBeanDeserializer, com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r12, java.lang.reflect.Type r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.p173a.ThrowableDeserializer.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    private Throwable m17234a(String str, Throwable th, Class<?> cls) throws Exception {
        Constructor<?>[] constructors;
        Constructor<?> constructor = null;
        Constructor<?> constructor2 = null;
        Constructor<?> constructor3 = null;
        for (Constructor<?> constructor4 : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor4.getParameterTypes();
            if (parameterTypes.length == 0) {
                constructor3 = constructor4;
            } else if (parameterTypes.length == 1 && parameterTypes[0] == String.class) {
                constructor2 = constructor4;
            } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Throwable.class) {
                constructor = constructor4;
            }
        }
        if (constructor != null) {
            return (Throwable) constructor.newInstance(str, th);
        }
        if (constructor2 != null) {
            return (Throwable) constructor2.newInstance(str);
        }
        if (constructor3 != null) {
            return (Throwable) constructor3.newInstance(new Object[0]);
        }
        return null;
    }
}
