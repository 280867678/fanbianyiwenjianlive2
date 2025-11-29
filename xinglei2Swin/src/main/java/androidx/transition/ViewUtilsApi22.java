package androidx.transition;

import androidx.annotation.RequiresApi;

@RequiresApi(22)
class ViewUtilsApi22 extends ViewUtilsApi21 {
    private static boolean sTryHiddenSetLeftTopRightBottom = true;

    ViewUtilsApi22() {
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void setLeftTopRightBottom(@androidx.annotation.NonNull android.view.View r2, int r3, int r4, int r5, int r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenSetLeftTopRightBottom;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r2.setLeftTopRightBottom(r3, r4, r5, r6);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r2 = 0;
        sTryHiddenSetLeftTopRightBottom = r2;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi22.setLeftTopRightBottom(android.view.View, int, int, int, int):void");
    }
}
