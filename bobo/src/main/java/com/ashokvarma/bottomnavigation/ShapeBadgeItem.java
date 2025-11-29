package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.internal.view.SupportMenu;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ashokvarma.bottomnavigation.utils.Utils;

public class ShapeBadgeItem extends BadgeItem<ShapeBadgeItem> {
    public static final int SHAPE_HEART = 2;
    public static final int SHAPE_OVAL = 0;
    public static final int SHAPE_RECTANGLE = 1;
    public static final int SHAPE_STAR_3_VERTICES = 3;
    public static final int SHAPE_STAR_4_VERTICES = 4;
    public static final int SHAPE_STAR_5_VERTICES = 5;
    public static final int SHAPE_STAR_6_VERTICES = 6;
    private Paint mCanvasPaint = new Paint();
    private RectF mCanvasRect = new RectF();
    private int mEdgeMarginInPx;
    private int mHeightInPixels;
    private Path mPath = new Path();
    private int mShape = 5;
    private int mShapeColor = SupportMenu.CATEGORY_MASK;
    private String mShapeColorCode;
    private int mShapeColorResource;
    private int mWidthInPixels;

    private double getStarAntiClockRotationOffset(int i) {
        if (i == 5) {
            return 0.3141592653589793d;
        }
        return i == 6 ? 0.5235987755982988d : 0.0d;
    }

    /* access modifiers changed from: package-private */
    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public ShapeBadgeItem getSubInstance() {
        return this;
    }

    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public /* bridge */ /* synthetic */ boolean isHidden() {
        return super.isHidden();
    }

    public ShapeBadgeItem() {
        this.mCanvasPaint.setColor(this.mShapeColor);
        this.mCanvasPaint.setAntiAlias(true);
        this.mCanvasPaint.setStyle(Paint.Style.FILL);
    }

    public ShapeBadgeItem setShape(int i) {
        this.mShape = i;
        refreshDraw();
        return this;
    }

    public ShapeBadgeItem setShapeColorResource(@ColorRes int i) {
        this.mShapeColorResource = i;
        refreshColor();
        return this;
    }

    public ShapeBadgeItem setShapeColor(@Nullable String str) {
        this.mShapeColorCode = str;
        refreshColor();
        return this;
    }

    public ShapeBadgeItem setShapeColor(int i) {
        this.mShapeColor = i;
        refreshColor();
        return this;
    }

    public ShapeBadgeItem setSizeInDp(Context context, int i, int i2) {
        this.mHeightInPixels = Utils.dp2px(context, (float) i);
        this.mWidthInPixels = Utils.dp2px(context, (float) i2);
        if (isWeakReferenceValid()) {
            getTextView().get().setDimens(this.mWidthInPixels, this.mHeightInPixels);
        }
        return this;
    }

    public ShapeBadgeItem setSizeInPixels(int i, int i2) {
        this.mHeightInPixels = i;
        this.mWidthInPixels = i2;
        if (isWeakReferenceValid()) {
            getTextView().get().setDimens(this.mWidthInPixels, this.mHeightInPixels);
        }
        return this;
    }

    public ShapeBadgeItem setEdgeMarginInDp(Context context, int i) {
        this.mEdgeMarginInPx = Utils.dp2px(context, (float) i);
        refreshMargin();
        return this;
    }

    public ShapeBadgeItem setEdgeMarginInPixels(int i) {
        this.mEdgeMarginInPx = i;
        refreshMargin();
        return this;
    }

    /* access modifiers changed from: package-private */
    public void draw(Canvas canvas) {
        this.mCanvasRect.set(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight());
        int i = this.mShape;
        switch (i) {
            case 0:
                canvas.drawOval(this.mCanvasRect, this.mCanvasPaint);
                return;
            case 1:
                canvas.drawRect(this.mCanvasRect, this.mCanvasPaint);
                return;
            case 2:
                drawHeart(canvas);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                drawStar(canvas, i);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: package-private */
    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public void bindToBottomTabInternal(BottomNavigationTab bottomNavigationTab) {
        if (this.mHeightInPixels == 0) {
            this.mHeightInPixels = Utils.dp2px(bottomNavigationTab.getContext(), 12.0f);
        }
        if (this.mWidthInPixels == 0) {
            this.mWidthInPixels = Utils.dp2px(bottomNavigationTab.getContext(), 12.0f);
        }
        if (this.mEdgeMarginInPx == 0) {
            this.mEdgeMarginInPx = Utils.dp2px(bottomNavigationTab.getContext(), 4.0f);
        }
        refreshMargin();
        refreshColor();
        bottomNavigationTab.badgeView.setShapeBadgeItem(this);
        bottomNavigationTab.badgeView.setDimens(this.mWidthInPixels, this.mHeightInPixels);
    }

    private int getShapeColor(Context context) {
        int i = this.mShapeColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mShapeColorCode)) {
            return Color.parseColor(this.mShapeColorCode);
        }
        return this.mShapeColor;
    }

