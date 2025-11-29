package androidx.transition;

import android.animation.LayoutTransition;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class ViewGroupUtilsApi14 {
    private static final int LAYOUT_TRANSITION_CHANGING = 4;
    private static final String TAG = "ViewGroupUtilsApi14";
    private static Method sCancelMethod;
    private static boolean sCancelMethodFetched;
    private static LayoutTransition sEmptyLayoutTransition;
    private static Field sLayoutSuppressedField;
    private static boolean sLayoutSuppressedFieldFetched;

    static void suppressLayout(@androidx.annotation.NonNull android.view.ViewGroup r5, boolean r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = sEmptyLayoutTransition;
        r1 = 1;
        r2 = 0;
        r3 = 0;
        if (r0 != 0) goto L_0x002a;
    L_0x0007:
        r0 = new androidx.transition.ViewGroupUtilsApi14$1;
        r0.<init>();
        sEmptyLayoutTransition = r0;
        r0 = sEmptyLayoutTransition;
        r4 = 2;
        r0.setAnimator(r4, r3);
        r0 = sEmptyLayoutTransition;
        r0.setAnimator(r2, r3);
        r0 = sEmptyLayoutTransition;
        r0.setAnimator(r1, r3);
        r0 = sEmptyLayoutTransition;
        r4 = 3;
        r0.setAnimator(r4, r3);
        r0 = sEmptyLayoutTransition;
        r4 = 4;
        r0.setAnimator(r4, r3);
    L_0x002a:
        if (r6 == 0) goto L_0x004a;
    L_0x002c:
        r6 = r5.getLayoutTransition();
        if (r6 == 0) goto L_0x0044;
    L_0x0032:
        r0 = r6.isRunning();
        if (r0 == 0) goto L_0x003b;
    L_0x0038:
        cancelLayoutTransition(r6);
    L_0x003b:
        r0 = sEmptyLayoutTransition;
        if (r6 == r0) goto L_0x0044;
    L_0x003f:
        r0 = androidx.transition.R.id.transition_layout_save;
        r5.setTag(r0, r6);
    L_0x0044:
        r6 = sEmptyLayoutTransition;
        r5.setLayoutTransition(r6);
        goto L_0x009a;
    L_0x004a:
        r5.setLayoutTransition(r3);
        r6 = sLayoutSuppressedFieldFetched;
        r0 = "ViewGroupUtilsApi14";
        if (r6 != 0) goto L_0x006a;
    L_0x0053:
        r6 = android.view.ViewGroup.class;	 Catch:{ NoSuchFieldException -> 0x0063 }
        r4 = "mLayoutSuppressed";	 Catch:{ NoSuchFieldException -> 0x0063 }
        r6 = r6.getDeclaredField(r4);	 Catch:{ NoSuchFieldException -> 0x0063 }
        sLayoutSuppressedField = r6;	 Catch:{ NoSuchFieldException -> 0x0063 }
        r6 = sLayoutSuppressedField;	 Catch:{ NoSuchFieldException -> 0x0063 }
        r6.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0063 }
        goto L_0x0068;
    L_0x0063:
        r6 = "Failed to access mLayoutSuppressed field by reflection";
        android.util.Log.i(r0, r6);
    L_0x0068:
        sLayoutSuppressedFieldFetched = r1;
    L_0x006a:
        r6 = sLayoutSuppressedField;
        if (r6 == 0) goto L_0x0083;
    L_0x006e:
        r6 = r6.getBoolean(r5);	 Catch:{ IllegalAccessException -> 0x007e }
        if (r6 == 0) goto L_0x007c;
    L_0x0074:
        r1 = sLayoutSuppressedField;	 Catch:{ IllegalAccessException -> 0x007a }
        r1.setBoolean(r5, r2);	 Catch:{ IllegalAccessException -> 0x007a }
        goto L_0x007c;
    L_0x007a:
        r2 = r6;
        goto L_0x007e;
    L_0x007c:
        r2 = r6;
        goto L_0x0083;
    L_0x007e:
        r6 = "Failed to get mLayoutSuppressed field by reflection";
        android.util.Log.i(r0, r6);
    L_0x0083:
        if (r2 == 0) goto L_0x0088;
    L_0x0085:
        r5.requestLayout();
    L_0x0088:
        r6 = androidx.transition.R.id.transition_layout_save;
        r6 = r5.getTag(r6);
        r6 = (android.animation.LayoutTransition) r6;
        if (r6 == 0) goto L_0x009a;
    L_0x0092:
        r0 = androidx.transition.R.id.transition_layout_save;
        r5.setTag(r0, r3);
        r5.setLayoutTransition(r6);
    L_0x009a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtilsApi14.suppressLayout(android.view.ViewGroup, boolean):void");
    }

    private static void cancelLayoutTransition(android.animation.LayoutTransition r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = sCancelMethodFetched;
        r1 = "Failed to access cancel method by reflection";
        r2 = 0;
        r3 = "ViewGroupUtilsApi14";
        if (r0 != 0) goto L_0x0021;
    L_0x0009:
        r0 = 1;
        r4 = android.animation.LayoutTransition.class;	 Catch:{ NoSuchMethodException -> 0x001c }
        r5 = "cancel";	 Catch:{ NoSuchMethodException -> 0x001c }
        r6 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x001c }
        r4 = r4.getDeclaredMethod(r5, r6);	 Catch:{ NoSuchMethodException -> 0x001c }
        sCancelMethod = r4;	 Catch:{ NoSuchMethodException -> 0x001c }
        r4 = sCancelMethod;	 Catch:{ NoSuchMethodException -> 0x001c }
        r4.setAccessible(r0);	 Catch:{ NoSuchMethodException -> 0x001c }
        goto L_0x001f;
    L_0x001c:
        android.util.Log.i(r3, r1);
    L_0x001f:
        sCancelMethodFetched = r0;
    L_0x0021:
        r0 = sCancelMethod;
        if (r0 == 0) goto L_0x0034;
    L_0x0025:
        r2 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x0031, InvocationTargetException -> 0x002b }
        r0.invoke(r7, r2);	 Catch:{ IllegalAccessException -> 0x0031, InvocationTargetException -> 0x002b }
        goto L_0x0034;
    L_0x002b:
        r7 = "Failed to invoke cancel method by reflection";
        android.util.Log.i(r3, r7);
        goto L_0x0034;
    L_0x0031:
        android.util.Log.i(r3, r1);
    L_0x0034:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtilsApi14.cancelLayoutTransition(android.animation.LayoutTransition):void");
    }

    private ViewGroupUtilsApi14() {
    }
}
