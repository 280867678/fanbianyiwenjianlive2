package androidx.transition;

import java.lang.reflect.Field;

class ImageViewUtils {
    private static Field sDrawMatrixField = null;
    private static boolean sDrawMatrixFieldFetched = false;
    private static boolean sTryHiddenAnimateTransform = true;

    static void animateTransform(@androidx.annotation.NonNull android.widget.ImageView r1, @androidx.annotation.Nullable android.graphics.Matrix r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.transition.ImageViewUtils.animateTransform(android.widget.ImageView, android.graphics.Matrix):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000a;
        r4.animateTransform(r5);
        goto L_0x0075;
        r1 = 0;
        if (r5 != 0) goto L_0x0036;
        r5 = r4.getDrawable();
        if (r5 == 0) goto L_0x0075;
        r0 = r4.getWidth();
        r2 = r4.getPaddingLeft();
        r0 = r0 - r2;
        r2 = r4.getPaddingRight();
        r0 = r0 - r2;
        r2 = r4.getHeight();
        r3 = r4.getPaddingTop();
        r2 = r2 - r3;
        r3 = r4.getPaddingBottom();
        r2 = r2 - r3;
        r5.setBounds(r1, r1, r0, r2);
        r4.invalidate();
        goto L_0x0075;
        r2 = 21;
        if (r0 < r2) goto L_0x003e;
        hiddenAnimateTransform(r4, r5);
        goto L_0x0075;
        r0 = r4.getDrawable();
        if (r0 == 0) goto L_0x0075;
        r2 = r0.getIntrinsicWidth();
        r3 = r0.getIntrinsicHeight();
        r0.setBounds(r1, r1, r2, r3);
        r0 = 0;
        fetchDrawMatrixField();
        r1 = sDrawMatrixField;
        if (r1 == 0) goto L_0x006d;
        r1 = r1.get(r4);
        r1 = (android.graphics.Matrix) r1;
        if (r1 != 0) goto L_0x006a;
        r0 = new android.graphics.Matrix;
        r0.<init>();
        r1 = sDrawMatrixField;
        r1.set(r4, r0);
        goto L_0x006d;
        r0 = r1;
        goto L_0x006d;
        if (r0 == 0) goto L_0x0072;
        r0.set(r5);
        r4.invalidate();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ImageViewUtils.animateTransform(android.widget.ImageView, android.graphics.Matrix):void");
    }

    @androidx.annotation.RequiresApi(21)
    @android.annotation.SuppressLint({"NewApi"})
    private static void hiddenAnimateTransform(@androidx.annotation.NonNull android.widget.ImageView r1, @androidx.annotation.Nullable android.graphics.Matrix r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = sTryHiddenAnimateTransform;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r1.animateTransform(r2);	 Catch:{ NoSuchMethodError -> 0x0008 }
        goto L_0x000b;
    L_0x0008:
        r1 = 0;
        sTryHiddenAnimateTransform = r1;
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ImageViewUtils.hiddenAnimateTransform(android.widget.ImageView, android.graphics.Matrix):void");
    }

    private static void fetchDrawMatrixField() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = sDrawMatrixFieldFetched;
        if (r0 != 0) goto L_0x0016;
    L_0x0004:
        r0 = 1;
        r1 = android.widget.ImageView.class;	 Catch:{ NoSuchFieldException -> 0x0014 }
        r2 = "mDrawMatrix";	 Catch:{ NoSuchFieldException -> 0x0014 }
        r1 = r1.getDeclaredField(r2);	 Catch:{ NoSuchFieldException -> 0x0014 }
        sDrawMatrixField = r1;	 Catch:{ NoSuchFieldException -> 0x0014 }
        r1 = sDrawMatrixField;	 Catch:{ NoSuchFieldException -> 0x0014 }
        r1.setAccessible(r0);	 Catch:{ NoSuchFieldException -> 0x0014 }
    L_0x0014:
        sDrawMatrixFieldFetched = r0;
    L_0x0016:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ImageViewUtils.fetchDrawMatrixField():void");
    }

    private ImageViewUtils() {
    }
}
