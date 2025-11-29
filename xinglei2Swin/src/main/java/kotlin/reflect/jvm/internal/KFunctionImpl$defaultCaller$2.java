package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.Origin;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlin/reflect/jvm/internal/calls/Caller;", "invoke"}, k = 3, mv = {1, 4, 0})
final class KFunctionImpl$defaultCaller$2 extends Lambda implements Function0<Caller<? extends Member>> {
    final /* synthetic */ KFunctionImpl this$0;

    KFunctionImpl$defaultCaller$2(KFunctionImpl kFunctionImpl) {
        this.this$0 = kFunctionImpl;
        super(0);
    }

    @Nullable
    public final Caller<Member> invoke() {
        Method findDefaultMethod;
        Caller access$createConstructorCaller;
        JvmFunctionSignature mapSignature = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
        Caller<Member> caller = null;
        if (mapSignature instanceof KotlinFunction) {
            KDeclarationContainerImpl container = this.this$0.getContainer();
            KotlinFunction kotlinFunction = (KotlinFunction) mapSignature;
            String methodName = kotlinFunction.getMethodName();
            String methodDesc = kotlinFunction.getMethodDesc();
            Member member = this.this$0.getCaller().getMember();
            Intrinsics.checkNotNull(member);
            findDefaultMethod = container.findDefaultMethod(methodName, methodDesc, Modifier.isStatic(member.getModifiers()) ^ true);
        } else if (mapSignature instanceof KotlinConstructor) {
            if (this.this$0.isAnnotationConstructor()) {
                r6 = this.this$0.getContainer().getJClass();
                Iterable<KParameter> parameters = this.this$0.getParameters();
                r7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                for (KParameter name : parameters) {
                    String name2 = name.getName();
                    Intrinsics.checkNotNull(name2);
                    r7.add(name2);
                }
                return new AnnotationConstructorCaller(r6, r7, CallMode.CALL_BY_NAME, Origin.KOTLIN, null, 16, null);
            }
            findDefaultMethod = this.this$0.getContainer().findDefaultConstructor(((KotlinConstructor) mapSignature).getConstructorDesc());
        } else if (mapSignature instanceof FakeJavaAnnotationConstructor) {
            Object<Method> methods = ((FakeJavaAnnotationConstructor) mapSignature).getMethods();
            r6 = this.this$0.getContainer().getJClass();
            r7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(methods, 10));
            for (Method method : methods) {
                Intrinsics.checkNotNullExpressionValue(method, "it");
                r7.add(method.getName());
            }
            return new AnnotationConstructorCaller(r6, r7, CallMode.CALL_BY_NAME, Origin.JAVA, methods);
        } else {
            findDefaultMethod = null;
        }
        if (findDefaultMethod instanceof Constructor) {
            KFunctionImpl kFunctionImpl = this.this$0;
            access$createConstructorCaller = kFunctionImpl.createConstructorCaller((Constructor) findDefaultMethod, kFunctionImpl.getDescriptor());
        } else if (findDefaultMethod instanceof Method) {
            if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                DeclarationDescriptor containingDeclaration = this.this$0.getDescriptor().getContainingDeclaration();
                if (containingDeclaration == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                } else if (!((ClassDescriptor) containingDeclaration).isCompanionObject()) {
                    access$createConstructorCaller = this.this$0.createJvmStaticInObjectCaller(findDefaultMethod);
                }
            }
            access$createConstructorCaller = this.this$0.createStaticMethodCaller(findDefaultMethod);
        } else {
            access$createConstructorCaller = null;
        }
        if (access$createConstructorCaller != null) {
            caller = InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded(access$createConstructorCaller, this.this$0.getDescriptor(), true);
        }
        return caller;
    }
}
