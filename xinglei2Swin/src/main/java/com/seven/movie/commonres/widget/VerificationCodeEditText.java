package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.VerificationAction.OnVerificationCodeChangedListener;
import java.util.Timer;
import java.util.TimerTask;

public class VerificationCodeEditText extends AppCompatEditText implements VerificationAction, TextWatcher {
    private static final int DEFAULT_CURSOR_DURATION = 400;
    int bottomNormalColor;
    private boolean isCursorShowing;
    private float mBottomLineHeight;
    private int mBottomNormalColor;
    private Paint mBottomNormalPaint;
    private int mBottomSelectedColor;
    private Paint mBottomSelectedPaint;
    private int mCurrentPosition;
    private int mCursorColor;
    private int mCursorDuration;
    private Paint mCursorPaint;
    private Timer mCursorTimer;
    private TimerTask mCursorTimerTask;
    private int mCursorWidth;
    private int mEachRectLength;
    private int mFigures;
    private Paint mNormalBackgroundPaint;
    private int mSelectedBackgroundColor;
    private Paint mSelectedBackgroundPaint;
    private int mVerCodeMargin;
    private OnVerificationCodeChangedListener onCodeChangedListener;

    public VerificationCodeEditText(Context context) {
        this(context, null);
    }

    public VerificationCodeEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerificationCodeEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrentPosition = 0;
        this.mEachRectLength = 0;
        this.bottomNormalColor = R$color.text_title;
        initAttrs(attributeSet);
        setBackgroundColor(ContextCompat.getColor(context, 17170445));
        initPaint();
        initCursorTimer();
        setFocusableInTouchMode(true);
        super.addTextChangedListener(this);
    }

    private void initPaint() {
        this.mSelectedBackgroundPaint = new Paint();
        this.mSelectedBackgroundPaint.setColor(this.mSelectedBackgroundColor);
        this.mNormalBackgroundPaint = new Paint();
        this.mNormalBackgroundPaint.setColor(getColor(17170445));
        this.mBottomSelectedPaint = new Paint();
        this.mBottomNormalPaint = new Paint();
        this.mBottomSelectedPaint.setColor(this.mBottomSelectedColor);
        this.mBottomNormalPaint.setColor(this.mBottomNormalColor);
        this.mBottomSelectedPaint.setStrokeWidth(this.mBottomLineHeight);
        this.mBottomNormalPaint.setStrokeWidth(this.mBottomLineHeight);
        this.mCursorPaint = new Paint();
        this.mCursorPaint.setAntiAlias(true);
        this.mCursorPaint.setColor(this.mCursorColor);
        this.mCursorPaint.setStyle(Style.FILL_AND_STROKE);
        this.mCursorPaint.setStrokeWidth((float) this.mCursorWidth);
    }

    private void initAttrs(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.VerCodeEditText);
        this.mFigures = attributeSet.getInteger(R$styleable.VerCodeEditText_figures, 4);
        this.mVerCodeMargin = (int) attributeSet.getDimension(R$styleable.VerCodeEditText_verCodeMargin, 0.0f);
        this.mBottomSelectedColor = attributeSet.getColor(R$styleable.VerCodeEditText_bottomLineSelectedColor, getCurrentTextColor());
        this.mBottomNormalColor = attributeSet.getColor(R$styleable.VerCodeEditText_bottomLineNormalColor, getColor(17170432));
        this.mBottomLineHeight = attributeSet.getDimension(R$styleable.VerCodeEditText_bottomLineHeight, (float) dp2px(5));
        this.mSelectedBackgroundColor = attributeSet.getColor(R$styleable.VerCodeEditText_selectedBackgroundColor, getColor(17170432));
        this.mCursorWidth = (int) attributeSet.getDimension(R$styleable.VerCodeEditText_cursorWidth, (float) dp2px(1));
        this.mCursorColor = attributeSet.getColor(R$styleable.VerCodeEditText_cursorColor, getColor(17170432));
        this.mCursorDuration = attributeSet.getInteger(R$styleable.VerCodeEditText_cursorDuration, 400);
        attributeSet.recycle();
        if (VERSION.SDK_INT >= 17) {
            setLayoutDirection(null);
        }
    }

    private void initCursorTimer() {
        this.mCursorTimerTask = new TimerTask() {
            public void run() {
                VerificationCodeEditText verificationCodeEditText = VerificationCodeEditText.this;
                verificationCodeEditText.isCursorShowing = verificationCodeEditText.isCursorShowing ^ 1;
                VerificationCodeEditText.this.postInvalidate();
            }
        };
        this.mCursorTimer = new Timer();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mCursorTimer.scheduleAtFixedRate(this.mCursorTimerTask, 0, (long) this.mCursorDuration);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCursorTimer.cancel();
    }

    public final void setCursorVisible(boolean z) {
        super.setCursorVisible(z);
    }

    protected void onMeasure(int i, int i2) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            i = getScreenWidth(getContext());
        }
        mode = this.mVerCodeMargin;
        int i3 = this.mFigures;
        this.mEachRectLength = (i - (mode * (i3 - 1))) / i3;
        mode = MeasureSpec.getMode(i2);
        i2 = MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            i2 = this.mEachRectLength;
        }
        setMeasuredDimension(i, i2);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        requestFocus();
        setSelection(getText().length());
        showKeyBoard(getContext());
        setBottomSelectedColor(this.bottomNormalColor);
        return null;
    }

    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        this.mCurrentPosition = getText().length();
        int paddingLeft = (this.mEachRectLength - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        for (i = 0; i < r0.mFigures; i++) {
            canvas.save();
            int i3 = (paddingLeft * i) + (r0.mVerCodeMargin * i);
            int i4 = paddingLeft + i3;
            if (i == r0.mCurrentPosition) {
                canvas.drawRect((float) i3, 0.0f, (float) i4, (float) measuredHeight, r0.mSelectedBackgroundPaint);
            } else {
                canvas.drawRect((float) i3, 0.0f, (float) i4, (float) measuredHeight, r0.mNormalBackgroundPaint);
            }
            canvas.restore();
        }
        String obj = getText().toString();
        for (i3 = 0; i3 < obj.length(); i3++) {
            canvas.save();
            float f = (float) (((paddingLeft * i3) + (r0.mVerCodeMargin * i3)) + (paddingLeft / 2));
            Paint paint = getPaint();
            paint.setTextAlign(Align.CENTER);
            paint.setColor(getCurrentTextColor());
            FontMetrics fontMetrics = paint.getFontMetrics();
            float f2 = ((float) measuredHeight) - fontMetrics.bottom;
            float f3 = fontMetrics.top;
            f2 = ((f2 + f3) / 2.0f) - f3;
            canvas.drawText(String.valueOf(obj.charAt(i3)), f, f2, paint);
            canvas.restore();
        }
        Canvas canvas2 = canvas;
        for (i2 = 0; i2 < r0.mFigures; i2++) {
            canvas.save();
            float f4 = ((float) measuredHeight) - (r0.mBottomLineHeight / 2.0f);
            i = (paddingLeft * i2) + (r0.mVerCodeMargin * i2);
            i3 = paddingLeft + i;
            if (i2 < r0.mCurrentPosition) {
                canvas.drawLine((float) i, f4, (float) i3, f4, r0.mBottomSelectedPaint);
            } else {
                canvas.drawLine((float) i, f4, (float) i3, f4, r0.mBottomNormalPaint);
            }
            canvas.restore();
        }
        if (!r0.isCursorShowing && isCursorVisible() && r0.mCurrentPosition < r0.mFigures && hasFocus()) {
            canvas.save();
            i2 = (r0.mCurrentPosition * (r0.mVerCodeMargin + paddingLeft)) + (paddingLeft / 2);
            paddingLeft = measuredHeight / 4;
            float f5 = (float) i2;
            canvas.drawLine(f5, (float) paddingLeft, f5, (float) (measuredHeight - paddingLeft), r0.mCursorPaint);
            canvas.restore();
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
        charSequence = this.onCodeChangedListener;
        if (charSequence != null) {
            charSequence.onVerCodeChanged(getText(), i, i2, i3);
        }
    }

    public void afterTextChanged(Editable editable) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
        if (getText().length() == this.mFigures) {
            editable = this.onCodeChangedListener;
            if (editable != null) {
                editable.onInputCompleted(getText());
            }
        } else if (getText().length() > this.mFigures) {
            getText().delete(this.mFigures, getText().length());
        }
    }

    public void setFigures(int i) {
        this.mFigures = i;
        postInvalidate();
    }

    public void setVerCodeMargin(int i) {
        this.mVerCodeMargin = i;
        postInvalidate();
    }

    public void setBottomSelectedColor(@ColorRes int i) {
        this.mBottomSelectedColor = getColor(i);
        postInvalidate();
    }

    public void setBottomNormalColor(@ColorRes int i) {
        if (i != 0) {
            this.bottomNormalColor = i;
        }
        this.mBottomSelectedColor = getColor(i);
        postInvalidate();
    }

    public void setSelectedBackgroundColor(@ColorRes int i) {
        this.mSelectedBackgroundColor = getColor(i);
        postInvalidate();
    }

    public void setBottomLineHeight(int i) {
        this.mBottomLineHeight = (float) i;
        postInvalidate();
    }

    public void setOnVerificationCodeChangedListener(OnVerificationCodeChangedListener onVerificationCodeChangedListener) {
        this.onCodeChangedListener = onVerificationCodeChangedListener;
    }

    private int getColor(@ColorRes int i) {
        return ContextCompat.getColor(getContext(), i);
    }

    private int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, getResources().getDisplayMetrics());
    }

    static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public void showKeyBoard(Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(this, 2);
    }
}
