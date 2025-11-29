package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.DrawableContainer.DrawableContainerState;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.graphics.drawable.WrappedDrawable;

@SuppressLint({"RestrictedAPI"})
@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class DrawableUtils {
    private static final int[] CHECKED_STATE_SET;
    private static final int[] EMPTY_STATE_SET = new int[0];
    public static final Rect INSETS_NONE = new Rect();
    private static final String TAG = "DrawableUtils";
    private static final String VECTOR_DRAWABLE_CLAZZ_NAME = "android.graphics.drawable.VectorDrawable";
    private static Class<?> sInsetsClazz;

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = 1;
        r0 = new int[r0];
        r1 = 0;
        r2 = 16842912; // 0x10100a0 float:2.3694006E-38 double:8.321504E-317;
        r0[r1] = r2;
        CHECKED_STATE_SET = r0;
        r0 = new int[r1];
        EMPTY_STATE_SET = r0;
        r0 = new android.graphics.Rect;
        r0.<init>();
        INSETS_NONE = r0;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 18;
        if (r0 < r1) goto L_0x0024;
    L_0x001c:
        r0 = "android.graphics.Insets";	 Catch:{ ClassNotFoundException -> 0x0024 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ ClassNotFoundException -> 0x0024 }
        sInsetsClazz = r0;	 Catch:{ ClassNotFoundException -> 0x0024 }
    L_0x0024:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.DrawableUtils.<clinit>():void");
    }

    private DrawableUtils() {
    }

    public static android.graphics.Rect getOpticalBounds(android.graphics.drawable.Drawable r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:59)
	at jadx.core.ProcessClass.process(ProcessClass.java:42)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x0020;
    L_0x0006:
        r12 = r12.getOpticalInsets();
        r0 = new android.graphics.Rect;
        r0.<init>();
        r1 = r12.left;
        r0.left = r1;
        r1 = r12.right;
        r0.right = r1;
        r1 = r12.top;
        r0.top = r1;
        r12 = r12.bottom;
        r0.bottom = r12;
        return r0;
    L_0x0020:
        r0 = sInsetsClazz;
        if (r0 == 0) goto L_0x00b4;
    L_0x0024:
        r12 = androidx.core.graphics.drawable.DrawableCompat.unwrap(r12);	 Catch:{ Exception -> 0x00ad }
        r0 = r12.getClass();	 Catch:{ Exception -> 0x00ad }
        r1 = "getOpticalInsets";	 Catch:{ Exception -> 0x00ad }
        r2 = 0;	 Catch:{ Exception -> 0x00ad }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x00ad }
        r0 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x00ad }
        r1 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x00ad }
        r12 = r0.invoke(r12, r1);	 Catch:{ Exception -> 0x00ad }
        if (r12 == 0) goto L_0x00b4;	 Catch:{ Exception -> 0x00ad }
    L_0x003d:
        r0 = new android.graphics.Rect;	 Catch:{ Exception -> 0x00ad }
        r0.<init>();	 Catch:{ Exception -> 0x00ad }
        r1 = sInsetsClazz;	 Catch:{ Exception -> 0x00ad }
        r1 = r1.getFields();	 Catch:{ Exception -> 0x00ad }
        r3 = r1.length;	 Catch:{ Exception -> 0x00ad }
        r4 = 0;	 Catch:{ Exception -> 0x00ad }
    L_0x004a:
        if (r4 >= r3) goto L_0x00ac;	 Catch:{ Exception -> 0x00ad }
    L_0x004c:
        r5 = r1[r4];	 Catch:{ Exception -> 0x00ad }
        r6 = r5.getName();	 Catch:{ Exception -> 0x00ad }
        r7 = -1;	 Catch:{ Exception -> 0x00ad }
        r8 = r6.hashCode();	 Catch:{ Exception -> 0x00ad }
        r9 = 3;	 Catch:{ Exception -> 0x00ad }
        r10 = 2;	 Catch:{ Exception -> 0x00ad }
        r11 = 1;	 Catch:{ Exception -> 0x00ad }
        switch(r8) {
            case -1383228885: goto L_0x007c;
            case 115029: goto L_0x0072;
            case 3317767: goto L_0x0068;
            case 108511772: goto L_0x005e;
            default: goto L_0x005d;
        };	 Catch:{ Exception -> 0x00ad }
    L_0x005d:
        goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x005e:
        r8 = "right";	 Catch:{ Exception -> 0x00ad }
        r6 = r6.equals(r8);	 Catch:{ Exception -> 0x00ad }
        if (r6 == 0) goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x0066:
        r7 = 2;	 Catch:{ Exception -> 0x00ad }
        goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x0068:
        r8 = "left";	 Catch:{ Exception -> 0x00ad }
        r6 = r6.equals(r8);	 Catch:{ Exception -> 0x00ad }
        if (r6 == 0) goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x0070:
        r7 = 0;	 Catch:{ Exception -> 0x00ad }
        goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x0072:
        r8 = "top";	 Catch:{ Exception -> 0x00ad }
        r6 = r6.equals(r8);	 Catch:{ Exception -> 0x00ad }
        if (r6 == 0) goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x007a:
        r7 = 1;	 Catch:{ Exception -> 0x00ad }
        goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x007c:
        r8 = "bottom";	 Catch:{ Exception -> 0x00ad }
        r6 = r6.equals(r8);	 Catch:{ Exception -> 0x00ad }
        if (r6 == 0) goto L_0x0085;	 Catch:{ Exception -> 0x00ad }
    L_0x0084:
        r7 = 3;	 Catch:{ Exception -> 0x00ad }
    L_0x0085:
        if (r7 == 0) goto L_0x00a3;	 Catch:{ Exception -> 0x00ad }
    L_0x0087:
        if (r7 == r11) goto L_0x009c;	 Catch:{ Exception -> 0x00ad }
    L_0x0089:
        if (r7 == r10) goto L_0x0095;	 Catch:{ Exception -> 0x00ad }
    L_0x008b:
        if (r7 == r9) goto L_0x008e;	 Catch:{ Exception -> 0x00ad }
    L_0x008d:
        goto L_0x00a9;	 Catch:{ Exception -> 0x00ad }
    L_0x008e:
        r5 = r5.getInt(r12);	 Catch:{ Exception -> 0x00ad }
        r0.bottom = r5;	 Catch:{ Exception -> 0x00ad }
        goto L_0x00a9;	 Catch:{ Exception -> 0x00ad }
    L_0x0095:
        r5 = r5.getInt(r12);	 Catch:{ Exception -> 0x00ad }
        r0.right = r5;	 Catch:{ Exception -> 0x00ad }
        goto L_0x00a9;	 Catch:{ Exception -> 0x00ad }
    L_0x009c:
        r5 = r5.getInt(r12);	 Catch:{ Exception -> 0x00ad }
        r0.top = r5;	 Catch:{ Exception -> 0x00ad }
        goto L_0x00a9;	 Catch:{ Exception -> 0x00ad }
    L_0x00a3:
        r5 = r5.getInt(r12);	 Catch:{ Exception -> 0x00ad }
        r0.left = r5;	 Catch:{ Exception -> 0x00ad }
    L_0x00a9:
        r4 = r4 + 1;
        goto L_0x004a;
    L_0x00ac:
        return r0;
    L_0x00ad:
        r12 = "DrawableUtils";
        r0 = "Couldn't obtain the optical insets. Ignoring.";
        android.util.Log.e(r12, r0);
    L_0x00b4:
        r12 = INSETS_NONE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.DrawableUtils.getOpticalBounds(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    static void fixDrawable(@NonNull Drawable drawable) {
        if (VERSION.SDK_INT == 21) {
            if (VECTOR_DRAWABLE_CLAZZ_NAME.equals(drawable.getClass().getName())) {
                fixVectorDrawableTinting(drawable);
            }
        }
    }

    public static boolean canSafelyMutateDrawable(@NonNull Drawable drawable) {
        if (VERSION.SDK_INT < 15 && (drawable instanceof InsetDrawable)) {
            return false;
        }
        if (VERSION.SDK_INT < 15 && (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (VERSION.SDK_INT < 17 && (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (drawable instanceof DrawableContainer) {
            drawable = drawable.getConstantState();
            if (drawable instanceof DrawableContainerState) {
                for (Drawable canSafelyMutateDrawable : ((DrawableContainerState) drawable).getChildren()) {
                    if (!canSafelyMutateDrawable(canSafelyMutateDrawable)) {
                        return false;
                    }
                }
            }
        } else if (drawable instanceof WrappedDrawable) {
            return canSafelyMutateDrawable(((WrappedDrawable) drawable).getWrappedDrawable());
        } else {
            if (drawable instanceof DrawableWrapper) {
                return canSafelyMutateDrawable(((DrawableWrapper) drawable).getWrappedDrawable());
            }
            if (drawable instanceof ScaleDrawable) {
                return canSafelyMutateDrawable(((ScaleDrawable) drawable).getDrawable());
            }
        }
        return true;
    }

    private static void fixVectorDrawableTinting(Drawable drawable) {
        int[] state = drawable.getState();
        if (state != null) {
            if (state.length != 0) {
                drawable.setState(EMPTY_STATE_SET);
                drawable.setState(state);
            }
        }
        drawable.setState(CHECKED_STATE_SET);
        drawable.setState(state);
    }

    public static Mode parseTintMode(int i, Mode mode) {
        if (i == 3) {
            return Mode.SRC_OVER;
        }
        if (i == 5) {
            return Mode.SRC_IN;
        }
        if (i == 9) {
            return Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return Mode.MULTIPLY;
            case 15:
                return Mode.SCREEN;
            case 16:
                return Mode.ADD;
            default:
                return mode;
        }
    }
}
