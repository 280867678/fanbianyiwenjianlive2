package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.DeclareSoft;
import org.aspectj.lang.reflect.PointcutExpression;

public class DeclareSoftImpl implements DeclareSoft {
    private AjType<?> declaringType;
    private AjType<?> exceptionType;
    private String missingTypeName;
    private PointcutExpression pointcut;

    public DeclareSoftImpl(org.aspectj.lang.reflect.AjType<?> r2, java.lang.String r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.<init>();
        r1.declaringType = r2;
        r0 = new org.aspectj.internal.lang.reflect.PointcutExpressionImpl;
        r0.<init>(r3);
        r1.pointcut = r0;
        r2 = r2.getJavaClass();	 Catch:{ ClassNotFoundException -> 0x0020 }
        r2 = r2.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x0020 }
        r3 = 0;	 Catch:{ ClassNotFoundException -> 0x0020 }
        r2 = java.lang.Class.forName(r4, r3, r2);	 Catch:{ ClassNotFoundException -> 0x0020 }
        r2 = org.aspectj.lang.reflect.AjTypeSystem.getAjType(r2);	 Catch:{ ClassNotFoundException -> 0x0020 }
        r1.exceptionType = r2;	 Catch:{ ClassNotFoundException -> 0x0020 }
        goto L_0x0022;
    L_0x0020:
        r1.missingTypeName = r4;
    L_0x0022:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.DeclareSoftImpl.<init>(org.aspectj.lang.reflect.AjType, java.lang.String, java.lang.String):void");
    }

    public AjType getDeclaringType() {
        return this.declaringType;
    }

    public AjType getSoftenedExceptionType() throws ClassNotFoundException {
        String str = this.missingTypeName;
        if (str == null) {
            return this.exceptionType;
        }
        throw new ClassNotFoundException(str);
    }

    public PointcutExpression getPointcutExpression() {
        return this.pointcut;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("declare soft : ");
        String str = this.missingTypeName;
        if (str != null) {
            stringBuffer.append(this.exceptionType.getName());
        } else {
            stringBuffer.append(str);
        }
        stringBuffer.append(" : ");
        stringBuffer.append(getPointcutExpression().asString());
        return stringBuffer.toString();
    }
}
