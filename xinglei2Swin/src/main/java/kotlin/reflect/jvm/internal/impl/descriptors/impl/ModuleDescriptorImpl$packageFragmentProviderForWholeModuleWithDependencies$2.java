package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import org.jetbrains.annotations.NotNull;

final class ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2 extends Lambda implements Function0<CompositePackageFragmentProvider> {
    final /* synthetic */ ModuleDescriptorImpl this$0;

    ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2(ModuleDescriptorImpl moduleDescriptorImpl) {
        this.this$0 = moduleDescriptorImpl;
        super(0);
    }

    @NotNull
    public final CompositePackageFragmentProvider invoke() {
        ModuleDependencies access$getDependencies$p = this.this$0.dependencies;
        StringBuilder stringBuilder;
        if (access$getDependencies$p != null) {
            Iterable<ModuleDescriptorImpl> allDependencies = access$getDependencies$p.getAllDependencies();
            boolean contains = allDependencies.contains(this.this$0);
            if (_Assertions.ENABLED) {
                if (!contains) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Module ");
                    stringBuilder.append(this.this$0.getId());
                    stringBuilder.append(" is not contained in his own dependencies, this is probably a misconfiguration");
                    throw new AssertionError(stringBuilder.toString());
                }
            }
            for (ModuleDescriptorImpl moduleDescriptorImpl : allDependencies) {
                boolean access$isInitialized$p = moduleDescriptorImpl.isInitialized();
                if (_Assertions.ENABLED) {
                    if (!access$isInitialized$p) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Dependency module ");
                        stringBuilder.append(moduleDescriptorImpl.getId());
                        stringBuilder.append(" was not initialized by the time contents of dependent module ");
                        stringBuilder.append(this.this$0.getId());
                        stringBuilder.append(" were queried");
                        throw new AssertionError(stringBuilder.toString());
                    }
                }
            }
            Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allDependencies, 10));
            for (ModuleDescriptorImpl moduleDescriptorImpl2 : allDependencies) {
                PackageFragmentProvider access$getPackageFragmentProviderForModuleContent$p = moduleDescriptorImpl2.packageFragmentProviderForModuleContent;
                Intrinsics.checkNotNull(access$getPackageFragmentProviderForModuleContent$p);
                arrayList.add(access$getPackageFragmentProviderForModuleContent$p);
            }
            return new CompositePackageFragmentProvider(arrayList);
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Dependencies of module ");
        stringBuilder.append(this.this$0.getId());
        stringBuilder.append(" were not set before querying module content");
        throw new AssertionError(stringBuilder.toString());
    }
}
