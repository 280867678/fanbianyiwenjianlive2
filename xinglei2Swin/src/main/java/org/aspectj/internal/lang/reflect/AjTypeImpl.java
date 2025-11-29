package org.aspectj.internal.lang.reflect;

import com.alibaba.android.arouter.utils.Consts;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import org.aspectj.internal.lang.annotation.ajcDeclareAnnotation;
import org.aspectj.internal.lang.annotation.ajcDeclareParents;
import org.aspectj.internal.lang.annotation.ajcDeclarePrecedence;
import org.aspectj.internal.lang.annotation.ajcDeclareSoft;
import org.aspectj.internal.lang.annotation.ajcITD;
import org.aspectj.internal.lang.annotation.ajcPrivileged;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.DeclareError;
import org.aspectj.lang.annotation.DeclareParents;
import org.aspectj.lang.annotation.DeclareWarning;
import org.aspectj.lang.reflect.Advice;
import org.aspectj.lang.reflect.AdviceKind;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.DeclareAnnotation;
import org.aspectj.lang.reflect.DeclarePrecedence;
import org.aspectj.lang.reflect.DeclareSoft;
import org.aspectj.lang.reflect.InterTypeConstructorDeclaration;
import org.aspectj.lang.reflect.InterTypeFieldDeclaration;
import org.aspectj.lang.reflect.InterTypeMethodDeclaration;
import org.aspectj.lang.reflect.NoSuchAdviceException;
import org.aspectj.lang.reflect.NoSuchPointcutException;
import org.aspectj.lang.reflect.PerClause;
import org.aspectj.lang.reflect.PerClauseKind;
import org.aspectj.lang.reflect.Pointcut;

public class AjTypeImpl<T> implements AjType<T> {
    private static final String ajcMagic = "ajc$";
    private Advice[] advice = null;
    private Class<T> clazz;
    private Advice[] declaredAdvice = null;
    private InterTypeConstructorDeclaration[] declaredITDCons = null;
    private InterTypeFieldDeclaration[] declaredITDFields = null;
    private InterTypeMethodDeclaration[] declaredITDMethods = null;
    private Pointcut[] declaredPointcuts = null;
    private InterTypeConstructorDeclaration[] itdCons = null;
    private InterTypeFieldDeclaration[] itdFields = null;
    private InterTypeMethodDeclaration[] itdMethods = null;
    private Pointcut[] pointcuts = null;

    private void addAnnotationStyleITDFields(List<InterTypeFieldDeclaration> list, boolean z) {
    }

    public AjTypeImpl(Class<T> cls) {
        this.clazz = cls;
    }

    public String getName() {
        return this.clazz.getName();
    }

    public Package getPackage() {
        return this.clazz.getPackage();
    }

    public AjType<?>[] getInterfaces() {
        return toAjTypeArray(this.clazz.getInterfaces());
    }

    public int getModifiers() {
        return this.clazz.getModifiers();
    }

    public Class<T> getJavaClass() {
        return this.clazz;
    }

    public AjType<? super T> getSupertype() {
        Class superclass = this.clazz.getSuperclass();
        if (superclass == null) {
            return null;
        }
        return new AjTypeImpl(superclass);
    }

    public Type getGenericSupertype() {
        return this.clazz.getGenericSuperclass();
    }

    public Method getEnclosingMethod() {
        return this.clazz.getEnclosingMethod();
    }

    public Constructor getEnclosingConstructor() {
        return this.clazz.getEnclosingConstructor();
    }

    public AjType<?> getEnclosingType() {
        Class enclosingClass = this.clazz.getEnclosingClass();
        return enclosingClass != null ? new AjTypeImpl(enclosingClass) : null;
    }

    public AjType<?> getDeclaringType() {
        Class declaringClass = this.clazz.getDeclaringClass();
        return declaringClass != null ? new AjTypeImpl(declaringClass) : null;
    }

    public PerClause getPerClause() {
        if (!isAspect()) {
            return null;
        }
        String value = ((Aspect) this.clazz.getAnnotation(Aspect.class)).value();
        if (value.equals("")) {
            if (getSupertype().isAspect()) {
                return getSupertype().getPerClause();
            }
            return new PerClauseImpl(PerClauseKind.SINGLETON);
        } else if (value.startsWith("perthis(")) {
            return new PointcutBasedPerClauseImpl(PerClauseKind.PERTHIS, value.substring(8, value.length() - 1));
        } else {
            if (value.startsWith("pertarget(")) {
                return new PointcutBasedPerClauseImpl(PerClauseKind.PERTARGET, value.substring(10, value.length() - 1));
            }
            if (value.startsWith("percflow(")) {
                return new PointcutBasedPerClauseImpl(PerClauseKind.PERCFLOW, value.substring(9, value.length() - 1));
            }
            if (value.startsWith("percflowbelow(")) {
                return new PointcutBasedPerClauseImpl(PerClauseKind.PERCFLOWBELOW, value.substring(14, value.length() - 1));
            }
            if (value.startsWith("pertypewithin")) {
                return new TypePatternBasedPerClauseImpl(PerClauseKind.PERTYPEWITHIN, value.substring(14, value.length() - 1));
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Per-clause not recognized: ");
            stringBuilder.append(value);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return this.clazz.isAnnotationPresent(cls);
    }

    public <A extends Annotation> A getAnnotation(Class<A> cls) {
        return this.clazz.getAnnotation(cls);
    }

    public Annotation[] getAnnotations() {
        return this.clazz.getAnnotations();
    }

    public Annotation[] getDeclaredAnnotations() {
        return this.clazz.getDeclaredAnnotations();
    }

    public AjType<?>[] getAjTypes() {
        return toAjTypeArray(this.clazz.getClasses());
    }

    public AjType<?>[] getDeclaredAjTypes() {
        return toAjTypeArray(this.clazz.getDeclaredClasses());
    }

    public Constructor getConstructor(AjType<?>... ajTypeArr) throws NoSuchMethodException {
        return this.clazz.getConstructor(toClassArray(ajTypeArr));
    }

    public Constructor[] getConstructors() {
        return this.clazz.getConstructors();
    }

    public Constructor getDeclaredConstructor(AjType<?>... ajTypeArr) throws NoSuchMethodException {
        return this.clazz.getDeclaredConstructor(toClassArray(ajTypeArr));
    }

    public Constructor[] getDeclaredConstructors() {
        return this.clazz.getDeclaredConstructors();
    }

    public Field getDeclaredField(String str) throws NoSuchFieldException {
        Field declaredField = this.clazz.getDeclaredField(str);
        if (!declaredField.getName().startsWith(ajcMagic)) {
            return declaredField;
        }
        throw new NoSuchFieldException(str);
    }

    public Field[] getDeclaredFields() {
        Field[] declaredFields = this.clazz.getDeclaredFields();
        List arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!(field.getName().startsWith(ajcMagic) || field.isAnnotationPresent(DeclareWarning.class) || field.isAnnotationPresent(DeclareError.class))) {
                arrayList.add(field);
            }
        }
        declaredFields = new Field[arrayList.size()];
        arrayList.toArray(declaredFields);
        return declaredFields;
    }

