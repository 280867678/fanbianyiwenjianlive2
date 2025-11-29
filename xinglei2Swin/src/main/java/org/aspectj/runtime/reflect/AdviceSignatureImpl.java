package org.aspectj.runtime.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.util.StringTokenizer;
import org.aspectj.lang.reflect.AdviceSignature;

class AdviceSignatureImpl extends CodeSignatureImpl implements AdviceSignature {
    private Method adviceMethod = 0;
    Class returnType;

    AdviceSignatureImpl(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        super(i, str, cls, clsArr, strArr, clsArr2);
        this.returnType = cls2;
    }

    AdviceSignatureImpl(String str) {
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
        if (stringMaker.includeArgs) {
            stringBuffer.append(stringMaker.makeTypeName(getReturnType()));
        }
        if (stringMaker.includeArgs) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(stringMaker.makePrimaryTypeName(getDeclaringType(), getDeclaringTypeName()));
        stringBuffer.append(".");
        stringBuffer.append(toAdviceName(getName()));
        stringMaker.addSignature(stringBuffer, getParameterTypes());
        stringMaker.addThrows(stringBuffer, getExceptionTypes());
        return stringBuffer.toString();
    }

    private String toAdviceName(String str) {
        if (str.indexOf(36) == -1) {
            return str;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "$");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.startsWith("before") || nextToken.startsWith("after")) {
                return nextToken;
            }
            if (nextToken.startsWith("around")) {
                return nextToken;
            }
        }
        return str;
    }

    public java.lang.reflect.Method getAdvice() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.adviceMethod;
        if (r0 != 0) goto L_0x0016;
    L_0x0004:
        r0 = r3.getDeclaringType();	 Catch:{ Exception -> 0x0016 }
        r1 = r3.getName();	 Catch:{ Exception -> 0x0016 }
        r2 = r3.getParameterTypes();	 Catch:{ Exception -> 0x0016 }
        r0 = r0.getDeclaredMethod(r1, r2);	 Catch:{ Exception -> 0x0016 }
        r3.adviceMethod = r0;	 Catch:{ Exception -> 0x0016 }
    L_0x0016:
        r0 = r3.adviceMethod;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.AdviceSignatureImpl.getAdvice():java.lang.reflect.Method");
    }
}
