package androidx.core.util;

import android.util.Half;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\b¨\u0006\u0006"}, d2 = {"toHalf", "Landroid/util/Half;", "", "", "", "", "core-ktx_release"}, k = 2, mv = {1, 1, 10})
public final class HalfKt {
    @RequiresApi(26)
    @NotNull
    public static final Half toHalf(short s) {
        s = Half.valueOf(s);
        Intrinsics.checkExpressionValueIsNotNull(s, "Half.valueOf(this)");
        return s;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half toHalf(float f) {
        f = Half.valueOf(f);
        Intrinsics.checkExpressionValueIsNotNull(f, "Half.valueOf(this)");
        return f;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half toHalf(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$receiver");
        str = Half.valueOf(str);
        Intrinsics.checkExpressionValueIsNotNull(str, "Half.valueOf(this)");
        return str;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half toHalf(double d) {
        d = Half.valueOf((float) d);
        Intrinsics.checkExpressionValueIsNotNull(d, "Half.valueOf(this)");
        return d;
    }
}
