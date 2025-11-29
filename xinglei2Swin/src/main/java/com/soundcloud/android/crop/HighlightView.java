package com.soundcloud.android.crop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region.Op;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.View;

class HighlightView {
    private static final int DEFAULT_HIGHLIGHT_COLOR = -13388315;
    public static final int GROW_BOTTOM_EDGE = 16;
    public static final int GROW_LEFT_EDGE = 2;
    public static final int GROW_NONE = 1;
    public static final int GROW_RIGHT_EDGE = 4;
    public static final int GROW_TOP_EDGE = 8;
    private static final float HANDLE_RADIUS_DP = 12.0f;
    public static final int MOVE = 32;
    private static final float OUTLINE_DP = 2.0f;
    RectF cropRect;
    Rect drawRect;
    private HandleMode handleMode = HandleMode.Changing;
    private final Paint handlePaint = new Paint();
    private float handleRadius;
    private int highlightColor;
    private RectF imageRect;
    private float initialAspectRatio;
    private boolean isFocused;
    private boolean maintainAspectRatio;
    Matrix matrix;
    private ModifyMode modifyMode = ModifyMode.None;
    private final Paint outlinePaint = new Paint();
    private float outlineWidth;
    private final Paint outsidePaint = new Paint();
    private boolean showCircle;
    private boolean showThirds;
    private View viewContext;

    enum HandleMode {
        Changing,
        Always,
        Never
    }

    enum ModifyMode {
        None,
        Move,
        Grow
    }

    public HighlightView(View view) {
        this.viewContext = view;
        initStyles(view.getContext());
    }