    public Field getField(String str) throws NoSuchFieldException {
        Field field = this.clazz.getField(str);
        if (!field.getName().startsWith(ajcMagic)) {
            return field;
        }
        throw new NoSuchFieldException(str);
    }

    public Field[] getFields() {
        Field[] fields = this.clazz.getFields();
        List arrayList = new ArrayList();
        for (Field field : fields) {
            if (!(field.getName().startsWith(ajcMagic) || field.isAnnotationPresent(DeclareWarning.class) || field.isAnnotationPresent(DeclareError.class))) {
                arrayList.add(field);
            }
        }
        fields = new Field[arrayList.size()];
        arrayList.toArray(fields);
        return fields;
    }

    public Method getDeclaredMethod(String str, AjType<?>... ajTypeArr) throws NoSuchMethodException {
        ajTypeArr = this.clazz.getDeclaredMethod(str, toClassArray(ajTypeArr));
        if (isReallyAMethod(ajTypeArr)) {
            return ajTypeArr;
        }
        throw new NoSuchMethodException(str);
    }

    public Method getMethod(String str, AjType<?>... ajTypeArr) throws NoSuchMethodException {
        ajTypeArr = this.clazz.getMethod(str, toClassArray(ajTypeArr));
        if (isReallyAMethod(ajTypeArr)) {
            return ajTypeArr;
        }
        throw new NoSuchMethodException(str);
    }

