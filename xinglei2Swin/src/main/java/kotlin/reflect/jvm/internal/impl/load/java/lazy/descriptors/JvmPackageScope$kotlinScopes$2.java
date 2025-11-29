package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import org.jetbrains.annotations.NotNull;

final class JvmPackageScope$kotlinScopes$2 extends Lambda implements Function0<MemberScope[]> {
    final /* synthetic */ JvmPackageScope this$0;

    JvmPackageScope$kotlinScopes$2(JvmPackageScope jvmPackageScope) {
        this.this$0 = jvmPackageScope;
        super(0);
    }

    @NotNull
    public final MemberScope[] invoke() {
        Iterable<KotlinJvmBinaryClass> values = this.this$0.packageFragment.getBinaryClasses$descriptors_jvm().values();
        Iterable arrayList = new ArrayList();
        for (KotlinJvmBinaryClass createKotlinPackagePartScope : values) {
            MemberScope createKotlinPackagePartScope2 = this.this$0.c.getComponents().getDeserializedDescriptorResolver().createKotlinPackagePartScope(this.this$0.packageFragment, createKotlinPackagePartScope);
            if (createKotlinPackagePartScope2 != null) {
                arrayList.add(createKotlinPackagePartScope2);
            }
        }
        Object[] toArray = ScopeUtilsKt.listOfNonEmptyScopes(arrayList).toArray(new MemberScope[0]);
        if (toArray != null) {
            return (MemberScope[]) toArray;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
