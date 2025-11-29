package com.yanzhenjie.permission.checker;

import android.content.Context;
import java.util.List;

public final class DoubleChecker implements PermissionChecker {
    private static final PermissionChecker STANDARD_CHECKER = new StandardChecker();
    private static final PermissionChecker STRICT_CHECKER = new StrictChecker();

    public boolean hasPermission(Context context, String... strArr) {
        return (!STRICT_CHECKER.hasPermission(context, strArr) || STANDARD_CHECKER.hasPermission(context, strArr) == null) ? null : true;
    }

    public boolean hasPermission(Context context, List<String> list) {
        return (!STRICT_CHECKER.hasPermission(context, (List) list) || STANDARD_CHECKER.hasPermission(context, (List) list) == null) ? null : true;
    }
}
