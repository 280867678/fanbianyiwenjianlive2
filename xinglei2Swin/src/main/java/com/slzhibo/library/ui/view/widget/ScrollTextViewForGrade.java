package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Camera;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher.ViewFactory;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

public class ScrollTextViewForGrade extends TextSwitcher implements ViewFactory {
    private Context context;
    private ScrollAnimation inAnimation;
    private ScrollAnimation outAnimation;
    private CharSequence temp;
    private float textSize;

    class ScrollAnimation extends Animation {
        private Camera mCamera;
        private float mCenterX;
        private float mCenterY;
        private final float mFromDegrees;
        private final float mToDegrees;
        private final boolean mTurnIn;
        private final boolean mTurnUp;

        private ScrollAnimation(float f, float f2, boolean z, boolean z2) {
            this.mFromDegrees = f;
            this.mToDegrees = f2;
            this.mTurnIn = z;
            this.mTurnUp = z2;
        }

        public void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
            this.mCamera = new Camera();
            this.mCenterY = ((float) ScrollTextViewForGrade.this.getHeight()) / 1073741824;
            this.mCenterX = ((float) ScrollTextViewForGrade.this.getWidth()) / 1073741824;
        }

        protected void applyTransformation(float f, Transformation transformation) {
            float f2 = this.mCenterX;
            float f3 = this.mCenterY;
            Camera camera = this.mCamera;
            int i = this.mTurnUp ? 1 : -1;
            transformation = transformation.getMatrix();
            camera.save();
            if (this.mTurnIn) {
                camera.translate(0.0f, (((float) i) * this.mCenterY) * (f - 1.0f), 0.0f);
            } else {
                camera.translate(0.0f, (((float) i) * this.mCenterY) * f, 0.0f);
            }
            camera.getMatrix(transformation);
            camera.restore();
            transformation.preTranslate(-f2, -f3);
            transformation.postTranslate(f2, f3);
        }
    }

    public ScrollTextViewForGrade(Context context) {
        this(context, null);
    }

    public ScrollTextViewForGrade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textSize = 10.0f;
        this.context = context;
        init();
    }

    private void init() {
        setFactory(this);
        this.inAnimation = createAnim(-90.0f, 0.0f, true);
        this.outAnimation = createAnim(0.0f, 90.0f, false);
        setInAnimation(this.inAnimation);
        setOutAnimation(this.outAnimation);
    }

    private ScrollAnimation createAnim(float f, float f2, boolean z) {
        Animation scrollAnimation = new ScrollAnimation(f, f2, z, true);
        scrollAnimation.setDuration(3.5E-43f);
        scrollAnimation.setFillAfter(0.0f);
        scrollAnimation.setInterpolator(new AccelerateInterpolator());
        return scrollAnimation;
    }

    public void updateSize(float f) {
        removeAllViews();
        this.textSize = f;
        setFactory(this);
        if (TextUtils.isEmpty(this.temp) == null) {
            setText(this.temp);
        }
    }

    public void setText(CharSequence charSequence) {
        this.temp = charSequence;
        TextView textView = (TextView) getNextView();
        initUserGrade(NumberUtils.string2int(charSequence.toString()), textView);
        if (textView != null) {
            super.setText(charSequence);
        }
    }

    public View makeView() {
        View textView = new TextView(this.context);
        textView.setGravity(GravityCompat.START);
        textView.setCompoundDrawablePadding(ConvertUtils.dp2px(3.0f));
        textView.setPadding(ConvertUtils.dp2px(2.0f), ConvertUtils.dp2px(0.6f), ConvertUtils.dp2px(4.0f), ConvertUtils.dp2px(0.6f));
        textView.setTextSize(2, this.textSize);
        textView.setMinWidth(ConvertUtils.dp2px(40.0f));
        textView.setGravity(16);
        textView.setSingleLine(true);
        textView.setTextColor(-1);
        textView.setEllipsize(TruncateAt.END);
        AppUtils.formatTvNumTypeface(getContext(), textView, "");
        return textView;
    }

    public void next() {
        Animation inAnimation = getInAnimation();
        Animation animation = this.inAnimation;
        if (inAnimation != animation) {
            setInAnimation(animation);
        }
        inAnimation = getOutAnimation();
        animation = this.outAnimation;
        if (inAnimation != animation) {
            setOutAnimation(animation);
        }
    }

    private void initUserGrade(int i, TextView textView) {
        textView.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(true, i));
        setTextViewDrawable(AppUtils.getUserGradeIconResource(false, i), textView);
    }

    private void setTextViewDrawable(@DrawableRes int i, TextView textView) {
        textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.context, i), null, null, null);
    }
}
