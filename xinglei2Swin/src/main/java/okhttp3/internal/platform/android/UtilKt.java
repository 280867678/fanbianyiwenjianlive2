package okhttp3.internal.platform.android;

import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"MAX_LOG_LENGTH", "", "androidLog", "", "level", "message", "", "t", "", "okhttp"}, k = 2, mv = {1, 1, 15})
public final class UtilKt {
    private static final int MAX_LOG_LENGTH = 4000;

    public static final void androidLog(int i, @NotNull String str, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        int i2 = 5;
        if (i != 5) {
            i2 = 3;
        }
        if (th != null) {
            i = new StringBuilder();
            i.append(str);
            i.append(IOUtils.LINE_SEPARATOR_UNIX);
            i.append(Log.getStackTraceString(th));
            str = i.toString();
        }
        i = 0;
        th = str.length();
        while (i < th) {
            int min;
            int indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '\n', i, false, 4, null);
            if (indexOf$default == -1) {
                indexOf$default = th;
            }
            while (true) {
                min = Math.min(indexOf$default, i + 4000);
                if (str != null) {
                    i = str.substring(i, min);
                    Intrinsics.checkExpressionValueIsNotNull(i, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i2, "OkHttp", i);
                    if (min >= indexOf$default) {
                        break;
                    }
                    i = min;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            i = min + 1;
        }
    }
}
