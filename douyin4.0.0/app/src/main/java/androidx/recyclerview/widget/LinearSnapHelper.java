package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {

    /* renamed from: a */
    private static final float f8035a = 1.0f;
    @Nullable

    /* renamed from: b */
    private OrientationHelper f8036b;
    @Nullable

    /* renamed from: c */
    private OrientationHelper f8037c;

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (fVar.canScrollHorizontally()) {
            iArr[0] = m36102a(view, m36098b(fVar));
        } else {
            iArr[0] = 0;
        }
        if (fVar.canScrollVertically()) {
            iArr[1] = m36102a(view, m36101a(fVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.AbstractC0938f fVar, int i, int i2) {
        int itemCount;
        View findSnapView;
        int position;
        int i3;
        PointF computeScrollVectorForPosition;
        int i4;
        if (!(fVar instanceof RecyclerView.AbstractC0953p.AbstractC0955b) || (itemCount = fVar.getItemCount()) == 0 || (findSnapView = findSnapView(fVar)) == null || (position = fVar.getPosition(findSnapView)) == -1 || (computeScrollVectorForPosition = ((RecyclerView.AbstractC0953p.AbstractC0955b) fVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (fVar.canScrollHorizontally()) {
            i4 = m36099a(fVar, m36098b(fVar), i, 0);
            if (computeScrollVectorForPosition.x < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (fVar.canScrollVertically()) {
            i4 = m36099a(fVar, m36101a(fVar), 0, i2);
            if (computeScrollVectorForPosition.y < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (fVar.canScrollVertically()) {
        }
        if (i4 == 0) {
            return -1;
        }
        int i5 = position + i4;
        if (i5 < 0) {
            i5 = 0;
        }
        return i5 >= itemCount ? i3 : i5;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.AbstractC0938f fVar) {
        if (fVar.canScrollVertically()) {
            return m36100a(fVar, m36101a(fVar));
        }
        if (fVar.canScrollHorizontally()) {
            return m36100a(fVar, m36098b(fVar));
        }
        return null;
    }

    /* renamed from: a */
    private int m36102a(@NonNull View view, OrientationHelper yVar) {
        return (yVar.mo36013a(view) + (yVar.mo36006e(view) / 2)) - (yVar.mo36009d() + (yVar.mo36003g() / 2));
    }

    /* renamed from: a */
    private int m36099a(RecyclerView.AbstractC0938f fVar, OrientationHelper yVar, int i, int i2) {
        int[] calculateScrollDistance = calculateScrollDistance(i, i2);
        float b = m36097b(fVar, yVar);
        if (b <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(calculateScrollDistance[0]) > Math.abs(calculateScrollDistance[1]) ? calculateScrollDistance[0] : calculateScrollDistance[1]) / b);
    }

    @Nullable
    /* renamed from: a */
    private View m36100a(RecyclerView.AbstractC0938f fVar, OrientationHelper yVar) {
        int childCount = fVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int d = yVar.mo36009d() + (yVar.mo36003g() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = fVar.getChildAt(i2);
            int abs = Math.abs((yVar.mo36013a(childAt) + (yVar.mo36006e(childAt) / 2)) - d);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    /* renamed from: b */
    private float m36097b(RecyclerView.AbstractC0938f fVar, OrientationHelper yVar) {
        int childCount = fVar.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = fVar.getChildAt(i3);
            int position = fVar.getPosition(childAt);
            if (position != -1) {
                if (position < i) {
                    view = childAt;
                    i = position;
                }
                if (position > i2) {
                    view2 = childAt;
                    i2 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int max = Math.max(yVar.mo36011b(view), yVar.mo36011b(view2)) - Math.min(yVar.mo36013a(view), yVar.mo36013a(view2));
        if (max == 0) {
            return 1.0f;
        }
        return (max * 1.0f) / ((i2 - i) + 1);
    }

    @NonNull
    /* renamed from: a */
    private OrientationHelper m36101a(@NonNull RecyclerView.AbstractC0938f fVar) {
        OrientationHelper yVar = this.f8036b;
        if (yVar == null || yVar.f8094a != fVar) {
            this.f8036b = OrientationHelper.m36016b(fVar);
        }
        return this.f8036b;
    }

    @NonNull
    /* renamed from: b */
    private OrientationHelper m36098b(@NonNull RecyclerView.AbstractC0938f fVar) {
        OrientationHelper yVar = this.f8037c;
        if (yVar == null || yVar.f8094a != fVar) {
            this.f8037c = OrientationHelper.m36019a(fVar);
        }
        return this.f8037c;
    }
}
