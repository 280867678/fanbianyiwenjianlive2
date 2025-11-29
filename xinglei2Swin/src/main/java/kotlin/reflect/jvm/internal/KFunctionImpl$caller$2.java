package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.JavaConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.JavaMethod;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.Origin;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0012\u0012\u0002\b\u0003 \u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lkotlin/reflect/jvm/internal/calls/Caller;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 4, 0})
final class KFunctionImpl$caller$2 extends Lambda implements Function0<Caller<? extends Member>> {
    final /* synthetic */ KFunctionImpl this$0;

    KFunctionImpl$caller$2(KFunctionImpl kFunctionImpl) {
        this.this$0 = kFunctionImpl;
        super(0);
    }

    public final Caller<Member> invoke() {
        Object findConstructorBySignature;
        Caller access$createConstructorCaller;
        JvmFunctionSignature mapSignature = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
        Class jClass;
        Object arrayList;
        if (mapSignature instanceof KotlinConstructor) {
            if (this.this$0.isAnnotationConstructor()) {
                jClass = this.this$0.getContainer().getJClass();
                Iterable<KParameter> parameters = this.this$0.getParameters();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                for (KParameter name : parameters) {
                    String name2 = name.getName();
                    Intrinsics.checkNotNull(name2);
                    arrayList.add(name2);
                }
                return new AnnotationConstructorCaller(jClass, arrayList, CallMode.POSITIONAL_CALL, Origin.KOTLIN, null, 16, null);
            }
            findConstructorBySignature = this.this$0.getContainer().findConstructorBySignature(((KotlinConstructor) mapSignature).getConstructorDesc());
        } else if (mapSignature instanceof KotlinFunction) {
            KotlinFunction kotlinFunction = (KotlinFunction) mapSignature;
            findConstructorBySignature = this.this$0.getContainer().findMethodBySignature(kotlinFunction.getMethodName(), kotlinFunction.getMethodDesc());
        } else if (mapSignature instanceof JavaMethod) {
            findConstructorBySignature = ((JavaMethod) mapSignature).getMethod();
        } else if (mapSignature instanceof JavaConstructor) {
            findConstructorBySignature = ((JavaConstructor) mapSignature).getConstructor();
        } else if (mapSignature instanceof FakeJavaAnnotationConstructor) {
            Object<Method> methods = ((FakeJavaAnnotationConstructor) mapSignature).getMethods();
            jClass = this.this$0.getContainer().getJClass();
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(methods, 10));
            for (Method method : methods) {
                Intrinsics.checkNotNullExpressionValue(method, "it");
                arrayList.add(method.getName());
            }
            return new AnnotationConstructorCaller(jClass, arrayList, CallMode.POSITIONAL_CALL, Origin.JAVA, methods);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (findConstructorBySignature instanceof Constructor) {
            KFunctionImpl kFunctionImpl = this.this$0;
            access$createConstructorCaller = kFunctionImpl.createConstructorCaller((Constructor) findConstructorBySignature, kFunctionImpl.getDescriptor());
        } else if (findConstructorBySignature instanceof Method) {
            Method method2 = (Method) findConstructorBySignature;
            if (!Modifier.isStatic(method2.getModifiers())) {
                access$createConstructorCaller = this.this$0.createInstanceMethodCaller(method2);
            } else if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                access$createConstructorCaller = this.this$0.createJvmStaticInObjectCaller(method2);
            } else {
                access$createConstructorCaller = this.this$0.createStaticMethodCaller(method2);
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not compute caller for function: ");
            stringBuilder.append(this.this$0.getDescriptor());
            stringBuilder.append(" (member = ");
            stringBuilder.append(findConstructorBySignature);
            stringBuilder.append(')');
            throw new KotlinReflectionInternalError(stringBuilder.toString());
        }
        return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(access$createConstructorCaller, this.this$0.getDescriptor(), false, 2, null);
    }
}
