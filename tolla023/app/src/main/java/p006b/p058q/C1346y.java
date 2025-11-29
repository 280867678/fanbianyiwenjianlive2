package p006b.p058q;

import android.animation.LayoutTransition;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: b.q.y */
/* loaded from: classes.dex */
class C1346y {

    /* renamed from: a */
    private static LayoutTransition f6295a;

    /* renamed from: b */
    private static Field f6296b;

    /* renamed from: c */
    private static boolean f6297c;

    /* renamed from: d */
    private static Method f6298d;

    /* renamed from: e */
    private static boolean f6299e;

    /* renamed from: b.q.y$a */
    /* loaded from: classes.dex */
    static class C1347a extends LayoutTransition {
        C1347a() {
        }

        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    /* renamed from: a */
    private static void m21996a(LayoutTransition layoutTransition) {
        if (!f6299e) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                f6298d = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            f6299e = true;
        }
        Method method = f6298d;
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
    public static void m21995b(ViewGroup viewGroup, boolean z) {
        LayoutTransition layoutTransition;
        boolean z2 = false;
        if (f6295a == null) {
            C1347a c1347a = new C1347a();
            f6295a = c1347a;
            c1347a.setAnimator(2, null);
            f6295a.setAnimator(0, null);
            f6295a.setAnimator(1, null);
            f6295a.setAnimator(3, null);
            f6295a.setAnimator(4, null);
        }
        if (z) {
            LayoutTransition layoutTransition2 = viewGroup.getLayoutTransition();
            if (layoutTransition2 != null) {
                if (layoutTransition2.isRunning()) {
                    m21996a(layoutTransition2);
                }
                if (layoutTransition2 != f6295a) {
                    viewGroup.setTag(C1314j.f6200d, layoutTransition2);
                }
            }
            viewGroup.setLayoutTransition(f6295a);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!f6297c) {
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                f6296b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
            }
            f6297c = true;
        }
        Field field = f6296b;
        if (field != null) {
            try {
                boolean z3 = field.getBoolean(viewGroup);
                if (z3) {
                    try {
                        f6296b.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused2) {
                        z2 = z3;
                        Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
                        if (z2) {
                        }
                        int i = C1314j.f6200d;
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
        int i2 = C1314j.f6200d;
        layoutTransition = (LayoutTransition) viewGroup.getTag(i2);
        if (layoutTransition != null) {
            return;
        }
        viewGroup.setTag(i2, null);
        viewGroup.setLayoutTransition(layoutTransition);
    }
}
