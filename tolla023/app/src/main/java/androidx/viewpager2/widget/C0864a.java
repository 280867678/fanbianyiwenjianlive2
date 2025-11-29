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
final class C0864a {

    /* renamed from: a */
    private static final ViewGroup.MarginLayoutParams f4175a;

    /* renamed from: b */
    private LinearLayoutManager f4176b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.a$a */
    /* loaded from: classes.dex */
    public class C0865a implements Comparator<int[]> {
        C0865a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f4175a = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0864a(LinearLayoutManager linearLayoutManager) {
        this.f4176b = linearLayoutManager;
    }

    /* renamed from: a */
    private boolean m23817a() {
        int top;
        int i;
        int bottom;
        int i2;
        int m24672U = this.f4176b.m24672U();
        if (m24672U == 0) {
            return true;
        }
        boolean z = this.f4176b.m24858y2() == 0;
        int[][] iArr = (int[][]) Array.newInstance(int.class, m24672U, 2);
        for (int i3 = 0; i3 < m24672U; i3++) {
            View m24673T = this.f4176b.m24673T(i3);
            if (m24673T == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = m24673T.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f4175a;
            int[] iArr2 = iArr[i3];
            if (z) {
                top = m24673T.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top = m24673T.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = m24673T.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = m24673T.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new C0865a());
        for (int i4 = 1; i4 < m24672U; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[m24672U - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    /* renamed from: b */
    private boolean m23816b() {
        int m24672U = this.f4176b.m24672U();
        for (int i = 0; i < m24672U; i++) {
            if (m23815c(this.f4176b.m24673T(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m23815c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m23815c(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m23814d() {
        return (!m23817a() || this.f4176b.m24672U() <= 1) && m23816b();
    }
}
