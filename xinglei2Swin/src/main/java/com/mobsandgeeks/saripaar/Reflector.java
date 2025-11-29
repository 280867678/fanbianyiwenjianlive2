package com.mobsandgeeks.saripaar;

import android.view.View;
import com.mobsandgeeks.saripaar.adapter.ViewDataAdapter;
import com.mobsandgeeks.saripaar.annotation.ValidateUsing;
import com.mobsandgeeks.saripaar.exception.SaripaarViolationException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

final class Reflector {
    static Method getAttributeMethod(Class<? extends Annotation> cls, String str) {
        try {
            return cls.getMethod(str, new Class[0]);
        } catch (Class<? extends Annotation> cls2) {
            cls2.printStackTrace();
            return null;
        }
    }

    static <T> T getAttributeValue(Annotation annotation, String str, Class<T> cls) {
        Method attributeMethod = getAttributeMethod(annotation.annotationType(), str);
        if (attributeMethod != null) {
            try {
                annotation = attributeMethod.invoke(annotation, new Object[0]);
                if (cls.isPrimitive() != null) {
                    return annotation;
                }
                return cls.cast(annotation);
            } catch (Annotation annotation2) {
                annotation2.printStackTrace();
                return null;
            } catch (Annotation annotation22) {
                annotation22.printStackTrace();
                return null;
            }
        }
        throw new IllegalStateException(String.format("Cannot find attribute '%s' in annotation '%s'.", new Object[]{str, r0.getName()}));
    }

    static boolean isAnnotated(Class<? extends Annotation> cls, Class<? extends Annotation> cls2) {
        boolean z = false;
        for (Annotation annotationType : cls.getDeclaredAnnotations()) {
            z = cls2.equals(annotationType.annotationType());
            if (z) {
                break;
            }
        }
        return z;
    }

    static Method findGetDataMethod(Class<? extends ViewDataAdapter> cls) {
        for (Method method : cls.getDeclaredMethods()) {
            if ("getData".equals(method.getName())) {
                int i = 1;
                int isVolatile = Modifier.isVolatile(method.getModifiers()) ^ 1;
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1 || !View.class.isAssignableFrom(parameterTypes[0])) {
                    i = 0;
                }
                if (!(isVolatile == 0 || r5 == 0)) {
                    return method;
                }
            }
        }
        return null;
    }

    static com.mobsandgeeks.saripaar.AnnotationRule instantiateRule(java.lang.Class<? extends com.mobsandgeeks.saripaar.AnnotationRule> r6, java.lang.annotation.Annotation r7, com.mobsandgeeks.saripaar.ValidationContext r8) throws com.mobsandgeeks.saripaar.exception.SaripaarViolationException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = com.mobsandgeeks.saripaar.ContextualAnnotationRule.class;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1 = r1.isAssignableFrom(r6);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r2 = 0;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r3 = 1;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        if (r1 == 0) goto L_0x002c;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
    L_0x000b:
        r1 = 2;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r4 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r5 = r7.annotationType();	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r4[r2] = r5;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r5 = com.mobsandgeeks.saripaar.ValidationContext.class;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r4[r3] = r5;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r4 = r6.getDeclaredConstructor(r4);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r4.setAccessible(r3);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1 = new java.lang.Object[r1];	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1[r2] = r7;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1[r3] = r8;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = r4.newInstance(r1);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = (com.mobsandgeeks.saripaar.AnnotationRule) r8;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        goto L_0x004d;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
    L_0x002c:
        r8 = com.mobsandgeeks.saripaar.AnnotationRule.class;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = r8.isAssignableFrom(r6);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        if (r8 == 0) goto L_0x005d;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
    L_0x0034:
        r8 = new java.lang.Class[r3];	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1 = r7.annotationType();	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8[r2] = r1;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = r6.getDeclaredConstructor(r8);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8.setAccessible(r3);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1 = new java.lang.Object[r3];	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r1[r2] = r7;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = r8.newInstance(r1);	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
        r8 = (com.mobsandgeeks.saripaar.AnnotationRule) r8;	 Catch:{ NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x0059, InstantiationException -> 0x0054, IllegalAccessException -> 0x004f }
    L_0x004d:
        r0 = r8;
        goto L_0x005d;
    L_0x004f:
        r6 = move-exception;
        r6.printStackTrace();
        goto L_0x005d;
    L_0x0054:
        r6 = move-exception;
        r6.printStackTrace();
        goto L_0x005d;
    L_0x0059:
        r6 = move-exception;
        r6.printStackTrace();
    L_0x005d:
        return r0;
    L_0x005e:
        r7 = r7.annotationType();
        r6 = getMissingConstructorErrorMessage(r6, r7);
        r7 = new com.mobsandgeeks.saripaar.exception.SaripaarViolationException;
        r7.<init>(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mobsandgeeks.saripaar.Reflector.instantiateRule(java.lang.Class, java.lang.annotation.Annotation, com.mobsandgeeks.saripaar.ValidationContext):com.mobsandgeeks.saripaar.AnnotationRule");
    }

    static Class<?> getRuleDataType(Annotation annotation) {
        return getRuleDataType(getValidateUsingAnnotation(annotation.annotationType()));
    }

    static Class<?> getRuleDataType(ValidateUsing validateUsing) {
        validateUsing = validateUsing.value();
        return getRuleTypeFromIsValidMethod(validateUsing, validateUsing.getDeclaredMethods());
    }

    private static ValidateUsing getValidateUsingAnnotation(Class<? extends Annotation> cls) {
        for (Annotation annotation : cls.getDeclaredAnnotations()) {
            if (ValidateUsing.class.equals(annotation.annotationType())) {
                return (ValidateUsing) annotation;
            }
        }
        return null;
    }

    private static String getMissingConstructorErrorMessage(Class<? extends AnnotationRule> cls, Class<? extends Annotation> cls2) {
        if (ContextualAnnotationRule.class.isAssignableFrom(cls)) {
            return String.format("A constructor accepting a '%s' and a '%s' is required for %s.", new Object[]{cls2.getName(), ValidationContext.class, cls.getName()});
        } else if (!AnnotationRule.class.isAssignableFrom(cls)) {
            return null;
        } else {
            return String.format("'%s' should have a single-argument constructor that accepts a '%s' instance.", new Object[]{cls.getName(), cls2.getName()});
        }
    }

    private static Class<?> getRuleTypeFromIsValidMethod(Class<? extends AnnotationRule> cls, Method[] methodArr) {
        Class<?> cls2 = null;
        for (Method method : methodArr) {
            Class[] parameterTypes = method.getParameterTypes();
            if (matchesIsValidMethodSignature(method, parameterTypes)) {
                if (cls2 == null) {
                    cls2 = parameterTypes[0];
                } else {
                    throw new SaripaarViolationException(String.format("Found duplicate 'boolean isValid(T)' method signature in '%s'.", new Object[]{cls.getName()}));
                }
            }
        }
        return cls2;
    }

    private static boolean matchesIsValidMethodSignature(Method method, Class<?>[] clsArr) {
        int modifiers = method.getModifiers();
        boolean isPublic = Modifier.isPublic(modifiers);
        modifiers = Modifier.isVolatile(modifiers) ^ 1;
        boolean equals = Boolean.TYPE.equals(method.getReturnType());
        method = "isValid".equals(method.getName());
        clsArr = clsArr.length == 1 ? 1 : null;
        if (!isPublic || modifiers == 0 || !equals || method == null || clsArr == null) {
            return false;
        }
        return true;
    }

    private Reflector() {
    }
}
