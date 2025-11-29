package kotlin.reflect.jvm;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KMutableProperty.Setter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty.Getter;
import kotlin.reflect.jvm.internal.UtilKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\",\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"value", "", "isAccessible", "Lkotlin/reflect/KCallable;", "(Lkotlin/reflect/KCallable;)Z", "setAccessible", "(Lkotlin/reflect/KCallable;Z)V", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "KCallablesJvm")
public final class KCallablesJvm {
    public static final boolean isAccessible(@NotNull KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$isAccessible");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field javaField = ReflectJvmMapping.getJavaField(kProperty);
            if (!(javaField != null ? javaField.isAccessible() : true)) {
                return false;
            }
            Method javaGetter = ReflectJvmMapping.getJavaGetter(kProperty);
            if (!(javaGetter != null ? javaGetter.isAccessible() : true)) {
                return false;
            }
            kCallable = ReflectJvmMapping.getJavaSetter((KMutableProperty) kCallable);
            if ((kCallable != null ? kCallable.isAccessible() : true) == null) {
                return false;
            }
        } else if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            r0 = ReflectJvmMapping.getJavaField(kProperty2);
            if (!(r0 != null ? r0.isAccessible() : true)) {
                return false;
            }
            kCallable = ReflectJvmMapping.getJavaGetter(kProperty2);
            if ((kCallable != null ? kCallable.isAccessible() : true) == null) {
                return false;
            }
        } else if (kCallable instanceof Getter) {
            r0 = ReflectJvmMapping.getJavaField(((Getter) kCallable).getProperty());
            if (!(r0 != null ? r0.isAccessible() : true)) {
                return false;
            }
            kCallable = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if ((kCallable != null ? kCallable.isAccessible() : true) == null) {
                return false;
            }
        } else if (kCallable instanceof Setter) {
            r0 = ReflectJvmMapping.getJavaField(((Setter) kCallable).getProperty());
            if (!(r0 != null ? r0.isAccessible() : true)) {
                return false;
            }
            kCallable = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if ((kCallable != null ? kCallable.isAccessible() : true) == null) {
                return false;
            }
        } else if (kCallable instanceof KFunction) {
            KFunction kFunction = (KFunction) kCallable;
            Method javaMethod = ReflectJvmMapping.getJavaMethod(kFunction);
            if (!(javaMethod != null ? javaMethod.isAccessible() : true)) {
                return false;
            }
            AccessibleObject accessibleObject;
            kCallable = UtilKt.asKCallableImpl(kCallable);
            if (kCallable != null) {
                kCallable = kCallable.getDefaultCaller();
                if (kCallable != null) {
                    kCallable = kCallable.getMember();
                    if (!(kCallable instanceof AccessibleObject)) {
                        kCallable = null;
                    }
                    accessibleObject = (AccessibleObject) kCallable;
                    if ((accessibleObject == null ? accessibleObject.isAccessible() : true) != null) {
                        return false;
                    }
                    kCallable = ReflectJvmMapping.getJavaConstructor(kFunction);
                    if ((kCallable == null ? kCallable.isAccessible() : true) != null) {
                        return false;
                    }
                }
            }
            kCallable = null;
            if (kCallable instanceof AccessibleObject) {
                kCallable = null;
            }
            accessibleObject = (AccessibleObject) kCallable;
            if (accessibleObject == null) {
            }
            if ((accessibleObject == null ? accessibleObject.isAccessible() : true) != null) {
                return false;
            }
            kCallable = ReflectJvmMapping.getJavaConstructor(kFunction);
            if (kCallable == null) {
            }
            if ((kCallable == null ? kCallable.isAccessible() : true) != null) {
                return false;
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown callable: ");
            stringBuilder.append(kCallable);
            stringBuilder.append(" (");
            stringBuilder.append(kCallable.getClass());
            stringBuilder.append(')');
            throw new UnsupportedOperationException(stringBuilder.toString());
        }
        return true;
    }

    public static final void setAccessible(@NotNull KCallable<?> kCallable, boolean z) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$isAccessible");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field javaField = ReflectJvmMapping.getJavaField(kProperty);
            if (javaField != null) {
                javaField.setAccessible(z);
            }
            Method javaGetter = ReflectJvmMapping.getJavaGetter(kProperty);
            if (javaGetter != null) {
                javaGetter.setAccessible(z);
            }
            kCallable = ReflectJvmMapping.getJavaSetter((KMutableProperty) kCallable);
            if (kCallable != null) {
                kCallable.setAccessible(z);
            }
        } else if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            r0 = ReflectJvmMapping.getJavaField(kProperty2);
            if (r0 != null) {
                r0.setAccessible(z);
            }
            kCallable = ReflectJvmMapping.getJavaGetter(kProperty2);
            if (kCallable != null) {
                kCallable.setAccessible(z);
            }
        } else if (kCallable instanceof Getter) {
            r0 = ReflectJvmMapping.getJavaField(((Getter) kCallable).getProperty());
            if (r0 != null) {
                r0.setAccessible(z);
            }
            kCallable = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (kCallable != null) {
                kCallable.setAccessible(z);
            }
        } else if (kCallable instanceof Setter) {
            r0 = ReflectJvmMapping.getJavaField(((Setter) kCallable).getProperty());
            if (r0 != null) {
                r0.setAccessible(z);
            }
            kCallable = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (kCallable != null) {
                kCallable.setAccessible(z);
            }
        } else if (kCallable instanceof KFunction) {
            AccessibleObject accessibleObject;
            KFunction kFunction = (KFunction) kCallable;
            Method javaMethod = ReflectJvmMapping.getJavaMethod(kFunction);
            if (javaMethod != null) {
                javaMethod.setAccessible(z);
            }
            kCallable = UtilKt.asKCallableImpl(kCallable);
            if (kCallable != null) {
                kCallable = kCallable.getDefaultCaller();
                if (kCallable != null) {
                    kCallable = kCallable.getMember();
                    if (!(kCallable instanceof AccessibleObject)) {
                        kCallable = null;
                    }
                    accessibleObject = (AccessibleObject) kCallable;
                    if (accessibleObject != null) {
                        accessibleObject.setAccessible(true);
                    }
                    kCallable = ReflectJvmMapping.getJavaConstructor(kFunction);
                    if (kCallable != null) {
                        kCallable.setAccessible(z);
                    }
                }
            }
            kCallable = null;
            if (kCallable instanceof AccessibleObject) {
                kCallable = null;
            }
            accessibleObject = (AccessibleObject) kCallable;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(true);
            }
            kCallable = ReflectJvmMapping.getJavaConstructor(kFunction);
            if (kCallable != null) {
                kCallable.setAccessible(z);
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown callable: ");
            stringBuilder.append(kCallable);
            stringBuilder.append(" (");
            stringBuilder.append(kCallable.getClass());
            stringBuilder.append(')');
            throw new UnsupportedOperationException(stringBuilder.toString());
        }
    }
}
