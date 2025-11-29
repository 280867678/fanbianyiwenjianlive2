package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* loaded from: classes.dex */
public class ReflectionFactory {
    /* renamed from: a */
    public KDeclarationContainer m3897a(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    /* renamed from: a */
    public KFunction m3895a(FunctionReference functionReference) {
        return functionReference;
    }

    /* renamed from: a */
    public KMutableProperty0 m3893a(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* renamed from: a */
    public KMutableProperty1 m3892a(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* renamed from: a */
    public KMutableProperty2 m3891a(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    /* renamed from: a */
    public KProperty0 m3890a(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* renamed from: a */
    public KProperty1 m3889a(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    /* renamed from: a */
    public KProperty2 m3888a(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    /* renamed from: a */
    public KClass m3898a(Class cls) {
        return new ClassReference(cls);
    }

    /* renamed from: a */
    public String m3894a(Lambda lambda) {
        return m3896a((FunctionBase) lambda);
    }

    /* renamed from: a */
    public String m3896a(FunctionBase functionBase) {
        String obj = functionBase.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: a */
    public KType m3887a(KClassifier kClassifier, List<KTypeProjection> list, boolean z) {
        return new TypeReference(kClassifier, list, z);
    }
}
