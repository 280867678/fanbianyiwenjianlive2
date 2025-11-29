package com.slzhibo.library.ui.view.widget.progress;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.view.View.BaseSavedState;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.slzhibo.library.R;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class AnimDownloadProgressButton extends AppCompatTextView {
    public static final int DOWNLOADING = 1;
    public static final int INSTALLING = 2;
    public static final int NORMAL = 0;
    private LoadingEndListener loadingEndListener;
    private float mAboveTextSize;
    private RectF mBackgroundBounds;
    private int[] mBackgroundColor;
    private Paint mBackgroundPaint;
    private int mBackgroundSecondColor;
    private float mButtonRadius;
    private Context mContext;
    private CharSequence mCurrentText;
    private ButtonController mCustomerController;
    private ButtonController mDefaultController;
    private Paint mDot1Paint;
    private float mDot1transX;
    private Paint mDot2Paint;
    private float mDot2transX;
    private AnimatorSet mDotAnimationSet;
    private LinearGradient mFillBgGradient;
    private int mMaxProgress;
    private int mMinProgress;
    private int[] mOriginBackgroundColor;
    private float mProgress;
    private ValueAnimator mProgressAnimation;
    private LinearGradient mProgressBgGradient;
    private float mProgressPercent;
    private LinearGradient mProgressTextGradient;
    private int mState;
    private int mTextColor;
    private int mTextCoverColor;
    private volatile Paint mTextPaint;
    private float mToProgress;

    public interface LoadingEndListener {
        void onLoadingEnd();
    }

    public static class SavedState extends BaseSavedState {
        public static final Creator<SavedState> CREATOR = new Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        private String currentText;
        private int progress;
        private int state;

        public SavedState(Parcelable parcelable, int i, int i2, String str) {
            super(parcelable);
            this.progress = i;
            this.state = i2;
            this.currentText = str;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.progress = parcel.readInt();
            this.state = parcel.readInt();
            this.currentText = parcel.readString();
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.progress);
            parcel.writeInt(this.state);
            parcel.writeString(this.currentText);
        }
    }

    public AnimDownloadProgressButton(Context context) {
        this(context, null);
        this.mContext = context;
    }

    public AnimDownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAboveTextSize = 50.0f;
        this.mProgress = -1.0f;
        if (isInEditMode()) {
            initController();
            return;
        }
        initController();
        initAttrs(context, attributeSet);
        init();
        setupAnimations();
    }

    private void initController() {
        this.mDefaultController = new DefaultButtonController();
    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        ButtonController switchController = switchController();
        if (switchController.enablePress()) {
            if (this.mOriginBackgroundColor == null) {
                this.mOriginBackgroundColor = new int[2];
                int[] iArr = this.mOriginBackgroundColor;
                int[] iArr2 = this.mBackgroundColor;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
            if (isPressed()) {
                int pressedColor = switchController.getPressedColor(this.mBackgroundColor[0]);
                int pressedColor2 = switchController.getPressedColor(this.mBackgroundColor[1]);
                if (switchController.enableGradient()) {
                    initGradientColor(pressedColor, pressedColor2);
                } else {
                    initGradientColor(pressedColor, pressedColor);
                }
            } else if (switchController.enableGradient()) {
                r0 = this.mOriginBackgroundColor;
                initGradientColor(r0[0], r0[1]);
            } else {
                r0 = this.mOriginBackgroundColor;
                initGradientColor(r0[0], r0[0]);
            }
            invalidate();
        }
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.AnimDownloadProgressButton);
        attributeSet = context.getColor(R.styleable.AnimDownloadProgressButton_progressbtn_background_color, Color.parseColor("#6699ff"));
        initGradientColor(attributeSet, attributeSet);
        this.mBackgroundSecondColor = context.getColor(R.styleable.AnimDownloadProgressButton_progressbtn_background_second_color, -3355444);
        this.mButtonRadius = context.getFloat(R.styleable.AnimDownloadProgressButton_progressbtn_radius, (float) (getMeasuredHeight() / 2));
        this.mAboveTextSize = context.getFloat(R.styleable.AnimDownloadProgressButton_progressbtn_text_size, 50.0f);
        this.mTextColor = context.getColor(R.styleable.AnimDownloadProgressButton_progressbtn_text_color, attributeSet);
        this.mTextCoverColor = context.getColor(R.styleable.AnimDownloadProgressButton_progressbtn_text_covercolor, -1);
        attributeSet = context.getBoolean(R.styleable.AnimDownloadProgressButton_progressbtn_enable_gradient, false);
        ((DefaultButtonController) this.mDefaultController).setEnableGradient(attributeSet).setEnablePress(context.getBoolean(R.styleable.AnimDownloadProgressButton_progressbtn_enable_press, false));
        if (attributeSet != null) {
            initGradientColor(this.mDefaultController.getLighterColor(this.mBackgroundColor[0]), this.mBackgroundColor[0]);
        }
        context.recycle();
    }

    private void init() {
        this.mMaxProgress = 100;
        this.mMinProgress = 0;
        this.mProgress = 0.0f;
        this.mBackgroundPaint = new Paint();
        this.mBackgroundPaint.setAntiAlias(true);
        this.mBackgroundPaint.setStyle(Style.FILL);
        this.mTextPaint = new Paint();
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(this.mAboveTextSize);
        if (VERSION.SDK_INT >= 11) {
            setLayerType(1, this.mTextPaint);
        }
        this.mDot1Paint = new Paint();
        this.mDot1Paint.setAntiAlias(true);
        this.mDot1Paint.setTextSize(this.mAboveTextSize);
        this.mDot2Paint = new Paint();
        this.mDot2Paint.setAntiAlias(true);
        this.mDot2Paint.setTextSize(this.mAboveTextSize);
        this.mState = 1;
        invalidate();
    }

    private int[] initGradientColor(int i, int i2) {
        this.mBackgroundColor = new int[2];
        int[] iArr = this.mBackgroundColor;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    private void setupAnimations() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 20.0f});
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.11f, 0.0f, 0.12f, 1.0f));
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AnimDownloadProgressButton.this.mDot1transX = valueAnimator;
                AnimDownloadProgressButton.this.mDot2transX = valueAnimator;
                AnimDownloadProgressButton.this.invalidate();
            }
        });
        ofFloat.setDuration(1243);
        ofFloat.setRepeatMode(1);
        ofFloat.setRepeatCount(-1);
        final ValueAnimator duration = ValueAnimator.ofInt(new int[]{0, 1243}).setDuration(1243);
        duration.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Integer) duration.getAnimatedValue()).intValue();
                int access$200 = AnimDownloadProgressButton.this.calculateDot1AlphaByTime(valueAnimator);
                valueAnimator = AnimDownloadProgressButton.this.calculateDot2AlphaByTime(valueAnimator);
                AnimDownloadProgressButton.this.mDot1Paint.setColor(AnimDownloadProgressButton.this.mTextCoverColor);
                AnimDownloadProgressButton.this.mDot2Paint.setColor(AnimDownloadProgressButton.this.mTextCoverColor);
                AnimDownloadProgressButton.this.mDot1Paint.setAlpha(access$200);
                AnimDownloadProgressButton.this.mDot2Paint.setAlpha(valueAnimator);
            }
        });
        duration.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                AnimDownloadProgressButton.this.mDot1Paint.setAlpha(0);
                AnimDownloadProgressButton.this.mDot2Paint.setAlpha(0);
            }
        });
        duration.setRepeatMode(1);
        duration.setRepeatCount(-1);
        this.mDotAnimationSet = new AnimatorSet();
        this.mDotAnimationSet.playTogether(new Animator[]{duration, ofFloat});
        this.mProgressAnimation = ValueAnimator.ofFloat(new float[]{0.0f, 0.3f, 0.5f, 0.8f, 1.0f}).setDuration(3000);
        this.mProgressAnimation.addUpdateListener(new -$$Lambda$AnimDownloadProgressButton$5q9oCXoi_xbA-4VyuZr6fHe93xE());
    }

    public /* synthetic */ void lambda$setupAnimations$0$AnimDownloadProgressButton(ValueAnimator valueAnimator) {
        this.mProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 100.0f;
        if (this.mProgress >= 99.0f) {
            this.mProgressAnimation.cancel();
            valueAnimator = this.loadingEndListener;
            if (valueAnimator != null) {
                valueAnimator.onLoadingEnd();
            }
        }
        invalidate();
    }

    public void cancelAnimaiton() {
        ValueAnimator valueAnimator = this.mProgressAnimation;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mProgressAnimation.cancel();
        }
    }

    public void setLoadingEndListener(LoadingEndListener loadingEndListener) {
        this.loadingEndListener = loadingEndListener;
    }

    private int calculateDot2AlphaByTime(int i) {
        if (i >= 0 && i <= 83) {
            double d = (double) i;
            Double.isNaN(d);
            return (int) (d * 3.072289156626506d);
        } else if (83 < i && i <= 1000) {
            return 255;
        } else {
            if (1000 < i && i <= 1083) {
                double d2 = (double) (i - 1083);
                Double.isNaN(d2);
                return (int) (d2 * -3.072289156626506d);
            } else if (1083 >= i || i > 1243) {
                return 255;
            } else {
                return 0;
            }
        }
    }

    private int calculateDot1AlphaByTime(int i) {
        if (i >= 0 && i <= ErrorCode.STARTDOWNLOAD_1) {
            return 0;
        }
        double d;
        double d2;
        if (ErrorCode.STARTDOWNLOAD_1 < i && i <= 243) {
            d = 3.072289156626506d;
            d2 = (double) (i - ErrorCode.STARTDOWNLOAD_1);
            Double.isNaN(d2);
        } else if (243 < i && i <= 1160) {
            return 255;
        } else {
            if (1160 >= i || i > 1243) {
                return 255;
            }
            d = -3.072289156626506d;
            d2 = (double) (i - 1243);
            Double.isNaN(d2);
        }
        return (int) (d2 * d);
    }

    private ValueAnimator createDotAlphaAnimation(int i, Paint paint, int i2, int i3, int i4) {
        return new ValueAnimator();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode()) {
            drawing(canvas);
        }
    }

    private void drawing(Canvas canvas) {
        drawBackground(canvas);
        drawTextAbove(canvas);
    }

    private void drawBackground(Canvas canvas) {
        Canvas canvas2 = canvas;
        this.mBackgroundBounds = new RectF();
        if (this.mButtonRadius == 0.0f) {
            r0.mButtonRadius = (float) (getMeasuredHeight() / 2);
        }
        RectF rectF = r0.mBackgroundBounds;
        rectF.left = 2.0f;
        rectF.top = 2.0f;
        rectF.right = (float) (getMeasuredWidth() - 2);
        r0.mBackgroundBounds.bottom = (float) (getMeasuredHeight() - 2);
        ButtonController switchController = switchController();
        int i = r0.mState;
        float f;
        if (i == 0) {
            if (switchController.enableGradient()) {
                r0.mFillBgGradient = new LinearGradient(0.0f, (float) (getMeasuredHeight() / 2), (float) getMeasuredWidth(), (float) (getMeasuredHeight() / 2), r0.mBackgroundColor, null, TileMode.CLAMP);
                r0.mBackgroundPaint.setShader(r0.mFillBgGradient);
            } else {
                if (r0.mBackgroundPaint.getShader() != null) {
                    r0.mBackgroundPaint.setShader(null);
                }
                r0.mBackgroundPaint.setColor(r0.mBackgroundColor[0]);
            }
            rectF = r0.mBackgroundBounds;
            f = r0.mButtonRadius;
            canvas2.drawRoundRect(rectF, f, f, r0.mBackgroundPaint);
        } else if (i == 1) {
            int[] iArr;
            float measuredWidth;
            float[] fArr;
            if (switchController.enableGradient()) {
                r0.mProgressPercent = r0.mProgress / (((float) r0.mMaxProgress) + 0.0f);
                iArr = new int[3];
                int[] iArr2 = r0.mBackgroundColor;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
                iArr[2] = r0.mBackgroundSecondColor;
                measuredWidth = (float) getMeasuredWidth();
                fArr = new float[3];
                float f2 = r0.mProgressPercent;
                fArr[1] = f2;
                fArr[2] = f2 + 0.001f;
                r0.mProgressBgGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, fArr, TileMode.CLAMP);
                r0.mBackgroundPaint.setShader(r0.mProgressBgGradient);
            } else {
                r0.mProgressPercent = r0.mProgress / (((float) r0.mMaxProgress) + 0.0f);
                measuredWidth = (float) getMeasuredWidth();
                iArr = new int[]{r0.mBackgroundColor[0], r0.mBackgroundSecondColor};
                fArr = new float[2];
                f = r0.mProgressPercent;
                fArr[0] = f;
                fArr[1] = f + 0.001f;
                r0.mProgressBgGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, fArr, TileMode.CLAMP);
                r0.mBackgroundPaint.setColor(r0.mBackgroundColor[0]);
                r0.mBackgroundPaint.setShader(r0.mProgressBgGradient);
            }
            rectF = r0.mBackgroundBounds;
            f = r0.mButtonRadius;
            canvas2.drawRoundRect(rectF, f, f, r0.mBackgroundPaint);
        } else if (i == 2) {
            if (switchController.enableGradient()) {
                r0.mFillBgGradient = new LinearGradient(0.0f, (float) (getMeasuredHeight() / 2), (float) getMeasuredWidth(), (float) (getMeasuredHeight() / 2), r0.mBackgroundColor, null, TileMode.CLAMP);
                r0.mBackgroundPaint.setShader(r0.mFillBgGradient);
            } else {
                r0.mBackgroundPaint.setShader(null);
                r0.mBackgroundPaint.setColor(r0.mBackgroundColor[0]);
            }
            rectF = r0.mBackgroundBounds;
            f = r0.mButtonRadius;
            canvas2.drawRoundRect(rectF, f, f, r0.mBackgroundPaint);
        }
    }

    private void drawTextAbove(Canvas canvas) {
        Canvas canvas2 = canvas;
        float height = ((float) (canvas.getHeight() / 2)) - ((this.mTextPaint.descent() / 2.0f) + (this.mTextPaint.ascent() / 2.0f));
        if (this.mCurrentText == null) {
            r0.mCurrentText = "";
        }
        float measureText = r0.mTextPaint.measureText(r0.mCurrentText.toString());
        int i = r0.mState;
        if (i == 0) {
            r0.mTextPaint.setShader(null);
            r0.mTextPaint.setColor(r0.mTextCoverColor);
            canvas2.drawText(r0.mCurrentText.toString(), (((float) getMeasuredWidth()) - measureText) / 2.0f, height, r0.mTextPaint);
        } else if (i == 1) {
            float measuredWidth = ((float) getMeasuredWidth()) * r0.mProgressPercent;
            float f = measureText / 2.0f;
            float measuredWidth2 = ((float) (getMeasuredWidth() / 2)) - f;
            float measuredWidth3 = ((float) (getMeasuredWidth() / 2)) + f;
            f = ((f - ((float) (getMeasuredWidth() / 2))) + measuredWidth) / measureText;
            if (measuredWidth <= measuredWidth2) {
                r0.mTextPaint.setShader(null);
                r0.mTextPaint.setColor(r0.mTextColor);
            } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
                r0.mTextPaint.setShader(null);
                r0.mTextPaint.setColor(r0.mTextCoverColor);
            } else {
                r0.mProgressTextGradient = new LinearGradient((((float) getMeasuredWidth()) - measureText) / 2.0f, 0.0f, (((float) getMeasuredWidth()) + measureText) / 2.0f, 0.0f, new int[]{r0.mTextCoverColor, r0.mTextColor}, new float[]{f, f + 0.001f}, TileMode.CLAMP);
                r0.mTextPaint.setColor(r0.mTextColor);
                r0.mTextPaint.setShader(r0.mProgressTextGradient);
            }
            canvas2.drawText(r0.mCurrentText.toString(), (((float) getMeasuredWidth()) - measureText) / 2.0f, height, r0.mTextPaint);
        } else if (i == 2) {
            r0.mTextPaint.setColor(r0.mTextCoverColor);
            canvas2.drawText(r0.mCurrentText.toString(), (((float) getMeasuredWidth()) - measureText) / 2.0f, height, r0.mTextPaint);
            canvas2.drawCircle((((((float) getMeasuredWidth()) + measureText) / 2.0f) + 4.0f) + r0.mDot1transX, height, 4.0f, r0.mDot1Paint);
            canvas2.drawCircle((((((float) getMeasuredWidth()) + measureText) / 2.0f) + 24.0f) + r0.mDot2transX, height, 4.0f, r0.mDot2Paint);
        }
    }

    private ButtonController switchController() {
        ButtonController buttonController = this.mCustomerController;
        if (buttonController != null) {
            return buttonController;
        }
        return this.mDefaultController;
    }

    public int getState() {
        return this.mState;
    }

    public void setState(int i) {
        if (this.mState != i) {
            this.mState = i;
            invalidate();
            if (i == 2) {
                this.mDotAnimationSet.start();
            } else if (i == 0) {
                this.mDotAnimationSet.cancel();
            } else if (i == 1) {
                this.mDotAnimationSet.cancel();
            }
        }
    }

    public void setCurrentText(CharSequence charSequence) {
        this.mCurrentText = charSequence;
        invalidate();
    }

    @TargetApi(19)
    public void setProgressText(String str, float f) {
        if (f >= ((float) this.mMinProgress) && f <= ((float) this.mMaxProgress)) {
            this.mCurrentText = str;
            this.mToProgress = f;
            if (this.mProgressAnimation.isRunning() != null) {
                this.mProgressAnimation.start();
            } else {
                this.mProgressAnimation.start();
            }
        } else if (f < ((float) this.mMinProgress)) {
            this.mProgress = null;
        }
    }

    public float getProgress() {
        return this.mProgress;
    }

    public void setProgress(float f) {
        this.mProgress = f;
    }

    public void removeAllAnim() {
        this.mDotAnimationSet.cancel();
        this.mDotAnimationSet.removeAllListeners();
        this.mProgressAnimation.cancel();
        this.mProgressAnimation.removeAllListeners();
    }

    public void setProgressBtnBackgroundColor(int i) {
        initGradientColor(i, i);
    }

    public void setProgressBtnBackgroundSecondColor(int i) {
        this.mBackgroundSecondColor = i;
    }

    public float getButtonRadius() {
        return this.mButtonRadius;
    }

    public void setButtonRadius(float f) {
        this.mButtonRadius = f;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
    }

    public int getTextCoverColor() {
        return this.mTextCoverColor;
    }

    public void setTextCoverColor(int i) {
        this.mTextCoverColor = i;
    }

    public int getMinProgress() {
        return this.mMinProgress;
    }

    public void setMinProgress(int i) {
        this.mMinProgress = i;
    }

    public int getMaxProgress() {
        return this.mMaxProgress;
    }

    public void setMaxProgress(int i) {
        this.mMaxProgress = i;
    }

    public void enabelDefaultPress(boolean z) {
        ButtonController buttonController = this.mDefaultController;
        if (buttonController != null) {
            ((DefaultButtonController) buttonController).setEnablePress(z);
        }
    }

    public void enabelDefaultGradient(boolean z) {
        ButtonController buttonController = this.mDefaultController;
        if (buttonController != null) {
            ((DefaultButtonController) buttonController).setEnableGradient(z);
            initGradientColor(this.mDefaultController.getLighterColor(this.mBackgroundColor[0]), this.mBackgroundColor[0]);
        }
    }

    public void setTextSize(float f) {
        this.mAboveTextSize = f;
        this.mTextPaint.setTextSize(f);
    }

    public float getTextSize() {
        return this.mAboveTextSize;
    }

    public AnimDownloadProgressButton setCustomerController(ButtonController buttonController) {
        this.mCustomerController = buttonController;
        return this;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            this.mState = savedState.state;
            this.mProgress = (float) savedState.progress;
            this.mCurrentText = savedState.currentText;
        }
    }

    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        CharSequence charSequence = this.mCurrentText;
        if (charSequence != null) {
            return new SavedState(onSaveInstanceState, (int) this.mProgress, this.mState, charSequence.toString());
        }
        return super.onSaveInstanceState();
    }
}
