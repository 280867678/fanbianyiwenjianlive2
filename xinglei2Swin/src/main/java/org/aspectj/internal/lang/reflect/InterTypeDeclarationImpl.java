package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.InterTypeDeclaration;

public class InterTypeDeclarationImpl implements InterTypeDeclaration {
    private AjType<?> declaringType;
    private int modifiers;
    private AjType<?> targetType;
    protected String targetTypeName;

    public InterTypeDeclarationImpl(org.aspectj.lang.reflect.AjType<?> r1, java.lang.String r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0.<init>();
        r0.declaringType = r1;
        r0.targetTypeName = r2;
        r0.modifiers = r3;
        r1 = r1.getJavaClass();	 Catch:{ ClassNotFoundException -> 0x0015 }
        r1 = org.aspectj.internal.lang.reflect.StringToType.stringToType(r2, r1);	 Catch:{ ClassNotFoundException -> 0x0015 }
        r1 = (org.aspectj.lang.reflect.AjType) r1;	 Catch:{ ClassNotFoundException -> 0x0015 }
        r0.targetType = r1;	 Catch:{ ClassNotFoundException -> 0x0015 }
    L_0x0015:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.InterTypeDeclarationImpl.<init>(org.aspectj.lang.reflect.AjType, java.lang.String, int):void");
    }

    public InterTypeDeclarationImpl(AjType<?> ajType, AjType<?> ajType2, int i) {
        this.declaringType = ajType;
        this.targetType = ajType2;
        this.targetTypeName = ajType2.getName();
        this.modifiers = i;
    }

    public AjType<?> getDeclaringType() {
        return this.declaringType;
    }

    public AjType<?> getTargetType() throws ClassNotFoundException {
        AjType<?> ajType = this.targetType;
        if (ajType != null) {
            return ajType;
        }
        throw new ClassNotFoundException(this.targetTypeName);
    }

    public int getModifiers() {
        return this.modifiers;
    }
}