    public Method[] getDeclaredMethods() {
        Method[] declaredMethods = this.clazz.getDeclaredMethods();
        List arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            if (isReallyAMethod(method)) {
                arrayList.add(method);
            }
        }
        declaredMethods = new Method[arrayList.size()];
        arrayList.toArray(declaredMethods);
        return declaredMethods;
    }

    public Method[] getMethods() {
        Method[] methods = this.clazz.getMethods();
        List arrayList = new ArrayList();
        for (Method method : methods) {
            if (isReallyAMethod(method)) {
                arrayList.add(method);
            }
        }
        methods = new Method[arrayList.size()];
        arrayList.toArray(methods);
        return methods;
    }

    private boolean isReallyAMethod(Method method) {
        if (method.getName().startsWith(ajcMagic)) {
            return false;
        }
        if (method.getAnnotations().length == 0) {
            return true;
        }
        if (method.isAnnotationPresent(org.aspectj.lang.annotation.Pointcut.class) || method.isAnnotationPresent(Before.class) || method.isAnnotationPresent(After.class) || method.isAnnotationPresent(AfterReturning.class) || method.isAnnotationPresent(AfterThrowing.class) || method.isAnnotationPresent(Around.class) != null) {
            return false;
        }
        return true;
    }

    public Pointcut getDeclaredPointcut(String str) throws NoSuchPointcutException {
        for (Pointcut pointcut : getDeclaredPointcuts()) {
            if (pointcut.getName().equals(str)) {
                return pointcut;
            }
        }
        throw new NoSuchPointcutException(str);
    }

    public Pointcut getPointcut(String str) throws NoSuchPointcutException {
        for (Pointcut pointcut : getPointcuts()) {
            if (pointcut.getName().equals(str)) {
                return pointcut;
            }
        }
        throw new NoSuchPointcutException(str);
    }

    public Pointcut[] getDeclaredPointcuts() {
        Pointcut[] pointcutArr = this.declaredPointcuts;
        if (pointcutArr != null) {
            return pointcutArr;
        }
        List arrayList = new ArrayList();
        for (Method asPointcut : this.clazz.getDeclaredMethods()) {
            Pointcut asPointcut2 = asPointcut(asPointcut);
            if (asPointcut2 != null) {
                arrayList.add(asPointcut2);
            }
        }
        Pointcut[] pointcutArr2 = new Pointcut[arrayList.size()];
        arrayList.toArray(pointcutArr2);
        this.declaredPointcuts = pointcutArr2;
        return pointcutArr2;
    }

    public Pointcut[] getPointcuts() {
        Pointcut[] pointcutArr = this.pointcuts;
        if (pointcutArr != null) {
            return pointcutArr;
        }
        List arrayList = new ArrayList();
        for (Method asPointcut : this.clazz.getMethods()) {
            Pointcut asPointcut2 = asPointcut(asPointcut);
            if (asPointcut2 != null) {
                arrayList.add(asPointcut2);
            }
        }
        Pointcut[] pointcutArr2 = new Pointcut[arrayList.size()];
        arrayList.toArray(pointcutArr2);
        this.pointcuts = pointcutArr2;
        return pointcutArr2;
    }

    private Pointcut asPointcut(Method method) {
        org.aspectj.lang.annotation.Pointcut pointcut = (org.aspectj.lang.annotation.Pointcut) method.getAnnotation(org.aspectj.lang.annotation.Pointcut.class);
        if (pointcut == null) {
            return null;
        }
        String name = method.getName();
        if (name.startsWith(ajcMagic)) {
            name = name.substring(name.indexOf(Consts.SEPARATOR) + 2, name.length());
            int indexOf = name.indexOf("$");
            if (indexOf != -1) {
                name = name.substring(0, indexOf);
            }
        }
        return new PointcutImpl(name, pointcut.value(), method, AjTypeSystem.getAjType(method.getDeclaringClass()), pointcut.argNames());
    }

    public Advice[] getDeclaredAdvice(AdviceKind... adviceKindArr) {
        Set allOf;
        if (adviceKindArr.length == 0) {
            allOf = EnumSet.allOf(AdviceKind.class);
        } else {
            Set noneOf = EnumSet.noneOf(AdviceKind.class);
            noneOf.addAll(Arrays.asList(adviceKindArr));
            allOf = noneOf;
        }
        return getDeclaredAdvice(allOf);
    }

    public Advice[] getAdvice(AdviceKind... adviceKindArr) {
        Set allOf;
        if (adviceKindArr.length == 0) {
            allOf = EnumSet.allOf(AdviceKind.class);
        } else {
            Set noneOf = EnumSet.noneOf(AdviceKind.class);
            noneOf.addAll(Arrays.asList(adviceKindArr));
            allOf = noneOf;
        }
        return getAdvice(allOf);
    }

    private Advice[] getDeclaredAdvice(Set set) {
        if (this.declaredAdvice == null) {
            initDeclaredAdvice();
        }
        List arrayList = new ArrayList();
        for (Advice advice : this.declaredAdvice) {
            if (set.contains(advice.getKind())) {
                arrayList.add(advice);
            }
        }
        set = new Advice[arrayList.size()];
        arrayList.toArray(set);
        return set;
    }

    private void initDeclaredAdvice() {
        Method[] declaredMethods = this.clazz.getDeclaredMethods();
        List arrayList = new ArrayList();
        for (Method asAdvice : declaredMethods) {
            Advice asAdvice2 = asAdvice(asAdvice);
            if (asAdvice2 != null) {
                arrayList.add(asAdvice2);
            }
        }
        this.declaredAdvice = new Advice[arrayList.size()];
        arrayList.toArray(this.declaredAdvice);
    }

    private Advice[] getAdvice(Set set) {
        if (this.advice == null) {
            initAdvice();
        }
        List arrayList = new ArrayList();
        for (Advice advice : this.advice) {
            if (set.contains(advice.getKind())) {
                arrayList.add(advice);
            }
        }
        set = new Advice[arrayList.size()];
        arrayList.toArray(set);
        return set;
    }

    private void initAdvice() {
        Method[] methods = this.clazz.getMethods();
        List arrayList = new ArrayList();
        for (Method asAdvice : methods) {
            Advice asAdvice2 = asAdvice(asAdvice);
            if (asAdvice2 != null) {
                arrayList.add(asAdvice2);
            }
        }
        this.advice = new Advice[arrayList.size()];
        arrayList.toArray(this.advice);
    }

    public Advice getAdvice(String str) throws NoSuchAdviceException {
        if (str.equals("")) {
            throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
        }
        if (this.advice == null) {
            initAdvice();
        }
        for (Advice advice : this.advice) {
            if (advice.getName().equals(str)) {
                return advice;
            }
        }
        throw new NoSuchAdviceException(str);
    }

    public Advice getDeclaredAdvice(String str) throws NoSuchAdviceException {
        if (str.equals("")) {
            throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
        }
        if (this.declaredAdvice == null) {
            initDeclaredAdvice();
        }
        for (Advice advice : this.declaredAdvice) {
            if (advice.getName().equals(str)) {
                return advice;
            }
        }
        throw new NoSuchAdviceException(str);
    }

    private Advice asAdvice(Method method) {
        Advice advice = null;
        if (method.getAnnotations().length == 0) {
            return null;
        }
        Before before = (Before) method.getAnnotation(Before.class);
        if (before != null) {
            return new AdviceImpl(method, before.value(), AdviceKind.BEFORE);
        }
        After after = (After) method.getAnnotation(After.class);
        if (after != null) {
            return new AdviceImpl(method, after.value(), AdviceKind.AFTER);
        }
        AfterReturning afterReturning = (AfterReturning) method.getAnnotation(AfterReturning.class);
        String pointcut;
        if (afterReturning != null) {
            pointcut = afterReturning.pointcut();
            if (pointcut.equals("")) {
                pointcut = afterReturning.value();
            }
            return new AdviceImpl(method, pointcut, AdviceKind.AFTER_RETURNING, afterReturning.returning());
        }
        AfterThrowing afterThrowing = (AfterThrowing) method.getAnnotation(AfterThrowing.class);
        if (afterThrowing != null) {
            pointcut = afterThrowing.pointcut();
            if (pointcut == null) {
                pointcut = afterThrowing.value();
            }
            return new AdviceImpl(method, pointcut, AdviceKind.AFTER_THROWING, afterThrowing.throwing());
        }
        Around around = (Around) method.getAnnotation(Around.class);
        if (around != null) {
            advice = new AdviceImpl(method, around.value(), AdviceKind.AROUND);
        }
        return advice;
    }

    public org.aspectj.lang.reflect.InterTypeMethodDeclaration getDeclaredITDMethod(java.lang.String r10, org.aspectj.lang.reflect.AjType<?> r11, org.aspectj.lang.reflect.AjType<?>... r12) throws java.lang.NoSuchMethodException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.getDeclaredITDMethods();
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x0007:
        if (r3 >= r1) goto L_0x003e;
    L_0x0009:
        r4 = r0[r3];
        r5 = r4.getName();	 Catch:{ ClassNotFoundException -> 0x003b }
        r5 = r5.equals(r10);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r5 != 0) goto L_0x0016;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0015:
        goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0016:
        r5 = r4.getTargetType();	 Catch:{ ClassNotFoundException -> 0x003b }
        r5 = r5.equals(r11);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r5 == 0) goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0020:
        r5 = r4.getParameterTypes();	 Catch:{ ClassNotFoundException -> 0x003b }
        r6 = r5.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        r7 = r12.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r6 != r7) goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0028:
        r6 = 0;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0029:
        r7 = r5.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r6 >= r7) goto L_0x003a;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x002c:
        r7 = r5[r6];	 Catch:{ ClassNotFoundException -> 0x003b }
        r8 = r12[r6];	 Catch:{ ClassNotFoundException -> 0x003b }
        r7 = r7.equals(r8);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r7 != 0) goto L_0x0037;
    L_0x0036:
        goto L_0x003b;
    L_0x0037:
        r6 = r6 + 1;
        goto L_0x0029;
    L_0x003a:
        return r4;
    L_0x003b:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x003e:
        r11 = new java.lang.NoSuchMethodException;
        r11.<init>(r10);
        goto L_0x0045;
    L_0x0044:
        throw r11;
    L_0x0045:
        goto L_0x0044;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getDeclaredITDMethod(java.lang.String, org.aspectj.lang.reflect.AjType, org.aspectj.lang.reflect.AjType[]):org.aspectj.lang.reflect.InterTypeMethodDeclaration");
    }

    public InterTypeMethodDeclaration[] getDeclaredITDMethods() {
        if (this.declaredITDMethods == null) {
            List arrayList = new ArrayList();
            for (Method method : this.clazz.getDeclaredMethods()) {
                if (method.getName().contains("ajc$interMethodDispatch1$")) {
                    if (method.isAnnotationPresent(ajcITD.class)) {
                        ajcITD ajcitd = (ajcITD) method.getAnnotation(ajcITD.class);
                        arrayList.add(new InterTypeMethodDeclarationImpl(this, ajcitd.targetType(), ajcitd.modifiers(), ajcitd.name(), method));
                    }
                }
            }
            addAnnotationStyleITDMethods(arrayList, false);
            this.declaredITDMethods = new InterTypeMethodDeclaration[arrayList.size()];
            arrayList.toArray(this.declaredITDMethods);
        }
        return this.declaredITDMethods;
    }

    public org.aspectj.lang.reflect.InterTypeMethodDeclaration getITDMethod(java.lang.String r10, org.aspectj.lang.reflect.AjType<?> r11, org.aspectj.lang.reflect.AjType<?>... r12) throws java.lang.NoSuchMethodException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.getITDMethods();
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x0007:
        if (r3 >= r1) goto L_0x003e;
    L_0x0009:
        r4 = r0[r3];
        r5 = r4.getName();	 Catch:{ ClassNotFoundException -> 0x003b }
        r5 = r5.equals(r10);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r5 != 0) goto L_0x0016;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0015:
        goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0016:
        r5 = r4.getTargetType();	 Catch:{ ClassNotFoundException -> 0x003b }
        r5 = r5.equals(r11);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r5 == 0) goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0020:
        r5 = r4.getParameterTypes();	 Catch:{ ClassNotFoundException -> 0x003b }
        r6 = r5.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        r7 = r12.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r6 != r7) goto L_0x003b;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0028:
        r6 = 0;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x0029:
        r7 = r5.length;	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r6 >= r7) goto L_0x003a;	 Catch:{ ClassNotFoundException -> 0x003b }
    L_0x002c:
        r7 = r5[r6];	 Catch:{ ClassNotFoundException -> 0x003b }
        r8 = r12[r6];	 Catch:{ ClassNotFoundException -> 0x003b }
        r7 = r7.equals(r8);	 Catch:{ ClassNotFoundException -> 0x003b }
        if (r7 != 0) goto L_0x0037;
    L_0x0036:
        goto L_0x003b;
    L_0x0037:
        r6 = r6 + 1;
        goto L_0x0029;
    L_0x003a:
        return r4;
    L_0x003b:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x003e:
        r11 = new java.lang.NoSuchMethodException;
        r11.<init>(r10);
        goto L_0x0045;
    L_0x0044:
        throw r11;
    L_0x0045:
        goto L_0x0044;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getITDMethod(java.lang.String, org.aspectj.lang.reflect.AjType, org.aspectj.lang.reflect.AjType[]):org.aspectj.lang.reflect.InterTypeMethodDeclaration");
    }

    public InterTypeMethodDeclaration[] getITDMethods() {
        if (this.itdMethods == null) {
            List arrayList = new ArrayList();
            for (Method method : this.clazz.getDeclaredMethods()) {
                if (method.getName().contains("ajc$interMethod$")) {
                    if (method.isAnnotationPresent(ajcITD.class)) {
                        ajcITD ajcitd = (ajcITD) method.getAnnotation(ajcITD.class);
                        if (Modifier.isPublic(ajcitd.modifiers())) {
                            arrayList.add(new InterTypeMethodDeclarationImpl(this, ajcitd.targetType(), ajcitd.modifiers(), ajcitd.name(), method));
                        }
                    }
                }
            }
            addAnnotationStyleITDMethods(arrayList, true);
            this.itdMethods = new InterTypeMethodDeclaration[arrayList.size()];
            arrayList.toArray(this.itdMethods);
        }
        return this.itdMethods;
    }

    private void addAnnotationStyleITDMethods(List<InterTypeMethodDeclaration> list, boolean z) {
        if (isAspect()) {
            for (Field field : this.clazz.getDeclaredFields()) {
                if (field.getType().isInterface()) {
                    if (field.isAnnotationPresent(DeclareParents.class)) {
                        Class cls = DeclareParents.class;
                        if (((DeclareParents) field.getAnnotation(cls)).defaultImpl() != cls) {
                            for (Method method : field.getType().getDeclaredMethods()) {
                                if (Modifier.isPublic(method.getModifiers()) || !z) {
                                    list.add(new InterTypeMethodDeclarationImpl(this, AjTypeSystem.getAjType(field.getType()), method, 1));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public org.aspectj.lang.reflect.InterTypeConstructorDeclaration getDeclaredITDConstructor(org.aspectj.lang.reflect.AjType<?> r10, org.aspectj.lang.reflect.AjType<?>... r11) throws java.lang.NoSuchMethodException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.getDeclaredITDConstructors();
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x0007:
        if (r3 >= r1) goto L_0x0033;
    L_0x0009:
        r4 = r0[r3];
        r5 = r4.getTargetType();	 Catch:{ ClassNotFoundException -> 0x0030 }
        r5 = r5.equals(r10);	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r5 == 0) goto L_0x0030;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x0015:
        r5 = r4.getParameterTypes();	 Catch:{ ClassNotFoundException -> 0x0030 }
        r6 = r5.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        r7 = r11.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r6 != r7) goto L_0x0030;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x001d:
        r6 = 0;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x001e:
        r7 = r5.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r6 >= r7) goto L_0x002f;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x0021:
        r7 = r5[r6];	 Catch:{ ClassNotFoundException -> 0x0030 }
        r8 = r11[r6];	 Catch:{ ClassNotFoundException -> 0x0030 }
        r7 = r7.equals(r8);	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r7 != 0) goto L_0x002c;
    L_0x002b:
        goto L_0x0030;
    L_0x002c:
        r6 = r6 + 1;
        goto L_0x001e;
    L_0x002f:
        return r4;
    L_0x0030:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x0033:
        r10 = new java.lang.NoSuchMethodException;
        r10.<init>();
        goto L_0x003a;
    L_0x0039:
        throw r10;
    L_0x003a:
        goto L_0x0039;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getDeclaredITDConstructor(org.aspectj.lang.reflect.AjType, org.aspectj.lang.reflect.AjType[]):org.aspectj.lang.reflect.InterTypeConstructorDeclaration");
    }

    public InterTypeConstructorDeclaration[] getDeclaredITDConstructors() {
        if (this.declaredITDCons == null) {
            List arrayList = new ArrayList();
            for (Method method : this.clazz.getDeclaredMethods()) {
                if (method.getName().contains("ajc$postInterConstructor")) {
                    if (method.isAnnotationPresent(ajcITD.class)) {
                        ajcITD ajcitd = (ajcITD) method.getAnnotation(ajcITD.class);
                        arrayList.add(new InterTypeConstructorDeclarationImpl(this, ajcitd.targetType(), ajcitd.modifiers(), method));
                    }
                }
            }
            this.declaredITDCons = new InterTypeConstructorDeclaration[arrayList.size()];
            arrayList.toArray(this.declaredITDCons);
        }
        return this.declaredITDCons;
    }

    public org.aspectj.lang.reflect.InterTypeConstructorDeclaration getITDConstructor(org.aspectj.lang.reflect.AjType<?> r10, org.aspectj.lang.reflect.AjType<?>... r11) throws java.lang.NoSuchMethodException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.getITDConstructors();
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x0007:
        if (r3 >= r1) goto L_0x0033;
    L_0x0009:
        r4 = r0[r3];
        r5 = r4.getTargetType();	 Catch:{ ClassNotFoundException -> 0x0030 }
        r5 = r5.equals(r10);	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r5 == 0) goto L_0x0030;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x0015:
        r5 = r4.getParameterTypes();	 Catch:{ ClassNotFoundException -> 0x0030 }
        r6 = r5.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        r7 = r11.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r6 != r7) goto L_0x0030;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x001d:
        r6 = 0;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x001e:
        r7 = r5.length;	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r6 >= r7) goto L_0x002f;	 Catch:{ ClassNotFoundException -> 0x0030 }
    L_0x0021:
        r7 = r5[r6];	 Catch:{ ClassNotFoundException -> 0x0030 }
        r8 = r11[r6];	 Catch:{ ClassNotFoundException -> 0x0030 }
        r7 = r7.equals(r8);	 Catch:{ ClassNotFoundException -> 0x0030 }
        if (r7 != 0) goto L_0x002c;
    L_0x002b:
        goto L_0x0030;
    L_0x002c:
        r6 = r6 + 1;
        goto L_0x001e;
    L_0x002f:
        return r4;
    L_0x0030:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x0033:
        r10 = new java.lang.NoSuchMethodException;
        r10.<init>();
        goto L_0x003a;
    L_0x0039:
        throw r10;
    L_0x003a:
        goto L_0x0039;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getITDConstructor(org.aspectj.lang.reflect.AjType, org.aspectj.lang.reflect.AjType[]):org.aspectj.lang.reflect.InterTypeConstructorDeclaration");
    }

    public InterTypeConstructorDeclaration[] getITDConstructors() {
        if (this.itdCons == null) {
            List arrayList = new ArrayList();
            for (Method method : this.clazz.getMethods()) {
                if (method.getName().contains("ajc$postInterConstructor")) {
                    if (method.isAnnotationPresent(ajcITD.class)) {
                        ajcITD ajcitd = (ajcITD) method.getAnnotation(ajcITD.class);
                        if (Modifier.isPublic(ajcitd.modifiers())) {
                            arrayList.add(new InterTypeConstructorDeclarationImpl(this, ajcitd.targetType(), ajcitd.modifiers(), method));
                        }
                    }
                }
            }
            this.itdCons = new InterTypeConstructorDeclaration[arrayList.size()];
            arrayList.toArray(this.itdCons);
        }
        return this.itdCons;
    }

    public org.aspectj.lang.reflect.InterTypeFieldDeclaration getDeclaredITDField(java.lang.String r6, org.aspectj.lang.reflect.AjType<?> r7) throws java.lang.NoSuchFieldException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.getDeclaredITDFields();
        r1 = r0.length;
        r2 = 0;
    L_0x0006:
        if (r2 >= r1) goto L_0x0022;
    L_0x0008:
        r3 = r0[r2];
        r4 = r3.getName();
        r4 = r4.equals(r6);
        if (r4 == 0) goto L_0x001f;
    L_0x0014:
        r4 = r3.getTargetType();	 Catch:{ ClassNotFoundException -> 0x001f }
        r4 = r4.equals(r7);	 Catch:{ ClassNotFoundException -> 0x001f }
        if (r4 == 0) goto L_0x001f;
    L_0x001e:
        return r3;
    L_0x001f:
        r2 = r2 + 1;
        goto L_0x0006;
    L_0x0022:
        r7 = new java.lang.NoSuchFieldException;
        r7.<init>(r6);
        goto L_0x0029;
    L_0x0028:
        throw r7;
    L_0x0029:
        goto L_0x0028;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getDeclaredITDField(java.lang.String, org.aspectj.lang.reflect.AjType):org.aspectj.lang.reflect.InterTypeFieldDeclaration");
    }

    public org.aspectj.lang.reflect.InterTypeFieldDeclaration[] getDeclaredITDFields() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r7 = new java.util.ArrayList;
        r7.<init>();
        r0 = r14.declaredITDFields;
        if (r0 != 0) goto L_0x009a;
    L_0x0009:
        r0 = r14.clazz;
        r8 = r0.getDeclaredMethods();
        r9 = r8.length;
        r10 = 0;
        r11 = 0;
    L_0x0012:
        if (r11 >= r9) goto L_0x008a;
    L_0x0014:
        r12 = r8[r11];
        r0 = org.aspectj.internal.lang.annotation.ajcITD.class;
        r0 = r12.isAnnotationPresent(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x001e:
        r0 = r12.getName();
        r1 = "ajc$interFieldInit";
        r0 = r0.contains(r1);
        if (r0 != 0) goto L_0x002b;
    L_0x002a:
        goto L_0x0087;
    L_0x002b:
        r0 = org.aspectj.internal.lang.annotation.ajcITD.class;
        r0 = r12.getAnnotation(r0);
        r0 = (org.aspectj.internal.lang.annotation.ajcITD) r0;
        r1 = r12.getName();
        r2 = "FieldInit";
        r3 = "FieldGetDispatch";
        r1 = r1.replace(r2, r3);
        r2 = r14.clazz;	 Catch:{ NoSuchMethodException -> 0x006c }
        r3 = r12.getParameterTypes();	 Catch:{ NoSuchMethodException -> 0x006c }
        r1 = r2.getDeclaredMethod(r1, r3);	 Catch:{ NoSuchMethodException -> 0x006c }
        r13 = new org.aspectj.internal.lang.reflect.InterTypeFieldDeclarationImpl;	 Catch:{ NoSuchMethodException -> 0x006c }
        r2 = r0.targetType();	 Catch:{ NoSuchMethodException -> 0x006c }
        r3 = r0.modifiers();	 Catch:{ NoSuchMethodException -> 0x006c }
        r4 = r0.name();	 Catch:{ NoSuchMethodException -> 0x006c }
        r0 = r1.getReturnType();	 Catch:{ NoSuchMethodException -> 0x006c }
        r5 = org.aspectj.lang.reflect.AjTypeSystem.getAjType(r0);	 Catch:{ NoSuchMethodException -> 0x006c }
        r6 = r1.getGenericReturnType();	 Catch:{ NoSuchMethodException -> 0x006c }
        r0 = r13;	 Catch:{ NoSuchMethodException -> 0x006c }
        r1 = r14;	 Catch:{ NoSuchMethodException -> 0x006c }
        r0.<init>(r1, r2, r3, r4, r5, r6);	 Catch:{ NoSuchMethodException -> 0x006c }
        r7.add(r13);	 Catch:{ NoSuchMethodException -> 0x006c }
        goto L_0x0087;
    L_0x006c:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't find field get dispatch method for ";
        r1.append(r2);
        r2 = r12.getName();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x0087:
        r11 = r11 + 1;
        goto L_0x0012;
    L_0x008a:
        r14.addAnnotationStyleITDFields(r7, r10);
        r0 = r7.size();
        r0 = new org.aspectj.lang.reflect.InterTypeFieldDeclaration[r0];
        r14.declaredITDFields = r0;
        r0 = r14.declaredITDFields;
        r7.toArray(r0);
    L_0x009a:
        r0 = r14.declaredITDFields;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getDeclaredITDFields():org.aspectj.lang.reflect.InterTypeFieldDeclaration[]");
    }

    public org.aspectj.lang.reflect.InterTypeFieldDeclaration getITDField(java.lang.String r6, org.aspectj.lang.reflect.AjType<?> r7) throws java.lang.NoSuchFieldException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.getITDFields();
        r1 = r0.length;
        r2 = 0;
    L_0x0006:
        if (r2 >= r1) goto L_0x0022;
    L_0x0008:
        r3 = r0[r2];
        r4 = r3.getName();
        r4 = r4.equals(r6);
        if (r4 == 0) goto L_0x001f;
    L_0x0014:
        r4 = r3.getTargetType();	 Catch:{ ClassNotFoundException -> 0x001f }
        r4 = r4.equals(r7);	 Catch:{ ClassNotFoundException -> 0x001f }
        if (r4 == 0) goto L_0x001f;
    L_0x001e:
        return r3;
    L_0x001f:
        r2 = r2 + 1;
        goto L_0x0006;
    L_0x0022:
        r7 = new java.lang.NoSuchFieldException;
        r7.<init>(r6);
        goto L_0x0029;
    L_0x0028:
        throw r7;
    L_0x0029:
        goto L_0x0028;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getITDField(java.lang.String, org.aspectj.lang.reflect.AjType):org.aspectj.lang.reflect.InterTypeFieldDeclaration");
    }

    public org.aspectj.lang.reflect.InterTypeFieldDeclaration[] getITDFields() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r15 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r15.itdFields;
        if (r1 != 0) goto L_0x00a8;
    L_0x0009:
        r1 = r15.clazz;
        r1 = r1.getMethods();
        r2 = r1.length;
        r3 = 0;
    L_0x0011:
        if (r3 >= r2) goto L_0x0097;
    L_0x0013:
        r4 = r1[r3];
        r5 = org.aspectj.internal.lang.annotation.ajcITD.class;
        r5 = r4.isAnnotationPresent(r5);
        if (r5 == 0) goto L_0x0093;
    L_0x001d:
        r5 = org.aspectj.internal.lang.annotation.ajcITD.class;
        r5 = r4.getAnnotation(r5);
        r5 = (org.aspectj.internal.lang.annotation.ajcITD) r5;
        r6 = r4.getName();
        r7 = "ajc$interFieldInit";
        r6 = r6.contains(r7);
        if (r6 != 0) goto L_0x0032;
    L_0x0031:
        goto L_0x0093;
    L_0x0032:
        r6 = r5.modifiers();
        r6 = java.lang.reflect.Modifier.isPublic(r6);
        if (r6 != 0) goto L_0x003d;
    L_0x003c:
        goto L_0x0093;
    L_0x003d:
        r6 = r4.getName();
        r7 = "FieldInit";
        r8 = "FieldGetDispatch";
        r6 = r6.replace(r7, r8);
        r7 = r4.getDeclaringClass();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r8 = r4.getParameterTypes();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r6 = r7.getDeclaredMethod(r6, r8);	 Catch:{ NoSuchMethodException -> 0x0078 }
        r14 = new org.aspectj.internal.lang.reflect.InterTypeFieldDeclarationImpl;	 Catch:{ NoSuchMethodException -> 0x0078 }
        r9 = r5.targetType();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r10 = r5.modifiers();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r11 = r5.name();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r5 = r6.getReturnType();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r12 = org.aspectj.lang.reflect.AjTypeSystem.getAjType(r5);	 Catch:{ NoSuchMethodException -> 0x0078 }
        r13 = r6.getGenericReturnType();	 Catch:{ NoSuchMethodException -> 0x0078 }
        r7 = r14;	 Catch:{ NoSuchMethodException -> 0x0078 }
        r8 = r15;	 Catch:{ NoSuchMethodException -> 0x0078 }
        r7.<init>(r8, r9, r10, r11, r12, r13);	 Catch:{ NoSuchMethodException -> 0x0078 }
        r0.add(r14);	 Catch:{ NoSuchMethodException -> 0x0078 }
        goto L_0x0093;
    L_0x0078:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't find field get dispatch method for ";
        r1.append(r2);
        r2 = r4.getName();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x0093:
        r3 = r3 + 1;
        goto L_0x0011;
    L_0x0097:
        r1 = 1;
        r15.addAnnotationStyleITDFields(r0, r1);
        r1 = r0.size();
        r1 = new org.aspectj.lang.reflect.InterTypeFieldDeclaration[r1];
        r15.itdFields = r1;
        r1 = r15.itdFields;
        r0.toArray(r1);
    L_0x00a8:
        r0 = r15.itdFields;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getITDFields():org.aspectj.lang.reflect.InterTypeFieldDeclaration[]");
    }

    public org.aspectj.lang.reflect.DeclareErrorOrWarning[] getDeclareErrorOrWarnings() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r9.clazz;
        r1 = r1.getDeclaredFields();
        r2 = r1.length;
        r3 = 0;
        r4 = 0;
    L_0x000e:
        if (r4 >= r2) goto L_0x0084;
    L_0x0010:
        r5 = r1[r4];
        r6 = org.aspectj.lang.annotation.DeclareWarning.class;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r5.isAnnotationPresent(r6);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r7 = 0;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r6 == 0) goto L_0x004a;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x001b:
        r6 = org.aspectj.lang.annotation.DeclareWarning.class;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r5.getAnnotation(r6);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = (org.aspectj.lang.annotation.DeclareWarning) r6;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = r5.getModifiers();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = java.lang.reflect.Modifier.isPublic(r8);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r8 == 0) goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x002d:
        r8 = r5.getModifiers();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = java.lang.reflect.Modifier.isStatic(r8);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r8 == 0) goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x0037:
        r5 = r5.get(r7);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r5 = (java.lang.String) r5;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r7 = new org.aspectj.internal.lang.reflect.DeclareErrorOrWarningImpl;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r6.value();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r7.<init>(r6, r5, r3, r9);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r0.add(r7);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x004a:
        r6 = org.aspectj.lang.annotation.DeclareError.class;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r5.isAnnotationPresent(r6);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r6 == 0) goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x0052:
        r6 = org.aspectj.lang.annotation.DeclareError.class;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r5.getAnnotation(r6);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = (org.aspectj.lang.annotation.DeclareError) r6;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = r5.getModifiers();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = java.lang.reflect.Modifier.isPublic(r8);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r8 == 0) goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x0064:
        r8 = r5.getModifiers();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = java.lang.reflect.Modifier.isStatic(r8);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        if (r8 == 0) goto L_0x0081;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x006e:
        r5 = r5.get(r7);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r5 = (java.lang.String) r5;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r7 = new org.aspectj.internal.lang.reflect.DeclareErrorOrWarningImpl;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r6 = r6.value();	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r8 = 1;	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r7.<init>(r6, r5, r8, r9);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
        r0.add(r7);	 Catch:{ IllegalArgumentException -> 0x0081, IllegalArgumentException -> 0x0081 }
    L_0x0081:
        r4 = r4 + 1;
        goto L_0x000e;
    L_0x0084:
        r1 = r9.clazz;
        r1 = r1.getDeclaredMethods();
        r2 = r1.length;
    L_0x008b:
        if (r3 >= r2) goto L_0x00b6;
    L_0x008d:
        r4 = r1[r3];
        r5 = org.aspectj.internal.lang.annotation.ajcDeclareEoW.class;
        r5 = r4.isAnnotationPresent(r5);
        if (r5 == 0) goto L_0x00b3;
    L_0x0097:
        r5 = org.aspectj.internal.lang.annotation.ajcDeclareEoW.class;
        r4 = r4.getAnnotation(r5);
        r4 = (org.aspectj.internal.lang.annotation.ajcDeclareEoW) r4;
        r5 = new org.aspectj.internal.lang.reflect.DeclareErrorOrWarningImpl;
        r6 = r4.pointcut();
        r7 = r4.message();
        r4 = r4.isError();
        r5.<init>(r6, r7, r4, r9);
        r0.add(r5);
    L_0x00b3:
        r3 = r3 + 1;
        goto L_0x008b;
    L_0x00b6:
        r1 = r0.size();
        r1 = new org.aspectj.lang.reflect.DeclareErrorOrWarning[r1];
        r0.toArray(r1);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.internal.lang.reflect.AjTypeImpl.getDeclareErrorOrWarnings():org.aspectj.lang.reflect.DeclareErrorOrWarning[]");
    }

    public org.aspectj.lang.reflect.DeclareParents[] getDeclareParents() {
        List arrayList = new ArrayList();
        for (Method method : this.clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(ajcDeclareParents.class)) {
                ajcDeclareParents ajcdeclareparents = (ajcDeclareParents) method.getAnnotation(ajcDeclareParents.class);
                arrayList.add(new DeclareParentsImpl(ajcdeclareparents.targetTypePattern(), ajcdeclareparents.parentTypes(), ajcdeclareparents.isExtends(), this));
            }
        }
        addAnnotationStyleDeclareParents(arrayList);
        if (getSupertype().isAspect()) {
            arrayList.addAll(Arrays.asList(getSupertype().getDeclareParents()));
        }
        org.aspectj.lang.reflect.DeclareParents[] declareParentsArr = new org.aspectj.lang.reflect.DeclareParents[arrayList.size()];
        arrayList.toArray(declareParentsArr);
        return declareParentsArr;
    }

    private void addAnnotationStyleDeclareParents(List<org.aspectj.lang.reflect.DeclareParents> list) {
        for (Field field : this.clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(DeclareParents.class)) {
                if (field.getType().isInterface()) {
                    list.add(new DeclareParentsImpl(((DeclareParents) field.getAnnotation(DeclareParents.class)).value(), field.getType().getName(), false, this));
                }
            }
        }
    }

    public DeclareSoft[] getDeclareSofts() {
        List arrayList = new ArrayList();
        for (Method method : this.clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(ajcDeclareSoft.class)) {
                ajcDeclareSoft ajcdeclaresoft = (ajcDeclareSoft) method.getAnnotation(ajcDeclareSoft.class);
                arrayList.add(new DeclareSoftImpl(this, ajcdeclaresoft.pointcut(), ajcdeclaresoft.exceptionType()));
            }
        }
        if (getSupertype().isAspect()) {
            arrayList.addAll(Arrays.asList(getSupertype().getDeclareSofts()));
        }
        DeclareSoft[] declareSoftArr = new DeclareSoft[arrayList.size()];
        arrayList.toArray(declareSoftArr);
        return declareSoftArr;
    }

    public DeclareAnnotation[] getDeclareAnnotations() {
        List arrayList = new ArrayList();
        for (Method method : this.clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(ajcDeclareAnnotation.class)) {
                Annotation annotation;
                ajcDeclareAnnotation ajcdeclareannotation = (ajcDeclareAnnotation) method.getAnnotation(ajcDeclareAnnotation.class);
                for (Annotation annotation2 : method.getAnnotations()) {
                    if (annotation2.annotationType() != ajcDeclareAnnotation.class) {
                        annotation = annotation2;
                        break;
                    }
                }
                annotation = null;
                arrayList.add(new DeclareAnnotationImpl(this, ajcdeclareannotation.kind(), ajcdeclareannotation.pattern(), annotation, ajcdeclareannotation.annotation()));
            }
        }
        if (getSupertype().isAspect()) {
            arrayList.addAll(Arrays.asList(getSupertype().getDeclareAnnotations()));
        }
        DeclareAnnotation[] declareAnnotationArr = new DeclareAnnotation[arrayList.size()];
        arrayList.toArray(declareAnnotationArr);
        return declareAnnotationArr;
    }

    public DeclarePrecedence[] getDeclarePrecedence() {
        List arrayList = new ArrayList();
        if (this.clazz.isAnnotationPresent(org.aspectj.lang.annotation.DeclarePrecedence.class)) {
            arrayList.add(new DeclarePrecedenceImpl(((org.aspectj.lang.annotation.DeclarePrecedence) this.clazz.getAnnotation(org.aspectj.lang.annotation.DeclarePrecedence.class)).value(), this));
        }
        for (Method method : this.clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(ajcDeclarePrecedence.class)) {
                arrayList.add(new DeclarePrecedenceImpl(((ajcDeclarePrecedence) method.getAnnotation(ajcDeclarePrecedence.class)).value(), this));
            }
        }
        if (getSupertype().isAspect()) {
            arrayList.addAll(Arrays.asList(getSupertype().getDeclarePrecedence()));
        }
        DeclarePrecedence[] declarePrecedenceArr = new DeclarePrecedence[arrayList.size()];
        arrayList.toArray(declarePrecedenceArr);
        return declarePrecedenceArr;
    }

    public T[] getEnumConstants() {
        return this.clazz.getEnumConstants();
    }

    public TypeVariable<Class<T>>[] getTypeParameters() {
        return this.clazz.getTypeParameters();
    }

    public boolean isEnum() {
        return this.clazz.isEnum();
    }

    public boolean isInstance(Object obj) {
        return this.clazz.isInstance(obj);
    }

    public boolean isInterface() {
        return this.clazz.isInterface();
    }

    public boolean isLocalClass() {
        return this.clazz.isLocalClass() && !isAspect();
    }

    public boolean isMemberClass() {
        return this.clazz.isMemberClass() && !isAspect();
    }

    public boolean isArray() {
        return this.clazz.isArray();
    }

    public boolean isPrimitive() {
        return this.clazz.isPrimitive();
    }

    public boolean isAspect() {
        return this.clazz.getAnnotation(Aspect.class) != null;
    }

    public boolean isMemberAspect() {
        return this.clazz.isMemberClass() && isAspect();
    }

    public boolean isPrivileged() {
        return isAspect() && this.clazz.isAnnotationPresent(ajcPrivileged.class);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AjTypeImpl) {
            return ((AjTypeImpl) obj).clazz.equals(this.clazz);
        }
        return null;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    private AjType<?>[] toAjTypeArray(Class<?>[] clsArr) {
        AjType<?>[] ajTypeArr = new AjType[clsArr.length];
        for (int i = 0; i < ajTypeArr.length; i++) {
            ajTypeArr[i] = AjTypeSystem.getAjType(clsArr[i]);
        }
        return ajTypeArr;
    }

    private Class<?>[] toClassArray(AjType<?>[] ajTypeArr) {
        Class<?>[] clsArr = new Class[ajTypeArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            clsArr[i] = ajTypeArr[i].getJavaClass();
        }
        return clsArr;
    }

    public String toString() {
        return getName();
    }
}
