package com.tencent.qcloud.tim.uikit.component.indexlib.suspension;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.TypedValue;
import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public class SuspensionDecoration extends RecyclerView.AbstractC0657h {
    private static int COLOR_TITLE_BG = Color.parseColor("#FFEDEDED");
    private static int COLOR_TITLE_BOTTOM_LINE = Color.parseColor("#FFCACACA");
    private static int COLOR_TITLE_FONT = Color.parseColor("#FF888888");
    private static final String TAG = "SuspensionDecoration";
    private List<? extends ISuspensionInterface> mDatas;
    private int mTitleFontSize;
    private int mTitleHeight;
    private int mHeaderViewCount = 0;
    private Paint mPaint = new Paint();
    private Rect mBounds = new Rect();

    public SuspensionDecoration(Context context, List<? extends ISuspensionInterface> list) {
        this.mDatas = list;
        this.mTitleHeight = (int) TypedValue.applyDimension(1, 33.0f, context.getResources().getDisplayMetrics());
        this.mTitleFontSize = (int) TypedValue.applyDimension(2, 13.0f, context.getResources().getDisplayMetrics());
        this.mPaint.setTextSize(this.mTitleFontSize);
        this.mPaint.setAntiAlias(true);
    }

    public SuspensionDecoration setTitleHeight(int i) {
        this.mTitleHeight = i;
        return this;
    }

    public SuspensionDecoration setColorTitleBg(int i) {
        COLOR_TITLE_BG = i;
        return this;
    }

    public SuspensionDecoration setColorTitleFont(int i) {
        COLOR_TITLE_FONT = i;
        return this;
    }

    public SuspensionDecoration setTitleFontSize(int i) {
        this.mPaint.setTextSize(i);
        return this;
    }

    public SuspensionDecoration setDatas(List<? extends ISuspensionInterface> list) {
        this.mDatas = list;
        return this;
    }

    public int getHeaderViewCount() {
        return this.mHeaderViewCount;
    }

    public SuspensionDecoration setHeaderViewCount(int i) {
        this.mHeaderViewCount = i;
        return this;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        super.onDraw(canvas, recyclerView, uVar);
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0663j jVar = (RecyclerView.C0663j) childAt.getLayoutParams();
            int f = jVar.m22738f() - getHeaderViewCount();
            List<? extends ISuspensionInterface> list = this.mDatas;
            if (list != null && !list.isEmpty() && f <= this.mDatas.size() - 1 && f >= 0 && ((ISuspensionInterface) this.mDatas.get(f)).isShowSuspension() && f > -1) {
                if (f == 0) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, jVar, f);
                } else if (((ISuspensionInterface) this.mDatas.get(f)).getSuspensionTag() != null && !((ISuspensionInterface) this.mDatas.get(f)).getSuspensionTag().equals(((ISuspensionInterface) this.mDatas.get(f - 1)).getSuspensionTag())) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, jVar, f);
                }
            }
        }
    }

    private void drawTitleArea(Canvas canvas, int i, int i2, View view, RecyclerView.C0663j jVar, int i3) {
        this.mPaint.setColor(COLOR_TITLE_BG);
        float f = i;
        float f2 = i2;
        canvas.drawRect(f, (view.getTop() - jVar.topMargin) - this.mTitleHeight, f2, view.getTop() - jVar.topMargin, this.mPaint);
        this.mPaint.setColor(COLOR_TITLE_BOTTOM_LINE);
        canvas.drawRect(f, (view.getTop() - jVar.topMargin) - 1, f2, view.getTop() - jVar.topMargin, this.mPaint);
        this.mPaint.setColor(COLOR_TITLE_FONT);
        this.mPaint.getTextBounds(((ISuspensionInterface) this.mDatas.get(i3)).getSuspensionTag(), 0, ((ISuspensionInterface) this.mDatas.get(i3)).getSuspensionTag().length(), this.mBounds);
        canvas.drawText(((ISuspensionInterface) this.mDatas.get(i3)).getSuspensionTag(), view.getPaddingLeft() + 61, (view.getTop() - jVar.topMargin) - ((this.mTitleHeight / 2) - (this.mBounds.height() / 2)), this.mPaint);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        int findFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition() - getHeaderViewCount();
        List<? extends ISuspensionInterface> list = this.mDatas;
        if (list != null && !list.isEmpty()) {
            boolean z = true;
            if (findFirstVisibleItemPosition <= this.mDatas.size() - 1 && findFirstVisibleItemPosition >= 0 && ((ISuspensionInterface) this.mDatas.get(findFirstVisibleItemPosition)).isShowSuspension()) {
                String suspensionTag = ((ISuspensionInterface) this.mDatas.get(findFirstVisibleItemPosition)).getSuspensionTag();
                View view = recyclerView.findViewHolderForLayoutPosition(getHeaderViewCount() + findFirstVisibleItemPosition).itemView;
                int i = findFirstVisibleItemPosition + 1;
                if (i >= this.mDatas.size() || suspensionTag == null || suspensionTag.equals(((ISuspensionInterface) this.mDatas.get(i)).getSuspensionTag()) || view.getHeight() + view.getTop() >= this.mTitleHeight) {
                    z = false;
                } else {
                    canvas.save();
                    canvas.translate(0.0f, (view.getHeight() + view.getTop()) - this.mTitleHeight);
                }
                this.mPaint.setColor(COLOR_TITLE_BG);
                canvas.drawRect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getRight() - recyclerView.getPaddingRight(), recyclerView.getPaddingTop() + this.mTitleHeight, this.mPaint);
                this.mPaint.setColor(COLOR_TITLE_FONT);
                this.mPaint.getTextBounds(suspensionTag, 0, suspensionTag.length(), this.mBounds);
                int paddingTop = recyclerView.getPaddingTop();
                int i2 = this.mTitleHeight;
                canvas.drawText(suspensionTag, view.getPaddingLeft() + 40, (paddingTop + i2) - ((i2 / 2) - (this.mBounds.height() / 2)), this.mPaint);
                if (z) {
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        super.getItemOffsets(rect, view, recyclerView, uVar);
        int f = ((RecyclerView.C0663j) view.getLayoutParams()).m22738f() - getHeaderViewCount();
        List<? extends ISuspensionInterface> list = this.mDatas;
        if (list != null && !list.isEmpty() && f <= this.mDatas.size() - 1 && f > -1) {
            ISuspensionInterface iSuspensionInterface = (ISuspensionInterface) this.mDatas.get(f);
            if (!iSuspensionInterface.isShowSuspension()) {
                return;
            }
            if (f == 0) {
                rect.set(0, this.mTitleHeight, 0, 0);
            } else if (iSuspensionInterface.getSuspensionTag() != null && !iSuspensionInterface.getSuspensionTag().equals(((ISuspensionInterface) this.mDatas.get(f - 1)).getSuspensionTag())) {
                rect.set(0, this.mTitleHeight, 0, 0);
            }
        }
    }
}
