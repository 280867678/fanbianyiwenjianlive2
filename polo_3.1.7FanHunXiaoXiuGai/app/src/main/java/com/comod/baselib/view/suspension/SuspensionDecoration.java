package com.comod.baselib.view.suspension;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p067e.p130f.p131a.p136e.p146f.ISuspensionInterface;

/* loaded from: classes.dex */
public class SuspensionDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: f */
    public static int f1771f = Color.parseColor("#11000000");

    /* renamed from: g */
    public static int f1772g = Color.parseColor("#666666");

    /* renamed from: a */
    public List<? extends ISuspensionInterface> f1773a;

    /* renamed from: b */
    public Paint f1774b;

    /* renamed from: c */
    public Rect f1775c;

    /* renamed from: d */
    public int f1776d;

    /* renamed from: e */
    public int f1777e;

    public final void drawTitleArea(Canvas canvas, int i, int i2, View view, RecyclerView.LayoutParams layoutParams, int i3) {
        this.f1774b.setColor(f1771f);
        canvas.drawRect(i, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f1776d, i2, view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, this.f1774b);
        this.f1774b.setColor(f1772g);
        this.f1774b.getTextBounds(((ISuspensionInterface) this.f1773a.get(i3)).getSuspensionTag(), 0, ((ISuspensionInterface) this.f1773a.get(i3)).getSuspensionTag().length(), this.f1775c);
        canvas.drawText(((ISuspensionInterface) this.f1773a.get(i3)).getSuspensionTag(), view.getPaddingLeft() + 30, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((this.f1776d / 2) - (this.f1775c.height() / 2)), this.f1774b);
    }

    public int getHeaderViewCount() {
        return this.f1777e;
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition() - getHeaderViewCount();
        List<? extends ISuspensionInterface> list = this.f1773a;
        if (list != null && !list.isEmpty() && viewLayoutPosition <= this.f1773a.size() - 1 && viewLayoutPosition > -1) {
            ISuspensionInterface aVar = (ISuspensionInterface) this.f1773a.get(viewLayoutPosition);
            if (!aVar.isShowSuspension()) {
                return;
            }
            if (viewLayoutPosition == 0) {
                rect.set(0, this.f1776d, 0, 0);
            } else if (aVar.getSuspensionTag() != null && !aVar.getSuspensionTag().equals(((ISuspensionInterface) this.f1773a.get(viewLayoutPosition - 1)).getSuspensionTag())) {
                rect.set(0, this.f1776d, 0, 0);
            }
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition() - getHeaderViewCount();
            List<? extends ISuspensionInterface> list = this.f1773a;
            if (list != null && !list.isEmpty() && viewLayoutPosition <= this.f1773a.size() - 1 && viewLayoutPosition >= 0 && ((ISuspensionInterface) this.f1773a.get(viewLayoutPosition)).isShowSuspension() && viewLayoutPosition > -1) {
                if (viewLayoutPosition == 0) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, layoutParams, viewLayoutPosition);
                } else if (((ISuspensionInterface) this.f1773a.get(viewLayoutPosition)).getSuspensionTag() != null && !((ISuspensionInterface) this.f1773a.get(viewLayoutPosition)).getSuspensionTag().equals(((ISuspensionInterface) this.f1773a.get(viewLayoutPosition - 1)).getSuspensionTag())) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, layoutParams, viewLayoutPosition);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDrawOver(android.graphics.Canvas r12, android.support.p004v7.widget.RecyclerView r13, android.support.p004v7.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.suspension.SuspensionDecoration.onDrawOver(android.graphics.Canvas, android.support.v7.widget.RecyclerView, android.support.v7.widget.RecyclerView$State):void");
    }
}
