package org.aspectj.runtime.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import org.aspectj.lang.reflect.MethodSignature;

class MethodSignatureImpl extends CodeSignatureImpl implements MethodSignature {
    private Method method;
    Class returnType;

    private java.lang.reflect.Method search(java.lang.Class r1, java.lang.String r2, java.lang.Class[] r3, java.util.Set r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.aspectj.runtime.reflect.MethodSignatureImpl.search(java.lang.Class, java.lang.String, java.lang.Class[], java.util.Set):java.lang.reflect.Method
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        if (r4 != 0) goto L_0x0004;
        return r0;
        r1 = r7.contains(r4);
        if (r1 != 0) goto L_0x0013;
        r7.add(r4);
        r4 = r4.getDeclaredMethod(r5, r6);
        return r4;
        r1 = r4.getSuperclass();
        r1 = r3.search(r1, r5, r6, r7);
        if (r1 == 0) goto L_0x001e;
        return r1;
        r4 = r4.getInterfaces();
        if (r4 == 0) goto L_0x0034;
        r1 = 0;
        r2 = r4.length;
        if (r1 >= r2) goto L_0x0034;
        r2 = r4[r1];
        r2 = r3.search(r2, r5, r6, r7);
        if (r2 == 0) goto L_0x0031;
        return r2;
        r1 = r1 + 1;
        goto L_0x0025;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.MethodSignatureImpl.search(java.lang.Class, java.lang.String, java.lang.Class[], java.util.Set):java.lang.reflect.Method");
    }

    MethodSignatureImpl(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        super(i, str, cls, clsArr, strArr, clsArr2);
        this.returnType = cls2;
    }

    MethodSignatureImpl(String str) {
        super(str);
    }

    public Class getReturnType() {
        if (this.returnType == null) {
            this.returnType = extractType(6);
        }
        return this.returnType;
    }

    protected String createToString(StringMaker stringMaker) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringMaker.makeModifiersString(getModifiers()));
        if (stringMaker.includeArgs) {
            stringBuffer.append(stringMaker.makeTypeName(getReturnType()));
        }
        if (stringMaker.includeArgs) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(stringMaker.makePrimaryTypeName(getDeclaringType(), getDeclaringTypeName()));
        stringBuffer.append(".");
        stringBuffer.append(getName());
        stringMaker.addSignature(stringBuffer, getParameterTypes());
        stringMaker.addThrows(stringBuffer, getExceptionTypes());
        return stringBuffer.toString();
    }

    public java.lang.reflect.Method getMethod() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.method;
        if (r0 != 0) goto L_0x002d;
    L_0x0004:
        r0 = r4.getDeclaringType();
        r1 = r4.getName();	 Catch:{ NoSuchMethodException -> 0x0017 }
        r2 = r4.getParameterTypes();	 Catch:{ NoSuchMethodException -> 0x0017 }
        r1 = r0.getDeclaredMethod(r1, r2);	 Catch:{ NoSuchMethodException -> 0x0017 }
        r4.method = r1;	 Catch:{ NoSuchMethodException -> 0x0017 }
        goto L_0x002d;
    L_0x0017:
        r1 = new java.util.HashSet;
        r1.<init>();
        r1.add(r0);
        r2 = r4.getName();
        r3 = r4.getParameterTypes();
        r0 = r4.search(r0, r2, r3, r1);
        r4.method = r0;
    L_0x002d:
        r0 = r4.method;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.MethodSignatureImpl.getMethod():java.lang.reflect.Method");
    }
}
