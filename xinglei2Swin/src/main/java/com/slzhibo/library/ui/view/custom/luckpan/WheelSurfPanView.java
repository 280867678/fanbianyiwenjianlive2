package com.slzhibo.library.ui.view.custom.luckpan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SystemUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class WheelSurfPanView extends View {
    private final String OPERATOR_STR = "x";
    private RectF arcRect;
    private RectF badgeIconRect;
    private Paint badgePaint;
    private int boomMultiple;
    private int boomstatus = -1;
    private Path circlePath;
    private FontMetrics fontMetrics;
    private Bitmap fullWhite;
    private Bitmap fullyellow;
    private RectF iconRect;
    private boolean isBoom;
    private boolean isLight;
    private Disposable lightDisposable;
    private float mAngle;
    private int mCenter;
    private Integer[] mColors;
    private Context mContext;
    private Rect mDestRect;
    private Integer mHuanImgRes;
    private List<Bitmap> mListBitmap;
    private String[] mName;
    private String[] mNum;
    private Paint mPaint;
    private int mRadius;
    private int mTextColor;
    private Paint mTextPaint;
    private float mTextSize;
    private int mTypeNum = 6;
    private int mWidth;
    private Bitmap mYuanHuan;
    private Bitmap nomarlWhite;
    private Bitmap nomarlyellow;
    private PaintFlagsDrawFilter paintFlagsDrawFilter;
    private RotateListener rotateListener;
    private StringBuilder stringBuilder;
    private RectF textRect;

    public RotateListener getRotateListener() {
        return this.rotateListener;
    }

    public void setRotateListener(RotateListener rotateListener) {
        this.rotateListener = rotateListener;
    }

    public WheelSurfPanView(Context context) {
        super(context);
        init(context);
    }

    public WheelSurfPanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public void setmTypeNum(int i) {
        this.mTypeNum = i;
    }

    public void setNum(String[] strArr) {
        this.mNum = strArr;
    }

    public void setName(String[] strArr) {
        this.mName = strArr;
    }

    public void setmIcons(List<Bitmap> list) {
        this.mListBitmap = list;
    }

    public void setmColors(Integer[] numArr) {
        this.mColors = numArr;
    }

    public void setmHuanImgRes(Integer num) {
        this.mHuanImgRes = num;
    }

    private void init(Context context) {
        this.mContext = context;
        setBackgroundColor(0);
        this.fontMetrics = new FontMetrics();
        this.badgePaint = new Paint(1);
        this.badgePaint.setColor(-1);
        this.badgePaint.setTextSize(SystemUtils.sp2px(6.0f));
        this.badgePaint.setStyle(Style.FILL);
        this.badgePaint.setTextAlign(Align.CENTER);
        this.fullWhite = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_full_white);
        this.fullyellow = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_full_yellow);
        this.nomarlWhite = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_white);
        this.nomarlyellow = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_yellow);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Style.FILL_AND_STROKE);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.paintFlagsDrawFilter = new PaintFlagsDrawFilter(0, 3);
        this.mDestRect = new Rect();
        this.arcRect = new RectF();
        this.iconRect = new RectF();
        this.badgeIconRect = new RectF();
        this.textRect = new RectF();
        this.circlePath = new Path();
        this.stringBuilder = new StringBuilder();
    }

    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        i = Math.min(MeasureSpec.getSize(i), MeasureSpec.getSize(i2));
        this.mWidth = i;
        i2 = this.mWidth;
        this.mCenter = i2 / 2;
        this.mRadius = (((i2 - getPaddingLeft()) - getPaddingRight()) / 2) - (this.mWidth / 10);
        setMeasuredDimension(i, i);
    }

    protected void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        if (this.mYuanHuan != null && r6.mColors != null && r6.mNum != null) {
            if (r6.mListBitmap != null) {
                float f = ((-r6.mAngle) / 2.0f) - 90.0f;
                canvas2.setDrawFilter(r6.paintFlagsDrawFilter);
                r6.mDestRect.set(getPaddingLeft(), getPaddingTop(), r6.mWidth - getPaddingRight(), r6.mWidth - getPaddingBottom());
                Object obj = null;
                canvas2.drawBitmap(r6.mYuanHuan, null, r6.mDestRect, r6.mPaint);
                RectF rectF = r6.arcRect;
                int i = r6.mCenter;
                int i2 = r6.mRadius;
                rectF.set((float) (i - i2), (float) (i - i2), (float) (i + i2), (float) (i + i2));
                int i3 = 0;
                float f2 = f;
                int i4 = 0;
                while (i4 < r6.mTypeNum) {
                    r6.mPaint.setColor(r6.mColors[i4].intValue());
                    canvas.drawArc(r6.arcRect, f2, r6.mAngle, true, r6.mPaint);
                    r6.mTextPaint.setColor(r6.mTextColor);
                    String str = r6.mName[i4];
                    String str2 = r6.mNum[i4];
                    r6.stringBuilder.setLength(i3);
                    String str3 = "x";
                    if (!TextUtils.isEmpty(str2) && NumberUtils.string2int(str2) > 0) {
                        StringBuilder stringBuilder = r6.stringBuilder;
                        stringBuilder.append(str);
                        stringBuilder.append(str3);
                        stringBuilder.append(str2);
                        drawText(f2, stringBuilder.toString(), r6.mRadius, r6.mTextPaint, canvas);
                    }
                    int i5 = r6.mRadius / 4;
                    float toRadians = (float) Math.toRadians((double) ((r6.mAngle / 2.0f) + f2));
                    double d = (double) r6.mCenter;
                    int i6 = r6.mRadius;
                    double d2 = (double) ((i6 / 2) + (i6 / 7));
                    double d3 = (double) toRadians;
                    double cos = Math.cos(d3);
                    Double.isNaN(d2);
                    d2 *= cos;
                    Double.isNaN(d);
                    toRadians = (float) (d + d2);
                    d = (double) r6.mCenter;
                    i6 = r6.mRadius;
                    d2 = (double) ((i6 / 2) + (i6 / 7));
                    d3 = Math.sin(d3);
                    Double.isNaN(d2);
                    d2 *= d3;
                    Double.isNaN(d);
                    float f3 = (float) (d + d2);
                    f = (float) ((i5 * 2) / 3);
                    r6.iconRect.set(toRadians - f, f3 - f, toRadians + f, f3 + f);
                    canvas.save();
                    canvas2.rotate(r6.mAngle * ((float) i4), r6.iconRect.centerX(), r6.iconRect.centerY());
                    canvas2.drawBitmap((Bitmap) r6.mListBitmap.get(i4), obj, r6.iconRect, obj);
                    canvas.restore();
                    if (r6.boomstatus == i4) {
                        f = r6.mAngle;
                        double toRadians2 = Math.toRadians((double) (((f / 2.0f) + f2) + (f / 5.0f)));
                        RectF rectF2 = r6.badgeIconRect;
                        double d4 = (double) r6.mCenter;
                        d3 = Math.cos(toRadians2);
                        double d5 = (double) (((float) r6.mRadius) * 0.9f);
                        Double.isNaN(d5);
                        d3 *= d5;
                        Double.isNaN(d4);
                        rectF2.left = (float) (d4 + d3);
                        rectF2 = r6.badgeIconRect;
                        d4 = (double) r6.mCenter;
                        toRadians2 = Math.sin(toRadians2);
                        d5 = (double) (((float) r6.mRadius) * 0.9f);
                        Double.isNaN(d5);
                        toRadians2 *= d5;
                        Double.isNaN(d4);
                        rectF2.top = (float) (d4 + toRadians2);
                        RectF rectF3 = r6.badgeIconRect;
                        rectF3.right = rectF3.left + SystemUtils.dp2px(13.0f);
                        rectF3 = r6.badgeIconRect;
                        rectF3.bottom = rectF3.top + SystemUtils.dp2px(10.0f);
                        r6.badgePaint.setColor(Color.parseColor("#FF4154"));
                        canvas2.drawRoundRect(r6.badgeIconRect, SystemUtils.dp2px(2.0f), SystemUtils.dp2px(2.0f), r6.badgePaint);
                        r6.badgePaint.setColor(-1);
                        r6.badgePaint.getFontMetrics(r6.fontMetrics);
                        r6.stringBuilder.setLength(0);
                        StringBuilder stringBuilder2 = r6.stringBuilder;
                        stringBuilder2.append(str3);
                        stringBuilder2.append(r6.boomMultiple);
                        str = stringBuilder2.toString();
                        f3 = r6.badgeIconRect.centerX();
                        float centerY = r6.badgeIconRect.centerY();
                        FontMetrics fontMetrics = r6.fontMetrics;
                        canvas2.drawText(str, f3, centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f), r6.badgePaint);
                    }
                    f2 += r6.mAngle;
                    i4++;
                    obj = null;
                    i3 = 0;
                }
            }
        }
    }

    public void startBoom(boolean z) {
        this.isBoom = z;
        if (z) {
            this.mYuanHuan = this.isLight ? this.fullWhite : this.fullyellow;
        } else {
            this.mYuanHuan = this.isLight ? this.nomarlWhite : this.nomarlyellow;
        }
        if (this.mYuanHuan) {
            invalidate();
        }
    }

    public void stopLight() {
        Disposable disposable = this.lightDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.lightDisposable.dispose();
        }
    }

    public void startLight() {
        Observable.interval(0, 200, TimeUnit.MILLISECONDS).map(new -$$Lambda$WheelSurfPanView$u3OFldIkDrWPDEw4Hiycba7WvIE()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                WheelSurfPanView.this.lightDisposable = disposable;
            }

            public void onNext(Boolean bool) {
                bool = WheelSurfPanView.this;
                bool.isLight = bool.isLight ^ 1;
                if (WheelSurfPanView.this.mYuanHuan != null) {
                    WheelSurfPanView.this.invalidate();
                }
            }
        });
    }

    public /* synthetic */ Boolean lambda$startLight$0$WheelSurfPanView(Long l) throws Exception {
        if (this.isBoom != null) {
            this.mYuanHuan = this.isLight != null ? this.fullWhite : this.fullyellow;
        } else {
            this.mYuanHuan = this.isLight != null ? this.nomarlWhite : this.nomarlyellow;
        }
        return Boolean.valueOf(true);
    }

    private void drawText(float f, String str, int i, Paint paint, Canvas canvas) {
        RectF rectF = this.textRect;
        int i2 = this.mCenter;
        rectF.set((float) (i2 - i), (float) (i2 - i), (float) (i2 + i), (float) (i2 + i));
        this.circlePath.reset();
        this.circlePath.addArc(this.textRect, f, this.mAngle);
        f = paint.measureText(str);
        double d = (double) i;
        Double.isNaN(d);
        d *= 3.141592653589793d;
        double d2 = (double) this.mAngle;
        Double.isNaN(d2);
        float f2 = (((float) ((d * d2) / 180.0d)) / 2.0f) - (f / 2.0f);
        canvas.drawTextOnPath(str, this.circlePath, f2, (float) (i / 6), paint);
    }

    public void show() {
        int i;
        Integer num = this.mHuanImgRes;
        if (num != null) {
            if (num.intValue() != 0) {
                this.mYuanHuan = BitmapFactory.decodeResource(this.mContext.getResources(), this.mHuanImgRes.intValue());
                if (this.mTextSize == 0.0f) {
                    this.mTextSize = SystemUtils.sp2px(8.0f);
                }
                if (this.mTextColor == 0) {
                    this.mTextColor = Color.parseColor("#521F77");
                }
                if (this.mTextPaint == null) {
                    this.mTextPaint = new Paint();
                    this.mTextPaint.setStyle(Style.FILL);
                    this.mTextPaint.setAntiAlias(true);
                    this.mTextPaint.setDither(true);
                    this.mTextPaint.setColor(this.mTextColor);
                    this.mTextPaint.setTextSize(this.mTextSize);
                    this.mTextPaint.setFakeBoldText(true);
                    if (VERSION.SDK_INT >= 21) {
                        this.mTextPaint.setLetterSpacing(0.1f);
                    }
                }
                i = this.mTypeNum;
                if (i != 0) {
                    double d = (double) i;
                    Double.isNaN(d);
                    this.mAngle = (float) (360.0d / d);
                }
                invalidate();
            }
        }
        this.mYuanHuan = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.fq_ic_lottery_turntable_bg_yellow);
        if (this.mTextSize == 0.0f) {
            this.mTextSize = SystemUtils.sp2px(8.0f);
        }
        if (this.mTextColor == 0) {
            this.mTextColor = Color.parseColor("#521F77");
        }
        if (this.mTextPaint == null) {
            this.mTextPaint = new Paint();
            this.mTextPaint.setStyle(Style.FILL);
            this.mTextPaint.setAntiAlias(true);
            this.mTextPaint.setDither(true);
            this.mTextPaint.setColor(this.mTextColor);
            this.mTextPaint.setTextSize(this.mTextSize);
            this.mTextPaint.setFakeBoldText(true);
            if (VERSION.SDK_INT >= 21) {
                this.mTextPaint.setLetterSpacing(0.1f);
            }
        }
        i = this.mTypeNum;
        if (i != 0) {
            double d2 = (double) i;
            Double.isNaN(d2);
            this.mAngle = (float) (360.0d / d2);
        }
        invalidate();
    }

    public void release() {
        recycleBitmap(this.fullWhite);
        recycleBitmap(this.fullyellow);
        recycleBitmap(this.nomarlWhite);
        recycleBitmap(this.nomarlyellow);
    }

    public void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public void setBoomStatus(int i) {
        this.boomstatus = i;
    }

    public void setBoomMultiple(int i) {
        this.boomMultiple = i;
    }
}
