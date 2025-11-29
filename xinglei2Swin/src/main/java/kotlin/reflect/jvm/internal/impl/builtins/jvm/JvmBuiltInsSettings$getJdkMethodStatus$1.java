package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors;
import org.jetbrains.annotations.NotNull;

final class JvmBuiltInsSettings$getJdkMethodStatus$1<N> implements Neighbors<ClassDescriptor> {
    final /* synthetic */ JvmBuiltInsSettings this$0;

    JvmBuiltInsSettings$getJdkMethodStatus$1(JvmBuiltInsSettings jvmBuiltInsSettings) {
        this.this$0 = jvmBuiltInsSettings;
    }

    @NotNull
    public final Iterable<ClassDescriptor> getNeighbors(ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "it");
        classDescriptor = classDescriptor.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "it.typeConstructor");
        ClassDescriptor<KotlinType> supertypes = classDescriptor.getSupertypes();
        Intrinsics.checkNotNullExpressionValue(supertypes, "it.typeConstructor.supertypes");
        Iterable arrayList = new ArrayList();
        for (KotlinType constructor : supertypes) {
            ClassifierDescriptor declarationDescriptor = constructor.getConstructor().getDeclarationDescriptor();
            Object obj = null;
            declarationDescriptor = declarationDescriptor != null ? declarationDescriptor.getOriginal() : null;
            if (!(declarationDescriptor instanceof ClassDescriptor)) {
                declarationDescriptor = null;
            }
            ClassDescriptor classDescriptor2 = (ClassDescriptor) declarationDescriptor;
            if (classDescriptor2 != null) {
                obj = this.this$0.getJavaAnalogue(classDescriptor2);
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
