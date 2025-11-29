package kotlin.jvm.internal;

import java.util.Collections;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;

/* loaded from: classes.dex */
public class Reflection {

    /* renamed from: a */
    public static final ReflectionFactory f40583a;

    /* renamed from: b */
    public static final KClass[] f40584b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f40583a = reflectionFactory;
        f40584b = new KClass[0];
    }

    /* renamed from: a */
    public static KClass m3910a(Class cls) {
        return f40583a.m3898a(cls);
    }

    /* renamed from: b */
    public static KDeclarationContainer m3900b(Class cls) {
        return f40583a.m3897a(cls, "");
    }

    /* renamed from: c */
    public static KType m3899c(Class cls) {
        return f40583a.m3887a(m3910a(cls), Collections.emptyList(), true);
    }

    /* renamed from: a */
    public static String m3907a(Lambda lambda) {
        return f40583a.m3894a(lambda);
    }

    /* renamed from: a */
    public static String m3909a(FunctionBase functionBase) {
        return f40583a.m3896a(functionBase);
    }

    /* renamed from: a */
    public static KFunction m3908a(FunctionReference functionReference) {
        return f40583a.m3895a(functionReference);
    }

    /* renamed from: a */
    public static KProperty0 m3903a(PropertyReference0 propertyReference0) {
        return f40583a.m3890a(propertyReference0);
    }

    /* renamed from: a */
    public static KMutableProperty0 m3906a(MutablePropertyReference0 mutablePropertyReference0) {
        return f40583a.m3893a(mutablePropertyReference0);
    }

    /* renamed from: a */
    public static KProperty1 m3902a(PropertyReference1 propertyReference1) {
        return f40583a.m3889a(propertyReference1);
    }

    /* renamed from: a */
    public static KMutableProperty1 m3905a(MutablePropertyReference1 mutablePropertyReference1) {
        return f40583a.m3892a(mutablePropertyReference1);
    }

    /* renamed from: a */
    public static KProperty2 m3901a(PropertyReference2 propertyReference2) {
        return f40583a.m3888a(propertyReference2);
    }

    /* renamed from: a */
    public static KMutableProperty2 m3904a(MutablePropertyReference2 mutablePropertyReference2) {
        return f40583a.m3891a(mutablePropertyReference2);
    }
}
