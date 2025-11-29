package androidx.transition;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
class ViewUtilsApi21 extends ViewUtilsApi19 {
    private static boolean sTryHiddenSetAnimationMatrix = true;
    private static boolean sTryHiddenTransformMatrixToGlobal = true;
    private static boolean sTryHiddenTransformMatrixToLocal = true;

    ViewUtilsApi21() {
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void transformMatrixToGlobal(@androidx.annotation.NonNull android.view.View r2, @androidx.annotation.NonNull android.graphics.Matrix r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenTransformMatrixToGlobal;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r2.transformMatrixToGlobal(r3);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r2 = 0;
        sTryHiddenTransformMatrixToGlobal = r2;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi21.transformMatrixToGlobal(android.view.View, android.graphics.Matrix):void");
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void transformMatrixToLocal(@androidx.annotation.NonNull android.view.View r2, @androidx.annotation.NonNull android.graphics.Matrix r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenTransformMatrixToLocal;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r2.transformMatrixToLocal(r3);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r2 = 0;
        sTryHiddenTransformMatrixToLocal = r2;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi21.transformMatrixToLocal(android.view.View, android.graphics.Matrix):void");
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void setAnimationMatrix(@androidx.annotation.NonNull android.view.View r2, @androidx.annotation.Nullable android.graphics.Matrix r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenSetAnimationMatrix;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r2.setAnimationMatrix(r3);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r2 = 0;
        sTryHiddenSetAnimationMatrix = r2;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi21.setAnimationMatrix(android.view.View, android.graphics.Matrix):void");
    }
}
