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
final class C0838a {

    /* renamed from: a */
    private static final ViewGroup.MarginLayoutParams f4184a;

    /* renamed from: b */
    private LinearLayoutManager f4185b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.a$a */
    /* loaded from: classes.dex */
    public class C0839a implements Comparator<int[]> {
        C0839a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f4184a = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0838a(LinearLayoutManager linearLayoutManager) {
        this.f4185b = linearLayoutManager;
    }

    /* renamed from: a */
    private boolean m4823a() {
        int top;
        int i;
        int bottom;
        int i2;
        int mo3956U = this.f4185b.mo3956U();
        if (mo3956U == 0) {
            return true;
        }
        boolean z = this.f4185b.mo3724y2() == 0;
        int[][] iArr = (int[][]) Array.newInstance(int.class, mo3956U, 2);
        for (int i3 = 0; i3 < mo3956U; i3++) {
            View mo3955T = this.f4185b.mo3955T(i3);
            if (mo3955T == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = mo3955T.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f4184a;
            int[] iArr2 = iArr[i3];
            if (z) {
                top = mo3955T.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top = mo3955T.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = mo3955T.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = mo3955T.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new C0839a());
        for (int i4 = 1; i4 < mo3956U; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        return iArr[0][0] <= 0 && iArr[mo3956U - 1][1] >= iArr[0][1] - iArr[0][0];
    }

    /* renamed from: b */
    private boolean m4824b() {
        int mo3956U = this.f4185b.mo3956U();
        for (int i = 0; i < mo3956U; i++) {
            if (m4825c(this.f4185b.mo3955T(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m4825c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m4825c(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo5011d() {
        return (!m4823a() || this.f4185b.mo3956U() <= 1) && m4824b();
    }
}
