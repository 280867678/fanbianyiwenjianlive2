package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary$1 */
/* loaded from: classes12.dex */
public final class C9382x21acc51c extends Lambda implements Function1<UnwrappedType, Boolean> {
    public static final C9382x21acc51c INSTANCE = new C9382x21acc51c();

    C9382x21acc51c() {
        super(1);
    }

    public final Boolean invoke(UnwrappedType it2) {
        Intrinsics.checkNotNullExpressionValue(it2, "it");
        return Boolean.valueOf(CapturedTypeConstructorKt.isCaptured(it2));
    }
}
