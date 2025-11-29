package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* renamed from: androidx.transition.p */
/* loaded from: classes.dex */
public class SidePropagation extends VisibilityPropagation {

    /* renamed from: a */
    private float f8828a = 3.0f;

    /* renamed from: b */
    private int f8829b = 80;

    /* renamed from: a */
    public void m35411a(int i) {
        this.f8829b = i;
    }

    /* renamed from: a */
    public void m35412a(float f) {
        if (f != 0.0f) {
            this.f8828a = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public long mo35381a(ViewGroup viewGroup, Transition transition, TransitionValues xVar, TransitionValues xVar2) {
        int i;
        int i2;
        int i3;
        TransitionValues xVar3 = xVar;
        if (xVar3 == null && xVar2 == null) {
            return 0L;
        }
        Rect q = transition.m35598q();
        if (xVar2 == null || m35468b(xVar3) == 0) {
            i = -1;
        } else {
            xVar3 = xVar2;
            i = 1;
        }
        int c = m35467c(xVar3);
        int d = m35466d(xVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(viewGroup.getTranslationX());
        int round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = round + viewGroup.getWidth();
        int height = round2 + viewGroup.getHeight();
        if (q != null) {
            i3 = q.centerX();
            i2 = q.centerY();
        } else {
            i3 = (round + width) / 2;
            i2 = (round2 + height) / 2;
        }
        float a = m35410a(viewGroup, c, d, i3, i2, round, round2, width, height) / m35409a(viewGroup);
        long d2 = transition.m35612d();
        if (d2 < 0) {
            d2 = 300;
        }
        return Math.round((((float) (d2 * i)) / this.f8828a) * a);
    }

    /* renamed from: a */
    private int m35410a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f8829b;
        boolean z = true;
        if (i9 == 8388611) {
            if (ViewCompat.m38953p(view) != 1) {
                z = false;
            }
            i9 = z ? 5 : 3;
        } else if (i9 == 8388613) {
            if (ViewCompat.m38953p(view) != 1) {
                z = false;
            }
            i9 = z ? 3 : 5;
        }
        if (i9 == 3) {
            return (i7 - i) + Math.abs(i4 - i2);
        }
        if (i9 == 5) {
            return (i - i5) + Math.abs(i4 - i2);
        }
        if (i9 == 48) {
            return (i8 - i2) + Math.abs(i3 - i);
        }
        if (i9 != 80) {
            return 0;
        }
        return (i2 - i6) + Math.abs(i3 - i);
    }

    /* renamed from: a */
    private int m35409a(ViewGroup viewGroup) {
        int i = this.f8829b;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
