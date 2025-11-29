package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class AnimateLayoutChangeDetector {

    /* renamed from: a */
    public static final ViewGroup.MarginLayoutParams f6457a = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: b */
    public LinearLayoutManager f6458b;

    static {
        f6457a.setMargins(0, 0, 0, 0);
    }

    public AnimateLayoutChangeDetector(@NonNull LinearLayoutManager linearLayoutManager) {
        this.f6458b = linearLayoutManager;
    }

    /* renamed from: a */
    public final boolean m36191a() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        int i3;
        int i4;
        int e = this.f6458b.m37324e();
        if (e == 0) {
            return true;
        }
        boolean z = this.f6458b.m37711Q() == 0;
        int[][] iArr = (int[][]) Array.newInstance(int.class, e, 2);
        for (int i5 = 0; i5 < e; i5++) {
            View d = this.f6458b.m37330d(i5);
            if (d != null) {
                ViewGroup.LayoutParams layoutParams = d.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = f6457a;
                }
                int[] iArr2 = iArr[i5];
                if (z) {
                    i2 = d.getLeft();
                    i = marginLayoutParams.leftMargin;
                } else {
                    i2 = d.getTop();
                    i = marginLayoutParams.topMargin;
                }
                iArr2[0] = i2 - i;
                int[] iArr3 = iArr[i5];
                if (z) {
                    i4 = d.getRight();
                    i3 = marginLayoutParams.rightMargin;
                } else {
                    i4 = d.getBottom();
                    i3 = marginLayoutParams.bottomMargin;
                }
                iArr3[1] = i4 + i3;
            } else {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
        }
        Arrays.sort(iArr, new Comparator<int[]>() { // from class: androidx.viewpager2.widget.AnimateLayoutChangeDetector.1
            /* renamed from: a */
            public int compare(int[] iArr4, int[] iArr5) {
                return iArr4[0] - iArr5[0];
            }
        });
        for (int i6 = 1; i6 < e; i6++) {
            if (iArr[i6 - 1][1] != iArr[i6][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[e - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    /* renamed from: b */
    public final boolean m36189b() {
        int e = this.f6458b.m37324e();
        for (int i = 0; i < e; i++) {
            if (m36190a(this.f6458b.m37330d(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m36188c() {
        return (!m36191a() || this.f6458b.m37324e() <= 1) && m36189b();
    }

    /* renamed from: a */
    public static boolean m36190a(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m36190a(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
