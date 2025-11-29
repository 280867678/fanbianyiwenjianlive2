package kotlin.reflect.jvm.internal.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a6\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\n\b\u0000\u0010\n*\u0004\u0018\u00010\u000b*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u0018\u0010\u0011\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\f\u0010\u0012\u001a\u00020\r*\u00020\u0002H\u0002\u001a\u0014\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u0004\u0018\u00010\u0014H\u0000\u001a\u0012\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u00020\u0001H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0015"}, d2 = {"expectedReceiverType", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "coerceToExpectedReceiverType", "", "descriptor", "createInlineClassAwareCallerIfNeeded", "Lkotlin/reflect/jvm/internal/calls/Caller;", "M", "Ljava/lang/reflect/Member;", "isDefault", "", "getBoxMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "getUnboxMethod", "hasInlineClassReceiver", "toInlineClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
public final class InlineClassAwareCallerKt {
    public static /* synthetic */ Caller createInlineClassAwareCallerIfNeeded$default(Caller caller, CallableMemberDescriptor callableMemberDescriptor, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return createInlineClassAwareCallerIfNeeded(caller, callableMemberDescriptor, z);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final <M extends java.lang.reflect.Member> kotlin.reflect.jvm.internal.calls.Caller<M> createInlineClassAwareCallerIfNeeded(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.calls.Caller<? extends M> r5, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r6, boolean r7) {
        /*
        r0 = "$this$createInlineClassAwareCallerIfNeeded";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r0 = "descriptor";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0);
        r0 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass(r6);
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x0064;
    L_0x0012:
        r0 = r6.getValueParameters();
        r3 = "descriptor.valueParameters";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r3 = r0 instanceof java.util.Collection;
        if (r3 == 0) goto L_0x0027;
    L_0x001f:
        r3 = r0.isEmpty();
        if (r3 == 0) goto L_0x0027;
    L_0x0025:
        r0 = 0;
        goto L_0x004c;
    L_0x0027:
        r0 = r0.iterator();
    L_0x002b:
        r3 = r0.hasNext();
        if (r3 == 0) goto L_0x0025;
    L_0x0031:
        r3 = r0.next();
        r3 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r3;
        r4 = "it";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4);
        r3 = r3.getType();
        r4 = "it.type";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4);
        r3 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.isInlineClassType(r3);
        if (r3 == 0) goto L_0x002b;
    L_0x004b:
        r0 = 1;
    L_0x004c:
        if (r0 != 0) goto L_0x0064;
    L_0x004e:
        r0 = r6.getReturnType();
        if (r0 == 0) goto L_0x005a;
    L_0x0054:
        r0 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.isInlineClassType(r0);
        if (r0 == r2) goto L_0x0064;
    L_0x005a:
        r0 = r5 instanceof kotlin.reflect.jvm.internal.calls.BoundCaller;
        if (r0 != 0) goto L_0x0065;
    L_0x005e:
        r0 = hasInlineClassReceiver(r6);
        if (r0 == 0) goto L_0x0065;
    L_0x0064:
        r1 = 1;
    L_0x0065:
        if (r1 == 0) goto L_0x006d;
    L_0x0067:
        r0 = new kotlin.reflect.jvm.internal.calls.InlineClassAwareCaller;
        r0.<init>(r6, r5, r7);
        r5 = r0;
    L_0x006d:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded(kotlin.reflect.jvm.internal.calls.Caller, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, boolean):kotlin.reflect.jvm.internal.calls.Caller<M>");
    }

    private static final boolean hasInlineClassReceiver(CallableMemberDescriptor callableMemberDescriptor) {
        callableMemberDescriptor = getExpectedReceiverType(callableMemberDescriptor);
        return callableMemberDescriptor != null && InlineClassesUtilsKt.isInlineClassType(callableMemberDescriptor) == 1;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.reflect.Method getUnboxMethod(@org.jetbrains.annotations.NotNull java.lang.Class<?> r3, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r4) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "$this$getUnboxMethod";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r0 = "descriptor";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "unbox-impl";	 Catch:{ NoSuchMethodException -> 0x0014 }
        r1 = 0;	 Catch:{ NoSuchMethodException -> 0x0014 }
        r1 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0014 }
        r3 = r3.getDeclaredMethod(r0, r1);	 Catch:{ NoSuchMethodException -> 0x0014 }
        return r3;
    L_0x0014:
        r0 = new kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "No unbox method found in inline class: ";
        r1.append(r2);
        r1.append(r3);
        r3 = " (calling ";
        r1.append(r3);
        r1.append(r4);
        r3 = 41;
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt.getUnboxMethod(java.lang.Class, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor):java.lang.reflect.Method");
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.reflect.Method getBoxMethod(@org.jetbrains.annotations.NotNull java.lang.Class<?> r4, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r5) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "$this$getBoxMethod";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "descriptor";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r0 = "box-impl";	 Catch:{ NoSuchMethodException -> 0x001f }
        r1 = 1;	 Catch:{ NoSuchMethodException -> 0x001f }
        r1 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x001f }
        r2 = 0;	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = getUnboxMethod(r4, r5);	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = r3.getReturnType();	 Catch:{ NoSuchMethodException -> 0x001f }
        r1[r2] = r3;	 Catch:{ NoSuchMethodException -> 0x001f }
        r4 = r4.getDeclaredMethod(r0, r1);	 Catch:{ NoSuchMethodException -> 0x001f }
        return r4;
    L_0x001f:
        r0 = new kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "No box method found in inline class: ";
        r1.append(r2);
        r1.append(r4);
        r4 = " (calling ";
        r1.append(r4);
        r1.append(r5);
        r4 = 41;
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt.getBoxMethod(java.lang.Class, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor):java.lang.reflect.Method");
    }

    @Nullable
    public static final Class<?> toInlineClass(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$toInlineClass");
        return toInlineClass(kotlinType.getConstructor().getDeclarationDescriptor());
    }

    @Nullable
    public static final Class<?> toInlineClass(@Nullable DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof ClassDescriptor) {
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            if (classDescriptor.isInline()) {
                Class<?> toJavaClass = UtilKt.toJavaClass(classDescriptor);
                if (toJavaClass != null) {
                    return toJavaClass;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Class object for the class ");
                stringBuilder.append(classDescriptor.getName());
                stringBuilder.append(" cannot be found (classId=");
                stringBuilder.append(DescriptorUtilsKt.getClassId((ClassifierDescriptor) declarationDescriptor));
                stringBuilder.append(')');
                throw new KotlinReflectionInternalError(stringBuilder.toString());
            }
        }
        return null;
    }

    private static final KotlinType getExpectedReceiverType(CallableMemberDescriptor callableMemberDescriptor) {
        ValueDescriptor extensionReceiverParameter = callableMemberDescriptor.getExtensionReceiverParameter();
        ValueDescriptor dispatchReceiverParameter = callableMemberDescriptor.getDispatchReceiverParameter();
        if (extensionReceiverParameter != null) {
            return extensionReceiverParameter.getType();
        }
        if (dispatchReceiverParameter == null) {
            return null;
        }
        if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            return dispatchReceiverParameter.getType();
        }
        callableMemberDescriptor = callableMemberDescriptor.getContainingDeclaration();
        if (!(callableMemberDescriptor instanceof ClassDescriptor)) {
            callableMemberDescriptor = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) callableMemberDescriptor;
        if (classDescriptor != null) {
            return classDescriptor.getDefaultType();
        }
        return null;
    }

    @Nullable
    public static final Object coerceToExpectedReceiverType(@Nullable Object obj, @NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "descriptor");
        if ((callableMemberDescriptor instanceof PropertyDescriptor) && InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass((VariableDescriptor) callableMemberDescriptor)) {
            return obj;
        }
        KotlinType expectedReceiverType = getExpectedReceiverType(callableMemberDescriptor);
        if (expectedReceiverType != null) {
            Class toInlineClass = toInlineClass(expectedReceiverType);
            if (toInlineClass != null) {
                callableMemberDescriptor = getUnboxMethod(toInlineClass, callableMemberDescriptor);
                if (callableMemberDescriptor != null) {
                    obj = callableMemberDescriptor.invoke(obj, new Object[0]);
                }
            }
        }
        return obj;
    }
}
