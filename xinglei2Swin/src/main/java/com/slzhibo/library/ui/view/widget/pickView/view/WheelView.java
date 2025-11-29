package com.slzhibo.library.ui.view.widget.pickView.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.IPickerViewData;
import com.slzhibo.library.ui.view.widget.pickView.listener.LoopViewGestureListener;
import com.slzhibo.library.ui.view.widget.pickView.listener.OnItemSelectedListener;
import com.slzhibo.library.ui.view.widget.pickView.timer.InertiaTimerTask;
import com.slzhibo.library.ui.view.widget.pickView.timer.MessageHandler;
import com.slzhibo.library.ui.view.widget.pickView.timer.SmoothScrollTimerTask;
import com.youdao.sdk.app.other.t;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class WheelView extends View {
    private static final float SCALE_CONTENT = 0.8f;
    private static final String[] TIME_NUM = new String[]{"00", t.MCC_CUCC, "02", t.MCC_CTCC, "04", "05", "06", "07", "08", "09"};
    private static final int VELOCITY_FLING = 5;
    private float CENTER_CONTENT_OFFSET;
    private WheelAdapter adapter;
    private float centerY;
    private Context context;
    private int dividerColor;
    private DividerType dividerType;
    private int dividerWidth;
    private int drawCenterContentStart;
    private int drawOutContentStart;
    private float firstLineY;
    private GestureDetector gestureDetector;
    private Handler handler;
    private int initPosition;
    private boolean isAlphaGradient;
    private boolean isCenterLabel;
    private boolean isLoop;
    private boolean isOptions;
    private float itemHeight;
    private int itemsVisible;
    private String label;
    private float lineSpacingMultiplier;
    private ScheduledExecutorService mExecutor;
    private ScheduledFuture<?> mFuture;
    private int mGravity;
    private int mOffset;
    private int maxTextHeight;
    private int maxTextWidth;
    private int measuredHeight;
    private int measuredWidth;
    private OnItemSelectedListener onItemSelectedListener;
    private Paint paintCenterText;
    private Paint paintIndicator;
    private Paint paintOuterText;
    private int preCurrentIndex;
    private float previousY;
    private int radius;
    private float secondLineY;
    private int selectedItem;
    private long startTime;
    private int textColorCenter;
    private int textColorOut;
    private int textSize;
    private int textXOffset;
    private float totalScrollY;
    private Typeface typeface;
    private int widthMeasureSpec;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    public WheelView(Context context) {
        this(context, null);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isOptions = false;
        this.isCenterLabel = true;
        this.mExecutor = Executors.newSingleThreadScheduledExecutor();
        this.typeface = Typeface.MONOSPACE;
        this.lineSpacingMultiplier = 1.6f;
        this.itemsVisible = 11;
        this.mOffset = 0;
        this.previousY = 0.0f;
        this.startTime = 0;
        this.mGravity = 17;
        this.drawCenterContentStart = 0;
        this.drawOutContentStart = 0;
        this.isAlphaGradient = false;
        this.textSize = ConvertUtils.px2sp(20.0f);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.CENTER_CONTENT_OFFSET = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.CENTER_CONTENT_OFFSET = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.CENTER_CONTENT_OFFSET = 6.0f;
        } else if (f >= 3.0f) {
            this.CENTER_CONTENT_OFFSET = f * 2.5f;
        }
        if (attributeSet != null) {
            attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.fq_pickerview, 0, 0);
            this.mGravity = attributeSet.getInt(R.styleable.fq_pickerview_fq_wheelview_gravity, 17);
            this.textColorOut = attributeSet.getColor(R.styleable.fq_pickerview_fq_wheelview_textColorOut, -5723992);
            this.textColorCenter = attributeSet.getColor(R.styleable.fq_pickerview_fq_wheelview_textColorCenter, -14013910);
            this.dividerColor = attributeSet.getColor(R.styleable.fq_pickerview_fq_wheelview_dividerColor, -2763307);
            this.dividerWidth = attributeSet.getDimensionPixelSize(R.styleable.fq_pickerview_fq_wheelview_dividerWidth, 2);
            this.textSize = attributeSet.getDimensionPixelOffset(R.styleable.fq_pickerview_fq_wheelview_textSize, this.textSize);
            this.lineSpacingMultiplier = attributeSet.getFloat(R.styleable.fq_pickerview_fq_wheelview_lineSpacingMultiplier, this.lineSpacingMultiplier);
            attributeSet.recycle();
        }
        judgeLineSpace();
        initLoopView(context);
    }

    private void judgeLineSpace() {
        float f = this.lineSpacingMultiplier;
        if (f < 1.0f) {
            this.lineSpacingMultiplier = 1.0f;
        } else if (f > 4.0f) {
            this.lineSpacingMultiplier = 4.0f;
        }
    }

    private void initLoopView(Context context) {
        this.context = context;
        this.handler = new MessageHandler(this);
        this.gestureDetector = new GestureDetector(context, new LoopViewGestureListener(this));
        this.gestureDetector.setIsLongpressEnabled(false);
        this.isLoop = true;
        this.totalScrollY = null;
        this.initPosition = -1;
        initPaints();
    }

    private void initPaints() {
        this.paintOuterText = new Paint();
        this.paintOuterText.setColor(this.textColorOut);
        this.paintOuterText.setAntiAlias(true);
        this.paintOuterText.setTypeface(this.typeface);
        this.paintOuterText.setTextSize((float) this.textSize);
        this.paintCenterText = new Paint();
        this.paintCenterText.setColor(this.textColorCenter);
        this.paintCenterText.setAntiAlias(true);
        this.paintCenterText.setTextScaleX(1.1f);
        this.paintCenterText.setTypeface(this.typeface);
        this.paintCenterText.setTextSize((float) this.textSize);
        this.paintIndicator = new Paint();
        this.paintIndicator.setColor(this.dividerColor);
        this.paintIndicator.setAntiAlias(true);
        setLayerType(1, null);
    }

    private void reMeasure() {
        if (this.adapter != null) {
            measureTextWidthHeight();
            int i = (int) (this.itemHeight * ((float) (this.itemsVisible - 1)));
            double d = (double) (i * 2);
            Double.isNaN(d);
            this.measuredHeight = (int) (d / 3.141592653589793d);
            double d2 = (double) i;
            Double.isNaN(d2);
            this.radius = (int) (d2 / 3.141592653589793d);
            this.measuredWidth = MeasureSpec.getSize(this.widthMeasureSpec);
            i = this.measuredHeight;
            float f = (float) i;
            float f2 = this.itemHeight;
            this.firstLineY = (f - f2) / 2.0f;
            this.secondLineY = (((float) i) + f2) / 2.0f;
            this.centerY = (this.secondLineY - ((f2 - ((float) this.maxTextHeight)) / 2.0f)) - this.CENTER_CONTENT_OFFSET;
            if (this.initPosition == -1) {
                if (this.isLoop) {
                    this.initPosition = (this.adapter.getItemsCount() + 1) / 2;
                } else {
                    this.initPosition = 0;
                }
            }
            this.preCurrentIndex = this.initPosition;
        }
    }

    private void measureTextWidthHeight() {
        Rect rect = new Rect();
        for (int i = 0; i < this.adapter.getItemsCount(); i++) {
            String contentText = getContentText(this.adapter.getItem(i));
            this.paintCenterText.getTextBounds(contentText, 0, contentText.length(), rect);
            int width = rect.width();
            if (width > this.maxTextWidth) {
                this.maxTextWidth = width;
            }
        }
        this.paintCenterText.getTextBounds("星期", 0, 2, rect);
        this.maxTextHeight = rect.height() + 2;
        this.itemHeight = this.lineSpacingMultiplier * ((float) this.maxTextHeight);
    }

    public void smoothScroll(ACTION action) {
        cancelFuture();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            action = this.totalScrollY;
            float f = this.itemHeight;
            this.mOffset = (int) (((action % f) + f) % f);
            action = this.mOffset;
            if (((float) action) > f / 2.0f) {
                this.mOffset = (int) (f - ((float) action));
            } else {
                this.mOffset = -action;
            }
        }
        this.mFuture = this.mExecutor.scheduleWithFixedDelay(new SmoothScrollTimerTask(this, this.mOffset), 0, 10, TimeUnit.MILLISECONDS);
    }

    public final void scrollBy(float f) {
        cancelFuture();
        this.mFuture = this.mExecutor.scheduleWithFixedDelay(new InertiaTimerTask(this, f), 0, 5, TimeUnit.MILLISECONDS);
    }

    public void cancelFuture() {
        ScheduledFuture scheduledFuture = this.mFuture;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.mFuture.cancel(true);
            this.mFuture = null;
        }
    }

    public final void setCyclic(boolean z) {
        this.isLoop = z;
    }

    public final void setTypeface(Typeface typeface) {
        this.typeface = typeface;
        this.paintOuterText.setTypeface(this.typeface);
        this.paintCenterText.setTypeface(this.typeface);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            this.textSize = (int) (this.context.getResources().getDisplayMetrics().density * f);
            this.paintOuterText.setTextSize((float) this.textSize);
            this.paintCenterText.setTextSize((float) this.textSize);
        }
    }

    public final void setCurrentItem(int i) {
        this.selectedItem = i;
        this.initPosition = i;
        this.totalScrollY = 0;
        invalidate();
    }

    public final void setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        this.onItemSelectedListener = onItemSelectedListener;
    }

    public final void setAdapter(WheelAdapter wheelAdapter) {
        this.adapter = wheelAdapter;
        reMeasure();
        invalidate();
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.itemsVisible = i + 2;
    }

    public void setAlphaGradient(boolean z) {
        this.isAlphaGradient = z;
    }

    public final WheelAdapter getAdapter() {
        return this.adapter;
    }

    public final int getCurrentItem() {
        WheelAdapter wheelAdapter = this.adapter;
        if (wheelAdapter == null) {
            return 0;
        }
        if (this.isLoop) {
            int i = this.selectedItem;
            if (i < 0 || i >= wheelAdapter.getItemsCount()) {
                return Math.max(0, Math.min(Math.abs(Math.abs(this.selectedItem) - this.adapter.getItemsCount()), this.adapter.getItemsCount() - 1));
            }
        }
        return Math.max(0, Math.min(this.selectedItem, this.adapter.getItemsCount() - 1));
    }

    public final void onItemSelected() {
        if (this.onItemSelectedListener != null) {
            postDelayed(new Runnable() {
                public void run() {
                    WheelView.this.onItemSelectedListener.onItemSelected(WheelView.this.getCurrentItem());
                }
            }, 200);
        }
    }

    protected void onDraw(android.graphics.Canvas r18) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r17 = this;
        r0 = r17;
        r7 = r18;
        r1 = r0.adapter;
        if (r1 != 0) goto L_0x0009;
    L_0x0008:
        return;
    L_0x0009:
        r1 = r0.initPosition;
        r8 = 0;
        r1 = java.lang.Math.max(r8, r1);
        r2 = r0.adapter;
        r2 = r2.getItemsCount();
        r2 = r2 + -1;
        r1 = java.lang.Math.min(r1, r2);
        r0.initPosition = r1;
        r1 = r0.totalScrollY;
        r2 = r0.itemHeight;
        r1 = r1 / r2;
        r1 = (int) r1;
        r2 = r0.initPosition;	 Catch:{ ArithmeticException -> 0x0031 }
        r3 = r0.adapter;	 Catch:{ ArithmeticException -> 0x0031 }
        r3 = r3.getItemsCount();	 Catch:{ ArithmeticException -> 0x0031 }
        r1 = r1 % r3;	 Catch:{ ArithmeticException -> 0x0031 }
        r2 = r2 + r1;	 Catch:{ ArithmeticException -> 0x0031 }
        r0.preCurrentIndex = r2;	 Catch:{ ArithmeticException -> 0x0031 }
        goto L_0x0038;
    L_0x0031:
        r1 = "WheelView";
        r2 = "出错了！adapter.getItemsCount() == 0，联动数据不匹配";
        android.util.Log.e(r1, r2);
    L_0x0038:
        r1 = r0.isLoop;
        if (r1 != 0) goto L_0x0059;
    L_0x003c:
        r1 = r0.preCurrentIndex;
        if (r1 >= 0) goto L_0x0042;
    L_0x0040:
        r0.preCurrentIndex = r8;
    L_0x0042:
        r1 = r0.preCurrentIndex;
        r2 = r0.adapter;
        r2 = r2.getItemsCount();
        r2 = r2 + -1;
        if (r1 <= r2) goto L_0x007f;
    L_0x004e:
        r1 = r0.adapter;
        r1 = r1.getItemsCount();
        r1 = r1 + -1;
        r0.preCurrentIndex = r1;
        goto L_0x007f;
    L_0x0059:
        r1 = r0.preCurrentIndex;
        if (r1 >= 0) goto L_0x0068;
    L_0x005d:
        r1 = r0.adapter;
        r1 = r1.getItemsCount();
        r2 = r0.preCurrentIndex;
        r1 = r1 + r2;
        r0.preCurrentIndex = r1;
    L_0x0068:
        r1 = r0.preCurrentIndex;
        r2 = r0.adapter;
        r2 = r2.getItemsCount();
        r2 = r2 + -1;
        if (r1 <= r2) goto L_0x007f;
    L_0x0074:
        r1 = r0.preCurrentIndex;
        r2 = r0.adapter;
        r2 = r2.getItemsCount();
        r1 = r1 - r2;
        r0.preCurrentIndex = r1;
    L_0x007f:
        r1 = r0.totalScrollY;
        r2 = r0.itemHeight;
        r9 = r1 % r2;
        r1 = r0.dividerType;
        r2 = com.slzhibo.library.ui.view.widget.pickView.view.WheelView.DividerType.WRAP;
        r3 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
        r10 = 0;
        if (r1 != r2) goto L_0x00ca;
    L_0x008e:
        r1 = r0.label;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 == 0) goto L_0x009e;
    L_0x0096:
        r1 = r0.measuredWidth;
        r2 = r0.maxTextWidth;
        r1 = r1 - r2;
        r1 = r1 / 2;
        goto L_0x00a5;
    L_0x009e:
        r1 = r0.measuredWidth;
        r2 = r0.maxTextWidth;
        r1 = r1 - r2;
        r1 = r1 / 4;
    L_0x00a5:
        r1 = r1 + -12;
        r1 = (float) r1;
        r2 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1));
        if (r2 > 0) goto L_0x00af;
    L_0x00ac:
        r11 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
        goto L_0x00b0;
    L_0x00af:
        r11 = r1;
    L_0x00b0:
        r1 = r0.measuredWidth;
        r1 = (float) r1;
        r12 = r1 - r11;
        r5 = r0.firstLineY;
        r6 = r0.paintIndicator;
        r1 = r18;
        r2 = r11;
        r3 = r5;
        r4 = r12;
        r1.drawLine(r2, r3, r4, r5, r6);
        r5 = r0.secondLineY;
        r6 = r0.paintIndicator;
        r3 = r5;
        r1.drawLine(r2, r3, r4, r5, r6);
        goto L_0x0139;
    L_0x00ca:
        r2 = com.slzhibo.library.ui.view.widget.pickView.view.WheelView.DividerType.CIRCLE;
        if (r1 != r2) goto L_0x011e;
    L_0x00ce:
        r1 = r0.paintIndicator;
        r2 = android.graphics.Paint.Style.STROKE;
        r1.setStyle(r2);
        r1 = r0.paintIndicator;
        r2 = r0.dividerWidth;
        r2 = (float) r2;
        r1.setStrokeWidth(r2);
        r1 = r0.label;
        r1 = android.text.TextUtils.isEmpty(r1);
        r2 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
        r4 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        if (r1 == 0) goto L_0x00f1;
    L_0x00e9:
        r1 = r0.measuredWidth;
        r5 = r0.maxTextWidth;
        r1 = r1 - r5;
        r1 = (float) r1;
        r1 = r1 / r4;
        goto L_0x00fa;
    L_0x00f1:
        r1 = r0.measuredWidth;
        r5 = r0.maxTextWidth;
        r1 = r1 - r5;
        r1 = (float) r1;
        r5 = 1082130432; // 0x40800000 float:4.0 double:5.34643471E-315;
        r1 = r1 / r5;
    L_0x00fa:
        r1 = r1 - r2;
        r2 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1));
        if (r2 > 0) goto L_0x0101;
    L_0x00ff:
        r1 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
    L_0x0101:
        r2 = r0.measuredWidth;
        r2 = (float) r2;
        r2 = r2 - r1;
        r2 = r2 - r1;
        r1 = r0.itemHeight;
        r1 = java.lang.Math.max(r2, r1);
        r2 = 1072064102; // 0x3fe66666 float:1.8 double:5.29670043E-315;
        r1 = r1 / r2;
        r2 = r0.measuredWidth;
        r2 = (float) r2;
        r2 = r2 / r4;
        r3 = r0.measuredHeight;
        r3 = (float) r3;
        r3 = r3 / r4;
        r4 = r0.paintIndicator;
        r7.drawCircle(r2, r3, r1, r4);
        goto L_0x0139;
    L_0x011e:
        r2 = 0;
        r5 = r0.firstLineY;
        r1 = r0.measuredWidth;
        r4 = (float) r1;
        r6 = r0.paintIndicator;
        r1 = r18;
        r3 = r5;
        r1.drawLine(r2, r3, r4, r5, r6);
        r5 = r0.secondLineY;
        r1 = r0.measuredWidth;
        r4 = (float) r1;
        r6 = r0.paintIndicator;
        r1 = r18;
        r3 = r5;
        r1.drawLine(r2, r3, r4, r5, r6);
    L_0x0139:
        r1 = r0.label;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x015d;
    L_0x0141:
        r1 = r0.isCenterLabel;
        if (r1 == 0) goto L_0x015d;
    L_0x0145:
        r1 = r0.measuredWidth;
        r2 = r0.paintCenterText;
        r3 = r0.label;
        r2 = r0.getTextWidth(r2, r3);
        r1 = r1 - r2;
        r2 = r0.label;
        r1 = (float) r1;
        r3 = r0.CENTER_CONTENT_OFFSET;
        r1 = r1 - r3;
        r3 = r0.centerY;
        r4 = r0.paintCenterText;
        r7.drawText(r2, r1, r3, r4);
    L_0x015d:
        r1 = 0;
    L_0x015e:
        r2 = r0.itemsVisible;
        if (r1 >= r2) goto L_0x036a;
    L_0x0162:
        r3 = r0.preCurrentIndex;
        r2 = r2 / 2;
        r2 = r2 - r1;
        r3 = r3 - r2;
        r2 = r0.isLoop;
        r4 = "";
        if (r2 == 0) goto L_0x0179;
    L_0x016e:
        r2 = r0.getLoopMappingIndex(r3);
        r3 = r0.adapter;
        r4 = r3.getItem(r2);
        goto L_0x018d;
    L_0x0179:
        if (r3 >= 0) goto L_0x017c;
    L_0x017b:
        goto L_0x018d;
    L_0x017c:
        r2 = r0.adapter;
        r2 = r2.getItemsCount();
        r2 = r2 + -1;
        if (r3 <= r2) goto L_0x0187;
    L_0x0186:
        goto L_0x018d;
    L_0x0187:
        r2 = r0.adapter;
        r4 = r2.getItem(r3);
    L_0x018d:
        r18.save();
        r2 = r0.itemHeight;
        r3 = (float) r1;
        r2 = r2 * r3;
        r2 = r2 - r9;
        r3 = r0.radius;
        r3 = (float) r3;
        r2 = r2 / r3;
        r2 = (double) r2;
        r5 = 4636033603912859648; // 0x4056800000000000 float:0.0 double:90.0;
        r11 = 4614256656552045848; // 0x400921fb54442d18 float:3.37028055E12 double:3.141592653589793;
        java.lang.Double.isNaN(r2);
        r11 = r2 / r11;
        r13 = 4640537203540230144; // 0x4066800000000000 float:0.0 double:180.0;
        r11 = r11 * r13;
        r5 = r5 - r11;
        r5 = (float) r5;
        r6 = 1119092736; // 0x42b40000 float:90.0 double:5.529052754E-315;
        r11 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1));
        if (r11 > 0) goto L_0x035d;
    L_0x01b9:
        r11 = -1028390912; // 0xffffffffc2b40000 float:-90.0 double:NaN;
        r11 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1));
        if (r11 >= 0) goto L_0x01c1;
    L_0x01bf:
        goto L_0x035d;
    L_0x01c1:
        r11 = r0.isCenterLabel;
        if (r11 != 0) goto L_0x01ed;
    L_0x01c5:
        r11 = r0.label;
        r11 = android.text.TextUtils.isEmpty(r11);
        if (r11 != 0) goto L_0x01ed;
    L_0x01cd:
        r11 = r0.getContentText(r4);
        r11 = android.text.TextUtils.isEmpty(r11);
        if (r11 != 0) goto L_0x01ed;
    L_0x01d7:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r4 = r0.getContentText(r4);
        r11.append(r4);
        r4 = r0.label;
        r11.append(r4);
        r4 = r11.toString();
        goto L_0x01f1;
    L_0x01ed:
        r4 = r0.getContentText(r4);
    L_0x01f1:
        r11 = java.lang.Math.abs(r5);
        r11 = r11 / r6;
        r11 = (double) r11;
        r13 = 4612136378390124954; // 0x400199999999999a float:-1.5881868E-23 double:2.2;
        r11 = java.lang.Math.pow(r11, r13);
        r6 = (float) r11;
        r0.reMeasureTextSize(r4);
        r0.measuredCenterContentStart(r4);
        r0.measuredOutContentStart(r4);
        r11 = r0.radius;
        r11 = (double) r11;
        r13 = java.lang.Math.cos(r2);
        r15 = r0.radius;
        r16 = r9;
        r8 = (double) r15;
        java.lang.Double.isNaN(r8);
        r13 = r13 * r8;
        java.lang.Double.isNaN(r11);
        r11 = r11 - r13;
        r8 = java.lang.Math.sin(r2);
        r13 = r0.maxTextHeight;
        r13 = (double) r13;
        java.lang.Double.isNaN(r13);
        r8 = r8 * r13;
        r13 = 4611686018427387904; // 0x4000000000000000 float:0.0 double:2.0;
        r8 = r8 / r13;
        r11 = r11 - r8;
        r8 = (float) r11;
        r7.translate(r10, r8);
        r9 = r0.firstLineY;
        r11 = 1061997773; // 0x3f4ccccd float:0.8 double:5.246966156E-315;
        r12 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r13 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1));
        if (r13 > 0) goto L_0x029b;
    L_0x023e:
        r13 = r0.maxTextHeight;
        r13 = (float) r13;
        r13 = r13 + r8;
        r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1));
        if (r9 < 0) goto L_0x029b;
    L_0x0246:
        r18.save();
        r9 = r0.measuredWidth;
        r9 = (float) r9;
        r13 = r0.firstLineY;
        r13 = r13 - r8;
        r7.clipRect(r10, r10, r9, r13);
        r13 = java.lang.Math.sin(r2);
        r9 = (float) r13;
        r9 = r9 * r11;
        r7.scale(r12, r9);
        r0.setOutPaintStyle(r6, r5);
        r5 = r0.drawOutContentStart;
        r5 = (float) r5;
        r6 = r0.maxTextHeight;
        r6 = (float) r6;
        r9 = r0.paintOuterText;
        r7.drawText(r4, r5, r6, r9);
        r18.restore();
        r18.save();
        r5 = r0.firstLineY;
        r5 = r5 - r8;
        r6 = r0.measuredWidth;
        r6 = (float) r6;
        r8 = r0.itemHeight;
        r8 = (int) r8;
        r8 = (float) r8;
        r7.clipRect(r10, r5, r6, r8);
        r2 = java.lang.Math.sin(r2);
        r2 = (float) r2;
        r2 = r2 * r12;
        r7.scale(r12, r2);
        r2 = r0.drawCenterContentStart;
        r2 = (float) r2;
        r3 = r0.maxTextHeight;
        r3 = (float) r3;
        r5 = r0.CENTER_CONTENT_OFFSET;
        r3 = r3 - r5;
        r5 = r0.paintCenterText;
        r7.drawText(r4, r2, r3, r5);
        r18.restore();
    L_0x0298:
        r13 = 0;
        goto L_0x0351;
    L_0x029b:
        r9 = r0.secondLineY;
        r13 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1));
        if (r13 > 0) goto L_0x02fc;
    L_0x02a1:
        r13 = r0.maxTextHeight;
        r13 = (float) r13;
        r13 = r13 + r8;
        r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1));
        if (r9 < 0) goto L_0x02fc;
    L_0x02a9:
        r18.save();
        r9 = r0.measuredWidth;
        r9 = (float) r9;
        r13 = r0.secondLineY;
        r13 = r13 - r8;
        r7.clipRect(r10, r10, r9, r13);
        r13 = java.lang.Math.sin(r2);
        r9 = (float) r13;
        r9 = r9 * r12;
        r7.scale(r12, r9);
        r9 = r0.drawCenterContentStart;
        r9 = (float) r9;
        r13 = r0.maxTextHeight;
        r13 = (float) r13;
        r14 = r0.CENTER_CONTENT_OFFSET;
        r13 = r13 - r14;
        r14 = r0.paintCenterText;
        r7.drawText(r4, r9, r13, r14);
        r18.restore();
        r18.save();
        r9 = r0.secondLineY;
        r9 = r9 - r8;
        r8 = r0.measuredWidth;
        r8 = (float) r8;
        r13 = r0.itemHeight;
        r13 = (int) r13;
        r13 = (float) r13;
        r7.clipRect(r10, r9, r8, r13);
        r2 = java.lang.Math.sin(r2);
        r2 = (float) r2;
        r2 = r2 * r11;
        r7.scale(r12, r2);
        r0.setOutPaintStyle(r6, r5);
        r2 = r0.drawOutContentStart;
        r2 = (float) r2;
        r3 = r0.maxTextHeight;
        r3 = (float) r3;
        r5 = r0.paintOuterText;
        r7.drawText(r4, r2, r3, r5);
        r18.restore();
        goto L_0x0298;
    L_0x02fc:
        r9 = r0.firstLineY;
        r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1));
        if (r9 < 0) goto L_0x0324;
    L_0x0302:
        r9 = r0.maxTextHeight;
        r13 = (float) r9;
        r13 = r13 + r8;
        r8 = r0.secondLineY;
        r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1));
        if (r8 > 0) goto L_0x0324;
    L_0x030c:
        r2 = (float) r9;
        r3 = r0.CENTER_CONTENT_OFFSET;
        r2 = r2 - r3;
        r3 = r0.drawCenterContentStart;
        r3 = (float) r3;
        r5 = r0.paintCenterText;
        r7.drawText(r4, r3, r2, r5);
        r2 = r0.preCurrentIndex;
        r3 = r0.itemsVisible;
        r3 = r3 / 2;
        r3 = r3 - r1;
        r2 = r2 - r3;
        r0.selectedItem = r2;
        goto L_0x0298;
    L_0x0324:
        r18.save();
        r8 = r0.measuredWidth;
        r9 = r0.itemHeight;
        r9 = (int) r9;
        r13 = 0;
        r7.clipRect(r13, r13, r8, r9);
        r2 = java.lang.Math.sin(r2);
        r2 = (float) r2;
        r2 = r2 * r11;
        r7.scale(r12, r2);
        r0.setOutPaintStyle(r6, r5);
        r2 = r0.drawOutContentStart;
        r2 = (float) r2;
        r3 = r0.textXOffset;
        r3 = (float) r3;
        r3 = r3 * r6;
        r2 = r2 + r3;
        r3 = r0.maxTextHeight;
        r3 = (float) r3;
        r5 = r0.paintOuterText;
        r7.drawText(r4, r2, r3, r5);
        r18.restore();
    L_0x0351:
        r18.restore();
        r2 = r0.paintCenterText;
        r3 = r0.textSize;
        r3 = (float) r3;
        r2.setTextSize(r3);
        goto L_0x0363;
    L_0x035d:
        r16 = r9;
        r13 = 0;
        r18.restore();
    L_0x0363:
        r1 = r1 + 1;
        r9 = r16;
        r8 = 0;
        goto L_0x015e;
    L_0x036a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pickView.view.WheelView.onDraw(android.graphics.Canvas):void");
    }

    private void setOutPaintStyle(float f, float f2) {
        int i = this.textXOffset;
        int i2 = -1;
        i = i > 0 ? 1 : i < 0 ? -1 : 0;
        Paint paint = this.paintOuterText;
        if (f2 <= 0.0f) {
            i2 = 1;
        }
        paint.setTextSkewX((((float) (i * i2)) * 0.5f) * f);
        this.paintOuterText.setAlpha(this.isAlphaGradient != null ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 3.57E-43f);
    }

    private void reMeasureTextSize(String str) {
        Rect rect = new Rect();
        this.paintCenterText.getTextBounds(str, 0, str.length(), rect);
        int i = this.textSize;
        for (int width = rect.width(); width > this.measuredWidth; width = rect.width()) {
            i--;
            this.paintCenterText.setTextSize((float) i);
            this.paintCenterText.getTextBounds(str, 0, str.length(), rect);
        }
        this.paintOuterText.setTextSize((float) i);
    }

    private int getLoopMappingIndex(int i) {
        if (i < 0) {
            return getLoopMappingIndex(i + this.adapter.getItemsCount());
        }
        return i > this.adapter.getItemsCount() + -1 ? getLoopMappingIndex(i - this.adapter.getItemsCount()) : i;
    }

    private String getContentText(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof IPickerViewData) {
            return ((IPickerViewData) obj).getPickerViewText();
        }
        if (obj instanceof Integer) {
            return getFixNum(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    private String getFixNum(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : TIME_NUM[i];
    }

    private void measuredCenterContentStart(String str) {
        Rect rect = new Rect();
        this.paintCenterText.getTextBounds(str, 0, str.length(), rect);
        str = this.mGravity;
        if (str == 3) {
            this.drawCenterContentStart = 0;
        } else if (str == 5) {
            this.drawCenterContentStart = (this.measuredWidth - rect.width()) - ((int) this.CENTER_CONTENT_OFFSET);
        } else if (str == 17) {
            double width;
            if (this.isOptions == null) {
                str = this.label;
                if (str != null && str.equals("") == null) {
                    if (this.isCenterLabel != null) {
                        width = (double) (this.measuredWidth - rect.width());
                        Double.isNaN(width);
                        this.drawCenterContentStart = (int) (width * 0.25d);
                        return;
                    }
                }
            }
            width = (double) (this.measuredWidth - rect.width());
            Double.isNaN(width);
            this.drawCenterContentStart = (int) (width * 0.5d);
        }
    }

    private void measuredOutContentStart(String str) {
        Rect rect = new Rect();
        this.paintOuterText.getTextBounds(str, 0, str.length(), rect);
        str = this.mGravity;
        if (str == 3) {
            this.drawOutContentStart = 0;
        } else if (str == 5) {
            this.drawOutContentStart = (this.measuredWidth - rect.width()) - ((int) this.CENTER_CONTENT_OFFSET);
        } else if (str == 17) {
            double width;
            if (this.isOptions == null) {
                str = this.label;
                if (str != null && str.equals("") == null) {
                    if (this.isCenterLabel != null) {
                        width = (double) (this.measuredWidth - rect.width());
                        Double.isNaN(width);
                        this.drawOutContentStart = (int) (width * 0.25d);
                        return;
                    }
                }
            }
            width = (double) (this.measuredWidth - rect.width());
            Double.isNaN(width);
            this.drawOutContentStart = (int) (width * 0.5d);
        }
    }

    protected void onMeasure(int i, int i2) {
        this.widthMeasureSpec = i;
        reMeasure();
        setMeasuredDimension(this.measuredWidth, this.measuredHeight);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = this.gestureDetector.onTouchEvent(motionEvent);
        float f = ((float) (-this.initPosition)) * this.itemHeight;
        float itemsCount = ((float) ((this.adapter.getItemsCount() - 1) - this.initPosition)) * this.itemHeight;
        int action = motionEvent.getAction();
        Object obj = null;
        if (action == 0) {
            this.startTime = System.currentTimeMillis();
            cancelFuture();
            this.previousY = motionEvent.getRawY();
        } else if (action == 2) {
            r0 = this.previousY - motionEvent.getRawY();
            this.previousY = motionEvent.getRawY();
            this.totalScrollY += r0;
            if (!this.isLoop && ((this.totalScrollY - (this.itemHeight * 0.25f) < f && r0 < 0.0f) || (this.totalScrollY + (this.itemHeight * 0.25f) > itemsCount && r0 > 0.0f))) {
                this.totalScrollY -= r0;
                obj = 1;
            }
        } else if (!onTouchEvent) {
            r0 = motionEvent.getY();
            int i = this.radius;
            double acos = Math.acos((double) ((((float) i) - r0) / ((float) i)));
            double d = (double) this.radius;
            Double.isNaN(d);
            acos *= d;
            itemsCount = this.itemHeight;
            d = (double) (itemsCount / 2.0f);
            Double.isNaN(d);
            acos += d;
            d = (double) itemsCount;
            Double.isNaN(d);
            f = ((this.totalScrollY % itemsCount) + itemsCount) % itemsCount;
            this.mOffset = (int) ((((float) (((int) (acos / d)) - (this.itemsVisible / 2))) * itemsCount) - f);
            if (System.currentTimeMillis() - this.startTime > 120) {
                smoothScroll(ACTION.DAGGLE);
            } else {
                smoothScroll(ACTION.CLICK);
            }
        }
        if (obj == null && motionEvent.getAction() != null) {
            invalidate();
        }
        return true;
    }

    public int getItemsCount() {
        WheelAdapter wheelAdapter = this.adapter;
        return wheelAdapter != null ? wheelAdapter.getItemsCount() : 0;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void isCenterLabel(boolean z) {
        this.isCenterLabel = z;
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public int getTextWidth(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        int length = str.length();
        float[] fArr = new float[length];
        paint.getTextWidths(str, fArr);
        paint = null;
        for (int i = 0; i < length; i++) {
            paint += (int) Math.ceil((double) fArr[i]);
        }
        return paint;
    }

    public void setIsOptions(boolean z) {
        this.isOptions = z;
    }

    public void setTextColorOut(int i) {
        this.textColorOut = i;
        this.paintOuterText.setColor(this.textColorOut);
    }

    public void setTextColorCenter(int i) {
        this.textColorCenter = i;
        this.paintCenterText.setColor(this.textColorCenter);
    }

    public void setTextXOffset(int i) {
        this.textXOffset = i;
        if (i != 0) {
            this.paintCenterText.setTextScaleX(1.0f);
        }
    }

    public void setDividerWidth(int i) {
        this.dividerWidth = i;
        this.paintIndicator.setStrokeWidth((float) i);
    }

    public void setDividerColor(int i) {
        this.dividerColor = i;
        this.paintIndicator.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.dividerType = dividerType;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.lineSpacingMultiplier = f;
            judgeLineSpace();
        }
    }

    public boolean isLoop() {
        return this.isLoop;
    }

    public float getTotalScrollY() {
        return this.totalScrollY;
    }

    public void setTotalScrollY(float f) {
        this.totalScrollY = f;
    }

    public float getItemHeight() {
        return this.itemHeight;
    }

    public int getInitPosition() {
        return this.initPosition;
    }

    public Handler getHandler() {
        return this.handler;
    }
}
