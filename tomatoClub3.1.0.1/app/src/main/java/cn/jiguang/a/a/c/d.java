package cn.jiguang.a.a.c;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {
    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: IndexOutOfBoundsException -> 0x0049
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public static java.util.ArrayList<cn.jiguang.a.a.c.h> a(android.content.Context r6, boolean r7) {
        /*
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.getPackageManager()
            r0 = move-result
            r1 = 0
            r0.getInstalledPackages(r1)
            r0 = move-result
            r0.size()
            r2 = move-result
            if (r1 >= r2) goto L49
            r0.get(r1)
            r2 = move-result
            android.content.pm.PackageInfo r2 = (android.content.pm.PackageInfo) r2
            cn.jiguang.a.a.c.h r3 = new cn.jiguang.a.a.c.h
            r3.<init>()
            android.content.pm.ApplicationInfo r4 = r2.applicationInfo
            r6.getPackageManager()
            r5 = move-result
            r4.loadLabel(r5)
            r4 = move-result
            r4.toString()
            r4 = move-result
            r3.a = r4
            java.lang.String r4 = r2.packageName
            r3.b = r4
            java.lang.String r4 = r2.versionName
            r3.c = r4
            int r4 = r2.versionCode
            r3.d = r4
            android.content.pm.ApplicationInfo r2 = r2.applicationInfo
            cn.jiguang.g.d.a(r2)
            r2 = move-result
            r3.e = r2
            r7.add(r3)
            int r1 = r1 + 1
            goto Le
        L49:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.a.a.c.d.a(android.content.Context, boolean):java.util.ArrayList");
    }

    public static String[] a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONArray b(Context context) {
        ArrayList<h> a = a(context, true);
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<h> it2 = a.iterator();
            while (it2.hasNext()) {
                h next = it2.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", next.a);
                jSONObject.put("pkg", next.b);
                jSONObject.put("ver_name", next.c);
                jSONObject.put("ver_code", next.d);
                jSONObject.put("install_type", next.e);
                jSONArray.put(jSONObject);
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }
}
