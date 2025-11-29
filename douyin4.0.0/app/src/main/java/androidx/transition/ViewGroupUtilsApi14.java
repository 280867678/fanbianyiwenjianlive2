package androidx.transition;

import android.animation.LayoutTransition;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.ae */
/* loaded from: classes.dex */
class ViewGroupUtilsApi14 {

    /* renamed from: a */
    private static final String f8731a = "ViewGroupUtilsApi14";

    /* renamed from: b */
    private static final int f8732b = 4;

    /* renamed from: c */
    private static LayoutTransition f8733c;

    /* renamed from: d */
    private static Field f8734d;

    /* renamed from: e */
    private static boolean f8735e;

    /* renamed from: f */
    private static Method f8736f;

    /* renamed from: g */
    private static boolean f8737g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m35518a(@androidx.annotation.NonNull android.view.ViewGroup r5, boolean r6) {
        /*
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L_0x002a
            androidx.transition.ae$1 r0 = new androidx.transition.ae$1
            r0.<init>()
            androidx.transition.ViewGroupUtilsApi14.f8733c = r0
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r4 = 2
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r0.setAnimator(r2, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r0.setAnimator(r1, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r4 = 3
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r4 = 4
            r0.setAnimator(r4, r3)
        L_0x002a:
            if (r6 == 0) goto L_0x004a
            android.animation.LayoutTransition r6 = r5.getLayoutTransition()
            if (r6 == 0) goto L_0x0044
            boolean r0 = r6.isRunning()
            if (r0 == 0) goto L_0x003b
            m35519a(r6)
        L_0x003b:
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.f8733c
            if (r6 == r0) goto L_0x0044
            int r0 = androidx.transition.C1145R.C1147id.transition_layout_save
            r5.setTag(r0, r6)
        L_0x0044:
            android.animation.LayoutTransition r6 = androidx.transition.ViewGroupUtilsApi14.f8733c
            r5.setLayoutTransition(r6)
            goto L_0x009c
        L_0x004a:
            r5.setLayoutTransition(r3)
            boolean r6 = androidx.transition.ViewGroupUtilsApi14.f8735e
            if (r6 != 0) goto L_0x006a
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            java.lang.String r0 = "mLayoutSuppressed"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r0)     // Catch: NoSuchFieldException -> 0x0061
            androidx.transition.ViewGroupUtilsApi14.f8734d = r6     // Catch: NoSuchFieldException -> 0x0061
            java.lang.reflect.Field r6 = androidx.transition.ViewGroupUtilsApi14.f8734d     // Catch: NoSuchFieldException -> 0x0061
            r6.setAccessible(r1)     // Catch: NoSuchFieldException -> 0x0061
            goto L_0x0068
        L_0x0061:
            java.lang.String r6 = "ViewGroupUtilsApi14"
            java.lang.String r0 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r6, r0)
        L_0x0068:
            androidx.transition.ViewGroupUtilsApi14.f8735e = r1
        L_0x006a:
            java.lang.reflect.Field r6 = androidx.transition.ViewGroupUtilsApi14.f8734d
            if (r6 == 0) goto L_0x0085
            boolean r6 = r6.getBoolean(r5)     // Catch: IllegalAccessException -> 0x007e
            if (r6 == 0) goto L_0x007c
            java.lang.reflect.Field r0 = androidx.transition.ViewGroupUtilsApi14.f8734d     // Catch: IllegalAccessException -> 0x007a
            r0.setBoolean(r5, r2)     // Catch: IllegalAccessException -> 0x007a
            goto L_0x007c
        L_0x007a:
            r2 = r6
            goto L_0x007e
        L_0x007c:
            r2 = r6
            goto L_0x0085
        L_0x007e:
            java.lang.String r6 = "ViewGroupUtilsApi14"
            java.lang.String r0 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r6, r0)
        L_0x0085:
            if (r2 == 0) goto L_0x008a
            r5.requestLayout()
        L_0x008a:
            int r6 = androidx.transition.C1145R.C1147id.transition_layout_save
            java.lang.Object r6 = r5.getTag(r6)
            android.animation.LayoutTransition r6 = (android.animation.LayoutTransition) r6
            if (r6 == 0) goto L_0x009c
            int r0 = androidx.transition.C1145R.C1147id.transition_layout_save
            r5.setTag(r0, r3)
            r5.setLayoutTransition(r6)
        L_0x009c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtilsApi14.m35518a(android.view.ViewGroup, boolean):void");
    }

    /* renamed from: a */
    private static void m35519a(LayoutTransition layoutTransition) {
        if (!f8737g) {
            try {
                f8736f = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                f8736f.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i(f8731a, "Failed to access cancel method by reflection");
            }
            f8737g = true;
        }
        Method method = f8736f;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i(f8731a, "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i(f8731a, "Failed to invoke cancel method by reflection");
            }
        }
    }

    private ViewGroupUtilsApi14() {
    }
}
