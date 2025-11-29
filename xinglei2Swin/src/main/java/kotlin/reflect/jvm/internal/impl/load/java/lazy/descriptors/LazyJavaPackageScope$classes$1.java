package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder.Request;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope.KotlinClassLookupResult.Found;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope.KotlinClassLookupResult.NotFound;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder.Result;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder.Result.ClassFileContent;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LazyJavaPackageScope$classes$1 extends Lambda implements Function1<LazyJavaPackageScope$FindClassRequest, ClassDescriptor> {
    final /* synthetic */ LazyJavaResolverContext $c;
    final /* synthetic */ LazyJavaPackageScope this$0;

    LazyJavaPackageScope$classes$1(LazyJavaPackageScope lazyJavaPackageScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.this$0 = lazyJavaPackageScope;
        this.$c = lazyJavaResolverContext;
        super(1);
    }

    @Nullable
    public final ClassDescriptor invoke(@NotNull LazyJavaPackageScope$FindClassRequest lazyJavaPackageScope$FindClassRequest) {
        Result findKotlinClassOrContent;
        Intrinsics.checkNotNullParameter(lazyJavaPackageScope$FindClassRequest, "request");
        ClassId classId = new ClassId(this.this$0.getOwnerDescriptor().getFqName(), lazyJavaPackageScope$FindClassRequest.getName());
        if (lazyJavaPackageScope$FindClassRequest.getJavaClass() != null) {
            findKotlinClassOrContent = r0.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(lazyJavaPackageScope$FindClassRequest.getJavaClass());
        } else {
            findKotlinClassOrContent = r0.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(classId);
        }
        ClassDescriptor classDescriptor = null;
        KotlinJvmBinaryClass toKotlinJvmBinaryClass = findKotlinClassOrContent != null ? findKotlinClassOrContent.toKotlinJvmBinaryClass() : null;
        ClassId classId2 = toKotlinJvmBinaryClass != null ? toKotlinJvmBinaryClass.getClassId() : null;
        if (classId2 != null && (classId2.isNestedClass() || classId2.isLocal())) {
            return null;
        }
        LazyJavaPackageScope$KotlinClassLookupResult access$resolveKotlinBinaryClass = LazyJavaPackageScope.access$resolveKotlinBinaryClass(r0.this$0, toKotlinJvmBinaryClass);
        if (access$resolveKotlinBinaryClass instanceof Found) {
            classDescriptor = ((Found) access$resolveKotlinBinaryClass).getDescriptor();
        } else if (!(access$resolveKotlinBinaryClass instanceof SyntheticClass)) {
            if (access$resolveKotlinBinaryClass instanceof NotFound) {
                JavaClass javaClass = lazyJavaPackageScope$FindClassRequest.getJavaClass();
                if (javaClass == null) {
                    byte[] content;
                    JavaClassFinder finder = r0.$c.getComponents().getFinder();
                    if (findKotlinClassOrContent != null) {
                        if (!(findKotlinClassOrContent instanceof ClassFileContent)) {
                            findKotlinClassOrContent = null;
                        }
                        ClassFileContent classFileContent = (ClassFileContent) findKotlinClassOrContent;
                        if (classFileContent != null) {
                            content = classFileContent.getContent();
                            javaClass = finder.findClass(new Request(classId, content, null, 4, null));
                        }
                    }
                    content = null;
                    javaClass = finder.findClass(new Request(classId, content, null, 4, null));
                }
                JavaClass javaClass2 = javaClass;
                if ((javaClass2 != null ? javaClass2.getLightClassOriginKind() : null) != LightClassOriginKind.BINARY) {
                    FqName fqName = javaClass2 != null ? javaClass2.getFqName() : null;
                    if (!(fqName == null || fqName.isRoot())) {
                        if ((Intrinsics.areEqual(fqName.parent(), r0.this$0.getOwnerDescriptor().getFqName()) ^ 1) == 0) {
                            JavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(r0.$c, r0.this$0.getOwnerDescriptor(), javaClass2, null, 8, null);
                            r0.$c.getComponents().getJavaClassesTracker().reportClass(lazyJavaClassDescriptor);
                            classDescriptor = lazyJavaClassDescriptor;
                        }
                    }
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't find kotlin binary class for light class created by kotlin binary file\n");
                    stringBuilder.append("JavaClass: ");
                    stringBuilder.append(javaClass2);
                    stringBuilder.append('\n');
                    stringBuilder.append("ClassId: ");
                    stringBuilder.append(classId);
                    stringBuilder.append('\n');
                    stringBuilder.append("findKotlinClass(JavaClass) = ");
                    stringBuilder.append(KotlinClassFinderKt.findKotlinClass(r0.$c.getComponents().getKotlinClassFinder(), javaClass2));
                    stringBuilder.append('\n');
                    stringBuilder.append("findKotlinClass(ClassId) = ");
                    stringBuilder.append(KotlinClassFinderKt.findKotlinClass(r0.$c.getComponents().getKotlinClassFinder(), classId));
                    stringBuilder.append('\n');
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        return classDescriptor;
    }
}
