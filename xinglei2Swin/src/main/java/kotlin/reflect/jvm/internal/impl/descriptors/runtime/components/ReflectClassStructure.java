package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import com.alipay.sdk.packet.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MemberVisitor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

final class ReflectClassStructure {
    public static final ReflectClassStructure INSTANCE = new ReflectClassStructure();

    private ReflectClassStructure() {
    }

    public final void loadClassAnnotations(@NotNull Class<?> cls, @NotNull AnnotationVisitor annotationVisitor) {
        Intrinsics.checkNotNullParameter(cls, "klass");
        Intrinsics.checkNotNullParameter(annotationVisitor, "visitor");
        for (Annotation annotation : cls.getDeclaredAnnotations()) {
            Intrinsics.checkNotNullExpressionValue(annotation, "annotation");
            processAnnotation(annotationVisitor, annotation);
        }
        annotationVisitor.visitEnd();
    }

    public final void visitMembers(@NotNull Class<?> cls, @NotNull MemberVisitor memberVisitor) {
        Intrinsics.checkNotNullParameter(cls, "klass");
        Intrinsics.checkNotNullParameter(memberVisitor, "memberVisitor");
        loadMethodAnnotations(cls, memberVisitor);
        loadConstructorAnnotations(cls, memberVisitor);
        loadFieldAnnotations(cls, memberVisitor);
    }

