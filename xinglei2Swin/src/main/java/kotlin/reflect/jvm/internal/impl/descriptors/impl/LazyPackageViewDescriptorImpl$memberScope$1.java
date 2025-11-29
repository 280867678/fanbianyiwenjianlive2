package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope.Companion;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope.Empty;
import org.jetbrains.annotations.NotNull;

final class LazyPackageViewDescriptorImpl$memberScope$1 extends Lambda implements Function0<MemberScope> {
    final /* synthetic */ LazyPackageViewDescriptorImpl this$0;

    LazyPackageViewDescriptorImpl$memberScope$1(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        this.this$0 = lazyPackageViewDescriptorImpl;
        super(0);
    }

    @NotNull
    public final MemberScope invoke() {
        if (this.this$0.getFragments().isEmpty()) {
            return Empty.INSTANCE;
        }
        Iterable<PackageFragmentDescriptor> fragments = this.this$0.getFragments();
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(fragments, 10));
        for (PackageFragmentDescriptor memberScope : fragments) {
            arrayList.add(memberScope.getMemberScope());
        }
        Iterable plus = CollectionsKt___CollectionsKt.plus(arrayList, new SubpackagesScope(this.this$0.getModule(), this.this$0.getFqName()));
        Companion companion = ChainedMemberScope.Companion;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("package view scope for ");
        stringBuilder.append(this.this$0.getFqName());
        stringBuilder.append(" in ");
        stringBuilder.append(this.this$0.getModule().getName());
        return companion.create(stringBuilder.toString(), plus);
    }
}