    private void refreshColor() {
        if (isWeakReferenceValid()) {
            this.mCanvasPaint.setColor(getShapeColor(getTextView().get().getContext()));
        }
        refreshDraw();
    }

    private void refreshDraw() {
        if (isWeakReferenceValid()) {
            getTextView().get().recallOnDraw();
        }
    }

    private void refreshMargin() {
        if (isWeakReferenceValid()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getTextView().get().getLayoutParams();
            int i = this.mEdgeMarginInPx;
            marginLayoutParams.bottomMargin = i;
            marginLayoutParams.topMargin = i;
            marginLayoutParams.rightMargin = i;
            marginLayoutParams.leftMargin = i;
            getTextView().get().setLayoutParams(marginLayoutParams);
        }
    }

    private void drawStar(Canvas canvas, int i) {
        int i2;
        float f;
        double d = (double) i;
        Double.isNaN(d);
        double d2 = 6.283185307179586d / d;
        double d3 = d2 / 2.0d;
        double starAntiClockRotationOffset = getStarAntiClockRotationOffset(i);
        float width = ((float) canvas.getWidth()) / 2.0f;
        float height = ((float) canvas.getHeight()) / 2.0f;
        if (canvas.getWidth() > canvas.getHeight()) {
            f = ((float) canvas.getHeight()) * 0.5f;
            i2 = canvas.getHeight();
        } else {
            f = ((float) canvas.getWidth()) * 0.5f;
            i2 = canvas.getWidth();
        }
        this.mPath.reset();
        Path path = this.mPath;
        double d4 = (double) width;
        double d5 = (double) f;
        double d6 = 0.0d - starAntiClockRotationOffset;
        double cos = Math.cos(d6);
        Double.isNaN(d5);
        Double.isNaN(d4);
        double d7 = (double) height;
        double sin = Math.sin(d6);
        Double.isNaN(d5);
        Double.isNaN(d7);
        path.moveTo((float) (d4 + (cos * d5)), (float) (d7 + (sin * d5)));
        Path path2 = this.mPath;
        double d8 = (double) (((float) i2) * 0.25f);
        double d9 = (0.0d + d3) - starAntiClockRotationOffset;
        double cos2 = Math.cos(d9);
        Double.isNaN(d8);
        Double.isNaN(d4);
        float f2 = (float) (d4 + (cos2 * d8));
        double sin2 = Math.sin(d9);
        Double.isNaN(d8);
        Double.isNaN(d7);
        path2.lineTo(f2, (float) ((sin2 * d8) + d7));
        int i3 = 1;
        while (i3 < i) {
            Path path3 = this.mPath;
            double d10 = (double) i3;
            Double.isNaN(d10);
            double d11 = d10 * d2;
            double d12 = d11 - starAntiClockRotationOffset;
            double cos3 = Math.cos(d12);
            Double.isNaN(d5);
            Double.isNaN(d4);
            double sin3 = Math.sin(d12);
            Double.isNaN(d5);
            Double.isNaN(d7);
            path3.lineTo((float) (d4 + (cos3 * d5)), (float) (d7 + (sin3 * d5)));
            Path path4 = this.mPath;
            double d13 = (d11 + d3) - starAntiClockRotationOffset;
            double cos4 = Math.cos(d13);
            Double.isNaN(d8);
            Double.isNaN(d4);
            double sin4 = Math.sin(d13);
            Double.isNaN(d8);
            Double.isNaN(d7);
            path4.lineTo((float) (d4 + (d8 * cos4)), (float) ((d8 * sin4) + d7));
            i3++;
            starAntiClockRotationOffset = starAntiClockRotationOffset;
            d8 = d8;
        }
        this.mPath.close();
        canvas.drawPath(this.mPath, this.mCanvasPaint);
    }

    private void drawHeart(Canvas canvas) {
        float height = (float) (canvas.getHeight() / 3);
        this.mPath.reset();
        this.mPath.moveTo((float) (canvas.getWidth() / 2), (float) canvas.getHeight());
        this.mPath.lineTo(height / 3.0f, (7.0f * height) / 4.0f);
        float f = height * 2.0f;
        this.mPath.arcTo(new RectF(0.0f, 0.0f, (float) (canvas.getWidth() / 2), f), -225.0f, 225.0f);
        this.mPath.arcTo(new RectF((float) (canvas.getWidth() / 2), 0.0f, (float) canvas.getWidth(), f), -180.0f, 225.0f);
        this.mPath.close();
        canvas.drawPath(this.mPath, this.mCanvasPaint);
    }
}
