package com.slzhibo.library.ui.view.widget.progress;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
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
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.SystemUtils;

public class AnimDownCountProgressButton extends AppCompatTextView {
    public static final int DOWNLOADING = 1;
    public static final int NORMAL = 0;
    private boolean flag;
    private boolean isFull;
    private DownCountListener listner;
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
    private int mToProgress;

    public interface DownCountListener {
        void onFinish();

        void onStart();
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

    public AnimDownCountProgressButton(Context context) {
        this(context, null);
    }

    public AnimDownCountProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAboveTextSize = 50.0f;
        this.mProgress = -1.0f;
        this.isFull = true;
        this.flag = true;
        if (isInEditMode()) {
            initController();
            return;
        }
        this.mContext = context;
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
        this.mMaxProgress = 50;
        this.mMinProgress = 0;
        this.mProgress = 0.0f;
        this.mBackgroundPaint = new Paint();
        this.mBackgroundPaint.setAntiAlias(true);
        this.mBackgroundPaint.setStyle(Style.FILL);
        this.mTextPaint = new Paint();
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(SystemUtils.sp2px(this.mAboveTextSize));
        if (VERSION.SDK_INT >= 11) {
            setLayerType(1, this.mTextPaint);
        }
        this.mState = 0;
        invalidate();
    }

    private int[] initGradientColor(int i, int i2) {
        this.mBackgroundColor = new int[2];
        int[] iArr = this.mBackgroundColor;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mState = false;
        removeAllAnim();
        invalidate();
    }

    private void setupAnimations() {
        this.mProgressAnimation = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.mProgressAnimation.setInterpolator(new LinearInterpolator());
        this.mProgressAnimation.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AnimDownCountProgressButton animDownCountProgressButton = AnimDownCountProgressButton.this;
                animDownCountProgressButton.mToProgress = (int) (animDownCountProgressButton.mProgress * (1.0f - valueAnimator));
                if (AnimDownCountProgressButton.this.mToProgress > null) {
                    valueAnimator = AnimDownCountProgressButton.this;
                    valueAnimator.mCurrentText = valueAnimator.getContext().getString(R.string.fq_git_batter, new Object[]{String.valueOf(AnimDownCountProgressButton.this.mToProgress)});
                    AnimDownCountProgressButton.this.invalidate();
                } else if (AnimDownCountProgressButton.this.mToProgress == null && AnimDownCountProgressButton.this.flag != null) {
                    AnimDownCountProgressButton.this.flag = false;
                    AnimDownCountProgressButton.this.setCurrentText(R.string.fq_text_send);
                    if (AnimDownCountProgressButton.this.listner != null) {
                        AnimDownCountProgressButton.this.listner.onFinish();
                    }
                }
            }
        });
    }

    public void setDownCountListener(DownCountListener downCountListener) {
        this.listner = downCountListener;
    }

    public void setFullCorner(boolean z) {
        this.isFull = z;
        invalidate();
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
        this.mBackgroundBounds = new RectF();
        if (this.mButtonRadius == 0.0f) {
            this.mButtonRadius = (float) (getMeasuredHeight() / 2);
        }
        this.mBackgroundBounds.left = this.isFull ? 0.0f : -100.0f;
        RectF rectF = this.mBackgroundBounds;
        rectF.top = 0.0f;
        rectF.right = (float) getMeasuredWidth();
        this.mBackgroundBounds.bottom = (float) getMeasuredHeight();
        int i = this.mState;
        float f;
        if (i == 0) {
            if (this.mBackgroundPaint.getShader() != null) {
                this.mBackgroundPaint.setShader(null);
            }
            if (isEnabled()) {
                this.mBackgroundPaint.setColor(this.mBackgroundSecondColor);
            } else {
                this.mBackgroundPaint.setColor(Color.parseColor("#ff666666"));
            }
            rectF = this.mBackgroundBounds;
            f = this.mButtonRadius;
            canvas.drawRoundRect(rectF, f, f, this.mBackgroundPaint);
        } else if (i == 1) {
            this.mProgressPercent = ((float) this.mToProgress) / (((float) this.mMaxProgress) + 0.0f);
            float measuredWidth = (float) getMeasuredWidth();
            int[] iArr = new int[]{this.mBackgroundColor[0], this.mBackgroundSecondColor};
            r10 = new float[2];
            f = this.mProgressPercent;
            r10[0] = f;
            r10[1] = f + 0.001f;
            this.mProgressBgGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, r10, TileMode.CLAMP);
            this.mBackgroundPaint.setColor(this.mBackgroundColor[0]);
            this.mBackgroundPaint.setShader(this.mProgressBgGradient);
            rectF = this.mBackgroundBounds;
            f = this.mButtonRadius;
            canvas.drawRoundRect(rectF, f, f, this.mBackgroundPaint);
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
        }
    }

    public void setCurrentText(CharSequence charSequence) {
        this.mCurrentText = charSequence;
        invalidate();
    }

    public void setCurrentText(int i) {
        this.mCurrentText = getContext().getResources().getText(i);
        invalidate();
    }

    public float getProgress() {
        return this.mProgress;
    }

    public void setProgress(float f) {
        this.mProgress = f;
    }

    public void removeAllAnim() {
        ValueAnimator valueAnimator = this.mProgressAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mProgressAnimation.removeAllListeners();
        }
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
        this.mTextPaint.setTextSize(SystemUtils.sp2px(f));
    }

    public float getTextSize() {
        return this.mAboveTextSize;
    }

    public AnimDownCountProgressButton setCustomerController(ButtonController buttonController) {
        this.mCustomerController = buttonController;
        return this;
    }

    public void startDownCont(int i) {
        this.mState = 1;
        this.mProgress = (float) i;
        this.mToProgress = 0;
        i = this.listner;
        if (i != 0) {
            i.onStart();
        }
        this.flag = true;
        this.mProgressAnimation.start();
    }
}
