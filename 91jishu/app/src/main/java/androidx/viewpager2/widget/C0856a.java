package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: androidx.viewpager2.widget.a */
/* loaded from: classes.dex */
final class C0856a {

    /* renamed from: a */
    private static final ViewGroup.MarginLayoutParams f4190a;

    /* renamed from: b */
    private LinearLayoutManager f4191b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.a$a */
    /* loaded from: classes.dex */
    public class C0857a implements Comparator<int[]> {
        C0857a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f4190a = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0856a(LinearLayoutManager linearLayoutManager) {
        this.f4191b = linearLayoutManager;
    }

    /* renamed from: a */
    private boolean m22772a() {
        int top;
        int i;
        int bottom;
        int i2;
        int m23638U = this.f4191b.m23638U();
        if (m23638U == 0) {
            return true;
        }
        boolean z = this.f4191b.m23823y2() == 0;
        int[][] iArr = (int[][]) Array.newInstance(int.class, m23638U, 2);
        for (int i3 = 0; i3 < m23638U; i3++) {
            View m23639T = this.f4191b.m23639T(i3);
            if (m23639T == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = m23639T.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f4190a;
            int[] iArr2 = iArr[i3];
            if (z) {
                top = m23639T.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top = m23639T.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = m23639T.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = m23639T.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new C0857a());
        for (int i4 = 1; i4 < m23638U; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[m23638U - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    /* renamed from: b */
    private boolean m22771b() {
        int m23638U = this.f4191b.m23638U();
        for (int i = 0; i < m23638U; i++) {
            if (m22770c(this.f4191b.m23639T(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m22770c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m22770c(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m22769d() {
        return (!m22772a() || this.f4191b.m23638U() <= 1) && m22771b();
    }
}
