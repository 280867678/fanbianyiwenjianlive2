package cn.tillusory.tiui.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.p036v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class DrawableTextView extends AppCompatTextView {
    private Drawable mBottomDrawable;
    private final int mBottomHeight;
    private final int mBottomWidth;
    private Drawable mLeftDrawable;
    private final int mLeftHeight;
    private final int mLeftWidth;
    private Drawable mRightDrawable;
    private final int mRightHeight;
    private final int mRightWidth;
    private Drawable mTopDrawable;
    private final int mTopHeight;
    private final int mTopWidth;

    public DrawableTextView(Context context) {
        this(context, null);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1559R.styleable.DrawableTextView);
        this.mTopWidth = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_top_width, 0.0f);
        this.mTopHeight = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_top_height, 0.0f);
        this.mLeftWidth = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_left_width, 0.0f);
        this.mLeftHeight = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_left_height, 0.0f);
        this.mRightWidth = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_right_width, 0.0f);
        this.mRightHeight = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_right_height, 0.0f);
        this.mBottomWidth = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_bottom_width, 0.0f);
        this.mBottomHeight = (int) obtainStyledAttributes.getDimension(C1559R.styleable.DrawableTextView_dt_bottom_height, 0.0f);
        this.mTopDrawable = obtainStyledAttributes.getDrawable(C1559R.styleable.DrawableTextView_dt_top_drawable);
        this.mLeftDrawable = obtainStyledAttributes.getDrawable(C1559R.styleable.DrawableTextView_dt_left_drawable);
        this.mRightDrawable = obtainStyledAttributes.getDrawable(C1559R.styleable.DrawableTextView_dt_right_drawable);
        this.mBottomDrawable = obtainStyledAttributes.getDrawable(C1559R.styleable.DrawableTextView_dt_bottom_drawable);
        obtainStyledAttributes.recycle();
    }

    public void setTopDrawable(Drawable drawable) {
        this.mTopDrawable = drawable;
        invalidate();
    }

    public void setBottomDrawable(Drawable drawable) {
        this.mBottomDrawable = drawable;
        invalidate();
    }

    public void setLeftDrawable(Drawable drawable) {
        this.mLeftDrawable = drawable;
        invalidate();
    }

    public void setRightDrawable(Drawable drawable) {
        this.mRightDrawable = drawable;
        invalidate();
    }

    public Drawable getTopDrawable() {
        return this.mTopDrawable;
    }

    public Drawable getLeftDrawable() {
        return this.mLeftDrawable;
    }

    public Drawable getRightDrawable() {
        return this.mRightDrawable;
    }

    public Drawable getBottomDrawable() {
        return this.mBottomDrawable;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setCompoundDrawablesWithIntrinsicBounds(this.mLeftDrawable, this.mTopDrawable, this.mRightDrawable, this.mBottomDrawable);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.mLeftWidth, this.mLeftHeight);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.mTopWidth, this.mTopHeight);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.mRightWidth, this.mRightHeight);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.mBottomWidth, this.mBottomHeight);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }
}
