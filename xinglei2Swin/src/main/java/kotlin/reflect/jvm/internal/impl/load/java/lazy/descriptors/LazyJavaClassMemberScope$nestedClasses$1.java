package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder.Request;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LazyJavaClassMemberScope$nestedClasses$1 extends Lambda implements Function1<Name, ClassDescriptorBase> {
    final /* synthetic */ LazyJavaResolverContext $c;
    final /* synthetic */ LazyJavaClassMemberScope this$0;

    LazyJavaClassMemberScope$nestedClasses$1(LazyJavaClassMemberScope lazyJavaClassMemberScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.this$0 = lazyJavaClassMemberScope;
        this.$c = lazyJavaResolverContext;
        super(1);
    }

    @Nullable
    public final ClassDescriptorBase invoke(@NotNull Name name) {
        Name name2 = name;
        Intrinsics.checkNotNullParameter(name2, "name");
        if (((Set) this.this$0.nestedClassIndex.invoke()).contains(name2)) {
            JavaClassFinder finder = r0.$c.getComponents().getFinder();
            ClassId classId = DescriptorUtilsKt.getClassId(r0.this$0.getOwnerDescriptor());
            Intrinsics.checkNotNull(classId);
            classId = classId.createNestedClassId(name2);
            Intrinsics.checkNotNullExpressionValue(classId, "ownerDescriptor.classId!…createNestedClassId(name)");
            JavaClass findClass = finder.findClass(new Request(classId, null, r0.this$0.jClass, 2, null));
            if (findClass == null) {
                return null;
            }
            JavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(r0.$c, r0.this$0.getOwnerDescriptor(), findClass, null, 8, null);
            r0.$c.getComponents().getJavaClassesTracker().reportClass(lazyJavaClassDescriptor);
            return lazyJavaClassDescriptor;
        }
        JavaField javaField = (JavaField) ((Map) r0.this$0.enumEntryIndex.invoke()).get(name2);
        if (javaField == null) {
            return null;
        }
        NotNullLazyValue createLazyValue = r0.$c.getStorageManager().createLazyValue(new LazyJavaClassMemberScope$nestedClasses$1$enumMemberNames$1(r0));
        return EnumEntrySyntheticClassDescriptor.create(r0.$c.getStorageManager(), r0.this$0.getOwnerDescriptor(), name, createLazyValue, LazyJavaAnnotationsKt.resolveAnnotations(r0.$c, javaField), r0.$c.getComponents().getSourceElementFactory().source(javaField));
    }
}