    private void initStyles(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.cropImageStyle, typedValue, true);
        context = context.obtainStyledAttributes(typedValue.resourceId, R.styleable.CropImageView);
        try {
            this.showThirds = context.getBoolean(R.styleable.CropImageView_showThirds, false);
            this.showCircle = context.getBoolean(R.styleable.CropImageView_showCircle, false);
            this.highlightColor = context.getColor(R.styleable.CropImageView_highlightColor, DEFAULT_HIGHLIGHT_COLOR);
            this.handleMode = HandleMode.values()[context.getInt(R.styleable.CropImageView_showHandles, 0)];
        } finally {
            context.recycle();
        }
    }

    public void setup(Matrix matrix, Rect rect, RectF rectF, boolean z) {
        this.matrix = new Matrix(matrix);
        this.cropRect = rectF;
        this.imageRect = new RectF(rect);
        this.maintainAspectRatio = z;
        this.initialAspectRatio = this.cropRect.width() / this.cropRect.height();
        this.drawRect = computeLayout();
        this.outsidePaint.setARGB(125, 50, 50, 50);
        this.outlinePaint.setStyle(Style.STROKE);
        this.outlinePaint.setAntiAlias(true);
        this.outlineWidth = dpToPx(OUTLINE_DP);
        this.handlePaint.setColor(this.highlightColor);
        this.handlePaint.setStyle(Style.FILL);
        this.handlePaint.setAntiAlias(true);
        this.handleRadius = dpToPx(HANDLE_RADIUS_DP);
        this.modifyMode = ModifyMode.None;
    }

    private float dpToPx(float f) {
        return f * this.viewContext.getResources().getDisplayMetrics().density;
    }

    protected void draw(Canvas canvas) {
        canvas.save();
        Path path = new Path();
        this.outlinePaint.setStrokeWidth(this.outlineWidth);
        if (hasFocus()) {
            Rect rect = new Rect();
            this.viewContext.getDrawingRect(rect);
            path.addRect(new RectF(this.drawRect), Direction.CW);
            this.outlinePaint.setColor(this.highlightColor);
            if (isClipPathSupported(canvas)) {
                canvas.clipPath(path, Op.DIFFERENCE);
                canvas.drawRect(rect, this.outsidePaint);
            } else {
                drawOutsideFallback(canvas);
            }
            canvas.restore();
            canvas.drawPath(path, this.outlinePaint);
            if (this.showThirds) {
                drawThirds(canvas);
            }
            if (this.showCircle) {
                drawCircle(canvas);
            }
            HandleMode handleMode = this.handleMode;
            if (handleMode == HandleMode.Always || (handleMode == HandleMode.Changing && this.modifyMode == ModifyMode.Grow)) {
                drawHandles(canvas);
                return;
            }
            return;
        }
        this.outlinePaint.setColor(-16777216);
        canvas.drawRect(this.drawRect, this.outlinePaint);
    }

    private void drawOutsideFallback(Canvas canvas) {
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, (float) canvas.getWidth(), (float) this.drawRect.top, this.outsidePaint);
        canvas2.drawRect(0.0f, (float) this.drawRect.bottom, (float) canvas.getWidth(), (float) canvas.getHeight(), this.outsidePaint);
        Rect rect = this.drawRect;
        Canvas canvas3 = canvas;
        canvas3.drawRect(0.0f, (float) rect.top, (float) rect.left, (float) rect.bottom, this.outsidePaint);
        rect = this.drawRect;
        canvas3.drawRect((float) rect.right, (float) rect.top, (float) canvas.getWidth(), (float) this.drawRect.bottom, this.outsidePaint);
    }

    @SuppressLint({"NewApi"})
    private boolean isClipPathSupported(Canvas canvas) {
        int i = VERSION.SDK_INT;
        if (i == 17) {
            return null;
        }
        if (i >= 14) {
            if (i <= 15) {
                return canvas.isHardwareAccelerated() ^ 1;
            }
        }
        return true;
    }

    private void drawHandles(Canvas canvas) {
        Rect rect = this.drawRect;
        int i = rect.left;
        int i2 = ((rect.right - i) / 2) + i;
        int i3 = rect.top;
        i3 += (rect.bottom - i3) / 2;
        float f = (float) i;
        float f2 = (float) i3;
        canvas.drawCircle(f, f2, this.handleRadius, this.handlePaint);
        f = (float) i2;
        canvas.drawCircle(f, (float) this.drawRect.top, this.handleRadius, this.handlePaint);
        canvas.drawCircle((float) this.drawRect.right, f2, this.handleRadius, this.handlePaint);
        canvas.drawCircle(f, (float) this.drawRect.bottom, this.handleRadius, this.handlePaint);
    }

    private void drawThirds(Canvas canvas) {
        this.outlinePaint.setStrokeWidth(1.0f);
        Rect rect = this.drawRect;
        int i = rect.right;
        int i2 = rect.left;
        float f = (float) ((i - i2) / 3);
        int i3 = rect.bottom;
        int i4 = rect.top;
        float f2 = (float) ((i3 - i4) / 3);
        Canvas canvas2 = canvas;
        canvas2.drawLine(((float) i2) + f, (float) i4, ((float) i2) + f, (float) i3, this.outlinePaint);
        rect = this.drawRect;
        i2 = rect.left;
        f *= OUTLINE_DP;
        canvas2.drawLine(((float) i2) + f, (float) rect.top, ((float) i2) + f, (float) rect.bottom, this.outlinePaint);
        rect = this.drawRect;
        float f3 = (float) rect.left;
        i = rect.top;
        canvas2.drawLine(f3, ((float) i) + f2, (float) rect.right, ((float) i) + f2, this.outlinePaint);
        rect = this.drawRect;
        f3 = (float) rect.left;
        i = rect.top;
        f2 *= OUTLINE_DP;
        canvas2.drawLine(f3, ((float) i) + f2, (float) rect.right, ((float) i) + f2, this.outlinePaint);
    }

    private void drawCircle(Canvas canvas) {
        this.outlinePaint.setStrokeWidth(1.0f);
        canvas.drawOval(new RectF(this.drawRect), this.outlinePaint);
    }

    public void setMode(ModifyMode modifyMode) {
        if (modifyMode != this.modifyMode) {
            this.modifyMode = modifyMode;
            this.viewContext.invalidate();
        }
    }

    public int getHit(float f, float f2) {
        Rect computeLayout = computeLayout();
        Object obj = null;
        Object obj2 = (f2 < ((float) computeLayout.top) - 20.0f || f2 >= ((float) computeLayout.bottom) + 20.0f) ? null : 1;
        if (f >= ((float) computeLayout.left) - 20.0f && f < ((float) computeLayout.right) + 20.0f) {
            obj = 1;
        }
        int i = (Math.abs(((float) computeLayout.left) - f) >= 20.0f || obj2 == null) ? 1 : 3;
        if (Math.abs(((float) computeLayout.right) - f) < 20.0f && obj2 != null) {
            i |= 4;
        }
        if (Math.abs(((float) computeLayout.top) - f2) < 20.0f && r3 != null) {
            i |= 8;
        }
        if (Math.abs(((float) computeLayout.bottom) - f2) < 20.0f && r3 != null) {
            i |= 16;
        }
        return (i != 1 || computeLayout.contains((int) f, (int) f2) == null) ? i : 32;
    }

    void handleMotion(int i, float f, float f2) {
        Rect computeLayout = computeLayout();
        if (i == 32) {
            moveBy(f * (this.cropRect.width() / ((float) computeLayout.width())), f2 * (this.cropRect.height() / ((float) computeLayout.height())));
            return;
        }
        if ((i & 6) == 0) {
            f = 0.0f;
        }
        if ((i & 24) == 0) {
            f2 = 0.0f;
        }
        f2 *= this.cropRect.height() / ((float) computeLayout.height());
        int i2 = -1;
        float width = ((float) ((i & 2) != 0 ? -1 : 1)) * (f * (this.cropRect.width() / ((float) computeLayout.width())));
        if ((i & 8) == 0) {
            i2 = 1;
        }
        growBy(width, ((float) i2) * f2);
    }

    void moveBy(float f, float f2) {
        Rect rect = new Rect(this.drawRect);
        this.cropRect.offset(f, f2);
        f = this.cropRect;
        f.offset(Math.max(0.0f, this.imageRect.left - f.left), Math.max(0.0f, this.imageRect.top - this.cropRect.top));
        f = this.cropRect;
        f.offset(Math.min(0.0f, this.imageRect.right - f.right), Math.min(0.0f, this.imageRect.bottom - this.cropRect.bottom));
        this.drawRect = computeLayout();
        rect.union(this.drawRect);
        f = this.handleRadius;
        rect.inset(-((int) f), -((int) f));
        this.viewContext.invalidate(rect);
    }

    void growBy(float f, float f2) {
        if (this.maintainAspectRatio) {
            if (f != 0.0f) {
                f2 = f / this.initialAspectRatio;
            } else if (f2 != 0.0f) {
                f = this.initialAspectRatio * f2;
            }
        }
        RectF rectF = new RectF(this.cropRect);
        if (f > 0.0f && rectF.width() + (f * OUTLINE_DP) > this.imageRect.width()) {
            f = (this.imageRect.width() - rectF.width()) / OUTLINE_DP;
            if (this.maintainAspectRatio) {
                f2 = f / this.initialAspectRatio;
            }
        }
        if (f2 > 0.0f && rectF.height() + (f2 * OUTLINE_DP) > this.imageRect.height()) {
            f2 = (this.imageRect.height() - rectF.height()) / OUTLINE_DP;
            if (this.maintainAspectRatio) {
                f = this.initialAspectRatio * f2;
            }
        }
        rectF.inset(-f, -f2);
        f2 = 25.0f;
        if (rectF.width() < 25.0f) {
            rectF.inset((-(25.0f - rectF.width())) / OUTLINE_DP, 0.0f);
        }
        if (this.maintainAspectRatio != null) {
            f2 = 25.0f / this.initialAspectRatio;
        }
        if (rectF.height() < f2) {
            rectF.inset(0.0f, (-(f2 - rectF.height())) / OUTLINE_DP);
        }
        f = rectF.left;
        f2 = this.imageRect;
        float f3 = f2.left;
        if (f < f3) {
            rectF.offset(f3 - f, 0.0f);
        } else {
            f = rectF.right;
            f2 = f2.right;
            if (f > f2) {
                rectF.offset(-(f - f2), 0.0f);
            }
        }
        f = rectF.top;
        f2 = this.imageRect;
        f3 = f2.top;
        if (f < f3) {
            rectF.offset(0.0f, f3 - f);
        } else {
            f = rectF.bottom;
            f2 = f2.bottom;
            if (f > f2) {
                rectF.offset(0.0f, -(f - f2));
            }
        }
        this.cropRect.set(rectF);
        this.drawRect = computeLayout();
        this.viewContext.invalidate();
    }

    public Rect getScaledCropRect(float f) {
        RectF rectF = this.cropRect;
        return new Rect((int) (rectF.left * f), (int) (rectF.top * f), (int) (rectF.right * f), (int) (rectF.bottom * f));
    }

    private Rect computeLayout() {
        RectF rectF = this.cropRect;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.matrix.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    public void invalidate() {
        this.drawRect = computeLayout();
    }

    public boolean hasFocus() {
        return this.isFocused;
    }

    public void setFocus(boolean z) {
        this.isFocused = z;
    }
}
