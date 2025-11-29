package android.databinding.p008a;

import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: android.databinding.a.r */
/* loaded from: classes3.dex */
public class C0144r {

    /* renamed from: a */
    private static final SparseArray<WeakHashMap<View, WeakReference<?>>> f172a = new SparseArray<>();

    /* renamed from: a */
    public static <T> T m72335a(View view, T t, int i) {
        WeakReference<?> weakReference;
        if (Build.VERSION.SDK_INT >= 14) {
            T t2 = (T) view.getTag(i);
            view.setTag(i, t);
            return t2;
        }
        synchronized (f172a) {
            WeakHashMap<View, WeakReference<?>> weakHashMap = f172a.get(i);
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap<>();
                f172a.put(i, weakHashMap);
            }
            if (t == null) {
                weakReference = weakHashMap.remove(view);
            } else {
                weakReference = weakHashMap.put(view, new WeakReference<>(t));
            }
            if (weakReference == null) {
                return null;
            }
            return (T) weakReference.get();
        }
    }

    /* renamed from: a */
    public static <T> T m72336a(View view, int i) {
        if (Build.VERSION.SDK_INT >= 14) {
            return (T) view.getTag(i);
        }
        synchronized (f172a) {
            WeakHashMap<View, WeakReference<?>> weakHashMap = f172a.get(i);
            if (weakHashMap == null) {
                return null;
            }
            WeakReference<?> weakReference = weakHashMap.get(view);
            if (weakReference == null) {
                return null;
            }
            return (T) weakReference.get();
        }
    }
}
