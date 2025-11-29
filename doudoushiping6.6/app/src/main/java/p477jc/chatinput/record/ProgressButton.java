package p477jc.chatinput.record;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p022v7.widget.AppCompatButton;
import android.util.AttributeSet;
import android.util.Log;
import co.tinode.tinodesdk.C1908R;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: jc.chatinput.record.ProgressButton */
/* loaded from: classes.dex */
public class ProgressButton extends AppCompatButton {
    private static final int INIT_STATE = 0;
    private static final int PAUSE_STATE = 2;
    private static final int PLAYING_STATE = 1;
    private int mCenterX;
    private AtomicInteger mCurrentPercent;
    private int mCurrentState;
    private int mEndAngle;
    private int mMax;
    private RectF mOval;
    private Paint mPaint;
    private Bitmap mPauseBmp;
    private Bitmap mPlayBmp;
    private int mRadius;
    private Rect mRect1;
    private Rect mRect2;
    private int mRoundColor;
    private int mRoundProgressColor;
    private float mRoundWidth;
    private ProgressThread mThread;

    public int getTextColor() {
        return 16842904;
    }

    public ProgressButton(Context context) {
        this(context, null);
    }

    public ProgressButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrentPercent = new AtomicInteger(0);
        this.mCurrentState = 0;
        this.mPaint = new Paint();
        this.mPlayBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_play);
        this.mPauseBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_pause);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_ProgressButton);
        this.mRoundColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_ProgressButton_roundColor, SupportMenu.CATEGORY_MASK);
        this.mRoundProgressColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_ProgressButton_roundProgressColor, -16711936);
        this.mRoundWidth = obtainStyledAttributes.getDimension(C1908R.styleable.jccore_ProgressButton_roundWidth, 5.0f);
        this.mMax = obtainStyledAttributes.getInteger(C1908R.styleable.jccore_ProgressButton_max, 100);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mCenterX = getWidth() / 2;
        int height = getHeight() / 2;
        int i5 = this.mCenterX;
        this.mRadius = (int) (i5 - (this.mRoundWidth / 2.0f));
        if (this.mOval == null) {
            int i6 = this.mRadius;
            this.mOval = new RectF(i5 - i6, i5 - i6, i5 + i6, i5 + i6);
        }
        if (this.mRect1 == null) {
            int i7 = this.mCenterX;
            int i8 = this.mRadius;
            this.mRect1 = new Rect(i7 - (i8 / 2), height - (i8 / 2), i7 + (i8 / 2), (i8 / 2) + height);
        }
        if (this.mRect2 == null) {
            int i9 = this.mCenterX;
            int i10 = this.mRadius;
            this.mRect2 = new Rect((i9 - (i10 / 2)) + 10, height - (i10 / 2), i9 + (i10 / 2) + 10, height + (i10 / 2));
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        double d = this.mCurrentPercent.get();
        Double.isNaN(d);
        this.mEndAngle = (int) Math.ceil(d * 3.6d);
        if (this.mEndAngle > 360) {
            this.mEndAngle = 360;
        }
        int i = this.mCurrentState;
        if (i == 0) {
            this.mPaint.setColor(this.mRoundColor);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.mRoundWidth);
            this.mPaint.setAntiAlias(true);
            int i2 = this.mCenterX;
            canvas.drawCircle(i2, i2, this.mRadius, this.mPaint);
            canvas.drawBitmap(this.mPlayBmp, (Rect) null, this.mRect2, this.mPaint);
            this.mCurrentPercent.set(0);
        } else if (i == 1) {
            Log.e("ProgressButton", "Angle: " + this.mEndAngle);
            this.mPaint.setColor(this.mRoundColor);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.mRoundWidth);
            this.mPaint.setAntiAlias(true);
            int i3 = this.mCenterX;
            canvas.drawCircle(i3, i3, this.mRadius, this.mPaint);
            this.mPaint.setStrokeWidth(this.mRoundWidth);
            this.mPaint.setColor(this.mRoundProgressColor);
            canvas.drawArc(this.mOval, 270.0f, this.mEndAngle, false, this.mPaint);
            canvas.drawBitmap(this.mPauseBmp, (Rect) null, this.mRect1, this.mPaint);
        } else if (i == 2) {
            this.mPaint.setColor(this.mRoundColor);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.mRoundWidth);
            this.mPaint.setAntiAlias(true);
            int i4 = this.mCenterX;
            canvas.drawCircle(i4, i4, this.mRadius, this.mPaint);
            this.mPaint.setStrokeWidth(this.mRoundWidth);
            this.mPaint.setColor(this.mRoundProgressColor);
            canvas.drawArc(this.mOval, 270.0f, this.mEndAngle, false, this.mPaint);
            canvas.drawBitmap(this.mPlayBmp, (Rect) null, this.mRect2, this.mPaint);
        }
    }

    public void startPlay() {
        if (this.mThread == null) {
            this.mThread = new ProgressThread();
            this.mThread.start();
        }
        this.mThread.setProgress(this.mCurrentPercent.get());
        this.mThread.play();
        this.mCurrentState = 1;
        postInvalidate();
    }

    public void stopPlay() {
        this.mCurrentState = 2;
        postInvalidate();
        try {
            if (this.mThread != null) {
                this.mThread.exit();
                this.mThread.join();
                this.mThread = null;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        postInvalidate();
    }

    public void finishPlay() {
        try {
            if (this.mThread != null) {
                this.mThread.exit();
                this.mThread.join();
                this.mThread = null;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.mCurrentState = 0;
        this.mCurrentPercent.set(0);
        postInvalidate();
    }

    public synchronized int getMax() {
        return this.mMax;
    }

    public synchronized void setMax(int i) {
        if (i >= 0) {
            this.mMax = i;
        } else {
            throw new IllegalArgumentException("mMax not less than 0");
        }
    }

    /* renamed from: jc.chatinput.record.ProgressButton$ProgressThread */
    /* loaded from: classes.dex */
    private class ProgressThread extends Thread {
        private float mPercent;
        private volatile boolean running;

        private ProgressThread() {
            this.running = true;
            this.mPercent = 1.0f;
        }

        public void exit() {
            this.running = false;
        }

        public void play() {
            this.running = true;
        }

        public void setProgress(float f) {
            this.mPercent = f;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.running) {
                for (int i = (int) this.mPercent; i <= 100; i++) {
                    try {
                        ProgressButton.this.mCurrentPercent.set(i);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (this.running) {
                        ProgressButton.this.postInvalidate();
                        Thread.sleep(ProgressButton.this.mMax * 10);
                    }
                }
            }
        }
    }

    public int getCircleColor() {
        return this.mRoundColor;
    }

    public void setCircleColor(int i) {
        this.mRoundColor = i;
    }

    public int getCircleProgressColor() {
        return this.mRoundProgressColor;
    }

    public void setCircleProgressColor(int i) {
        this.mRoundProgressColor = i;
    }

    public float getRoundWidth() {
        return this.mRoundWidth;
    }

    public void setRoundWidth(float f) {
        this.mRoundWidth = f;
    }
}
