package tencent.p148e1;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.SuppressLint;
import android.database.Cursor;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Trace;
import android.util.Log;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import tencent.p180f1.AbstractC1819p;

/* renamed from: tencent.e1.a */
/* loaded from: classes.dex */
public final class C1685a {

    /* renamed from: a */
    public static long f8151a;

    /* renamed from: b */
    public static Method f8152b;

    /* renamed from: a */
    public static int m8975a(RecyclerView.C0149a0 a0Var, AbstractC1819p pVar, View view, View view2, RecyclerView.AbstractC0169o oVar, boolean z) {
        if (oVar.getChildCount() == 0 || a0Var.m12246b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1;
        }
        return Math.min(pVar.mo8778l(), pVar.mo8788b(view2) - pVar.mo8785e(view));
    }

    /* renamed from: b */
    public static int m8974b(RecyclerView.C0149a0 a0Var, AbstractC1819p pVar, View view, View view2, RecyclerView.AbstractC0169o oVar, boolean z, boolean z2) {
        int i;
        if (oVar.getChildCount() == 0 || a0Var.m12246b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(oVar.getPosition(view), oVar.getPosition(view2));
        int max = Math.max(oVar.getPosition(view), oVar.getPosition(view2));
        if (z2) {
            i = Math.max(0, (a0Var.m12246b() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(pVar.mo8788b(view2) - pVar.mo8785e(view)) / (Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1))) + (pVar.mo8779k() - pVar.mo8785e(view)));
    }

    /* renamed from: c */
    public static int m8973c(RecyclerView.C0149a0 a0Var, AbstractC1819p pVar, View view, View view2, RecyclerView.AbstractC0169o oVar, boolean z) {
        if (oVar.getChildCount() == 0 || a0Var.m12246b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return a0Var.m12246b();
        }
        return (int) (((pVar.mo8788b(view2) - pVar.mo8785e(view)) / (Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1)) * a0Var.m12246b());
    }

    /* renamed from: d */
    public static int m8972d(Cursor cursor, String str) {
        String str2;
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + "`");
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            str2 = Arrays.toString(cursor.getColumnNames());
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            str2 = "";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public static boolean m8971e() {
        try {
            if (f8152b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f8152b == null) {
                f8151a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f8152b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f8152b.invoke(null, Long.valueOf(f8151a))).booleanValue();
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                Throwable cause = e.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new RuntimeException(cause);
            }
            Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
            return false;
        }
    }

    /* renamed from: f */
    public static <T> ObjectAnimator m8970f(T t, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
    }
}
