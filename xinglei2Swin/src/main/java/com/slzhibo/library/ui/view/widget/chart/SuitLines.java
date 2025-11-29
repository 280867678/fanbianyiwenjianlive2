package com.slzhibo.library.ui.view.widget.chart;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LYModelDataEntity.Data;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SuitLines extends View {
    public static final int CURVE = 0;
    public static final int DASHED = 1;
    public static final int SEGMENT = 1;
    public static final int SOLID = 0;
    public static final String TAG = SuitLines.class.getSimpleName();
    private List<ValueAnimator> animators;
    private int basePadding;
    private Paint basePaint;
    private ValueAnimator clickHintAnimator;
    private int[] clickIndexs;
    private int clickSlop;
    private int countOfY;
    Paint coverLinePaint;
    private int curAnimLine;
    private Map<Integer, List<Unit>> datas;
    private int[] defaultLineColor;
    private int defaultXyColor;
    private float defaultXySize;
    private List<Unit> dynamicList;
    private int edgeEffectColor;
    private EdgeEffect edgeEffectLeft;
    private EdgeEffect edgeEffectRight;
    private float firstX;
    private float firstY;
    private boolean forceToDraw;
    private Handler handler;
    private boolean hasAbsorbLeft;
    private boolean hasAbsorbRight;
    private int hintColor;
    private Paint hintPaint;
    private long intervalOfAnimCost;
    private boolean isAniming;
    private boolean isDynamicMode;
    boolean isStop;
    private float lastOffset;
    private float lastX;
    private int lineStyle;
    private int lineType;
    private TimeInterpolator linearInterpolator;
    private RectF linesArea;
    private long maxOfAnimCost;
    private int maxOfVisible;
    private float maxOffset;
    private int maxVelocity;
    private float[] minAndMaxOfY;
    private boolean needCoverLine;
    private boolean needEdgeEffect;
    private boolean needShowHint;
    private float offset;
    private float orientationX;
    private List<Paint> paints;
    private Path pathDynamic;
    private List<Path> paths;
    private int percentOfStartNextLineAnim;
    private TimeInterpolator pointInterpolator;
    private float realBetween;
    private Scroller scroller;
    private boolean showYGrid;
    private long startTimeOfAnim;
    private int[] suitEdge;
    private Paint tempP;
    private Path tmpPath;
    private VelocityTracker velocityTracker;
    private Paint xyPaint;
    private Bitmap yAreaBuffer;
    private Bitmap yGridBuffer;
    private float zeroAxisValue;

    public SuitLines(Context context) {
        this(context, null);
    }

    public SuitLines(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SuitLines(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.handler = new Handler(Looper.getMainLooper());
        this.linearInterpolator = new LinearInterpolator();
        this.pointInterpolator = new OvershootInterpolator(3.0f);
        this.basePaint = new Paint(1);
        this.xyPaint = new Paint(1);
        this.hintPaint = new Paint(1);
        this.defaultLineColor = new int[]{SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -1};
        this.hintColor = SupportMenu.CATEGORY_MASK;
        this.defaultXyColor = -7829368;
        this.defaultXySize = 8.0f;
        this.paints = new ArrayList();
        this.paths = new ArrayList();
        this.pathDynamic = new Path();
        this.tmpPath = new Path();
        this.coverLinePaint = new Paint(1);
        this.datas = new HashMap();
        this.animators = new ArrayList();
        this.intervalOfAnimCost = 100;
        this.maxOfAnimCost = 1000;
        this.maxOfVisible = 20;
        this.basePadding = 4;
        this.countOfY = 5;
        this.minAndMaxOfY = new float[2];
        this.needEdgeEffect = true;
        this.edgeEffectColor = -7829368;
        this.needShowHint = true;
        this.showYGrid = false;
        this.lineType = 0;
        this.lineStyle = 0;
        this.dynamicList = new ArrayList();
        this.percentOfStartNextLineAnim = 3;
        initOptionalState(context, attributeSet);
        this.basePadding = Util.dip2px((float) this.basePadding);
        this.maxVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.clickSlop = ViewConfiguration.get(context).getScaledEdgeSlop();
        this.scroller = new Scroller(context);
        this.edgeEffectLeft = new EdgeEffect(context);
        this.edgeEffectRight = new EdgeEffect(context);
        setEdgeEffectColor(this.edgeEffectColor);
        this.basePaint.setColor(this.defaultXyColor);
        this.basePaint.setStyle(Style.STROKE);
        this.basePaint.setStrokeWidth((float) Util.dip2px(2.0f));
        this.coverLinePaint.setStyle(Style.STROKE);
        this.coverLinePaint.setStrokeWidth((float) Util.dip2px(1084227584));
        setLineStyle(0);
        this.xyPaint.setTextSize(Util.size2sp(this.defaultXySize, getContext()));
        this.xyPaint.setColor(this.defaultXyColor);
        this.hintPaint.setTextSize(Util.size2sp(12.0f, getContext()));
        this.hintPaint.setColor(this.hintColor);
        this.hintPaint.setStyle(Style.STROKE);
        this.hintPaint.setStrokeWidth(2.0f);
        this.hintPaint.setTextAlign(Align.CENTER);
        this.tempP = new Paint();
    }

    private void initOptionalState(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.suitlines);
        this.defaultXySize = context.getFloat(R.styleable.suitlines_fq_xySize, this.defaultXySize);
        this.defaultXyColor = context.getColor(R.styleable.suitlines_fq_xyColor, this.defaultXyColor);
        this.lineType = context.getInt(R.styleable.suitlines_fq_lineType, 0);
        this.lineStyle = context.getInt(R.styleable.suitlines_fq_lineStyle, 0);
        this.needEdgeEffect = context.getBoolean(R.styleable.suitlines_fq_needEdgeEffect, this.needEdgeEffect);
        this.edgeEffectColor = context.getColor(R.styleable.suitlines_fq_colorEdgeEffect, this.edgeEffectColor);
        this.needShowHint = context.getBoolean(R.styleable.suitlines_fq_needClickHint, this.needShowHint);
        this.hintColor = context.getColor(R.styleable.suitlines_fq_colorHint, this.hintColor);
        this.maxOfVisible = context.getInt(R.styleable.suitlines_fq_maxOfVisible, this.maxOfVisible);
        this.countOfY = context.getInt(R.styleable.suitlines_fq_countOfY, this.countOfY);
        context.recycle();
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        calcAreas();
        if (this.datas.isEmpty() == 0) {
            calcUnitXY();
        }
        if (this.dynamicList.isEmpty() == 0) {
            calcUnitXYDynamic();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (!this.isDynamicMode) {
            if (!this.datas.isEmpty()) {
                if (this.isAniming) {
                }
            }
            recycleVelocityTracker();
            return false;
        } else if (this.dynamicList.isEmpty() || this.isAniming) {
            recycleVelocityTracker();
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.orientationX = motionEvent.getX() - this.lastX;
                    onScroll(this.orientationX);
                    this.lastX = motionEvent.getX();
                    this.velocityTracker.addMovement(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.lastX = motionEvent.getX(0);
                    } else if (actionMasked == 6) {
                        actionMasked = motionEvent.getPointerId(0);
                        while (i < motionEvent.getPointerCount()) {
                            if (motionEvent.getPointerId(i) <= actionMasked) {
                                actionMasked = motionEvent.getPointerId(i);
                            }
                            i++;
                        }
                        if (motionEvent.getPointerId(motionEvent.getActionIndex()) == actionMasked) {
                            actionMasked = motionEvent.getPointerId(motionEvent.getActionIndex() + 1);
                        }
                        this.lastX = motionEvent.getX(motionEvent.findPointerIndex(actionMasked));
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            this.velocityTracker.addMovement(motionEvent);
            this.velocityTracker.computeCurrentVelocity(1000, (float) this.maxVelocity);
            actionMasked = (int) this.velocityTracker.getXVelocity();
            this.velocityTracker.clear();
            if (isArriveAtLeftEdge() || isArriveAtRightEdge()) {
                this.edgeEffectLeft.onRelease();
                this.edgeEffectRight.onRelease();
            } else {
                this.scroller.fling((int) motionEvent.getX(), (int) motionEvent.getY(), actionMasked / 2, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
                invalidate();
            }
            this.lastX = motionEvent.getX();
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        this.lastX = x;
        this.firstX = x;
        this.firstY = motionEvent.getY();
        this.scroller.abortAnimation();
        initOrResetVelocityTracker();
        this.velocityTracker.addMovement(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            onScroll(((float) this.scroller.getCurrX()) - this.lastX);
            this.lastX = (float) this.scroller.getCurrX();
            if (this.needEdgeEffect) {
                if (!this.hasAbsorbLeft && isArriveAtLeftEdge()) {
                    this.hasAbsorbLeft = true;
                    this.edgeEffectLeft.onAbsorb((int) this.scroller.getCurrVelocity());
                } else if (!this.hasAbsorbRight && isArriveAtRightEdge()) {
                    this.hasAbsorbRight = true;
                    this.edgeEffectRight.onAbsorb((int) this.scroller.getCurrVelocity());
                }
            }
            postInvalidate();
            return;
        }
        this.hasAbsorbLeft = false;
        this.hasAbsorbRight = false;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (!this.datas.isEmpty() && this.needEdgeEffect) {
            RectF rectF;
            if (!this.edgeEffectLeft.isFinished()) {
                canvas.save();
                canvas.rotate(-90.0f);
                rectF = this.linesArea;
                canvas.translate(-rectF.bottom, rectF.left);
                this.edgeEffectLeft.setSize((int) this.linesArea.height(), (int) this.linesArea.height());
                if (this.edgeEffectLeft.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
            if (!this.edgeEffectRight.isFinished()) {
                canvas.save();
                canvas.rotate(90.0f);
                rectF = this.linesArea;
                canvas.translate(rectF.top, -rectF.right);
                this.edgeEffectRight.setSize((int) this.linesArea.height(), (int) this.linesArea.height());
                if (this.edgeEffectRight.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
        }
    }

    public void setDynamicMode(boolean z) {
        this.isDynamicMode = z;
        if (z) {
            cancelAllAnims();
            reset();
            this.realBetween = (((this.linesArea.width() * true) + this.linesArea.left) / true) / true;
            z = this.dynamicList;
            if (z && z.size() <= false) {
                z = this.dynamicList;
                this.maxOffset = (Math.abs(((Unit) z.get(z.size() - 1)).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                return;
            }
            return;
        }
        z = this.datas;
        if (z && z.get(Integer.valueOf(0))) {
            this.maxOffset = (Math.abs(((Unit) ((List) this.datas.get(Integer.valueOf(0))).get(((List) this.datas.get(Integer.valueOf(0))).size() - 1)).getXY().x) - this.linesArea.width()) - this.linesArea.left;
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF;
        int[] iArr;
        if (this.isDynamicMode) {
            if (!this.dynamicList.isEmpty()) {
                canvas.save();
                rectF = this.linesArea;
                canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
                canvas.translate(this.offset, 0.0f);
                this.suitEdge = findSuitEdgeInVisual2Dynamic();
                iArr = this.suitEdge;
                drawLinesDynamic(canvas, iArr[0], iArr[1]);
                this.lastOffset = this.offset;
                this.forceToDraw = false;
                canvas.restore();
            }
        } else if (!this.datas.isEmpty()) {
            canvas.save();
            rectF = this.linesArea;
            canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
            canvas.translate(this.offset, 0.0f);
            if (!(this.paths.isEmpty() || this.forceToDraw || this.isAniming)) {
                float f = this.lastOffset;
                float f2 = this.offset;
                if (f == f2 || noNeedCalcEdge(f2)) {
                    drawExsitDirectly(canvas);
                    if (this.lastOffset != this.offset) {
                        this.clickIndexs = null;
                    }
                    this.lastOffset = this.offset;
                    this.forceToDraw = false;
                    canvas.restore();
                }
            }
            this.suitEdge = findSuitEdgeInVisual2();
            iArr = this.suitEdge;
            drawLines(canvas, iArr[0], iArr[1]);
            if (this.lastOffset != this.offset) {
                this.clickIndexs = null;
            }
            this.lastOffset = this.offset;
            this.forceToDraw = false;
            canvas.restore();
        }
    }

    private boolean noNeedCalcEdge(float f) {
        int[] iArr = this.suitEdge;
        Integer valueOf = Integer.valueOf(0);
        if (iArr == null || ((Unit) ((List) this.datas.get(valueOf)).get(this.suitEdge[0])).getXY().x > this.linesArea.left - f || ((Unit) ((List) this.datas.get(valueOf)).get(this.suitEdge[1])).getXY().x < this.linesArea.right - f) {
            return false;
        }
        return true;
    }

    private boolean noNeedCalcEdgeDynamic(float f) {
        int[] iArr = this.suitEdge;
        if (iArr == null || ((Unit) this.dynamicList.get(iArr[0])).getXY().x > this.linesArea.left - f || ((Unit) this.dynamicList.get(this.suitEdge[1])).getXY().x < this.linesArea.right - f) {
            return false;
        }
        return true;
    }

    private void onScroll(float f) {
        float f2 = 0.0f;
        if (this.maxOffset > 0.0f) {
            this.offset += f;
            f = this.offset;
            if (f <= 0.0f) {
                f = Math.abs(f);
                float f3 = this.maxOffset;
                f2 = f > f3 ? -f3 : this.offset;
            }
            this.offset = f2;
            invalidate();
        }
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private boolean isArriveAtLeftEdge() {
        return this.offset == 0.0f && this.orientationX > 0.0f;
    }

    private boolean isArriveAtRightEdge() {
        return Math.abs(this.offset) == Math.abs(this.maxOffset) && this.orientationX < 0.0f;
    }

    private int[] findSuitEdgeInVisual2() {
        int min;
        int i;
        float f = this.offset;
        Integer valueOf = Integer.valueOf(0);
        if (f == 0.0f) {
            min = Math.min(((List) this.datas.get(valueOf)).size() - 1, this.maxOfVisible - 1);
            i = 0;
        } else if (Math.abs(f) == this.maxOffset) {
            i = ((List) this.datas.get(valueOf)).size() - 1;
            min = i;
            i = (i - this.maxOfVisible) + 1;
        } else {
            i = (int) (Math.abs(this.offset) / this.realBetween);
            min = this.maxOfVisible + i;
        }
        return new int[]{i, min};
    }

    private int[] findSuitEdgeInVisual2Dynamic() {
        int size;
        int i;
        float f = this.offset;
        if (f == 0.0f) {
            size = this.dynamicList.size() - 1;
            i = 0;
        } else if (Math.abs(f) == this.maxOffset) {
            i = this.dynamicList.size() - 1;
            size = i;
            i = (int) (((float) i) - (this.linesArea.width() / this.realBetween));
        } else {
            i = (int) (Math.abs(this.offset) / this.realBetween);
            size = (int) (((float) i) + (this.linesArea.width() / this.realBetween));
        }
        return new int[]{i, size};
    }

    private void drawLines(Canvas canvas, int i, int i2) {
        int i3;
        SuitLines suitLines = this;
        int i4 = i;
        int i5 = i2;
        for (i3 = 0; i3 < suitLines.paths.size(); i3++) {
            ((Path) suitLines.paths.get(i3)).reset();
        }
        i3 = i4;
        while (i3 <= i5) {
            for (int i6 = 0; i6 < suitLines.datas.size(); i6++) {
                Unit unit = (Unit) ((List) suitLines.datas.get(Integer.valueOf(i6))).get(i3);
                float f = suitLines.zeroAxisValue;
                float percent = f - ((f - unit.getXY().y) * unit.getPercent());
                if (i3 == i4) {
                    ((Path) suitLines.paths.get(i6)).moveTo(unit.getXY().x, percent);
                } else {
                    int i7 = suitLines.lineType;
                    if (i7 == 1) {
                        ((Path) suitLines.paths.get(i6)).lineTo(unit.getXY().x, percent);
                    } else if (i7 == 0) {
                        Unit unit2 = (Unit) ((List) suitLines.datas.get(Integer.valueOf(i6))).get(i3 - 1);
                        Path path = (Path) suitLines.paths.get(i6);
                        float f2 = (unit2.getXY().x + unit.getXY().x) / 2.0f;
                        float f3 = suitLines.zeroAxisValue;
                        path.cubicTo(f2, f3 - ((f3 - unit2.getXY().y) * unit2.getPercent()), (unit2.getXY().x + unit.getXY().x) / 2.0f, percent, unit.getXY().x, percent);
                    }
                    if (!suitLines.needCoverLine && isLineFill() && i3 == i5) {
                        ((Path) suitLines.paths.get(i6)).lineTo(unit.getXY().x, suitLines.linesArea.bottom);
                        ((Path) suitLines.paths.get(i6)).lineTo(((Unit) ((List) suitLines.datas.get(Integer.valueOf(i6))).get(i4)).getXY().x, suitLines.linesArea.bottom);
                        ((Path) suitLines.paths.get(i6)).close();
                    }
                }
            }
            i3++;
        }
        drawExsitDirectly(canvas);
    }

    private void drawLinesDynamic(Canvas canvas, int i, int i2) {
        this.pathDynamic.reset();
        int i3 = i;
        while (i3 <= i2) {
            Unit unit = (Unit) this.dynamicList.get(i3);
            float f = this.zeroAxisValue;
            f -= (f - unit.getXY().y) * unit.getPercent();
            if (i3 == i) {
                this.pathDynamic.moveTo(unit.getXY().x, f);
            } else {
                int i4 = this.lineType;
                if (i4 == 1) {
                    this.pathDynamic.lineTo(unit.getXY().x, f);
                } else if (i4 == 0) {
                    Unit unit2 = (Unit) this.dynamicList.get(i3 - 1);
                    this.pathDynamic.quadTo((unit2.getXY().x + unit.getXY().x) / 2.0f, (unit2.getXY().y + f) / 2.0f, unit.getXY().x, f);
                }
                if (!this.needCoverLine && isLineFill() && i3 == i2) {
                    this.pathDynamic.lineTo(unit.getXY().x, this.linesArea.bottom);
                    this.pathDynamic.lineTo(((Unit) this.dynamicList.get(i)).getXY().x, this.linesArea.bottom);
                    this.pathDynamic.close();
                }
            }
            i3++;
        }
        drawExsitDirectlyDynamic(canvas);
    }

    private void drawExsitDirectly(Canvas canvas) {
        for (int i = 0; i < this.datas.size(); i++) {
            if (isLineFill()) {
                boolean z = this.needCoverLine;
                if (z) {
                    if (z) {
                        this.coverLinePaint.setColor(Util.tryGetStartColorOfLinearGradient((LinearGradient) ((Paint) this.paints.get(i)).getShader()));
                        canvas.save();
                        RectF rectF = this.linesArea;
                        float f = rectF.left;
                        float f2 = this.offset;
                        canvas.clipRect(f - f2, rectF.top, rectF.right - f2, rectF.bottom);
                        canvas.drawPath((Path) this.paths.get(i), this.coverLinePaint);
                        canvas.restore();
                        this.tmpPath.set((Path) this.paths.get(i));
                        this.tmpPath.lineTo(((Unit) ((List) this.datas.get(Integer.valueOf(i))).get(this.suitEdge[1])).getXY().x, this.linesArea.bottom);
                        this.tmpPath.lineTo(((Unit) ((List) this.datas.get(Integer.valueOf(i))).get(this.suitEdge[0])).getXY().x, this.linesArea.bottom);
                        this.tmpPath.close();
                        canvas.drawPath(this.tmpPath, (Paint) this.paints.get(i));
                        this.tmpPath.reset();
                    }
                }
            }
            canvas.drawPath((Path) this.paths.get(i), (Paint) this.paints.get(i));
        }
    }

    private void drawExsitDirectlyDynamic(Canvas canvas) {
        canvas.drawPath(this.pathDynamic, this.basePaint);
    }

    private LinearGradient buildPaintColor(int[] iArr) {
        int[] iArr2;
        if (iArr == null || iArr.length >= 2) {
            iArr2 = iArr;
        } else {
            iArr2 = new int[]{iArr[0], iArr[0]};
        }
        RectF rectF = this.linesArea;
        float f = rectF.left;
        return new LinearGradient(f, rectF.top, f, rectF.bottom, iArr2, null, TileMode.CLAMP);
    }

    private Paint buildNewPaint() {
        Paint paint = new Paint();
        paint.set(this.basePaint);
        return paint;
    }

    public void clearDynamicPath() {
        this.isStop = false;
        this.pathDynamic.reset();
        this.dynamicList.clear();
        this.offset = 0.0f;
        this.maxOffset = 0.0f;
        invalidate();
    }

    private void feedInternal(Map<Integer, List<Unit>> map, List<Paint> list, boolean z) {
        cancelAllAnims();
        reset();
        if (map.isEmpty()) {
            invalidate();
        } else if (map.size() == list.size()) {
            this.paints.clear();
            this.paints.addAll(list);
            if (map.size() != this.paths.size()) {
                this.paths.clear();
                for (list = null; list < map.size(); list++) {
                    this.paths.add(new Path());
                }
            }
            this.datas.putAll(map);
            calcAreas();
            calcUnitXY();
            this.forceToDraw = true;
            invalidate();
        } else {
            throw new IllegalArgumentException("线的数量应该和画笔数量对应");
        }
    }

    public void addValue(final Unit unit) {
        if (this.isDynamicMode && !this.isStop) {
            this.handler.post(new Runnable() {
                public void run() {
                    SuitLines.this.dynamicList.add(unit);
                    SuitLines.this.calcAreas();
                    SuitLines.this.calcUnitXYDynamic();
                    SuitLines.this.forceToDraw = true;
                    SuitLines.this.invalidate();
                }
            });
        }
    }

    public Data getCustomLYModelDataEntity() {
        int i;
        Data data = new Data();
        StringBuffer stringBuffer = new StringBuffer();
        List list = this.dynamicList;
        if (list == null || list.size() <= 0) {
            i = 0;
        } else {
            list = this.dynamicList;
            i = new BigDecimal((double) Math.abs(((Unit) list.get(list.size() - 1)).getXY().x)).divide(new BigDecimal((double) (this.linesArea.width() * 3.0f)), 2, 4).multiply(new BigDecimal(30)).intValue();
            if (i == 0) {
                i = 1;
            }
            int i2 = i * 2;
            int size = this.dynamicList.size() % i2 == 0 ? this.dynamicList.size() / i2 : (this.dynamicList.size() / i2) + 1;
            for (i2 = 0; i2 < this.dynamicList.size(); i2 += size) {
                stringBuffer.append(((Unit) this.dynamicList.get(i2)).getFormatValue());
                stringBuffer.append(",");
            }
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return data;
        }
        data.waveBand = stringBuffer.substring(0, stringBuffer.length() - 1);
        data.duration = String.valueOf(i);
        return data;
    }

    public int getCustomTime() {
        List list = this.dynamicList;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        list = this.dynamicList;
        int intValue = new BigDecimal((double) Math.abs(((Unit) list.get(list.size() - 1)).getXY().x)).divide(new BigDecimal((double) (this.linesArea.width() * 3.0f)), 2, 4).multiply(new BigDecimal(30)).intValue();
        if (intValue == 0) {
            return 1;
        }
        return intValue;
    }

    public void setMinAndMaxOfY(float f, float f2) {
        float[] fArr = this.minAndMaxOfY;
        fArr[0] = f;
        fArr[1] = f2;
    }

    private void calcAreas() {
        float max = Math.max(this.xyPaint.measureText("00"), Math.max(this.xyPaint.measureText(String.valueOf(this.minAndMaxOfY[0])), this.xyPaint.measureText(String.valueOf(this.minAndMaxOfY[1]))));
        RectF rectF = new RectF((float) (getPaddingLeft() + this.basePadding), (float) (getPaddingTop() + this.basePadding), (float) ((getMeasuredWidth() - getPaddingRight()) - this.basePadding), (float) (getMeasuredHeight() - getPaddingBottom()));
        float f = rectF.left;
        float f2 = rectF.top;
        max += f;
        int i = this.basePadding;
        RectF rectF2 = new RectF(f, f2, max + ((float) i), rectF.bottom - ((float) (i * 2)));
        this.linesArea = new RectF(rectF2.right + 1.0f, rectF2.top, rectF.right, rectF2.bottom);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("linesArea = ");
        stringBuilder.append(this.linesArea);
        Log.i("meme", stringBuilder.toString());
    }

    private void calcUnitXYDynamic() {
        float[] fArr = this.minAndMaxOfY;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.realBetween = (((this.linesArea.width() * 3.0f) + this.linesArea.left) / 30.0f) / 30.0f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("calcUnitXYDynamic...realBetween = ");
        stringBuilder.append(this.realBetween);
        Log.i("meme", stringBuilder.toString());
        float strokeWidth = this.basePaint.getStrokeWidth() / 2.0f;
        for (int i = 0; i < this.dynamicList.size(); i++) {
            float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(((Unit) this.dynamicList.get(i)).getValue())).subtract(new BigDecimal(Float.toString(this.minAndMaxOfY[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
            Unit unit = (Unit) this.dynamicList.get(i);
            RectF rectF = this.linesArea;
            float f = rectF.left + (this.realBetween * ((float) i));
            float height = rectF.top + (rectF.height() * floatValue);
            floatValue = floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f;
            unit.setXY(new PointF(f, height + floatValue));
            if (i == this.dynamicList.size() - 1) {
                this.maxOffset = (Math.abs(((Unit) this.dynamicList.get(i)).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                if (Math.abs(((Unit) this.dynamicList.get(i)).getXY().x) >= (this.linesArea.width() * 3.0f) + this.linesArea.left) {
                    this.isStop = true;
                }
                if (this.maxOffset > 0.0f) {
                    onScroll(-this.realBetween);
                }
            }
        }
        RectF rectF2 = this.linesArea;
        strokeWidth = rectF2.top;
        abs = rectF2.height();
        float[] fArr2 = this.minAndMaxOfY;
        this.zeroAxisValue = strokeWidth + ((abs * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    private void calcUnitXY() {
        float[] fArr = this.minAndMaxOfY;
        float f = fArr[1];
        Integer valueOf = Integer.valueOf(0);
        float abs = Math.abs(f - fArr[0]);
        this.realBetween = this.linesArea.width() / ((float) (this.maxOfVisible - 1));
        f = ((Paint) this.paints.get(0)).getStrokeWidth() / 2.0f;
        for (int i = 0; i < ((List) this.datas.get(valueOf)).size(); i++) {
            for (int i2 = 0; i2 < this.datas.size(); i2++) {
                float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(((Unit) ((List) this.datas.get(Integer.valueOf(i2))).get(i)).getValue())).subtract(new BigDecimal(Float.toString(this.minAndMaxOfY[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
                Unit unit = (Unit) ((List) this.datas.get(Integer.valueOf(i2))).get(i);
                RectF rectF = this.linesArea;
                float f2 = rectF.left + (this.realBetween * ((float) i));
                float height = rectF.top + (rectF.height() * floatValue);
                floatValue = floatValue == 0.0f ? f : floatValue == 1.0f ? -f : 0.0f;
                unit.setXY(new PointF(f2, height + floatValue));
                if (i == ((List) this.datas.get(valueOf)).size() - 1) {
                    this.maxOffset = (Math.abs(((Unit) ((List) this.datas.get(Integer.valueOf(i2))).get(i)).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                }
            }
        }
        RectF rectF2 = this.linesArea;
        f = rectF2.top;
        abs = rectF2.height();
        float[] fArr2 = this.minAndMaxOfY;
        this.zeroAxisValue = f + ((abs * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    private void cancelAllAnims() {
        this.handler.removeCallbacksAndMessages(null);
        this.scroller.abortAnimation();
        ValueAnimator valueAnimator = this.clickHintAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.clickHintAnimator.removeAllUpdateListeners();
            this.clickHintAnimator.cancel();
            this.hintPaint.setAlpha(100);
            this.clickHintAnimator = null;
        }
        int i = 0;
        if (!this.animators.isEmpty()) {
            for (int i2 = 0; i2 < this.animators.size(); i2++) {
                ((ValueAnimator) this.animators.get(i2)).removeAllUpdateListeners();
                if (((ValueAnimator) this.animators.get(i2)).isRunning()) {
                    ((ValueAnimator) this.animators.get(i2)).cancel();
                }
            }
            this.animators.clear();
        }
        if (!this.datas.isEmpty()) {
            for (List list : this.datas.values()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Unit) list.get(i3)).cancelToEndAnim();
                }
            }
        }
        while (i < this.paths.size()) {
            ((Path) this.paths.get(i)).reset();
            i++;
        }
        invalidate();
    }

    private void reset() {
        invalidateYBuffer();
        this.offset = 0.0f;
        this.realBetween = 0.0f;
        this.suitEdge = null;
        this.clickIndexs = null;
        this.datas.clear();
    }

    private void invalidateYBuffer() {
        Bitmap bitmap = this.yAreaBuffer;
        if (bitmap != null) {
            bitmap.recycle();
            this.yAreaBuffer = null;
        }
        bitmap = this.yGridBuffer;
        if (bitmap != null) {
            bitmap.recycle();
            this.yGridBuffer = null;
        }
    }

    public boolean isLineFill() {
        return this.basePaint.getStyle() == Style.FILL;
    }

    public void setLineStyle(int i) {
        PathEffect dashPathEffect;
        this.lineStyle = i;
        i = this.basePaint;
        int i2 = 0;
        if (this.lineStyle == 1) {
            dashPathEffect = new DashPathEffect(new float[]{(float) Util.dip2px(3.0f), (float) Util.dip2px(6.0f)}, 0.0f);
        } else {
            dashPathEffect = null;
        }
        i.setPathEffect(dashPathEffect);
        if (this.datas.isEmpty() == 0) {
            while (i2 < this.paints.size()) {
                this.forceToDraw = true;
                ((Paint) this.paints.get(i2)).setPathEffect(this.basePaint.getPathEffect());
                i2++;
            }
            postInvalidate();
        }
    }

    public void setEdgeEffectColor(int i) {
        this.needEdgeEffect = true;
        this.edgeEffectColor = i;
        Util.trySetColorForEdgeEffect(this.edgeEffectLeft, this.edgeEffectColor);
        Util.trySetColorForEdgeEffect(this.edgeEffectRight, this.edgeEffectColor);
        postInvalidate();
    }

    public void feed(List<Unit> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            final Map hashMap = new HashMap();
            hashMap.put(Integer.valueOf(0), list);
            this.handler.post(new Runnable() {
                public void run() {
                    SuitLines.this.feedInternal(hashMap, Arrays.asList(new Paint[]{r0.buildNewPaint()}), false);
                }
            });
        }
    }

    public boolean hasCustomData() {
        List list = this.dynamicList;
        return list != null && list.size() > 0;
    }
}
