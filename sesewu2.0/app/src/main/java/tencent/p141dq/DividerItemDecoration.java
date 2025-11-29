package tencent.p141dq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.pro.UContent;
import java.util.Objects;
import tencent.p179f0.ContextCompat;
import tencent.p195fg.KHUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.dq.a */
/* loaded from: classes.dex */
public final class DividerItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final Drawable f8050a;

    public DividerItemDecoration(Context context, int i) {
        C5964j.m2153e(context, UContent.f3484Q);
        Object obj = ContextCompat.f8603a;
        Drawable drawable = context.getDrawable(i);
        C5964j.m2155c(drawable);
        C5964j.m2154d(drawable, "getDrawable(context, dividerRes)!!");
        this.f8050a = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        C5964j.m2153e(canvas, KHUtil.f9281a);
        C5964j.m2153e(recyclerView, "parent");
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount) {
            i++;
            View childAt = recyclerView.getChildAt(i);
            C5964j.m2154d(childAt, "parent.getChildAt(i)");
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0174p) layoutParams)).bottomMargin;
            this.f8050a.setBounds(paddingLeft, bottom, width, this.f8050a.getIntrinsicHeight() + bottom);
            this.f8050a.draw(canvas);
        }
    }
}
