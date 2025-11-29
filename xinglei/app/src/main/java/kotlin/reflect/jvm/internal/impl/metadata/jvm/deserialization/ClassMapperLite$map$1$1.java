package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.seven.movie.common.utils.IOUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
final class ClassMapperLite$map$1$1 extends Lambda implements Function2<String, String, Unit> {
    final /* synthetic */ Map $this_apply;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassMapperLite$map$1$1(Map map) {
        super(2);
        this.$this_apply = map;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String kotlinSimpleName, @NotNull String javaInternalName) {
        String str;
        Intrinsics.checkNotNullParameter(kotlinSimpleName, "kotlinSimpleName");
        Intrinsics.checkNotNullParameter(javaInternalName, "javaInternalName");
        Map map = this.$this_apply;
        StringBuilder sb = new StringBuilder();
        ClassMapperLite classMapperLite = ClassMapperLite.INSTANCE;
        str = ClassMapperLite.f160kotlin;
        sb.append(str);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(kotlinSimpleName);
        String sb2 = sb.toString();
        map.put(sb2, Matrix.MATRIX_TYPE_RANDOM_LT + javaInternalName + ';');
    }
}
