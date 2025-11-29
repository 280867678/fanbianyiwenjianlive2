package androidx.core.util;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import com.amazonaws.services.s3.internal.Constants;

@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class DebugUtils {
    public static void buildShortClassTag(Object obj, StringBuilder stringBuilder) {
        if (obj == null) {
            stringBuilder.append(Constants.NULL_VERSION_ID);
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName == null || simpleName.length() <= 0) {
            simpleName = obj.getClass().getName();
            int lastIndexOf = simpleName.lastIndexOf(46);
            if (lastIndexOf > 0) {
                simpleName = simpleName.substring(lastIndexOf + 1);
            }
        }
        stringBuilder.append(simpleName);
        stringBuilder.append('{');
        stringBuilder.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    private DebugUtils() {
    }
}
