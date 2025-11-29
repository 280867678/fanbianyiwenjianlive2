package p477jc.chatinput.record;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.chatinput.record.RecordControllerView */
/* loaded from: classes.dex */
public class RecordControllerView extends View {
    private static final int INIT_STATE = 0;
    private static final int MOVE_ON_LEFT = 2;
    private static final int MOVE_ON_RIGHT = 4;
    private static final int MOVING_LEFT = 1;
    private static final int MOVING_RIGHT = 3;
    private static final String TAG = "RecordControllerView";
    private Bitmap mCancelBmp;
    private Bitmap mCancelPresBmp;
    private Rect mLeftRect;
    private OnRecordActionListener mListener;
    private float mNowX;
    private Paint mPaint;
    private Path mPath;
    private Bitmap mPreviewBmp;
    private Bitmap mPreviewPresBmp;
    private int mRecordBtnBottom;
    private int mRecordBtnLeft;
    private int mRecordBtnRight;
    private int mRecordBtnTop;
    private RecordVoiceButton mRecordVoiceBtn;
    private Rect mRightRect;
    private int mWidth;
    private final int MAX_RADIUS = 90;
    private int mCurrentState = 0;

    /* renamed from: jc.chatinput.record.RecordControllerView$OnRecordActionListener */
    /* loaded from: classes.dex */
    public interface OnRecordActionListener {
        void onFinish();

        void onLeftUpTapped();

        void onMovedLeft();

        void onMovedRight();

        void onMoving();

        void onRightUpTapped();

        void onStart();
    }

    public RecordControllerView(Context context) {
        super(context);
        init();
    }

