package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2 */
/* loaded from: classes12.dex */
public final class C9213x39a25915 extends Lambda implements Function0<CompositePackageFragmentProvider> {
    final /* synthetic */ ModuleDescriptorImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9213x39a25915(ModuleDescriptorImpl moduleDescriptorImpl) {
        super(0);
        this.this$0 = moduleDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final CompositePackageFragmentProvider invoke() {
        ModuleDependencies moduleDependencies;
        String id;
        int collectionSizeOrDefault;
        PackageFragmentProvider packageFragmentProvider;
        boolean isInitialized;
        String id2;
        String id3;
        String id4;
        moduleDependencies = this.this$0.dependencies;
        if (moduleDependencies != null) {
            List<ModuleDescriptorImpl> allDependencies = moduleDependencies.getAllDependencies();
            boolean contains = allDependencies.contains(this.this$0);
            if (!_Assertions.ENABLED || contains) {
                for (ModuleDescriptorImpl moduleDescriptorImpl : allDependencies) {
                    isInitialized = moduleDescriptorImpl.isInitialized();
                    if (_Assertions.ENABLED && !isInitialized) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Dependency module ");
                        id2 = moduleDescriptorImpl.getId();
                        sb.append(id2);
                        sb.append(" was not initialized by the time contents of dependent module ");
                        id3 = this.this$0.getId();
                        sb.append(id3);
                        sb.append(" were queried");
                        throw new AssertionError(sb.toString());
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(allDependencies, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (ModuleDescriptorImpl moduleDescriptorImpl2 : allDependencies) {
                    packageFragmentProvider = moduleDescriptorImpl2.packageFragmentProviderForModuleContent;
                    Intrinsics.checkNotNull(packageFragmentProvider);
                    arrayList.add(packageFragmentProvider);
                }
                return new CompositePackageFragmentProvider(arrayList);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Module ");
            id4 = this.this$0.getId();
            sb2.append(id4);
            sb2.append(" is not contained in his own dependencies, this is probably a misconfiguration");
            throw new AssertionError(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Dependencies of module ");
        id = this.this$0.getId();
        sb3.append(id);
        sb3.append(" were not set before querying module content");
        throw new AssertionError(sb3.toString());
    }
}
