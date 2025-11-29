package tencent.p459o1;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: tencent.o1.y */
/* loaded from: classes.dex */
public class ViewUtilsBase {

    /* renamed from: a */
    public static Field f15412a;

    /* renamed from: b */
    public static boolean f15413b;

    /* renamed from: a */
    public void mo6445a(View view) {
        throw null;
    }

    /* renamed from: b */
    public float mo6444b(View view) {
        throw null;
    }

    /* renamed from: c */
    public void mo6443c(View view) {
        throw null;
    }

    /* renamed from: d */
    public void mo6442d(View view, int i, int i2, int i3, int i4) {
        throw null;
    }

    /* renamed from: e */
    public void mo6441e(View view, float f) {
        throw null;
    }

    /* renamed from: f */
    public void mo6440f(View view, int i) {
        if (!f15413b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f15412a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f15413b = true;
        }
        Field field = f15412a;
        if (field != null) {
            try {
                f15412a.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* renamed from: g */
    public void mo6439g(View view, Matrix matrix) {
        throw null;
    }

    /* renamed from: h */
    public void mo6438h(View view, Matrix matrix) {
        throw null;
    }
}
