package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.seven.movie.common.utils.IOUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

final class ClassMapperLite$map$1$1 extends Lambda implements Function2<String, String, Unit> {
    final /* synthetic */ Map $this_apply;

    ClassMapperLite$map$1$1(Map map) {
        this.$this_apply = map;
        super(2);
    }

    public final void invoke(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "kotlinSimpleName");
        Intrinsics.checkNotNullParameter(str2, "javaInternalName");
        Map map = this.$this_apply;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ClassMapperLite.kotlin);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(Matrix.MATRIX_TYPE_RANDOM_LT);
        stringBuilder.append(str2);
        stringBuilder.append(';');
        map.put(str, stringBuilder.toString());
    }
}
