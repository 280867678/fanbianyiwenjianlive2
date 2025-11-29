package kotlin.jvm;

import android.support.p014f.C0460a;
import java.lang.annotation.Annotation;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AbstractC19596r;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19570al;
import kotlin.reflect.AbstractC19658c;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u001f\u0010\u0018\u001a\u00020\u0019\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\r*\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0002\u0010\u001b\"'\u0010\u0000\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"-\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00018G¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"&\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\r*\u0002H\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u000e\";\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0007\"\b\b\u0000\u0010\u0002*\u00020\r*\b\u0012\u0004\u0012\u0002H\u00020\u00018Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"+\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\r*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b\"-\u0010\u0013\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0007\"\b\b\u0000\u0010\u0002*\u00020\r*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000b\"+\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\r*\b\u0012\u0004\u0012\u0002H\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m10020e = {"annotationClass", "Lkotlin/reflect/KClass;", C0460a.f1912er, "", "getAnnotationClass", "(Ljava/lang/annotation/Annotation;)Lkotlin/reflect/KClass;", "java", "Ljava/lang/Class;", "java$annotations", "(Lkotlin/reflect/KClass;)V", "getJavaClass", "(Lkotlin/reflect/KClass;)Ljava/lang/Class;", "javaClass", "", "(Ljava/lang/Object;)Ljava/lang/Class;", "javaClass$annotations", "getRuntimeClassOfKClassInstance", "javaObjectType", "getJavaObjectType", "javaPrimitiveType", "getJavaPrimitiveType", "kotlin", "getKotlinClass", "(Ljava/lang/Class;)Lkotlin/reflect/KClass;", "isArrayOf", "", "", "([Ljava/lang/Object;)Z", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "JvmClassMappingKt")
/* renamed from: kotlin.jvm.a */
/* loaded from: classes3.dex */
public final class C19516a {
    /* renamed from: a */
    public static /* synthetic */ void m10793a(AbstractC19658c cVar) {
    }

    @AbstractC19199c(m14071a = "Use 'java' property to get Java class corresponding to this Kotlin class or cast this instance to Any if you really want to get the runtime Java class of this implementation of KClass.", m14070b = @AbstractC19146af(m14500a = "(this as Any).javaClass", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    /* renamed from: e */
    public static /* synthetic */ void m10788e(AbstractC19658c cVar) {
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "getJavaClass")
    /* renamed from: b */
    public static final <T> Class<T> m10791b(@AbstractC21186d AbstractC19658c<T> java) {
        C19563ae.m10736f(java, "$this$java");
        Class<T> cls = (Class<T>) ((AbstractC19596r) java).mo10586a();
        if (cls != null) {
            return cls;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
    }

    @AbstractC21187e
    /* renamed from: c */
    public static final <T> Class<T> m10790c(@AbstractC21186d AbstractC19658c<T> javaPrimitiveType) {
        C19563ae.m10736f(javaPrimitiveType, "$this$javaPrimitiveType");
        Class<T> cls = (Class<T>) ((AbstractC19596r) javaPrimitiveType).mo10586a();
        if (!cls.isPrimitive()) {
            String name = cls.getName();
            if (name != null) {
                switch (name.hashCode()) {
                    case -2056817302:
                        if (name.equals("java.lang.Integer")) {
                            return Integer.TYPE;
                        }
                        break;
                    case -527879800:
                        if (name.equals("java.lang.Float")) {
                            return Float.TYPE;
                        }
                        break;
                    case -515992664:
                        if (name.equals("java.lang.Short")) {
                            return Short.TYPE;
                        }
                        break;
                    case 155276373:
                        if (name.equals("java.lang.Character")) {
                            return Character.TYPE;
                        }
                        break;
                    case 344809556:
                        if (name.equals("java.lang.Boolean")) {
                            return Boolean.TYPE;
                        }
                        break;
                    case 398507100:
                        if (name.equals("java.lang.Byte")) {
                            return Byte.TYPE;
                        }
                        break;
                    case 398795216:
                        if (name.equals("java.lang.Long")) {
                            return Long.TYPE;
                        }
                        break;
                    case 399092968:
                        if (name.equals("java.lang.Void")) {
                            return Void.TYPE;
                        }
                        break;
                    case 761287205:
                        if (name.equals("java.lang.Double")) {
                            return Double.TYPE;
                        }
                        break;
                }
            }
            return null;
        } else if (cls != null) {
            return cls;
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
        }
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <T> Class<T> m10789d(@AbstractC21186d AbstractC19658c<T> javaObjectType) {
        C19563ae.m10736f(javaObjectType, "$this$javaObjectType");
        Class<T> cls = (Class<T>) ((AbstractC19596r) javaObjectType).mo10586a();
        if (cls.isPrimitive()) {
            String name = cls.getName();
            if (name != null) {
                switch (name.hashCode()) {
                    case -1325958191:
                        if (name.equals("double")) {
                            cls = (Class<T>) Double.class;
                            break;
                        }
                        break;
                    case 104431:
                        if (name.equals("int")) {
                            cls = (Class<T>) Integer.class;
                            break;
                        }
                        break;
                    case 3039496:
                        if (name.equals("byte")) {
                            cls = (Class<T>) Byte.class;
                            break;
                        }
                        break;
                    case 3052374:
                        if (name.equals("char")) {
                            cls = (Class<T>) Character.class;
                            break;
                        }
                        break;
                    case 3327612:
                        if (name.equals("long")) {
                            cls = (Class<T>) Long.class;
                            break;
                        }
                        break;
                    case 3625364:
                        if (name.equals("void")) {
                            cls = (Class<T>) Void.class;
                            break;
                        }
                        break;
                    case 64711720:
                        if (name.equals("boolean")) {
                            cls = (Class<T>) Boolean.class;
                            break;
                        }
                        break;
                    case 97526364:
                        if (name.equals("float")) {
                            cls = (Class<T>) Float.class;
                            break;
                        }
                        break;
                    case 109413500:
                        if (name.equals("short")) {
                            cls = (Class<T>) Short.class;
                            break;
                        }
                        break;
                }
            }
            if (cls != null) {
                return cls;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
        } else if (cls != null) {
            return cls;
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
        }
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "getKotlinClass")
    /* renamed from: a */
    public static final <T> AbstractC19658c<T> m10796a(@AbstractC21186d Class<T> kotlin2) {
        C19563ae.m10736f(kotlin2, "$this$kotlin");
        return C19570al.m10689b(kotlin2);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Class<T> m10795a(@AbstractC21186d T javaClass) {
        C19563ae.m10736f(javaClass, "$this$javaClass");
        Class<T> cls = (Class<T>) javaClass.getClass();
        if (cls != null) {
            return cls;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "getRuntimeClassOfKClassInstance")
    /* renamed from: f */
    public static final <T> Class<AbstractC19658c<T>> m10787f(@AbstractC21186d AbstractC19658c<T> javaClass) {
        C19563ae.m10736f(javaClass, "$this$javaClass");
        Class<AbstractC19658c<T>> cls = (Class<AbstractC19658c<T>>) javaClass.getClass();
        if (cls != null) {
            return cls;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T>>");
    }

    /* renamed from: a */
    public static final /* synthetic */ <T> boolean m10792a(@AbstractC21186d Object[] isArrayOf) {
        C19563ae.m10736f(isArrayOf, "$this$isArrayOf");
        C19563ae.m10766a(4, C0460a.f1912er);
        return Object.class.isAssignableFrom(isArrayOf.getClass().getComponentType());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Annotation> AbstractC19658c<? extends T> m10794a(@AbstractC21186d T annotationClass) {
        C19563ae.m10736f(annotationClass, "$this$annotationClass");
        Class<? extends Annotation> annotationType = annotationClass.annotationType();
        C19563ae.m10749b(annotationType, "(this as java.lang.annot…otation).annotationType()");
        AbstractC19658c<? extends T> a = m10796a((Class) annotationType);
        if (a != null) {
            return a;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.KClass<out T>");
    }
}
