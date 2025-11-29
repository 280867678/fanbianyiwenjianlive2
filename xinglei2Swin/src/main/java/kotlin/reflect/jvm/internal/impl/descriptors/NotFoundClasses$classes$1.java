package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

final class NotFoundClasses$classes$1 extends Lambda implements Function1<ClassRequest, ClassDescriptor> {
    final /* synthetic */ NotFoundClasses this$0;

    NotFoundClasses$classes$1(NotFoundClasses notFoundClasses) {
        this.this$0 = notFoundClasses;
        super(1);
    }

    @NotNull
    public final ClassDescriptor invoke(@NotNull ClassRequest classRequest) {
        Intrinsics.checkNotNullParameter(classRequest, "<name for destructuring parameter 0>");
        ClassId component1 = classRequest.component1();
        List component2 = classRequest.component2();
        if (component1.isLocal()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unresolved local class: ");
            stringBuilder.append(component1);
            throw new UnsupportedOperationException(stringBuilder.toString());
        }
        ClassDescriptor classDescriptor;
        ClassDescriptor classDescriptor2;
        boolean isNestedClass;
        StorageManager access$getStorageManager$p;
        Name shortClassName;
        Integer num;
        ClassId outerClassId = component1.getOuterClassId();
        if (outerClassId != null) {
            NotFoundClasses notFoundClasses = this.this$0;
            Intrinsics.checkNotNullExpressionValue(outerClassId, "outerClassId");
            classDescriptor = notFoundClasses.getClass(outerClassId, CollectionsKt___CollectionsKt.drop(component2, 1));
            if (classDescriptor != null) {
                classDescriptor2 = classDescriptor;
                isNestedClass = component1.isNestedClass();
                access$getStorageManager$p = this.this$0.storageManager;
                shortClassName = component1.getShortClassName();
                Intrinsics.checkNotNullExpressionValue(shortClassName, "classId.shortClassName");
                num = (Integer) CollectionsKt___CollectionsKt.firstOrNull(component2);
                return new NotFoundClasses$MockClassDescriptor(access$getStorageManager$p, classDescriptor2, shortClassName, isNestedClass, num == null ? num.intValue() : 0);
            }
        }
        Function1 access$getPackageFragments$p = this.this$0.packageFragments;
        FqName packageFqName = component1.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName, "classId.packageFqName");
        classDescriptor = (ClassOrPackageFragmentDescriptor) access$getPackageFragments$p.invoke(packageFqName);
        classDescriptor2 = classDescriptor;
        isNestedClass = component1.isNestedClass();
        access$getStorageManager$p = this.this$0.storageManager;
        shortClassName = component1.getShortClassName();
        Intrinsics.checkNotNullExpressionValue(shortClassName, "classId.shortClassName");
        num = (Integer) CollectionsKt___CollectionsKt.firstOrNull(component2);
        if (num == null) {
        }
        return new NotFoundClasses$MockClassDescriptor(access$getStorageManager$p, classDescriptor2, shortClassName, isNestedClass, num == null ? num.intValue() : 0);
    }
}
