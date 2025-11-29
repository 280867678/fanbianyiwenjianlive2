package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class SimpleItemAnimator extends RecyclerView.ItemAnimator {

    /* renamed from: g */
    public boolean f5438g = true;

    /* renamed from: a */
    public abstract boolean mo37180a(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo37179a(@NonNull RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo == null || (itemHolderInfo.f5351a == itemHolderInfo2.f5351a && itemHolderInfo.f5352b == itemHolderInfo2.f5352b)) {
            return mo37169f(viewHolder);
        }
        return mo37180a(viewHolder, itemHolderInfo.f5351a, itemHolderInfo.f5352b, itemHolderInfo2.f5351a, itemHolderInfo2.f5352b);
    }

    /* renamed from: a */
    public abstract boolean mo37178a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo37175b(@NonNull RecyclerView.ViewHolder viewHolder) {
        return !this.f5438g || viewHolder.isInvalid();
    }

    /* renamed from: c */
    public void m37171c(RecyclerView.ViewHolder viewHolder, boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: c */
    public boolean mo37172c(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo.f5351a != itemHolderInfo2.f5351a || itemHolderInfo.f5352b != itemHolderInfo2.f5352b) {
            return mo37180a(viewHolder, itemHolderInfo.f5351a, itemHolderInfo.f5352b, itemHolderInfo2.f5351a, itemHolderInfo2.f5352b);
        }
        m37165j(viewHolder);
        return false;
    }

    /* renamed from: d */
    public void m37170d(RecyclerView.ViewHolder viewHolder, boolean z) {
    }

    /* renamed from: f */
    public abstract boolean mo37169f(RecyclerView.ViewHolder viewHolder);

    /* renamed from: g */
    public abstract boolean mo37168g(RecyclerView.ViewHolder viewHolder);

    /* renamed from: h */
    public final void m37167h(RecyclerView.ViewHolder viewHolder) {
        m37161n(viewHolder);
        m37405c(viewHolder);
    }

    /* renamed from: i */
    public final void m37166i(RecyclerView.ViewHolder viewHolder) {
        m37160o(viewHolder);
    }

    /* renamed from: j */
    public final void m37165j(RecyclerView.ViewHolder viewHolder) {
        m37159p(viewHolder);
        m37405c(viewHolder);
    }

    /* renamed from: k */
    public final void m37164k(RecyclerView.ViewHolder viewHolder) {
        m37158q(viewHolder);
    }

    /* renamed from: l */
    public final void m37163l(RecyclerView.ViewHolder viewHolder) {
        m37157r(viewHolder);
        m37405c(viewHolder);
    }

    /* renamed from: m */
    public final void m37162m(RecyclerView.ViewHolder viewHolder) {
        m37156s(viewHolder);
    }

    /* renamed from: n */
    public void m37161n(RecyclerView.ViewHolder viewHolder) {
    }

    /* renamed from: o */
    public void m37160o(RecyclerView.ViewHolder viewHolder) {
    }

    /* renamed from: p */
    public void m37159p(RecyclerView.ViewHolder viewHolder) {
    }

    /* renamed from: q */
    public void m37158q(RecyclerView.ViewHolder viewHolder) {
    }

    /* renamed from: r */
    public void m37157r(RecyclerView.ViewHolder viewHolder) {
    }

    /* renamed from: s */
    public void m37156s(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo37174b(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i = itemHolderInfo.f5351a;
        int i2 = itemHolderInfo.f5352b;
        View view = viewHolder.itemView;
        int left = itemHolderInfo2 == null ? view.getLeft() : itemHolderInfo2.f5351a;
        int top = itemHolderInfo2 == null ? view.getTop() : itemHolderInfo2.f5352b;
        if (viewHolder.isRemoved() || (i == left && i2 == top)) {
            return mo37168g(viewHolder);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo37180a(viewHolder, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo37177a(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i;
        int i2;
        int i3 = itemHolderInfo.f5351a;
        int i4 = itemHolderInfo.f5352b;
        if (viewHolder2.shouldIgnore()) {
            int i5 = itemHolderInfo.f5351a;
            i = itemHolderInfo.f5352b;
            i2 = i5;
        } else {
            i2 = itemHolderInfo2.f5351a;
            i = itemHolderInfo2.f5352b;
        }
        return mo37178a(viewHolder, viewHolder2, i3, i4, i2, i);
    }

    /* renamed from: a */
    public final void m37176a(RecyclerView.ViewHolder viewHolder, boolean z) {
        m37171c(viewHolder, z);
        m37405c(viewHolder);
    }

    /* renamed from: b */
    public final void m37173b(RecyclerView.ViewHolder viewHolder, boolean z) {
        m37170d(viewHolder, z);
    }
}
