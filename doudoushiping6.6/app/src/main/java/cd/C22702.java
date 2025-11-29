package cd;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.graphics.drawable.WrappedDrawable;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22702 {
    private static final String TAG = "DrawableUtils";

    /* renamed from: ̗̗̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final String f68733 = "android.graphics.drawable.VectorDrawable";

    /* renamed from: ̗̗̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    private static Class<?> f68734;

    /* renamed from: ̗̗̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    public static final Rect f68735 = new Rect();

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f68734 = Class.forName(CryptoBox.decrypt("F955D6CD6E76262AFC78CEE6201268139AF87AC4AF7BF69B"));
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    private C22702() {
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:4:0x0004, B:6:0x0021, B:8:0x0030, B:17:0x0050, B:20:0x005e, B:23:0x006c, B:26:0x007a, B:30:0x0089, B:32:0x008d, B:33:0x0094, B:34:0x009b, B:35:0x00a2), top: B:41:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094 A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:4:0x0004, B:6:0x0021, B:8:0x0030, B:17:0x0050, B:20:0x005e, B:23:0x006c, B:26:0x007a, B:30:0x0089, B:32:0x008d, B:33:0x0094, B:34:0x009b, B:35:0x00a2), top: B:41:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:4:0x0004, B:6:0x0021, B:8:0x0030, B:17:0x0050, B:20:0x005e, B:23:0x006c, B:26:0x007a, B:30:0x0089, B:32:0x008d, B:33:0x0094, B:34:0x009b, B:35:0x00a2), top: B:41:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[Catch: Exception -> 0x00ac, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ac, blocks: (B:4:0x0004, B:6:0x0021, B:8:0x0030, B:17:0x0050, B:20:0x005e, B:23:0x006c, B:26:0x007a, B:30:0x0089, B:32:0x008d, B:33:0x0094, B:34:0x009b, B:35:0x00a2), top: B:41:0x0004 }] */
    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Rect m73086(android.graphics.drawable.Drawable r10) {
        /*
            java.lang.Class<?> r0 = cd.C22702.f68734
            if (r0 == 0) goto Lb7
            android.graphics.drawable.Drawable r10 = android.support.p019v4.graphics.drawable.DrawableCompat.unwrap(r10)     // Catch: java.lang.Exception -> Lac
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = "3E8C9399DCFD04863040FCEB5FAA4FEA34834C86F8A81BF3"
            java.lang.String r1 = rxc.internal.operators.CryptoBox.decrypt(r1)     // Catch: java.lang.Exception -> Lac
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> Lac
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch: java.lang.Exception -> Lac
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lac
            java.lang.Object r10 = r0.invoke(r10, r1)     // Catch: java.lang.Exception -> Lac
            if (r10 == 0) goto Lb7
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch: java.lang.Exception -> Lac
            r0.<init>()     // Catch: java.lang.Exception -> Lac
            java.lang.Class<?> r1 = cd.C22702.f68734     // Catch: java.lang.Exception -> Lac
            java.lang.reflect.Field[] r1 = r1.getFields()     // Catch: java.lang.Exception -> Lac
            int r3 = r1.length     // Catch: java.lang.Exception -> Lac
            r4 = 0
        L2e:
            if (r4 >= r3) goto Lab
            r5 = r1[r4]     // Catch: java.lang.Exception -> Lac
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Exception -> Lac
            r7 = -1
            int r8 = r6.hashCode()     // Catch: java.lang.Exception -> Lac
            r9 = -1383228885(0xffffffffad8d9a2b, float:-1.6098308E-11)
            if (r8 == r9) goto L7a
            r9 = 115029(0x1c155, float:1.6119E-40)
            if (r8 == r9) goto L6c
            r9 = 3317767(0x32a007, float:4.649182E-39)
            if (r8 == r9) goto L5e
            r9 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r8 == r9) goto L50
            goto L88
        L50:
            java.lang.String r8 = "C71EC80BA4CF7A85"
            java.lang.String r8 = rxc.internal.operators.CryptoBox.decrypt(r8)     // Catch: java.lang.Exception -> Lac
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> Lac
            if (r6 == 0) goto L88
            r6 = 2
            goto L89
        L5e:
            java.lang.String r8 = "E1E463C8D5620874"
            java.lang.String r8 = rxc.internal.operators.CryptoBox.decrypt(r8)     // Catch: java.lang.Exception -> Lac
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> Lac
            if (r6 == 0) goto L88
            r6 = 0
            goto L89
        L6c:
            java.lang.String r8 = "B1BA55C77674498E"
            java.lang.String r8 = rxc.internal.operators.CryptoBox.decrypt(r8)     // Catch: java.lang.Exception -> Lac
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> Lac
            if (r6 == 0) goto L88
            r6 = 1
            goto L89
        L7a:
            java.lang.String r8 = "38505D759305B3DC"
            java.lang.String r8 = rxc.internal.operators.CryptoBox.decrypt(r8)     // Catch: java.lang.Exception -> Lac
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> Lac
            if (r6 == 0) goto L88
            r6 = 3
            goto L89
        L88:
            r6 = -1
        L89:
            switch(r6) {
                case 0: goto La2;
                case 1: goto L9b;
                case 2: goto L94;
                case 3: goto L8d;
                default: goto L8c;
            }     // Catch: java.lang.Exception -> Lac
        L8c:
            goto La8
        L8d:
            int r5 = r5.getInt(r10)     // Catch: java.lang.Exception -> Lac
            r0.bottom = r5     // Catch: java.lang.Exception -> Lac
            goto La8
        L94:
            int r5 = r5.getInt(r10)     // Catch: java.lang.Exception -> Lac
            r0.right = r5     // Catch: java.lang.Exception -> Lac
            goto La8
        L9b:
            int r5 = r5.getInt(r10)     // Catch: java.lang.Exception -> Lac
            r0.top = r5     // Catch: java.lang.Exception -> Lac
            goto La8
        La2:
            int r5 = r5.getInt(r10)     // Catch: java.lang.Exception -> Lac
            r0.left = r5     // Catch: java.lang.Exception -> Lac
        La8:
            int r4 = r4 + 1
            goto L2e
        Lab:
            return r0
        Lac:
            java.lang.String r10 = "E85F941F852633C415B529AC7D917E22"
            java.lang.String r10 = rxc.internal.operators.CryptoBox.decrypt(r10)
            java.lang.String r0 = "Couldn't obtain the optical insets. Ignoring."
            android.util.Log.e(r10, r0)
        Lb7:
            android.graphics.Rect r10 = cd.C22702.f68735
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22702.m73086(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public static void m73088(@AbstractC22905 Drawable drawable) {
        if (Build.VERSION.SDK_INT == 21 && CryptoBox.decrypt("F955D6CD6E76262AFC78CEE620126813F1E57BA9DD6D287FFB76B03E04B82D01EE459C94777BD6502B73BD0E215A32BA").equals(drawable.getClass().getName())) {
            m73085(drawable);
        }
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public static boolean m73087(@AbstractC22905 Drawable drawable) {
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof InsetDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17 && (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
                return true;
            }
            for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
                if (!m73087(drawable2)) {
                    return false;
                }
            }
            return true;
        } else if (drawable instanceof WrappedDrawable) {
            return m73087(((WrappedDrawable) drawable).getWrappedDrawable());
        } else {
            if (drawable instanceof C22840) {
                return m73087(((C22840) drawable).getWrappedDrawable());
            }
            if (drawable instanceof ScaleDrawable) {
                return m73087(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    private static void m73085(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(C22550.f68387);
        } else {
            drawable.setState(C22550.EMPTY_STATE_SET);
        }
        drawable.setState(state);
    }

    /* renamed from: ̗̖ */
    public static PorterDuff.Mode m69174(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