    private final void loadMethodAnnotations(Class<?> cls, MemberVisitor memberVisitor) {
        ReflectClassStructure reflectClassStructure;
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (i < length) {
            Method[] methodArr;
            Method method = declaredMethods[i];
            Intrinsics.checkNotNullExpressionValue(method, e.q);
            Name identifier = Name.identifier(method.getName());
            Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(method.name)");
            AnnotationVisitor visitMethod = memberVisitor.visitMethod(identifier, SignatureSerializer.INSTANCE.methodDesc(method));
            if (visitMethod != null) {
                String str;
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                int length2 = declaredAnnotations.length;
                int i2 = 0;
                while (true) {
                    str = "annotation";
                    if (i2 >= length2) {
                        break;
                    }
                    Annotation annotation = declaredAnnotations[i2];
                    Intrinsics.checkNotNullExpressionValue(annotation, str);
                    processAnnotation(visitMethod, annotation);
                    i2++;
                }
                reflectClassStructure = this;
                Object parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "method.parameterAnnotations");
                int length3 = parameterAnnotations.length;
                for (length2 = 0; length2 < length3; length2++) {
                    Annotation[] annotationArr = parameterAnnotations[length2];
                    int length4 = annotationArr.length;
                    int i3 = 0;
                    while (i3 < length4) {
                        Annotation annotation2 = annotationArr[i3];
                        Class javaClass = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation2));
                        ClassId classId = ReflectClassUtilKt.getClassId(javaClass);
                        methodArr = declaredMethods;
                        Intrinsics.checkNotNullExpressionValue(annotation2, str);
                        AnnotationArgumentVisitor visitParameterAnnotation = visitMethod.visitParameterAnnotation(length2, classId, new ReflectAnnotationSource(annotation2));
                        if (visitParameterAnnotation != null) {
                            INSTANCE.processAnnotationArguments(visitParameterAnnotation, annotation2, javaClass);
                        }
                        i3++;
                        declaredMethods = methodArr;
                    }
                    methodArr = declaredMethods;
                }
                methodArr = declaredMethods;
                visitMethod.visitEnd();
            } else {
                reflectClassStructure = this;
                methodArr = declaredMethods;
            }
            i++;
            declaredMethods = methodArr;
        }
        reflectClassStructure = this;
    }

    private final void loadConstructorAnnotations(Class<?> cls, MemberVisitor memberVisitor) {
        ReflectClassStructure reflectClassStructure;
        Constructor[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i = 0;
        while (i < length) {
            Constructor[] constructorArr;
            int i2;
            Constructor constructor = declaredConstructors[i];
            Name special = Name.special("<init>");
            Intrinsics.checkNotNullExpressionValue(special, "Name.special(\"<init>\")");
            SignatureSerializer signatureSerializer = SignatureSerializer.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(constructor, "constructor");
            AnnotationVisitor visitMethod = memberVisitor.visitMethod(special, signatureSerializer.constructorDesc(constructor));
            if (visitMethod != null) {
                String str;
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                int length2 = declaredAnnotations.length;
                int i3 = 0;
                while (true) {
                    str = "annotation";
                    if (i3 >= length2) {
                        break;
                    }
                    Annotation annotation = declaredAnnotations[i3];
                    Intrinsics.checkNotNullExpressionValue(annotation, str);
                    processAnnotation(visitMethod, annotation);
                    i3++;
                }
                reflectClassStructure = this;
                Object parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "parameterAnnotations");
                if (((parameterAnnotations.length == 0 ? 1 : 0) ^ 1) != 0) {
                    int length3 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    length2 = parameterAnnotations.length;
                    for (i3 = 0; i3 < length2; i3++) {
                        int i4;
                        Annotation[] annotationArr = parameterAnnotations[i3];
                        int length4 = annotationArr.length;
                        int i5 = 0;
                        while (i5 < length4) {
                            Annotation annotation2 = annotationArr[i5];
                            Class javaClass = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation2));
                            constructorArr = declaredConstructors;
                            int i6 = i3 + length3;
                            i2 = length;
                            ClassId classId = ReflectClassUtilKt.getClassId(javaClass);
                            i4 = length3;
                            Intrinsics.checkNotNullExpressionValue(annotation2, str);
                            AnnotationArgumentVisitor visitParameterAnnotation = visitMethod.visitParameterAnnotation(i6, classId, new ReflectAnnotationSource(annotation2));
                            if (visitParameterAnnotation != null) {
                                INSTANCE.processAnnotationArguments(visitParameterAnnotation, annotation2, javaClass);
                            }
                            i5++;
                            declaredConstructors = constructorArr;
                            length = i2;
                            length3 = i4;
                        }
                        constructorArr = declaredConstructors;
                        i2 = length;
                        i4 = length3;
                    }
                }
                constructorArr = declaredConstructors;
                i2 = length;
                visitMethod.visitEnd();
            } else {
                reflectClassStructure = this;
                constructorArr = declaredConstructors;
                i2 = length;
            }
            i++;
            declaredConstructors = constructorArr;
            length = i2;
        }
        reflectClassStructure = this;
    }

    private final void loadFieldAnnotations(Class<?> cls, MemberVisitor memberVisitor) {
        for (Field field : cls.getDeclaredFields()) {
            Intrinsics.checkNotNullExpressionValue(field, "field");
            Name identifier = Name.identifier(field.getName());
            Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(field.name)");
            AnnotationVisitor visitField = memberVisitor.visitField(identifier, SignatureSerializer.INSTANCE.fieldDesc(field), null);
            if (visitField != null) {
                for (Annotation annotation : field.getDeclaredAnnotations()) {
                    Intrinsics.checkNotNullExpressionValue(annotation, "annotation");
                    processAnnotation(visitField, annotation);
                }
                visitField.visitEnd();
            }
        }
    }

    private final void processAnnotation(AnnotationVisitor annotationVisitor, Annotation annotation) {
        Class javaClass = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation));
        annotationVisitor = annotationVisitor.visitAnnotation(ReflectClassUtilKt.getClassId(javaClass), new ReflectAnnotationSource(annotation));
        if (annotationVisitor != null) {
            INSTANCE.processAnnotationArguments(annotationVisitor, annotation, javaClass);
        }
    }

    private final void processAnnotationArguments(kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor r7, java.lang.annotation.Annotation r8, java.lang.Class<?> r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r9 = r9.getDeclaredMethods();
        r0 = r9.length;
        r1 = 0;
        r2 = 0;
    L_0x0007:
        if (r2 >= r0) goto L_0x002c;
    L_0x0009:
        r3 = r9[r2];
        r4 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0029 }
        r4 = r3.invoke(r8, r4);	 Catch:{ IllegalAccessException -> 0x0029 }
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);	 Catch:{ IllegalAccessException -> 0x0029 }
        r5 = "method";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5);
        r3 = r3.getName();
        r3 = kotlin.reflect.jvm.internal.impl.name.Name.identifier(r3);
        r5 = "Name.identifier(method.name)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5);
        r6.processAnnotationArgumentValue(r7, r3, r4);
    L_0x0029:
        r2 = r2 + 1;
        goto L_0x0007;
    L_0x002c:
        r7.visitEnd();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectClassStructure.processAnnotationArguments(kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass$AnnotationArgumentVisitor, java.lang.annotation.Annotation, java.lang.Class):void");
    }

    private final ClassLiteralValue classLiteralValue(Class<?> cls) {
        Object componentType;
        int i = 0;
        while (componentType.isArray()) {
            i++;
            componentType = componentType.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "currentClass.componentType");
        }
        ClassId mapJavaToKotlin;
        if (!componentType.isPrimitive()) {
            cls = ReflectClassUtilKt.getClassId(componentType);
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
            FqName asSingleFqName = cls.asSingleFqName();
            Intrinsics.checkNotNullExpressionValue(asSingleFqName, "javaClassId.asSingleFqName()");
            mapJavaToKotlin = javaToKotlinClassMap.mapJavaToKotlin(asSingleFqName);
            if (mapJavaToKotlin != null) {
                cls = mapJavaToKotlin;
            }
            return new ClassLiteralValue(cls, i);
        } else if (Intrinsics.areEqual(componentType, Void.TYPE)) {
            mapJavaToKotlin = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.unit.toSafe());
            Intrinsics.checkNotNullExpressionValue(mapJavaToKotlin, "ClassId.topLevel(KotlinB…s.FQ_NAMES.unit.toSafe())");
            return new ClassLiteralValue(mapJavaToKotlin, i);
        } else {
            cls = JvmPrimitiveType.get(componentType.getName());
            Intrinsics.checkNotNullExpressionValue(cls, "JvmPrimitiveType.get(currentClass.name)");
            cls = cls.getPrimitiveType();
            Intrinsics.checkNotNullExpressionValue(cls, "JvmPrimitiveType.get(cur…Class.name).primitiveType");
            if (i > 0) {
                cls = ClassId.topLevel(cls.getArrayTypeFqName());
                Intrinsics.checkNotNullExpressionValue(cls, "ClassId.topLevel(primitiveType.arrayTypeFqName)");
                return new ClassLiteralValue(cls, i - 1);
            }
            cls = ClassId.topLevel(cls.getTypeFqName());
            Intrinsics.checkNotNullExpressionValue(cls, "ClassId.topLevel(primitiveType.typeFqName)");
            return new ClassLiteralValue(cls, i);
        }
    }

    private final void processAnnotationArgumentValue(AnnotationArgumentVisitor annotationArgumentVisitor, Name name, Object obj) {
        Class cls = obj.getClass();
        String str = "null cannot be cast to non-null type java.lang.Class<*>";
        if (Intrinsics.areEqual((Object) cls, (Object) Class.class)) {
            if (obj != null) {
                annotationArgumentVisitor.visitClassLiteral(name, classLiteralValue((Class) obj));
            } else {
                throw new NullPointerException(str);
            }
        } else if (ReflectKotlinClassKt.TYPES_ELIGIBLE_FOR_SIMPLE_VISIT.contains(cls)) {
            annotationArgumentVisitor.visit(name, obj);
        } else {
            String str2 = "null cannot be cast to non-null type kotlin.Enum<*>";
            if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(cls)) {
                if (!cls.isEnum()) {
                    cls = cls.getEnclosingClass();
                    Intrinsics.checkNotNullExpressionValue(cls, "clazz.enclosingClass");
                }
                ClassId classId = ReflectClassUtilKt.getClassId(cls);
                if (obj != null) {
                    obj = Name.identifier(((Enum) obj).name());
                    Intrinsics.checkNotNullExpressionValue(obj, "Name.identifier((value as Enum<*>).name)");
                    annotationArgumentVisitor.visitEnum(name, classId, obj);
                } else {
                    throw new NullPointerException(str2);
                }
            } else if (Annotation.class.isAssignableFrom(cls)) {
                Object[] interfaces = cls.getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "clazz.interfaces");
                cls = (Class) ArraysKt___ArraysKt.single(interfaces);
                annotationArgumentVisitor = annotationArgumentVisitor.visitAnnotation(name, ReflectClassUtilKt.getClassId(cls));
                if (annotationArgumentVisitor == null) {
                    return;
                }
                if (obj != null) {
                    Annotation annotation = (Annotation) obj;
                    Intrinsics.checkNotNullExpressionValue(cls, "annotationClass");
                    processAnnotationArguments(annotationArgumentVisitor, annotation, cls);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Annotation");
                }
            } else if (cls.isArray()) {
                annotationArgumentVisitor = annotationArgumentVisitor.visitArray(name);
                if (annotationArgumentVisitor != null) {
                    Object componentType = cls.getComponentType();
                    String str3 = "null cannot be cast to non-null type kotlin.Array<*>";
                    int i = 0;
                    Object[] objArr;
                    if (componentType.isEnum()) {
                        name = ReflectClassUtilKt.getClassId(componentType);
                        if (obj != null) {
                            objArr = (Object[]) obj;
                            int length = objArr.length;
                            while (i < length) {
                                Object obj2 = objArr[i];
                                if (obj2 != null) {
                                    Name identifier = Name.identifier(((Enum) obj2).name());
                                    Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier((element as Enum<*>).name)");
                                    annotationArgumentVisitor.visitEnum(name, identifier);
                                    i++;
                                } else {
                                    throw new NullPointerException(str2);
                                }
                            }
                        }
                        throw new NullPointerException(str3);
                    } else if (Intrinsics.areEqual(componentType, (Object) Class.class) != null) {
                        if (obj != null) {
                            objArr = (Object[]) obj;
                            name = objArr.length;
                            while (i < name) {
                                Object obj3 = objArr[i];
                                if (obj3 != null) {
                                    annotationArgumentVisitor.visitClassLiteral(classLiteralValue((Class) obj3));
                                    i++;
                                } else {
                                    throw new NullPointerException(str);
                                }
                            }
                        }
                        throw new NullPointerException(str3);
                    } else if (obj != null) {
                        objArr = (Object[]) obj;
                        name = objArr.length;
                        while (i < name) {
                            annotationArgumentVisitor.visit(objArr[i]);
                            i++;
                        }
                    } else {
                        throw new NullPointerException(str3);
                    }
                    annotationArgumentVisitor.visitEnd();
                }
            } else {
                name = new StringBuilder();
                name.append("Unsupported annotation argument value (");
                name.append(cls);
                name.append("): ");
                name.append(obj);
                throw new UnsupportedOperationException(name.toString());
            }
        }
    }
}
