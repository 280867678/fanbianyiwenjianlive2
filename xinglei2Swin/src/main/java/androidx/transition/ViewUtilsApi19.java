package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
class ViewUtilsApi19 extends ViewUtilsBase {
    private static boolean sTryHiddenTransitionAlpha = true;

    public void clearNonTransitionAlpha(@NonNull View view) {
    }

    public void saveNonTransitionAlpha(@NonNull View view) {
    }

    ViewUtilsApi19() {
    }

    @android.annotation.SuppressLint({"NewApi"})
    public void setTransitionAlpha(@androidx.annotation.NonNull android.view.View r2, float r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenTransitionAlpha;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r2.setTransitionAlpha(r3);	 Catch:{ NoSuchMethodError -> 0x0008 }
        return;
    L_0x0008:
        r0 = 0;
        sTryHiddenTransitionAlpha = r0;
    L_0x000b:
        r2.setAlpha(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi19.setTransitionAlpha(android.view.View, float):void");
    }

    @android.annotation.SuppressLint({"NewApi"})
    public float getTransitionAlpha(@androidx.annotation.NonNull android.view.View r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = sTryHiddenTransitionAlpha;
        if (r0 == 0) goto L_0x000c;
    L_0x0004:
        r2 = r2.getTransitionAlpha();	 Catch:{ NoSuchMethodError -> 0x0009 }
        return r2;
    L_0x0009:
        r0 = 0;
        sTryHiddenTransitionAlpha = r0;
    L_0x000c:
        r2 = r2.getAlpha();
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsApi19.getTransitionAlpha(android.view.View):float");
    }
}
