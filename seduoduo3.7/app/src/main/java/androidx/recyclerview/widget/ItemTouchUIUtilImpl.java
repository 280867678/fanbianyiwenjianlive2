package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C0521R;

/* loaded from: classes.dex */
public class ItemTouchUIUtilImpl implements ItemTouchUIUtil {

    /* renamed from: a */
    public static final ItemTouchUIUtil f5173a = new ItemTouchUIUtilImpl();

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* renamed from: a */
    public void mo37730a(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21 && z && view.getTag(C0521R.C0524id.item_touch_helper_previous_elevation) == null) {
            Float valueOf = Float.valueOf(ViewCompat.m39596m(view));
            ViewCompat.m39654a(view, m37728a(recyclerView, view) + 1.0f);
            view.setTag(C0521R.C0524id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* renamed from: b */
    public void mo37727b(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* renamed from: b */
    public void mo37726b(View view) {
    }

    /* renamed from: a */
    public static float m37728a(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float m = ViewCompat.m39596m(childAt);
                if (m > f) {
                    f = m;
                }
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* renamed from: a */
    public void mo37729a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            Object tag = view.getTag(C0521R.C0524id.item_touch_helper_previous_elevation);
            if (tag instanceof Float) {
                ViewCompat.m39654a(view, ((Float) tag).floatValue());
            }
            view.setTag(C0521R.C0524id.item_touch_helper_previous_elevation, null);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }
}
