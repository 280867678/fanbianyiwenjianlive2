package org.aspectj.runtime.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Field;
import org.aspectj.lang.reflect.FieldSignature;

public class FieldSignatureImpl extends MemberSignatureImpl implements FieldSignature {
    private Field field;
    Class fieldType;

    FieldSignatureImpl(int i, String str, Class cls, Class cls2) {
        super(i, str, cls);
        this.fieldType = cls2;
    }

    FieldSignatureImpl(String str) {
        super(str);
    }

    public Class getFieldType() {
        if (this.fieldType == null) {
            this.fieldType = extractType(3);
        }
        return this.fieldType;
    }

    protected String createToString(StringMaker stringMaker) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringMaker.makeModifiersString(getModifiers()));
        if (stringMaker.includeArgs) {
            stringBuffer.append(stringMaker.makeTypeName(getFieldType()));
        }
        if (stringMaker.includeArgs) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(stringMaker.makePrimaryTypeName(getDeclaringType(), getDeclaringTypeName()));
        stringBuffer.append(".");
        stringBuffer.append(getName());
        return stringBuffer.toString();
    }

    public java.lang.reflect.Field getField() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.field;
        if (r0 != 0) goto L_0x0012;
    L_0x0004:
        r0 = r2.getDeclaringType();	 Catch:{ Exception -> 0x0012 }
        r1 = r2.getName();	 Catch:{ Exception -> 0x0012 }
        r0 = r0.getDeclaredField(r1);	 Catch:{ Exception -> 0x0012 }
        r2.field = r0;	 Catch:{ Exception -> 0x0012 }
    L_0x0012:
        r0 = r2.field;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.runtime.reflect.FieldSignatureImpl.getField():java.lang.reflect.Field");
    }
}
