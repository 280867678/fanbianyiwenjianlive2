package org.aspectj.runtime.reflect;

import java.lang.reflect.Constructor;
import org.aspectj.lang.reflect.ConstructorSignature;

class ConstructorSignatureImpl extends CodeSignatureImpl implements ConstructorSignature {
    private Constructor constructor;

    public String getName() {
        return "<init>";
    }

    ConstructorSignatureImpl(int i, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        super(i, "<init>", cls, clsArr, strArr, clsArr2);
    }

    ConstructorSignatureImpl(String str) {
        super(str);
    }

    protected String createToString(StringMaker stringMaker) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringMaker.makeModifiersString(getModifiers()));
        stringBuffer.append(stringMaker.makePrimaryTypeName(getDeclaringType(), getDeclaringTypeName()));
        stringMaker.addSignature(stringBuffer, getParameterTypes());
        stringMaker.addThrows(stringBuffer, getExceptionTypes());
        return stringBuffer.toString();
    }

    public java.lang.reflect.Constructor getConstructor() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.ConstructorSignatureImpl.getConstructor():java.lang.reflect.Constructor");
    }
}
