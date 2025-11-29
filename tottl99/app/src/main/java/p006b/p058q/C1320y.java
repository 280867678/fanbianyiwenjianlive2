package p006b.p058q;

import android.animation.LayoutTransition;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: b.q.y */
/* loaded from: classes.dex */
class C1320y {

    /* renamed from: a */
    private static LayoutTransition f6302a;

    /* renamed from: b */
    private static Field f6303b;

    /* renamed from: c */
    private static boolean f6304c;

    /* renamed from: d */
    private static Method f6305d;

    /* renamed from: e */
    private static boolean f6306e;

    /* renamed from: b.q.y$a */
    /* loaded from: classes.dex */
    static class C1321a extends LayoutTransition {
        C1321a() {
        }

        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    /* renamed from: a */
    private static void m7073a(LayoutTransition layoutTransition) {
        if (!f6306e) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                f6305d = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            f6306e = true;
        }
        Method method = f6305d;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7074b(ViewGroup viewGroup, boolean z) {
        LayoutTransition layoutTransition;
        boolean z2 = false;
        if (f6302a == null) {
            C1321a c1321a = new C1321a();
            f6302a = c1321a;
            c1321a.setAnimator(2, null);
            f6302a.setAnimator(0, null);
            f6302a.setAnimator(1, null);
            f6302a.setAnimator(3, null);
            f6302a.setAnimator(4, null);
        }
        if (z) {
            LayoutTransition layoutTransition2 = viewGroup.getLayoutTransition();
            if (layoutTransition2 != null) {
                if (layoutTransition2.isRunning()) {
                    m7073a(layoutTransition2);
                }
                if (layoutTransition2 != f6302a) {
                    viewGroup.setTag(C1288j.f6207d, layoutTransition2);
                }
            }
            viewGroup.setLayoutTransition(f6302a);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!f6304c) {
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                f6303b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
            }
            f6304c = true;
        }
        Field field = f6303b;
        if (field != null) {
            try {
                boolean z3 = field.getBoolean(viewGroup);
                if (z3) {
                    try {
                        f6303b.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused2) {
                        z2 = z3;
                        Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
                        if (z2) {
                        }
                        int i = C1288j.f6207d;
                        layoutTransition = (LayoutTransition) viewGroup.getTag(i);
                        if (layoutTransition != null) {
                        }
                    }
                }
                z2 = z3;
            } catch (IllegalAccessException unused3) {
            }
        }
        if (z2) {
            viewGroup.requestLayout();
        }
        int i2 = C1288j.f6207d;
        layoutTransition = (LayoutTransition) viewGroup.getTag(i2);
        if (layoutTransition != null) {
            return;
        }
        viewGroup.setTag(i2, null);
        viewGroup.setLayoutTransition(layoutTransition);
    }
}
