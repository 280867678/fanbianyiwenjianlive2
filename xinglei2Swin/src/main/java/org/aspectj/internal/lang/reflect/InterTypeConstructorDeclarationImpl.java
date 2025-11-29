package org.aspectj.internal.lang.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.InterTypeConstructorDeclaration;

public class InterTypeConstructorDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeConstructorDeclaration {
    private Method baseMethod;

    public InterTypeConstructorDeclarationImpl(AjType<?> ajType, String str, int i, Method method) {
        super((AjType) ajType, str, i);
        this.baseMethod = method;
    }

    public AjType<?>[] getParameterTypes() {
        Class[] parameterTypes = this.baseMethod.getParameterTypes();
        int i = 1;
        AjType<?>[] ajTypeArr = new AjType[(parameterTypes.length - 1)];
        while (i < parameterTypes.length) {
            ajTypeArr[i - 1] = AjTypeSystem.getAjType(parameterTypes[i]);
            i++;
        }
        return ajTypeArr;
    }

    public Type[] getGenericParameterTypes() {
        Type[] genericParameterTypes = this.baseMethod.getGenericParameterTypes();
        int i = 1;
        Type[] typeArr = new AjType[(genericParameterTypes.length - 1)];
        while (i < genericParameterTypes.length) {
            if (genericParameterTypes[i] instanceof Class) {
                typeArr[i - 1] = AjTypeSystem.getAjType((Class) genericParameterTypes[i]);
            } else {
                typeArr[i - 1] = genericParameterTypes[i];
            }
            i++;
        }
        return typeArr;
    }

    public AjType<?>[] getExceptionTypes() {
        Class[] exceptionTypes = this.baseMethod.getExceptionTypes();
        AjType<?>[] ajTypeArr = new AjType[exceptionTypes.length];
        for (int i = 0; i < exceptionTypes.length; i++) {
            ajTypeArr[i] = AjTypeSystem.getAjType(exceptionTypes[i]);
        }
        return ajTypeArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Modifier.toString(getModifiers()));
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.targetTypeName);
        stringBuffer.append(".new");
        stringBuffer.append("(");
        AjType[] parameterTypes = getParameterTypes();
        for (int i = 0; i < parameterTypes.length - 1; i++) {
            stringBuffer.append(parameterTypes[i].toString());
            stringBuffer.append(", ");
        }
        if (parameterTypes.length > 0) {
            stringBuffer.append(parameterTypes[parameterTypes.length - 1].toString());
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
