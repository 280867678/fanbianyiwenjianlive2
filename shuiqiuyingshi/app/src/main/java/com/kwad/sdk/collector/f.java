package com.kwad.sdk.collector;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.kwad.sdk.utils.ag;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class f {
    public static JSONArray a(Context context) {
        List<g> c = c(context);
        c.add(b(context));
        return g.a(c);
    }

    private static g b(Context context) {
        boolean a2 = ag.a(context);
        com.kwad.sdk.core.d.b.a("InfoCollector", "queryAccessibilityServicePermission result: " + a2);
        return new g("android.permission.BIND_ACCESSIBILITY_SERVICE", a2 ? g.f3138b : g.c);
    }

    private static List<g> c(Context context) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        if (context == null) {
            return arrayList;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo != null && (strArr = packageInfo.requestedPermissions) != null) {
                for (String str : strArr) {
                    int a2 = ag.a(context, str);
                    arrayList.add(new g(str, a2 == 0 ? g.f3138b : a2 == -1 ? g.c : g.f3137a));
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            com.kwad.sdk.core.d.b.a(e);
            return arrayList;
        }
    }
}
