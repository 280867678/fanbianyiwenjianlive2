package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.VerificationAction;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes10.dex */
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
    private VerificationAction.OnVerificationCodeChangedListener onCodeChangedListener;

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
        this.bottomNormalColor = C4053R.C4056color.text_title;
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
        this.mCursorPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mCursorPaint.setStrokeWidth(this.mCursorWidth);
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.VerCodeEditText);
        this.mFigures = obtainStyledAttributes.getInteger(C4053R.styleable.VerCodeEditText_figures, 4);
        this.mVerCodeMargin = (int) obtainStyledAttributes.getDimension(C4053R.styleable.VerCodeEditText_verCodeMargin, 0.0f);
        this.mBottomSelectedColor = obtainStyledAttributes.getColor(C4053R.styleable.VerCodeEditText_bottomLineSelectedColor, getCurrentTextColor());
        this.mBottomNormalColor = obtainStyledAttributes.getColor(C4053R.styleable.VerCodeEditText_bottomLineNormalColor, getColor(17170432));
        this.mBottomLineHeight = obtainStyledAttributes.getDimension(C4053R.styleable.VerCodeEditText_bottomLineHeight, dp2px(5));
        this.mSelectedBackgroundColor = obtainStyledAttributes.getColor(C4053R.styleable.VerCodeEditText_selectedBackgroundColor, getColor(17170432));
        this.mCursorWidth = (int) obtainStyledAttributes.getDimension(C4053R.styleable.VerCodeEditText_cursorWidth, dp2px(1));
        this.mCursorColor = obtainStyledAttributes.getColor(C4053R.styleable.VerCodeEditText_cursorColor, getColor(17170432));
        this.mCursorDuration = obtainStyledAttributes.getInteger(C4053R.styleable.VerCodeEditText_cursorDuration, 400);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 17) {
            setLayoutDirection(0);
        }
    }

    private void initCursorTimer() {
        this.mCursorTimerTask = new TimerTask() { // from class: com.seven.movie.commonres.widget.VerificationCodeEditText.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VerificationCodeEditText verificationCodeEditText = VerificationCodeEditText.this;
                verificationCodeEditText.isCursorShowing = !verificationCodeEditText.isCursorShowing;
                VerificationCodeEditText.this.postInvalidate();
            }
        };
        this.mCursorTimer = new Timer();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mCursorTimer.scheduleAtFixedRate(this.mCursorTimerTask, 0L, this.mCursorDuration);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCursorTimer.cancel();
    }

    @Override // android.widget.TextView
    public final void setCursorVisible(boolean z) {
        super.setCursorVisible(z);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = getScreenWidth(getContext());
        }
        int i3 = this.mVerCodeMargin;
        int i4 = this.mFigures;
        this.mEachRectLength = (size - (i3 * (i4 - 1))) / i4;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.mEachRectLength;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        requestFocus();
        setSelection(getText().length());
        showKeyBoard(getContext());
        setBottomSelectedColor(this.bottomNormalColor);
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        this.mCurrentPosition = getText().length();
        int paddingLeft = (this.mEachRectLength - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        for (int i2 = 0; i2 < this.mFigures; i2++) {
            canvas.save();
            int i3 = (paddingLeft * i2) + (this.mVerCodeMargin * i2);
            int i4 = paddingLeft + i3;
            if (i2 == this.mCurrentPosition) {
                canvas.drawRect(i3, 0.0f, i4, measuredHeight, this.mSelectedBackgroundPaint);
            } else {
                canvas.drawRect(i3, 0.0f, i4, measuredHeight, this.mNormalBackgroundPaint);
            }
            canvas.restore();
        }
        String obj = getText().toString();
        for (int i5 = 0; i5 < obj.length(); i5++) {
            canvas.save();
            TextPaint paint = getPaint();
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setColor(getCurrentTextColor());
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f = fontMetrics.top;
            canvas.drawText(String.valueOf(obj.charAt(i5)), (paddingLeft * i5) + (this.mVerCodeMargin * i5) + (paddingLeft / 2), (((measuredHeight - fontMetrics.bottom) + f) / 2.0f) - f, paint);
            canvas.restore();
        }
        for (int i6 = 0; i6 < this.mFigures; i6++) {
            canvas.save();
            float f2 = measuredHeight - (this.mBottomLineHeight / 2.0f);
            int i7 = (paddingLeft * i6) + (this.mVerCodeMargin * i6);
            int i8 = paddingLeft + i7;
            if (i6 < this.mCurrentPosition) {
                canvas.drawLine(i7, f2, i8, f2, this.mBottomSelectedPaint);
            } else {
                canvas.drawLine(i7, f2, i8, f2, this.mBottomNormalPaint);
            }
            canvas.restore();
        }
        if (!this.isCursorShowing && isCursorVisible() && this.mCurrentPosition < this.mFigures && hasFocus()) {
            canvas.save();
            int i9 = (this.mCurrentPosition * (this.mVerCodeMargin + paddingLeft)) + (paddingLeft / 2);
            float f3 = i9;
            canvas.drawLine(f3, measuredHeight / 4, f3, measuredHeight - i, this.mCursorPaint);
            canvas.restore();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
        VerificationAction.OnVerificationCodeChangedListener onVerificationCodeChangedListener = this.onCodeChangedListener;
        if (onVerificationCodeChangedListener != null) {
            onVerificationCodeChangedListener.onVerCodeChanged(getText(), i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.mCurrentPosition = getText().length();
        postInvalidate();
        if (getText().length() == this.mFigures) {
            VerificationAction.OnVerificationCodeChangedListener onVerificationCodeChangedListener = this.onCodeChangedListener;
            if (onVerificationCodeChangedListener != null) {
                onVerificationCodeChangedListener.onInputCompleted(getText());
            }
        } else if (getText().length() > this.mFigures) {
            getText().delete(this.mFigures, getText().length());
        }
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setFigures(int i) {
        this.mFigures = i;
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setVerCodeMargin(int i) {
        this.mVerCodeMargin = i;
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setBottomSelectedColor(@ColorRes int i) {
        this.mBottomSelectedColor = getColor(i);
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setBottomNormalColor(@ColorRes int i) {
        if (i != 0) {
            this.bottomNormalColor = i;
        }
        this.mBottomSelectedColor = getColor(i);
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setSelectedBackgroundColor(@ColorRes int i) {
        this.mSelectedBackgroundColor = getColor(i);
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setBottomLineHeight(int i) {
        this.mBottomLineHeight = i;
        postInvalidate();
    }

    @Override // com.seven.movie.commonres.widget.VerificationAction
    public void setOnVerificationCodeChangedListener(VerificationAction.OnVerificationCodeChangedListener onVerificationCodeChangedListener) {
        this.onCodeChangedListener = onVerificationCodeChangedListener;
    }

    private int getColor(@ColorRes int i) {
        return ContextCompat.getColor(getContext(), i);
    }

    private int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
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
