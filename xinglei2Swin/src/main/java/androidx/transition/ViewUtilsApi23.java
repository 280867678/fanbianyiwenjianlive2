package androidx.transition;

import androidx.annotation.RequiresApi;

@RequiresApi(23)
class ViewUtilsApi23 extends ViewUtilsApi22 {
    private static boolean sTryHiddenSetTransitionVisibility = true;

    ViewUtilsApi23() {
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void setTransitionVisibility(@androidx.annotation.NonNull android.view.View r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 28;
        if (r0 != r1) goto L_0x000a;
    L_0x0006:
        super.setTransitionVisibility(r3, r4);
        goto L_0x0015;
    L_0x000a:
        r0 = sTryHiddenSetTransitionVisibility;
        if (r0 == 0) goto L_0x0015;
    L_0x000e:
        r3.setTransitionVisibility(r4);	 Catch:{ NoSuchMethodError -> 0x0012 }
        goto L_0x0015;
    L_0x0012:
        r3 = 0;
        sTryHiddenSetTransitionVisibility = r3;
    L_0x0015:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi23.setTransitionVisibility(android.view.View, int):void");
    }
}
