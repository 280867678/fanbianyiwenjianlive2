package androidx.transition;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
@RequiresApi(19)
/* renamed from: androidx.transition.ak */
/* loaded from: classes.dex */
public class ViewUtilsApi19 extends ViewUtilsBase {

    /* renamed from: a */
    private static final String f8755a = "ViewUtilsApi19";

    /* renamed from: b */
    private static Method f8756b;

    /* renamed from: c */
    private static boolean f8757c;

    /* renamed from: d */
    private static Method f8758d;

    /* renamed from: e */
    private static boolean f8759e;

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: b */
    public void mo35473b(@NonNull View view) {
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: c */
    public void mo35471c(@NonNull View view) {
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public void mo35476a(@NonNull View view, float f) {
        m35483a();
        Method method = f8756b;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        } else {
            view.setAlpha(f);
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public float mo35477a(@NonNull View view) {
        m35482b();
        Method method = f8758d;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.mo35477a(view);
    }

    /* renamed from: a */
    private void m35483a() {
        if (!f8757c) {
            try {
                f8756b = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                f8756b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8755a, "Failed to retrieve setTransitionAlpha method", e);
            }
            f8757c = true;
        }
    }

    /* renamed from: b */
    private void m35482b() {
        if (!f8759e) {
            try {
                f8758d = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                f8758d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8755a, "Failed to retrieve getTransitionAlpha method", e);
            }
            f8759e = true;
        }
    }
}
