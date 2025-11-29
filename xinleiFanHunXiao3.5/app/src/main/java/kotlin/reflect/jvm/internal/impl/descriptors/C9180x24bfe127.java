package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2 */
/* loaded from: classes12.dex */
final class C9180x24bfe127 extends Lambda implements Function1<ClassId, Integer> {
    public static final C9180x24bfe127 INSTANCE = new C9180x24bfe127();

    C9180x24bfe127() {
        super(1);
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final int invoke2(@NotNull ClassId it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return 0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(ClassId classId) {
        return Integer.valueOf(invoke2(classId));
    }
}