    public RecordControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void init() {
        this.mPath = new Path();
        this.mPaint = new Paint();
        this.mCancelBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_cancel_record);
        this.mPreviewBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_preview_play);
        this.mCancelPresBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_cancel_record_pres);
        this.mPreviewPresBmp = BitmapFactory.decodeResource(getResources(), C1908R.C1910drawable.jccore_aurora_recordvoice_preview_play_pres);
    }

    public void setWidth(int i) {
        this.mWidth = i;
        this.mLeftRect = new Rect((int) (155.0d - (Math.sqrt(2.0d) * 25.0d)), (int) (200.0d - (Math.sqrt(2.0d) * 25.0d)), (int) ((Math.sqrt(2.0d) * 25.0d) + 155.0d), (int) ((Math.sqrt(2.0d) * 25.0d) + 200.0d));
        double d = this.mWidth - 150;
        Double.isNaN(d);
        int sqrt = (int) (200.0d - (Math.sqrt(2.0d) * 25.0d));
        double d2 = this.mWidth - 150;
        Double.isNaN(d2);
        this.mRightRect = new Rect((int) (d - (Math.sqrt(2.0d) * 25.0d)), sqrt, (int) (d2 + (Math.sqrt(2.0d) * 25.0d)), (int) ((Math.sqrt(2.0d) * 25.0d) + 200.0d));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.mCurrentState;
        if (i != 0) {
            float f = 90.0f;
            if (i == 1) {
                float f2 = this.mNowX;
                if (f2 >= 240.0f) {
                    int i2 = this.mRecordBtnLeft;
                    f = (((i2 - f2) * 40.0f) / (i2 - 250.0f)) + 60.0f;
                }
                this.mPaint.setColor(Color.rgb(211, 211, 211));
                canvas.drawCircle(150.0f, 200.0f, f, this.mPaint);
                canvas.drawCircle(this.mWidth - 150, 200.0f, 60.0f, this.mPaint);
                this.mPaint.setColor(-7829368);
                canvas.drawBitmap(this.mPreviewBmp, (Rect) null, this.mLeftRect, this.mPaint);
                canvas.drawBitmap(this.mCancelBmp, (Rect) null, this.mRightRect, this.mPaint);
            } else if (i == 2) {
                this.mPaint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(150.0f, 200.0f, 90.0f, this.mPaint);
                this.mPaint.setStyle(Paint.Style.STROKE);
                canvas.drawBitmap(this.mPreviewPresBmp, (Rect) null, this.mLeftRect, this.mPaint);
                canvas.drawCircle(this.mWidth - 150, 200.0f, 60.0f, this.mPaint);
                canvas.drawBitmap(this.mCancelBmp, (Rect) null, this.mRightRect, this.mPaint);
            } else if (i == 3) {
                float f3 = this.mNowX;
                int i3 = this.mRecordBtnRight;
                this.mPaint.setColor(Color.rgb(211, 211, 211));
                canvas.drawCircle(150.0f, 200.0f, 60.0f, this.mPaint);
                canvas.drawCircle(this.mWidth - 150, 200.0f, (((f3 - i3) * 40.0f) / (this.mWidth - i3)) + 60.0f, this.mPaint);
                this.mPaint.setColor(-7829368);
                canvas.drawBitmap(this.mPreviewBmp, (Rect) null, this.mLeftRect, this.mPaint);
                canvas.drawBitmap(this.mCancelBmp, (Rect) null, this.mRightRect, this.mPaint);
            } else if (i == 4) {
                this.mPaint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(this.mWidth - 150, 200.0f, 90.0f, this.mPaint);
                this.mPaint.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(150.0f, 200.0f, 60.0f, this.mPaint);
                canvas.drawBitmap(this.mPreviewBmp, (Rect) null, this.mLeftRect, this.mPaint);
                canvas.drawBitmap(this.mCancelPresBmp, (Rect) null, this.mRightRect, this.mPaint);
            }
        } else {
            this.mPaint.setColor(Color.rgb(211, 211, 211));
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setAntiAlias(true);
            this.mPaint.setStrokeWidth(2.0f);
            canvas.drawCircle(150.0f, 200.0f, 60.0f, this.mPaint);
            canvas.drawCircle(this.mWidth - 150, 200.0f, 60.0f, this.mPaint);
            this.mPaint.setColor(-7829368);
            canvas.drawBitmap(this.mPreviewBmp, (Rect) null, this.mLeftRect, this.mPaint);
            canvas.drawBitmap(this.mCancelBmp, (Rect) null, this.mRightRect, this.mPaint);
        }
    }

    public void onActionDown() {
        OnRecordActionListener onRecordActionListener = this.mListener;
        if (onRecordActionListener != null) {
            onRecordActionListener.onStart();
        }
    }

    public void onActionMove(float f, float f2) {
        this.mNowX = f;
        if (f <= 240.0f) {
            int i = this.mRecordBtnTop;
            if (f2 >= (200 - i) - 90 && f2 <= 290 - i) {
                this.mCurrentState = 2;
                OnRecordActionListener onRecordActionListener = this.mListener;
                if (onRecordActionListener != null) {
                    onRecordActionListener.onMovedLeft();
                }
                postInvalidate();
            }
        }
        if (f > 290.0f && f < this.mRecordBtnLeft) {
            this.mCurrentState = 1;
            OnRecordActionListener onRecordActionListener2 = this.mListener;
            if (onRecordActionListener2 != null) {
                onRecordActionListener2.onMoving();
            }
        } else if (this.mRecordBtnLeft < f && f < this.mRecordBtnRight) {
            this.mCurrentState = 0;
            OnRecordActionListener onRecordActionListener3 = this.mListener;
            if (onRecordActionListener3 != null) {
                onRecordActionListener3.onMoving();
            }
        } else if (f > this.mRecordBtnRight && f < (this.mWidth - 150) - 90) {
            this.mCurrentState = 3;
            OnRecordActionListener onRecordActionListener4 = this.mListener;
            if (onRecordActionListener4 != null) {
                onRecordActionListener4.onMoving();
            }
        } else if (f >= (this.mWidth - 150) - 90) {
            int i2 = this.mRecordBtnTop;
            if (f2 > (200 - i2) - 90 && f2 < 290 - i2) {
                this.mCurrentState = 4;
                OnRecordActionListener onRecordActionListener5 = this.mListener;
                if (onRecordActionListener5 != null) {
                    onRecordActionListener5.onMovedRight();
                }
            }
        }
        postInvalidate();
    }

    public void setRecordButton(RecordVoiceButton recordVoiceButton) {
        this.mRecordBtnLeft = recordVoiceButton.getLeft();
        this.mRecordBtnRight = recordVoiceButton.getRight();
        this.mRecordBtnTop = recordVoiceButton.getTop();
        this.mRecordBtnBottom = recordVoiceButton.getBottom();
        this.mRecordVoiceBtn = recordVoiceButton;
    }

    public void onActionUp() {
        int i = this.mCurrentState;
        if (i == 2) {
            this.mRecordVoiceBtn.finishRecord(true);
            OnRecordActionListener onRecordActionListener = this.mListener;
            if (onRecordActionListener != null) {
                onRecordActionListener.onLeftUpTapped();
            }
        } else if (i != 4) {
            this.mRecordVoiceBtn.finishRecord(false);
            OnRecordActionListener onRecordActionListener2 = this.mListener;
            if (onRecordActionListener2 != null) {
                onRecordActionListener2.onFinish();
            }
        } else {
            this.mRecordVoiceBtn.cancelRecord();
            OnRecordActionListener onRecordActionListener3 = this.mListener;
            if (onRecordActionListener3 != null) {
                onRecordActionListener3.onRightUpTapped();
            }
        }
        this.mCurrentState = 0;
        postInvalidate();
    }

    public void resetState() {
        this.mCurrentState = 0;
        postInvalidate();
    }

    public void setOnControllerListener(OnRecordActionListener onRecordActionListener) {
        this.mListener = onRecordActionListener;
    }
}
