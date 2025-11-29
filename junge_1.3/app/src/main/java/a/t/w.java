package a.t;

import android.os.Build;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1461a = true;

    public static v a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new u(viewGroup) : (t) z.c(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.view.ViewGroup r8, boolean r9) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L_0x000b
            r8.suppressLayout(r9)
            goto L_0x00d7
        L_0x000b:
            r1 = 18
            r2 = 0
            if (r0 < r1) goto L_0x001d
            boolean r0 = a.t.w.f1461a
            if (r0 == 0) goto L_0x00d7
            r8.suppressLayout(r9)     // Catch: NoSuchMethodError -> 0x0019
            goto L_0x00d7
        L_0x0019:
            a.t.w.f1461a = r2
            goto L_0x00d7
        L_0x001d:
            android.animation.LayoutTransition r0 = a.t.y.f1462a
            r1 = 1
            r3 = 0
            if (r0 != 0) goto L_0x0044
            a.t.x r0 = new a.t.x
            r0.<init>()
            a.t.y.f1462a = r0
            r4 = 2
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = a.t.y.f1462a
            r0.setAnimator(r2, r3)
            android.animation.LayoutTransition r0 = a.t.y.f1462a
            r0.setAnimator(r1, r3)
            android.animation.LayoutTransition r0 = a.t.y.f1462a
            r4 = 3
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = a.t.y.f1462a
            r4 = 4
            r0.setAnimator(r4, r3)
        L_0x0044:
            r0 = 2131296593(0x7f090151, float:1.8211107E38)
            java.lang.String r4 = "ViewGroupUtilsApi14"
            if (r9 == 0) goto L_0x008f
            android.animation.LayoutTransition r9 = r8.getLayoutTransition()
            if (r9 == 0) goto L_0x008c
            boolean r3 = r9.isRunning()
            if (r3 == 0) goto L_0x0085
            boolean r3 = a.t.y.f1466e
            java.lang.String r5 = "Failed to access cancel method by reflection"
            if (r3 != 0) goto L_0x0072
            java.lang.Class<android.animation.LayoutTransition> r3 = android.animation.LayoutTransition.class
            java.lang.String r6 = "cancel"
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch: NoSuchMethodException -> 0x006d
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r6, r7)     // Catch: NoSuchMethodException -> 0x006d
            a.t.y.f1465d = r3     // Catch: NoSuchMethodException -> 0x006d
            r3.setAccessible(r1)     // Catch: NoSuchMethodException -> 0x006d
            goto L_0x0070
        L_0x006d:
            android.util.Log.i(r4, r5)
        L_0x0070:
            a.t.y.f1466e = r1
        L_0x0072:
            java.lang.reflect.Method r1 = a.t.y.f1465d
            if (r1 == 0) goto L_0x0085
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: InvocationTargetException -> 0x007c, IllegalAccessException -> 0x0082
            r1.invoke(r9, r2)     // Catch: InvocationTargetException -> 0x007c, IllegalAccessException -> 0x0082
            goto L_0x0085
        L_0x007c:
            java.lang.String r1 = "Failed to invoke cancel method by reflection"
            android.util.Log.i(r4, r1)
            goto L_0x0085
        L_0x0082:
            android.util.Log.i(r4, r5)
        L_0x0085:
            android.animation.LayoutTransition r1 = a.t.y.f1462a
            if (r9 == r1) goto L_0x008c
            r8.setTag(r0, r9)
        L_0x008c:
            android.animation.LayoutTransition r9 = a.t.y.f1462a
            goto L_0x00d4
        L_0x008f:
            r8.setLayoutTransition(r3)
            boolean r9 = a.t.y.f1464c
            if (r9 != 0) goto L_0x00ab
            java.lang.Class<android.view.ViewGroup> r9 = android.view.ViewGroup.class
            java.lang.String r5 = "mLayoutSuppressed"
            java.lang.reflect.Field r9 = r9.getDeclaredField(r5)     // Catch: NoSuchFieldException -> 0x00a4
            a.t.y.f1463b = r9     // Catch: NoSuchFieldException -> 0x00a4
            r9.setAccessible(r1)     // Catch: NoSuchFieldException -> 0x00a4
            goto L_0x00a9
        L_0x00a4:
            java.lang.String r9 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r4, r9)
        L_0x00a9:
            a.t.y.f1464c = r1
        L_0x00ab:
            java.lang.reflect.Field r9 = a.t.y.f1463b
            if (r9 == 0) goto L_0x00c4
            boolean r9 = r9.getBoolean(r8)     // Catch: IllegalAccessException -> 0x00bf
            if (r9 == 0) goto L_0x00bd
            java.lang.reflect.Field r1 = a.t.y.f1463b     // Catch: IllegalAccessException -> 0x00bb
            r1.setBoolean(r8, r2)     // Catch: IllegalAccessException -> 0x00bb
            goto L_0x00bd
        L_0x00bb:
            r2 = r9
            goto L_0x00bf
        L_0x00bd:
            r2 = r9
            goto L_0x00c4
        L_0x00bf:
            java.lang.String r9 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r4, r9)
        L_0x00c4:
            if (r2 == 0) goto L_0x00c9
            r8.requestLayout()
        L_0x00c9:
            java.lang.Object r9 = r8.getTag(r0)
            android.animation.LayoutTransition r9 = (android.animation.LayoutTransition) r9
            if (r9 == 0) goto L_0x00d7
            r8.setTag(r0, r3)
        L_0x00d4:
            r8.setLayoutTransition(r9)
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.t.w.b(android.view.ViewGroup, boolean):void");
    }
}
