package androidx.transition;

import android.os.Build.VERSION;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

class ViewGroupUtils {
    private static Method sGetChildDrawingOrderMethod = null;
    private static boolean sGetChildDrawingOrderMethodFetched = false;
    private static boolean sTryHiddenSuppressLayout = true;

    static ViewGroupOverlayImpl getOverlay(@NonNull ViewGroup viewGroup) {
        if (VERSION.SDK_INT >= 18) {
            return new ViewGroupOverlayApi18(viewGroup);
        }
        return ViewGroupOverlayApi14.createFrom(viewGroup);
    }

    static void suppressLayout(@NonNull ViewGroup viewGroup, boolean z) {
        int i = VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            hiddenSuppressLayout(viewGroup, z);
        } else {
            ViewGroupUtilsApi14.suppressLayout(viewGroup, z);
        }
    }

    @androidx.annotation.RequiresApi(18)
    @android.annotation.SuppressLint({"NewApi"})
    private static void hiddenSuppressLayout(@androidx.annotation.NonNull android.view.ViewGroup r1, boolean r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = sTryHiddenSuppressLayout;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r1.suppressLayout(r2);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r1 = 0;
        sTryHiddenSuppressLayout = r1;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtils.hiddenSuppressLayout(android.view.ViewGroup, boolean):void");
    }

    static int getChildDrawingOrder(@androidx.annotation.NonNull android.view.ViewGroup r7, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r7 = r7.getChildDrawingOrder(r8);
        return r7;
    L_0x000b:
        r0 = sGetChildDrawingOrderMethodFetched;
        r1 = 0;
        r2 = 2;
        r3 = 1;
        if (r0 != 0) goto L_0x002d;
    L_0x0012:
        r0 = android.view.ViewGroup.class;	 Catch:{ NoSuchMethodException -> 0x002b }
        r4 = "getChildDrawingOrder";	 Catch:{ NoSuchMethodException -> 0x002b }
        r5 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x002b }
        r6 = java.lang.Integer.TYPE;	 Catch:{ NoSuchMethodException -> 0x002b }
        r5[r1] = r6;	 Catch:{ NoSuchMethodException -> 0x002b }
        r6 = java.lang.Integer.TYPE;	 Catch:{ NoSuchMethodException -> 0x002b }
        r5[r3] = r6;	 Catch:{ NoSuchMethodException -> 0x002b }
        r0 = r0.getDeclaredMethod(r4, r5);	 Catch:{ NoSuchMethodException -> 0x002b }
        sGetChildDrawingOrderMethod = r0;	 Catch:{ NoSuchMethodException -> 0x002b }
        r0 = sGetChildDrawingOrderMethod;	 Catch:{ NoSuchMethodException -> 0x002b }
        r0.setAccessible(r3);	 Catch:{ NoSuchMethodException -> 0x002b }
    L_0x002b:
        sGetChildDrawingOrderMethodFetched = r3;
    L_0x002d:
        r0 = sGetChildDrawingOrderMethod;
        if (r0 == 0) goto L_0x004e;
    L_0x0031:
        r2 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r4 = r7.getChildCount();	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r2[r1] = r4;	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r1 = java.lang.Integer.valueOf(r8);	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r2[r3] = r1;	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r7 = r0.invoke(r7, r2);	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r7 = (java.lang.Integer) r7;	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        r7 = r7.intValue();	 Catch:{ IllegalAccessException -> 0x004e, IllegalAccessException -> 0x004e }
        return r7;
    L_0x004e:
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtils.getChildDrawingOrder(android.view.ViewGroup, int):int");
    }

    private ViewGroupUtils() {
    }
}
