package kotlin.reflect.jvm.internal;

import com.seven.movie.common.utils.IOUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.ReflectProperties.LazySoftVal;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope.DefaultImpls;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\n\b \u0018\u0000 <2\u00020\u0001:\u0003<=>B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0013J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0019\u001a\u00020\"H&J\u0012\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020%H&J\"\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0004J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u00042\u0006\u0010\u0019\u001a\u00020\"H&J\u001a\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0.2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010/\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u00100\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020%H\u0002JE\u00103\u001a\u0004\u0018\u00010\u0018*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t052\n\u00106\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0002\u00108J(\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015*\u0006\u0012\u0002\b\u00030\t2\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0.H\u0002J=\u0010:\u001a\u0004\u0018\u00010\u0018*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t052\n\u00106\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0002\u0010;R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t8TX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006?"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "()V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "methodOwner", "Ljava/lang/Class;", "getMethodOwner", "()Ljava/lang/Class;", "addParametersAndMasks", "", "result", "", "desc", "", "isConstructor", "", "findConstructorBySignature", "Ljava/lang/reflect/Constructor;", "findDefaultConstructor", "findDefaultMethod", "Ljava/lang/reflect/Method;", "name", "isMember", "findFunctionDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "signature", "findMethodBySignature", "findPropertyDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "index", "", "getMembers", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "belonginess", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "getProperties", "loadParameterTypes", "", "loadReturnType", "parseType", "begin", "end", "lookupMethod", "parameterTypes", "", "returnType", "isStaticDefault", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "tryGetConstructor", "tryGetMethod", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "Companion", "Data", "MemberBelonginess", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {
    public static final Companion Companion = new Companion();
    private static final Class<?> DEFAULT_CONSTRUCTOR_MARKER = Class.forName("kotlin.jvm.internal.DefaultConstructorMarker");
    @NotNull
    private static final Regex LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b¦\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
    public abstract class Data {
        static final /* synthetic */ KProperty[] $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};
        @NotNull
        private final LazySoftVal moduleData$delegate = ReflectProperties.lazySoft(new KDeclarationContainerImpl$Data$moduleData$2(this));

        @NotNull
        public final RuntimeModuleData getModuleData() {
            return (RuntimeModuleData) this.moduleData$delegate.getValue(this, $$delegatedProperties[0]);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "()V", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", "getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection", "()Lkotlin/text/Regex;", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Regex getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection() {
            return KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "(Ljava/lang/String;I)V", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "DECLARED", "INHERITED", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
    protected enum MemberBelonginess {
        ;

        public final boolean accept(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            Intrinsics.checkNotNullParameter(callableMemberDescriptor, "member");
            callableMemberDescriptor = callableMemberDescriptor.getKind();
            Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor, "member.kind");
            return callableMemberDescriptor.isReal() == (this == DECLARED ? true : null);
        }
    }

    @NotNull
    public abstract Collection<ConstructorDescriptor> getConstructorDescriptors();

    @NotNull
    public abstract Collection<FunctionDescriptor> getFunctions(@NotNull Name name);

    @Nullable
    public abstract PropertyDescriptor getLocalProperty(int i);

    @NotNull
    public abstract Collection<PropertyDescriptor> getProperties(@NotNull Name name);

    @NotNull
    protected Class<?> getMethodOwner() {
        Class<?> wrapperByPrimitive = ReflectClassUtilKt.getWrapperByPrimitive(getJClass());
        return wrapperByPrimitive != null ? wrapperByPrimitive : getJClass();
    }

    @NotNull
    protected final Collection<KCallableImpl<?>> getMembers(@NotNull MemberScope memberScope, @NotNull MemberBelonginess memberBelonginess) {
        Intrinsics.checkNotNullParameter(memberScope, "scope");
        Intrinsics.checkNotNullParameter(memberBelonginess, "belonginess");
        DeclarationDescriptorVisitor kDeclarationContainerImpl$getMembers$visitor$1 = new KDeclarationContainerImpl$getMembers$visitor$1(this, this);
        MemberScope<DeclarationDescriptor> contributedDescriptors$default = DefaultImpls.getContributedDescriptors$default(memberScope, null, null, 3, null);
        Iterable arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : contributedDescriptors$default) {
            Object obj;
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if ((Intrinsics.areEqual(callableMemberDescriptor.getVisibility(), Visibilities.INVISIBLE_FAKE) ^ 1) != 0 && memberBelonginess.accept(callableMemberDescriptor)) {
                    obj = (KCallableImpl) declarationDescriptor.accept(kDeclarationContainerImpl$getMembers$visitor$1, Unit.INSTANCE);
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                }
            }
            obj = null;
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @NotNull
    public final PropertyDescriptor findPropertyDescriptor(@NotNull String str, @NotNull String str2) {
        KDeclarationContainerImpl kDeclarationContainerImpl = this;
        String str3 = str;
        Object obj = str2;
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(obj, "signature");
        MatchResult matchEntire = LOCAL_PROPERTY_SIGNATURE.matchEntire(obj);
        int i = 1;
        if (matchEntire != null) {
            str3 = (String) matchEntire.getDestructured().getMatch().getGroupValues().get(1);
            PropertyDescriptor localProperty = getLocalProperty(Integer.parseInt(str3));
            if (localProperty != null) {
                return localProperty;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Local property #");
            stringBuilder.append(str3);
            stringBuilder.append(" not found in ");
            stringBuilder.append(getJClass());
            throw new KotlinReflectionInternalError(stringBuilder.toString());
        }
        Name identifier = Name.identifier(str);
        String str4 = "Name.identifier(name)";
        Intrinsics.checkNotNullExpressionValue(identifier, str4);
        Iterable properties = getProperties(identifier);
        List arrayList = new ArrayList();
        for (Object next : properties) {
            if (Intrinsics.areEqual(RuntimeTypeMapper.INSTANCE.mapPropertySignature((PropertyDescriptor) next).asString(), obj)) {
                arrayList.add(next);
            }
        }
        String str5 = ") not resolved in ";
        String str6 = "' (JVM signature: ";
        String str7 = "Property '";
        if (arrayList.isEmpty()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str7);
            stringBuilder2.append(str3);
            stringBuilder2.append(str6);
            stringBuilder2.append(obj);
            stringBuilder2.append(str5);
            stringBuilder2.append(kDeclarationContainerImpl);
            throw new KotlinReflectionInternalError(stringBuilder2.toString());
        } else if (arrayList.size() == 1) {
            return (PropertyDescriptor) CollectionsKt___CollectionsKt.single(arrayList);
        } else {
            Map linkedHashMap = new LinkedHashMap();
            for (Object next2 : arrayList) {
                Visibility visibility = ((PropertyDescriptor) next2).getVisibility();
                ArrayList arrayList2 = linkedHashMap.get(visibility);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(visibility, arrayList2);
                }
                arrayList2.add(next2);
            }
            properties = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap, KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$2.INSTANCE).values();
            Intrinsics.checkNotNullExpressionValue(properties, "properties\n             …                }).values");
            List list = (List) CollectionsKt___CollectionsKt.last(properties);
            if (list.size() == 1) {
                Intrinsics.checkNotNullExpressionValue(list, "mostVisibleProperties");
                return (PropertyDescriptor) CollectionsKt___CollectionsKt.first(list);
            }
            identifier = Name.identifier(str);
            Intrinsics.checkNotNullExpressionValue(identifier, str4);
            Object joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(getProperties(identifier), IOUtils.LINE_SEPARATOR_UNIX, null, null, 0, null, KDeclarationContainerImpl$findPropertyDescriptor$allMembers$1.INSTANCE, 30, null);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str7);
            stringBuilder3.append(str3);
            stringBuilder3.append(str6);
            stringBuilder3.append(obj);
            stringBuilder3.append(str5);
            stringBuilder3.append(kDeclarationContainerImpl);
            stringBuilder3.append(':');
            if (joinToString$default.length() != 0) {
                i = 0;
            }
            if (i != 0) {
                str3 = " no members found";
            } else {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append('\n');
                stringBuilder4.append(joinToString$default);
                str3 = stringBuilder4.toString();
            }
            stringBuilder3.append(str3);
            throw new KotlinReflectionInternalError(stringBuilder3.toString());
        }
    }

    @NotNull
    public final FunctionDescriptor findFunctionDescriptor(@NotNull String str, @NotNull String str2) {
        List toList;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "signature");
        if (Intrinsics.areEqual((Object) str, (Object) "<init>")) {
            toList = CollectionsKt___CollectionsKt.toList(getConstructorDescriptors());
        } else {
            Name identifier = Name.identifier(str);
            Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(name)");
            toList = getFunctions(identifier);
        }
        List list = toList;
        toList = new ArrayList();
        for (Object next : list) {
            if (Intrinsics.areEqual(RuntimeTypeMapper.INSTANCE.mapSignature((FunctionDescriptor) next).asString(), (Object) str2)) {
                toList.add(next);
            }
        }
        Object obj = 1;
        if (toList.size() == 1) {
            return (FunctionDescriptor) CollectionsKt___CollectionsKt.single(toList);
        }
        Object joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, IOUtils.LINE_SEPARATOR_UNIX, null, null, 0, null, KDeclarationContainerImpl$findFunctionDescriptor$allMembers$1.INSTANCE, 30, null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Function '");
        stringBuilder.append(str);
        stringBuilder.append("' (JVM signature: ");
        stringBuilder.append(str2);
        stringBuilder.append(") not resolved in ");
        stringBuilder.append(this);
        stringBuilder.append(':');
        if (joinToString$default.length() != null) {
            obj = null;
        }
        if (obj != null) {
            str = " no members found";
        } else {
            str = new StringBuilder();
            str.append('\n');
            str.append(joinToString$default);
            str = str.toString();
        }
        stringBuilder.append(str);
        throw new KotlinReflectionInternalError(stringBuilder.toString());
    }

    private final Method lookupMethod(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z) {
        if (z) {
            clsArr[0] = cls;
        }
        Method tryGetMethod = tryGetMethod(cls, str, clsArr, cls2);
        if (tryGetMethod != null) {
            return tryGetMethod;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            tryGetMethod = lookupMethod(superclass, str, clsArr, cls2, z);
            if (tryGetMethod != null) {
                return tryGetMethod;
            }
        }
        for (Class cls3 : cls.getInterfaces()) {
            Method lookupMethod = lookupMethod(cls3, str, clsArr, cls2, z);
            if (lookupMethod != null) {
                return lookupMethod;
            }
            if (z) {
                ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(cls3);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(cls3.getName());
                stringBuilder.append("$DefaultImpls");
                superclass = ReflectJavaClassFinderKt.tryLoadClass(safeClassLoader, stringBuilder.toString());
                if (superclass != null) {
                    Intrinsics.checkNotNullExpressionValue(cls3, "superInterface");
                    clsArr[0] = cls3;
                    lookupMethod = tryGetMethod(superclass, str, clsArr, cls2);
                    if (lookupMethod != null) {
                        return lookupMethod;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final java.lang.reflect.Method tryGetMethod(java.lang.Class<?> r7, java.lang.String r8, java.lang.Class<?>[] r9, java.lang.Class<?> r10) {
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
        r6 = this;
        r0 = 0;
        r1 = r9.length;	 Catch:{ NoSuchMethodException -> 0x005d }
        r1 = java.util.Arrays.copyOf(r9, r1);	 Catch:{ NoSuchMethodException -> 0x005d }
        r1 = (java.lang.Class[]) r1;	 Catch:{ NoSuchMethodException -> 0x005d }
        r1 = r7.getDeclaredMethod(r8, r1);	 Catch:{ NoSuchMethodException -> 0x005d }
        r2 = "result";	 Catch:{ NoSuchMethodException -> 0x005d }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2);	 Catch:{ NoSuchMethodException -> 0x005d }
        r2 = r1.getReturnType();	 Catch:{ NoSuchMethodException -> 0x005d }
        r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r10);	 Catch:{ NoSuchMethodException -> 0x005d }
        if (r2 == 0) goto L_0x001d;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x001b:
        r0 = r1;	 Catch:{ NoSuchMethodException -> 0x005d }
        goto L_0x005d;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x001d:
        r7 = r7.getDeclaredMethods();	 Catch:{ NoSuchMethodException -> 0x005d }
        r1 = "declaredMethods";	 Catch:{ NoSuchMethodException -> 0x005d }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1);	 Catch:{ NoSuchMethodException -> 0x005d }
        r1 = r7.length;	 Catch:{ NoSuchMethodException -> 0x005d }
        r2 = 0;	 Catch:{ NoSuchMethodException -> 0x005d }
        r3 = 0;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x0029:
        if (r3 >= r1) goto L_0x005d;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x002b:
        r4 = r7[r3];	 Catch:{ NoSuchMethodException -> 0x005d }
        r5 = "method";	 Catch:{ NoSuchMethodException -> 0x005d }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5);	 Catch:{ NoSuchMethodException -> 0x005d }
        r5 = r4.getName();	 Catch:{ NoSuchMethodException -> 0x005d }
        r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8);	 Catch:{ NoSuchMethodException -> 0x005d }
        if (r5 == 0) goto L_0x0055;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x003c:
        r5 = r4.getReturnType();	 Catch:{ NoSuchMethodException -> 0x005d }
        r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10);	 Catch:{ NoSuchMethodException -> 0x005d }
        if (r5 == 0) goto L_0x0055;	 Catch:{ NoSuchMethodException -> 0x005d }
    L_0x0046:
        r5 = r4.getParameterTypes();	 Catch:{ NoSuchMethodException -> 0x005d }
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);	 Catch:{ NoSuchMethodException -> 0x005d }
        r5 = java.util.Arrays.equals(r5, r9);	 Catch:{ NoSuchMethodException -> 0x005d }
        if (r5 == 0) goto L_0x0055;
    L_0x0053:
        r5 = 1;
        goto L_0x0056;
    L_0x0055:
        r5 = 0;
    L_0x0056:
        if (r5 == 0) goto L_0x005a;
    L_0x0058:
        r0 = r4;
        goto L_0x005d;
    L_0x005a:
        r3 = r3 + 1;
        goto L_0x0029;
    L_0x005d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KDeclarationContainerImpl.tryGetMethod(java.lang.Class, java.lang.String, java.lang.Class[], java.lang.Class):java.lang.reflect.Method");
    }

    @Nullable
    public final Method findMethodBySignature(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "desc");
        if (Intrinsics.areEqual((Object) str, (Object) "<init>")) {
            return null;
        }
        Object[] toArray = loadParameterTypes(str2).toArray(new Class[0]);
        if (toArray != null) {
            Class[] clsArr = (Class[]) toArray;
            str2 = loadReturnType(str2);
            Method lookupMethod = lookupMethod(getMethodOwner(), str, clsArr, str2, false);
            if (lookupMethod != null) {
                return lookupMethod;
            }
            if (getMethodOwner().isInterface()) {
                str = lookupMethod(Object.class, str, clsArr, str2, false);
                if (str != null) {
                    return str;
                }
            }
            return null;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Nullable
    public final Method findDefaultMethod(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "desc");
        if (Intrinsics.areEqual((Object) str, (Object) "<init>")) {
            return null;
        }
        Collection arrayList = new ArrayList();
        if (z) {
            arrayList.add(getJClass());
        }
        addParametersAndMasks(arrayList, str2, false);
        Class methodOwner = getMethodOwner();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("$default");
        String stringBuilder2 = stringBuilder.toString();
        str = arrayList.toArray(new Class[0]);
        if (str != null) {
            return lookupMethod(methodOwner, stringBuilder2, (Class[]) str, loadReturnType(str2), z);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Nullable
    public final Constructor<?> findConstructorBySignature(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "desc");
        return tryGetConstructor(getJClass(), loadParameterTypes(str));
    }

    @Nullable
    public final Constructor<?> findDefaultConstructor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "desc");
        Class jClass = getJClass();
        List arrayList = new ArrayList();
        addParametersAndMasks(arrayList, str, true);
        str = Unit.INSTANCE;
        return tryGetConstructor(jClass, arrayList);
    }

    private final void addParametersAndMasks(List<Class<?>> list, String str, boolean z) {
        str = loadParameterTypes(str);
        list.addAll(str);
        str = ((str.size() + 32) - 1) / 32;
        for (int i = 0; i < str; i++) {
            Class cls = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(cls, "Integer.TYPE");
            list.add(cls);
        }
        if (z) {
            str = DEFAULT_CONSTRUCTOR_MARKER;
            Intrinsics.checkNotNullExpressionValue(str, "DEFAULT_CONSTRUCTOR_MARKER");
        } else {
            str = Object.class;
        }
        list.add(str);
    }

    private final List<Class<?>> loadParameterTypes(String str) {
        List arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char charAt = str.charAt(i2);
            if (StringsKt__StringsKt.contains$default((CharSequence) "VZCBSIFJD", charAt, false, 2, null)) {
                i2++;
            } else if (charAt == Matrix.MATRIX_TYPE_RANDOM_LT) {
                i2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, ';', i, false, 4, null) + 1;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown type prefix in the method signature: ");
                stringBuilder.append(str);
                throw new KotlinReflectionInternalError(stringBuilder.toString());
            }
            arrayList.add(parseType(str, i, i2));
            i = i2;
        }
        return arrayList;
    }

    private final Class<?> parseType(String str, int i, int i2) {
        char charAt = str.charAt(i);
        if (charAt == 'F') {
            str = Float.TYPE;
        } else if (charAt == Matrix.MATRIX_TYPE_RANDOM_LT) {
            ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(getJClass());
            i++;
            i2--;
            if (str != null) {
                String substring = str.substring(i, i2);
                Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                str = safeClassLoader.loadClass(StringsKt__StringsJVMKt.replace$default(substring, (char) IOUtils.DIR_SEPARATOR_UNIX, '.', false, 4, null));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } else if (charAt == 'S') {
            str = Short.TYPE;
        } else if (charAt == 'V') {
            str = Void.TYPE;
        } else if (charAt == 'I') {
            str = Integer.TYPE;
        } else if (charAt == 'J') {
            str = Long.TYPE;
        } else if (charAt == Matrix.MATRIX_TYPE_ZERO) {
            str = Boolean.TYPE;
        } else if (charAt != '[') {
            switch (charAt) {
                case 'B':
                    str = Byte.TYPE;
                    break;
                case 'C':
                    str = Character.TYPE;
                    break;
                case 'D':
                    str = Double.TYPE;
                    break;
                default:
                    i2 = new StringBuilder();
                    i2.append("Unknown type prefix in the method signature: ");
                    i2.append(str);
                    throw new KotlinReflectionInternalError(i2.toString());
            }
        } else {
            str = ReflectClassUtilKt.createArrayType(parseType(str, i + 1, i2));
        }
        Intrinsics.checkNotNullExpressionValue(str, "when (desc[begin]) {\n   …nature: $desc\")\n        }");
        return str;
    }

    private final Class<?> loadReturnType(String str) {
        return parseType(str, StringsKt__StringsKt.indexOf$default((CharSequence) str, ')', 0, false, 6, null) + 1, str.length());
    }

    private final java.lang.reflect.Constructor<?> tryGetConstructor(java.lang.Class<?> r2, java.util.List<? extends java.lang.Class<?>> r3) {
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
        r1 = this;
        r0 = 0;
        r0 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = r3.toArray(r0);	 Catch:{ NoSuchMethodException -> 0x001f }
        if (r3 == 0) goto L_0x0017;	 Catch:{ NoSuchMethodException -> 0x001f }
    L_0x0009:
        r3 = (java.lang.Class[]) r3;	 Catch:{ NoSuchMethodException -> 0x001f }
        r0 = r3.length;	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = java.util.Arrays.copyOf(r3, r0);	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = (java.lang.Class[]) r3;	 Catch:{ NoSuchMethodException -> 0x001f }
        r2 = r2.getDeclaredConstructor(r3);	 Catch:{ NoSuchMethodException -> 0x001f }
        goto L_0x0020;	 Catch:{ NoSuchMethodException -> 0x001f }
    L_0x0017:
        r2 = new java.lang.NullPointerException;	 Catch:{ NoSuchMethodException -> 0x001f }
        r3 = "null cannot be cast to non-null type kotlin.Array<T>";	 Catch:{ NoSuchMethodException -> 0x001f }
        r2.<init>(r3);	 Catch:{ NoSuchMethodException -> 0x001f }
        throw r2;	 Catch:{ NoSuchMethodException -> 0x001f }
    L_0x001f:
        r2 = 0;
    L_0x0020:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KDeclarationContainerImpl.tryGetConstructor(java.lang.Class, java.util.List):java.lang.reflect.Constructor<?>");
    }
}
