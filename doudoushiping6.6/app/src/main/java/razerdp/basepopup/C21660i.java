package razerdp.basepopup;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import razerdp.util.C21700e;
import razerdp.util.log.PopupLog;

/* renamed from: razerdp.basepopup.i */
/* loaded from: classes.dex */
final class C21660i {

    /* renamed from: razerdp.basepopup.i$b */
    /* loaded from: classes.dex */
    private static class C21663b {

        /* renamed from: a */
        private static C21660i f67279a = new C21660i();

        private C21663b() {
        }
    }

    private C21660i() {
        try {
            long a = C21700e.m456a(new C21662a().getClass().getDeclaredField("classLoader"));
            C21700e.m457a(getClass(), a, null);
            PopupLog.m446a((Object) ("绕开android p success,inject offset >>> " + a));
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C21660i m640a() {
        return C21663b.f67279a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public WindowManager m638a(PopupWindow popupWindow) throws Exception {
        if (popupWindow == null) {
            return null;
        }
        Field declaredField = PopupWindow.class.getDeclaredField("mWindowManager");
        declaredField.setAccessible(true);
        return (WindowManager) declaredField.get(popupWindow);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m637a(PopupWindow popupWindow, WindowManager windowManager) throws Exception {
        if (popupWindow != null && windowManager != null) {
            Field declaredField = PopupWindow.class.getDeclaredField("mWindowManager");
            declaredField.setAccessible(true);
            declaredField.set(popupWindow, windowManager);
            Field declaredField2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
            declaredField2.setAccessible(true);
            declaredField2.set(popupWindow, null);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public View.OnSystemUiVisibilityChangeListener m639a(View view) throws Exception {
        Field declaredField = View.class.getDeclaredField("mListenerInfo");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(view);
        if (obj == null) {
            return null;
        }
        Field declaredField2 = obj.getClass().getDeclaredField("mOnSystemUiVisibilityChangeListener");
        declaredField2.setAccessible(true);
        return (View.OnSystemUiVisibilityChangeListener) declaredField2.get(obj);
    }

    /* renamed from: razerdp.basepopup.i$a */
    /* loaded from: classes.dex */
    private static class C21662a {

        /* renamed from: a */
        private static final int f67274a = 8192;

        /* renamed from: b */
        private static final int f67275b = 16384;

        /* renamed from: c */
        private static final int f67276c = 4096;

        /* renamed from: d */
        private static final int f67277d = Integer.MIN_VALUE;

        /* renamed from: e */
        private transient ClassLoader f67278e;

        private C21662a() {
        }
    }
}
