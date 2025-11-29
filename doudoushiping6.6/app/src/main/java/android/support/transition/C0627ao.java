package android.support.transition;

import android.animation.LayoutTransition;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.view.ViewGroup;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.ao */
/* loaded from: classes3.dex */
class C0627ao implements AbstractC0630aq {

    /* renamed from: a */
    private static final String f2660a = "ViewGroupUtilsApi14";

    /* renamed from: b */
    private static final int f2661b = 4;

    /* renamed from: c */
    private static LayoutTransition f2662c;

    /* renamed from: d */
    private static Field f2663d;

    /* renamed from: e */
    private static boolean f2664e;

    /* renamed from: f */
    private static Method f2665f;

    /* renamed from: g */
    private static boolean f2666g;

    @Override // android.support.transition.AbstractC0630aq
    /* renamed from: a */
    public AbstractC0625am mo70618a(@AbstractC0208af ViewGroup viewGroup) {
        return C0623ak.m70625a(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // android.support.transition.AbstractC0630aq
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo70617a(@android.support.annotation.AbstractC0208af android.view.ViewGroup r6, boolean r7) {
        /*
            r5 = this;
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L2a
            android.support.transition.ao$1 r0 = new android.support.transition.ao$1
            r0.<init>()
            android.support.transition.C0627ao.f2662c = r0
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r4 = 2
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r0.setAnimator(r2, r3)
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r0.setAnimator(r1, r3)
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r4 = 3
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            r4 = 4
            r0.setAnimator(r4, r3)
        L2a:
            if (r7 == 0) goto L4a
            android.animation.LayoutTransition r7 = r6.getLayoutTransition()
            if (r7 == 0) goto L44
            boolean r0 = r7.isRunning()
            if (r0 == 0) goto L3b
            m70620a(r7)
        L3b:
            android.animation.LayoutTransition r0 = android.support.transition.C0627ao.f2662c
            if (r7 == r0) goto L44
            int r0 = android.support.transition.C0568R.C0570id.transition_layout_save
            r6.setTag(r0, r7)
        L44:
            android.animation.LayoutTransition r7 = android.support.transition.C0627ao.f2662c
            r6.setLayoutTransition(r7)
            goto L9a
        L4a:
            r6.setLayoutTransition(r3)
            boolean r7 = android.support.transition.C0627ao.f2664e
            java.lang.String r0 = "ViewGroupUtilsApi14"
            if (r7 != 0) goto L6a
            java.lang.Class<android.view.ViewGroup> r7 = android.view.ViewGroup.class
            java.lang.String r4 = "mLayoutSuppressed"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L63
            android.support.transition.C0627ao.f2663d = r7     // Catch: java.lang.NoSuchFieldException -> L63
            java.lang.reflect.Field r7 = android.support.transition.C0627ao.f2663d     // Catch: java.lang.NoSuchFieldException -> L63
            r7.setAccessible(r1)     // Catch: java.lang.NoSuchFieldException -> L63
            goto L68
        L63:
            java.lang.String r7 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r7)
        L68:
            android.support.transition.C0627ao.f2664e = r1
        L6a:
            java.lang.reflect.Field r7 = android.support.transition.C0627ao.f2663d
            if (r7 == 0) goto L83
            boolean r7 = r7.getBoolean(r6)     // Catch: java.lang.IllegalAccessException -> L7e
            if (r7 == 0) goto L7c
            java.lang.reflect.Field r1 = android.support.transition.C0627ao.f2663d     // Catch: java.lang.IllegalAccessException -> L7a
            r1.setBoolean(r6, r2)     // Catch: java.lang.IllegalAccessException -> L7a
            goto L7c
        L7a:
            r2 = r7
            goto L7e
        L7c:
            r2 = r7
            goto L83
        L7e:
            java.lang.String r7 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r7)
        L83:
            if (r2 == 0) goto L88
            r6.requestLayout()
        L88:
            int r7 = android.support.transition.C0568R.C0570id.transition_layout_save
            java.lang.Object r7 = r6.getTag(r7)
            android.animation.LayoutTransition r7 = (android.animation.LayoutTransition) r7
            if (r7 == 0) goto L9a
            int r0 = android.support.transition.C0568R.C0570id.transition_layout_save
            r6.setTag(r0, r3)
            r6.setLayoutTransition(r7)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.C0627ao.mo70617a(android.view.ViewGroup, boolean):void");
    }

    /* renamed from: a */
    private static void m70620a(LayoutTransition layoutTransition) {
        if (!f2666g) {
            try {
                f2665f = LayoutTransition.class.getDeclaredMethod(C16398a.f51289W, new Class[0]);
                f2665f.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i(f2660a, "Failed to access cancel method by reflection");
            }
            f2666g = true;
        }
        Method method = f2665f;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i(f2660a, "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i(f2660a, "Failed to invoke cancel method by reflection");
            }
        }
    }
}
