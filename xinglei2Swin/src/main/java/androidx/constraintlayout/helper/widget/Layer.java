package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;

public class Layer extends ConstraintHelper {
    private static final String TAG = "Layer";
    protected float mComputedCenterX = Float.NaN;
    protected float mComputedCenterY = Float.NaN;
    protected float mComputedMaxX = Float.NaN;
    protected float mComputedMaxY = Float.NaN;
    protected float mComputedMinX = Float.NaN;
    protected float mComputedMinY = Float.NaN;
    ConstraintLayout mContainer;
    private float mGroupRotateAngle = Float.NaN;
    boolean mNeedBounds = true;
    private float mRotationCenterX = Float.NaN;
    private float mRotationCenterY = Float.NaN;
    private float mScaleX = 1.0f;
    private float mScaleY = 1.0f;
    private float mShiftX = 0.0f;
    private float mShiftY = 0.0f;
    View[] mViews = null;

    public Layer(Context context) {
        super(context);
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mUseViewMeasure = null;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mContainer = (ConstraintLayout) getParent();
    }

    public void updatePreDraw(ConstraintLayout constraintLayout) {
        this.mContainer = constraintLayout;
        int visibility = getVisibility();
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.mGroupRotateAngle = rotation;
        } else if (!Float.isNaN(this.mGroupRotateAngle)) {
            this.mGroupRotateAngle = rotation;
        }
        rotation = VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        String str = this.mReferenceIds;
        if (str != null) {
            setIds(str);
        }
        for (int i = 0; i < this.mCount; i++) {
            View viewById = constraintLayout.getViewById(this.mIds[i]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (rotation > 0.0f && VERSION.SDK_INT >= 21) {
                    viewById.setElevation(rotation);
                }
            }
        }
    }

    public void setRotation(float f) {
        this.mGroupRotateAngle = f;
        transform();
    }

    public void setScaleX(float f) {
        this.mScaleX = f;
        transform();
    }

    public void setScaleY(float f) {
        this.mScaleY = f;
        transform();
    }

    public void setPivotX(float f) {
        this.mRotationCenterX = f;
        transform();
    }

    public void setPivotY(float f) {
        this.mRotationCenterY = f;
        transform();
    }

    public void setTranslationX(float f) {
        this.mShiftX = f;
        transform();
    }

    public void setTranslationY(float f) {
        this.mShiftY = f;
        transform();
    }

    public void updatePostLayout(ConstraintLayout constraintLayout) {
        reCacheViews();
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        constraintLayout = ((LayoutParams) getLayoutParams()).getConstraintWidget();
        constraintLayout.setWidth(0);
        constraintLayout.setHeight(0);
        calcCenters();
        layout(((int) this.mComputedMinX) - getPaddingLeft(), ((int) this.mComputedMinY) - getPaddingTop(), ((int) this.mComputedMaxX) + getPaddingRight(), ((int) this.mComputedMaxY) + getPaddingBottom());
        if (Float.isNaN(this.mGroupRotateAngle) == null) {
            transform();
        }
    }

    private void reCacheViews() {
        if (this.mContainer != null) {
            int i = this.mCount;
            if (i != 0) {
                View[] viewArr = this.mViews;
                if (viewArr == null || viewArr.length != i) {
                    this.mViews = new View[this.mCount];
                }
                for (i = 0; i < this.mCount; i++) {
                    this.mViews[i] = this.mContainer.getViewById(this.mIds[i]);
                }
            }
        }
    }

    protected void calcCenters() {
        if (this.mContainer != null) {
            if (this.mNeedBounds || Float.isNaN(this.mComputedCenterX) || Float.isNaN(this.mComputedCenterY)) {
                if (!Float.isNaN(this.mRotationCenterX)) {
                    if (!Float.isNaN(this.mRotationCenterY)) {
                        this.mComputedCenterY = this.mRotationCenterY;
                        this.mComputedCenterX = this.mRotationCenterX;
                    }
                }
                View[] views = getViews(this.mContainer);
                int i = 0;
                int left = views[0].getLeft();
                int top = views[0].getTop();
                int right = views[0].getRight();
                int bottom = views[0].getBottom();
                while (i < this.mCount) {
                    View view = views[i];
                    left = Math.min(left, view.getLeft());
                    top = Math.min(top, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                    i++;
                }
                this.mComputedMaxX = (float) right;
                this.mComputedMaxY = (float) bottom;
                this.mComputedMinX = (float) left;
                this.mComputedMinY = (float) top;
                if (Float.isNaN(this.mRotationCenterX)) {
                    this.mComputedCenterX = (float) ((left + right) / 2);
                } else {
                    this.mComputedCenterX = this.mRotationCenterX;
                }
                if (Float.isNaN(this.mRotationCenterY)) {
                    this.mComputedCenterY = (float) ((top + bottom) / 2);
                } else {
                    this.mComputedCenterY = this.mRotationCenterY;
                }
            }
        }
    }

    private void transform() {
        if (this.mContainer != null) {
            if (this.mViews == null) {
                reCacheViews();
            }
            calcCenters();
            double toRadians = Math.toRadians((double) this.mGroupRotateAngle);
            float sin = (float) Math.sin(toRadians);
            float cos = (float) Math.cos(toRadians);
            float f = this.mScaleX;
            float f2 = f * cos;
            float f3 = this.mScaleY;
            float f4 = (-f3) * sin;
            f *= sin;
            f3 *= cos;
            for (int i = 0; i < this.mCount; i++) {
                View view = this.mViews[i];
                float left = ((float) ((view.getLeft() + view.getRight()) / 2)) - this.mComputedCenterX;
                float top = ((float) ((view.getTop() + view.getBottom()) / 2)) - this.mComputedCenterY;
                float f5 = (((f2 * left) + (f4 * top)) - left) + this.mShiftX;
                left = (((left * f) + (f3 * top)) - top) + this.mShiftY;
                view.setTranslationX(f5);
                view.setTranslationY(left);
                view.setScaleY(this.mScaleY);
                view.setScaleX(this.mScaleX);
                view.setRotation(this.mGroupRotateAngle);
            }
        }
    }
}
