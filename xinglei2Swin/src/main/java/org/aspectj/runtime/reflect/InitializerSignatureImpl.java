package org.aspectj.runtime.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.aspectj.lang.reflect.InitializerSignature;

class InitializerSignatureImpl extends CodeSignatureImpl implements InitializerSignature {
    private Constructor constructor;

    InitializerSignatureImpl(int i, Class cls) {
        super(i, Modifier.isStatic(i) ? "<clinit>" : "<init>", cls, SignatureImpl.EMPTY_CLASS_ARRAY, SignatureImpl.EMPTY_STRING_ARRAY, SignatureImpl.EMPTY_CLASS_ARRAY);
    }

    InitializerSignatureImpl(String str) {
        super(str);
    }

    public String getName() {
        return Modifier.isStatic(getModifiers()) ? "<clinit>" : "<init>";
    }

    protected String createToString(StringMaker stringMaker) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringMaker.makeModifiersString(getModifiers()));
        stringBuffer.append(stringMaker.makePrimaryTypeName(getDeclaringType(), getDeclaringTypeName()));
        stringBuffer.append(".");
        stringBuffer.append(getName());
        return stringBuffer.toString();
    }

    public java.lang.reflect.Constructor getInitializer() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.constructor;
        if (r0 != 0) goto L_0x0012;
    L_0x0004:
        r0 = r2.getDeclaringType();	 Catch:{ Exception -> 0x0012 }
        r1 = r2.getParameterTypes();	 Catch:{ Exception -> 0x0012 }
        r0 = r0.getDeclaredConstructor(r1);	 Catch:{ Exception -> 0x0012 }
        r2.constructor = r0;	 Catch:{ Exception -> 0x0012 }
    L_0x0012:
        r0 = r2.constructor;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.InitializerSignatureImpl.getInitializer():java.lang.reflect.Constructor");
    }
}
