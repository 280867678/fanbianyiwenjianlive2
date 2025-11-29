package com.slzhibo.library.ui.view.widget.tagview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.tagview.ColorFactory.PURE_COLOR;
import com.slzhibo.library.ui.view.widget.tagview.TagView.OnTagClickListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TagContainerLayout extends ViewGroup {
    private static final float DEFAULT_INTERVAL = 5.0f;
    private static final int TAG_MIN_LENGTH = 3;
    private boolean isTagViewClickable;
    private boolean isTagViewSelectable;
    private int mBackgroundColor;
    private int mBorderColor;
    private float mBorderRadius;
    private float mBorderWidth;
    private int mChildHeight;
    private List<View> mChildViews;
    private List<int[]> mColorArrayList;
    private float mCrossAreaPadding;
    private float mCrossAreaWidth;
    private int mCrossColor;
    private float mCrossLineWidth;
    private int mDefaultImageDrawableID;
    private boolean mDragEnable;
    private boolean mEnableCross;
    private int mGravity;
    private int mHorizontalInterval;
    private int mMaxLines;
    private OnTagClickListener mOnTagClickListener;
    private Paint mPaint;
    private RectF mRectF;
    private int mRippleAlpha;
    private int mRippleColor;
    private int mRippleDuration;
    private int mSelectedTagBackgroundColor;
    private float mSensitivity;
    private int mTagBackgroundColor;
    private int mTagBackgroundResource;
    private float mTagBdDistance;
    private int mTagBorderColor;
    private float mTagBorderRadius;
    private float mTagBorderWidth;
    private int mTagHorizontalPadding;
    private int mTagMaxLength;
    private boolean mTagSupportLettersRTL;
    private int mTagTextColor;
    private int mTagTextDirection;
    private float mTagTextSize;
    private Typeface mTagTypeface;
    private int mTagVerticalPadding;
    private int mTagViewState;
    private List<String> mTags;
    private int mTheme;
    private int mVerticalInterval;
    private ViewDragHelper mViewDragHelper;
    private int[] mViewPos;

    private class DragHelperCallBack extends Callback {
        private DragHelperCallBack() {
        }

        public void onViewDragStateChanged(int i) {
            super.onViewDragStateChanged(i);
            TagContainerLayout.this.mTagViewState = i;
        }

        public boolean tryCaptureView(View view, int i) {
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(1);
            return TagContainerLayout.this.mDragEnable;
        }

        public int clampViewPositionHorizontal(View view, int i, int i2) {
            return Math.min(Math.max(i, TagContainerLayout.this.getPaddingLeft()), (TagContainerLayout.this.getWidth() - view.getWidth()) - TagContainerLayout.this.getPaddingRight());
        }

        public int clampViewPositionVertical(View view, int i, int i2) {
            return Math.min(Math.max(i, TagContainerLayout.this.getPaddingTop()), (TagContainerLayout.this.getHeight() - view.getHeight()) - TagContainerLayout.this.getPaddingBottom());
        }

        public int getViewHorizontalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredWidth() - view.getMeasuredWidth();
        }

        public int getViewVerticalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredHeight() - view.getMeasuredHeight();
        }

        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(false);
            f = TagContainerLayout.this.onGetNewPosition(view);
            TagContainerLayout.this.onChangeView(view, TagContainerLayout.this.onGetCoordinateReferPos(f[0], f[1]), ((Integer) view.getTag()).intValue());
            TagContainerLayout.this.mViewDragHelper.settleCapturedViewAt(f[0], f[1]);
            TagContainerLayout.this.invalidate();
        }
    }

    public TagContainerLayout(Context context) {
        this(context, null);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBorderWidth = 0.5f;
        this.mBorderRadius = 10.0f;
        this.mSensitivity = 1.0f;
        this.mBorderColor = Color.parseColor("#22FF0000");
        this.mBackgroundColor = Color.parseColor("#11FF0000");
        this.mGravity = 3;
        this.mMaxLines = 0;
        this.mTagMaxLength = 23;
        this.mTagBorderWidth = 0.5f;
        this.mTagBorderRadius = 15.0f;
        this.mTagTextSize = 14.0f;
        this.mTagTextDirection = 3;
        this.mTagHorizontalPadding = 10;
        this.mTagVerticalPadding = 8;
        this.mTagBorderColor = Color.parseColor("#88F44336");
        this.mTagBackgroundColor = Color.parseColor("#33F44336");
        this.mSelectedTagBackgroundColor = Color.parseColor("#33FF7669");
        this.mTagTextColor = Color.parseColor("#FF666666");
        this.mTagTypeface = Typeface.DEFAULT;
        this.mDefaultImageDrawableID = -1;
        this.mTagViewState = 0;
        this.mTagBdDistance = 2.75f;
        this.mTagSupportLettersRTL = false;
        this.mTheme = 1;
        this.mRippleDuration = 1000;
        this.mRippleAlpha = 128;
        this.mEnableCross = false;
        this.mCrossAreaWidth = 0.0f;
        this.mCrossAreaPadding = 10.0f;
        this.mCrossColor = -16777216;
        this.mCrossLineWidth = 1.0f;
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.AndroidTagView, i, 0);
        this.mVerticalInterval = (int) attributeSet.getDimension(R.styleable.AndroidTagView_vertical_interval, Utils.dp2px(context, DEFAULT_INTERVAL));
        this.mHorizontalInterval = (int) attributeSet.getDimension(R.styleable.AndroidTagView_horizontal_interval, Utils.dp2px(context, DEFAULT_INTERVAL));
        this.mBorderWidth = attributeSet.getDimension(R.styleable.AndroidTagView_container_border_width, Utils.dp2px(context, this.mBorderWidth));
        this.mBorderRadius = attributeSet.getDimension(R.styleable.AndroidTagView_container_border_radius, Utils.dp2px(context, this.mBorderRadius));
        this.mTagBdDistance = attributeSet.getDimension(R.styleable.AndroidTagView_tag_bd_distance, Utils.dp2px(context, this.mTagBdDistance));
        this.mBorderColor = attributeSet.getColor(R.styleable.AndroidTagView_container_border_color, this.mBorderColor);
        this.mBackgroundColor = attributeSet.getColor(R.styleable.AndroidTagView_container_background_color, this.mBackgroundColor);
        this.mDragEnable = attributeSet.getBoolean(R.styleable.AndroidTagView_container_enable_drag, false);
        this.mSensitivity = attributeSet.getFloat(R.styleable.AndroidTagView_container_drag_sensitivity, this.mSensitivity);
        this.mGravity = attributeSet.getInt(R.styleable.AndroidTagView_container_gravity, this.mGravity);
        this.mMaxLines = attributeSet.getInt(R.styleable.AndroidTagView_container_max_lines, this.mMaxLines);
        this.mTagMaxLength = attributeSet.getInt(R.styleable.AndroidTagView_tag_max_length, this.mTagMaxLength);
        this.mTheme = attributeSet.getInt(R.styleable.AndroidTagView_tag_theme, this.mTheme);
        this.mTagBorderWidth = attributeSet.getDimension(R.styleable.AndroidTagView_tag_border_width, Utils.dp2px(context, this.mTagBorderWidth));
        this.mTagBorderRadius = attributeSet.getDimension(R.styleable.AndroidTagView_tag_corner_radius, Utils.dp2px(context, this.mTagBorderRadius));
        this.mTagHorizontalPadding = (int) attributeSet.getDimension(R.styleable.AndroidTagView_tag_horizontal_padding, Utils.dp2px(context, (float) this.mTagHorizontalPadding));
        this.mTagVerticalPadding = (int) attributeSet.getDimension(R.styleable.AndroidTagView_tag_vertical_padding, Utils.dp2px(context, (float) this.mTagVerticalPadding));
        this.mTagTextSize = attributeSet.getDimension(R.styleable.AndroidTagView_tag_text_size, Utils.sp2px(context, this.mTagTextSize));
        this.mTagBorderColor = attributeSet.getColor(R.styleable.AndroidTagView_tag_border_color, this.mTagBorderColor);
        this.mTagBackgroundColor = attributeSet.getColor(R.styleable.AndroidTagView_tag_background_color, this.mTagBackgroundColor);
        this.mTagTextColor = attributeSet.getColor(R.styleable.AndroidTagView_tag_text_color, this.mTagTextColor);
        this.mTagTextDirection = attributeSet.getInt(R.styleable.AndroidTagView_tag_text_direction, this.mTagTextDirection);
        this.isTagViewClickable = attributeSet.getBoolean(R.styleable.AndroidTagView_tag_clickable, false);
        this.isTagViewSelectable = attributeSet.getBoolean(R.styleable.AndroidTagView_tag_selectable, false);
        this.mRippleColor = attributeSet.getColor(R.styleable.AndroidTagView_tag_ripple_color, Color.parseColor("#EEEEEE"));
        this.mRippleAlpha = attributeSet.getInteger(R.styleable.AndroidTagView_tag_ripple_alpha, this.mRippleAlpha);
        this.mRippleDuration = attributeSet.getInteger(R.styleable.AndroidTagView_tag_ripple_duration, this.mRippleDuration);
        this.mEnableCross = attributeSet.getBoolean(R.styleable.AndroidTagView_tag_enable_cross, this.mEnableCross);
        this.mCrossAreaWidth = attributeSet.getDimension(R.styleable.AndroidTagView_tag_cross_width, Utils.dp2px(context, this.mCrossAreaWidth));
        this.mCrossAreaPadding = attributeSet.getDimension(R.styleable.AndroidTagView_tag_cross_area_padding, Utils.dp2px(context, this.mCrossAreaPadding));
        this.mCrossColor = attributeSet.getColor(R.styleable.AndroidTagView_tag_cross_color, this.mCrossColor);
        this.mCrossLineWidth = attributeSet.getDimension(R.styleable.AndroidTagView_tag_cross_line_width, Utils.dp2px(context, this.mCrossLineWidth));
        this.mTagSupportLettersRTL = attributeSet.getBoolean(R.styleable.AndroidTagView_tag_support_letters_rlt, this.mTagSupportLettersRTL);
        this.mTagBackgroundResource = attributeSet.getResourceId(R.styleable.AndroidTagView_tag_background, this.mTagBackgroundResource);
        attributeSet.recycle();
        this.mPaint = new Paint(1);
        this.mRectF = new RectF();
        this.mChildViews = new ArrayList();
        this.mViewDragHelper = ViewDragHelper.create(this, this.mSensitivity, new DragHelperCallBack());
        setWillNotDraw(false);
        setTagMaxLength(this.mTagMaxLength);
        setTagHorizontalPadding(this.mTagHorizontalPadding);
        setTagVerticalPadding(this.mTagVerticalPadding);
        if (isInEditMode() != null) {
            addTag("sample tag");
        }
    }

    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        int childCount = getChildCount();
        if (childCount == 0) {
            i3 = 0;
        } else {
            i3 = getChildLines(childCount);
        }
        i = MeasureSpec.getSize(i);
        int size = MeasureSpec.getSize(i2);
        i2 = MeasureSpec.getMode(i2);
        if (childCount == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            if (i2 != 0) {
                setMeasuredDimension(i, size);
                return;
            }
        }
        i2 = this.mVerticalInterval;
        setMeasuredDimension(i, ((((this.mChildHeight + i2) * i3) - i2) + getPaddingTop()) + getPaddingBottom());
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mRectF.set(0.0f, 0.0f, (float) i, (float) i2);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getChildCount();
        if (z <= false) {
            i = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            i2 = getMeasuredWidth() - getPaddingRight();
            i3 = getPaddingTop();
            i4 = getPaddingLeft();
            this.mViewPos = new int[(z * 2)];
            int i5 = i3;
            int i6 = 0;
            i3 = i2;
            for (boolean z2 = false; z2 < z; z2++) {
                View childAt = getChildAt(z2);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int i7 = this.mGravity;
                    int[] iArr;
                    if (i7 == 5) {
                        if (i3 - measuredWidth < getPaddingLeft()) {
                            i3 = getMeasuredWidth() - getPaddingRight();
                            i5 += this.mChildHeight + this.mVerticalInterval;
                        }
                        iArr = this.mViewPos;
                        i7 = z2 * 2;
                        iArr[i7] = i3 - measuredWidth;
                        iArr[i7 + 1] = i5;
                        i3 -= measuredWidth + this.mHorizontalInterval;
                    } else if (i7 == 17) {
                        int i8;
                        int[] iArr2;
                        if ((i4 + measuredWidth) - getPaddingLeft() > i) {
                            i8 = z2 - 1;
                            i4 = ((getMeasuredWidth() - this.mViewPos[i8 * 2]) - getChildAt(i8).getMeasuredWidth()) - getPaddingRight();
                            boolean z3;
                            while (z3 < z2) {
                                iArr2 = this.mViewPos;
                                i8 = z3 * 2;
                                iArr2[i8] = iArr2[i8] + (i4 / 2);
                                z3++;
                            }
                            i4 = getPaddingLeft();
                            i5 += this.mChildHeight + this.mVerticalInterval;
                            i6 = z2;
                        }
                        iArr2 = this.mViewPos;
                        i8 = z2 * 2;
                        iArr2[i8] = i4;
                        iArr2[i8 + 1] = i5;
                        i4 += measuredWidth + this.mHorizontalInterval;
                        if (z2 == z - 1) {
                            measuredWidth = ((getMeasuredWidth() - this.mViewPos[i8]) - childAt.getMeasuredWidth()) - getPaddingRight();
                            for (boolean z4 = i6; z4 < z; z4++) {
                                iArr2 = this.mViewPos;
                                i8 = z4 * 2;
                                iArr2[i8] = iArr2[i8] + (measuredWidth / 2);
                            }
                        }
                    } else {
                        if ((i4 + measuredWidth) - getPaddingLeft() > i) {
                            i4 = getPaddingLeft();
                            i5 += this.mChildHeight + this.mVerticalInterval;
                        }
                        iArr = this.mViewPos;
                        i7 = z2 * 2;
                        iArr[i7] = i4;
                        iArr[i7 + 1] = i5;
                        i4 += measuredWidth + this.mHorizontalInterval;
                    }
                }
            }
            for (boolean z5 = false; z5 < this.mViewPos.length / 2; z5++) {
                z = getChildAt(z5);
                i = this.mViewPos;
                i2 = z5 * 2;
                i4 = i2 + 1;
                z.layout(i[i2], i[i4], i[i2] + z.getMeasuredWidth(), this.mViewPos[i4] + this.mChildHeight);
            }
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setColor(this.mBackgroundColor);
        RectF rectF = this.mRectF;
        float f = this.mBorderRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeWidth(this.mBorderWidth);
        this.mPaint.setColor(this.mBorderColor);
        rectF = this.mRectF;
        f = this.mBorderRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mViewDragHelper.shouldInterceptTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mViewDragHelper.processTouchEvent(motionEvent);
        return true;
    }

    public void computeScroll() {
        super.computeScroll();
        if (this.mViewDragHelper.continueSettling(true)) {
            requestLayout();
        }
    }

    private int getChildLines(int i) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            View childAt = getChildAt(i4);
            int measuredWidth2 = childAt.getMeasuredWidth() + this.mHorizontalInterval;
            int measuredHeight = childAt.getMeasuredHeight();
            if (i4 != 0) {
                measuredHeight = Math.min(this.mChildHeight, measuredHeight);
            }
            this.mChildHeight = measuredHeight;
            i3 += measuredWidth2;
            if (i3 - this.mHorizontalInterval > measuredWidth) {
                i2++;
                i3 = measuredWidth2;
            }
        }
        i = this.mMaxLines;
        return i <= 0 ? i2 : i;
    }

    private int[] onUpdateColorFactory() {
        int i = this.mTheme;
        if (i == 0) {
            return ColorFactory.onRandomBuild();
        }
        if (i == 2) {
            return ColorFactory.onPureBuild(PURE_COLOR.TEAL);
        }
        if (i == 1) {
            return ColorFactory.onPureBuild(PURE_COLOR.CYAN);
        }
        return new int[]{this.mTagBackgroundColor, this.mTagBorderColor, this.mTagTextColor, this.mSelectedTagBackgroundColor};
    }

    private void onSetTag() {
        if (this.mTags != null) {
            removeAllTags();
            if (this.mTags.size() != 0) {
                for (int i = 0; i < this.mTags.size(); i++) {
                    onAddTag((String) this.mTags.get(i), this.mChildViews.size());
                }
                postInvalidate();
                return;
            }
            return;
        }
        throw new RuntimeException("NullPointer exception!");
    }

    private void onAddTag(String str, int i) {
        if (i < 0 || i > this.mChildViews.size()) {
            throw new RuntimeException("Illegal position!");
        }
        View tagView;
        if (this.mDefaultImageDrawableID != -1) {
            tagView = new TagView(getContext(), str, this.mDefaultImageDrawableID);
        } else {
            tagView = new TagView(getContext(), str);
        }
        initTagView(tagView, i);
        this.mChildViews.add(i, tagView);
        if (i < this.mChildViews.size()) {
            for (str = i; str < this.mChildViews.size(); str++) {
                ((View) this.mChildViews.get(str)).setTag(Integer.valueOf(str));
            }
        } else {
            tagView.setTag(Integer.valueOf(i));
        }
        addView(tagView, i);
    }

    private void initTagView(TagView tagView, int i) {
        List list = this.mColorArrayList;
        if (list == null || list.size() <= 0) {
            i = onUpdateColorFactory();
        } else if (this.mColorArrayList.size() != this.mTags.size() || ((int[]) this.mColorArrayList.get(i)).length < 4) {
            throw new RuntimeException("Illegal color list!");
        } else {
            i = (int[]) this.mColorArrayList.get(i);
        }
        tagView.setTagBackgroundColor(i[0]);
        tagView.setTagBorderColor(i[1]);
        tagView.setTagTextColor(i[2]);
        tagView.setTagSelectedBackgroundColor(i[3]);
        tagView.setTagMaxLength(this.mTagMaxLength);
        tagView.setTextDirection(this.mTagTextDirection);
        tagView.setTypeface(this.mTagTypeface);
        tagView.setBorderWidth(this.mTagBorderWidth);
        tagView.setBorderRadius(this.mTagBorderRadius);
        tagView.setTextSize(this.mTagTextSize);
        tagView.setHorizontalPadding(this.mTagHorizontalPadding);
        tagView.setVerticalPadding(this.mTagVerticalPadding);
        tagView.setIsViewClickable(this.isTagViewClickable);
        tagView.setIsViewSelectable(this.isTagViewSelectable);
        tagView.setBdDistance(this.mTagBdDistance);
        tagView.setOnTagClickListener(this.mOnTagClickListener);
        tagView.setRippleAlpha(this.mRippleAlpha);
        tagView.setRippleColor(this.mRippleColor);
        tagView.setRippleDuration(this.mRippleDuration);
        tagView.setEnableCross(this.mEnableCross);
        tagView.setCrossAreaWidth(this.mCrossAreaWidth);
        tagView.setCrossAreaPadding(this.mCrossAreaPadding);
        tagView.setCrossColor(this.mCrossColor);
        tagView.setCrossLineWidth(this.mCrossLineWidth);
        tagView.setTagSupportLettersRTL(this.mTagSupportLettersRTL);
        tagView.setBackgroundResource(this.mTagBackgroundResource);
    }

    private void invalidateTags() {
        for (TagView onTagClickListener : this.mChildViews) {
            onTagClickListener.setOnTagClickListener(this.mOnTagClickListener);
        }
    }

    private void onRemoveTag(int i) {
        if (i < 0 || i >= this.mChildViews.size()) {
            throw new RuntimeException("Illegal position!");
        }
        this.mChildViews.remove(i);
        removeViewAt(i);
        while (i < this.mChildViews.size()) {
            ((View) this.mChildViews.get(i)).setTag(Integer.valueOf(i));
            i++;
        }
    }

    private void onRemoveConsecutiveTags(List<Integer> list) {
        int intValue = ((Integer) Collections.min(list)).intValue();
        for (Integer intValue2 : list) {
            int intValue3 = intValue2.intValue();
            if (intValue3 < 0 || intValue3 >= this.mChildViews.size()) {
                throw new RuntimeException("Illegal position!");
            }
            this.mChildViews.remove(intValue);
            removeViewAt(intValue);
        }
        while (intValue < this.mChildViews.size()) {
            ((View) this.mChildViews.get(intValue)).setTag(Integer.valueOf(intValue));
            intValue++;
        }
    }

    private int[] onGetNewPosition(View view) {
        int left = view.getLeft();
        int top = view.getTop();
        int i = this.mViewPos[((Integer) view.getTag()).intValue() * 2];
        view = this.mViewPos[(((Integer) view.getTag()).intValue() * 2) + 1];
        int abs = Math.abs(top - view);
        View view2 = view;
        view = null;
        while (true) {
            int[] iArr = this.mViewPos;
            if (view >= iArr.length / 2) {
                break;
            }
            int i2 = (view * 2) + 1;
            if (Math.abs(top - iArr[i2]) < abs) {
                int[] iArr2 = this.mViewPos;
                view2 = iArr2[i2];
                abs = Math.abs(top - iArr2[i2]);
            }
            view++;
        }
        view = null;
        top = 0;
        abs = 0;
        while (true) {
            iArr = this.mViewPos;
            if (view < iArr.length / 2) {
                i2 = view * 2;
                if (iArr[i2 + 1] == view2) {
                    if (top == 0) {
                        i = iArr[i2];
                        abs = Math.abs(left - i);
                    } else if (Math.abs(left - iArr[i2]) < abs) {
                        i = this.mViewPos[i2];
                        abs = Math.abs(left - i);
                    }
                    top++;
                }
                view++;
            } else {
                return new int[]{i, view2};
            }
        }
    }

    private int onGetCoordinateReferPos(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.mViewPos;
            if (i3 >= iArr.length / 2) {
                return i4;
            }
            int i5 = i3 * 2;
            if (i == iArr[i5] && i2 == iArr[i5 + 1]) {
                i4 = i3;
            }
            i3++;
        }
    }

    private void onChangeView(View view, int i, int i2) {
        this.mChildViews.remove(i2);
        this.mChildViews.add(i, view);
        for (View view2 : this.mChildViews) {
            view2.setTag(Integer.valueOf(this.mChildViews.indexOf(view2)));
        }
        removeViewAt(i2);
        addView(view, i);
    }

    private int ceilTagBorderWidth() {
        return (int) Math.ceil((double) this.mTagBorderWidth);
    }

    public int getTagViewState() {
        return this.mTagViewState;
    }

    public float getTagBdDistance() {
        return this.mTagBdDistance;
    }

    public void setTagBdDistance(float f) {
        this.mTagBdDistance = Utils.dp2px(getContext(), f);
    }

    public void setTags(List<String> list) {
        this.mTags = list;
        onSetTag();
    }

    public void setTags(List<String> list, List<int[]> list2) {
        this.mTags = list;
        this.mColorArrayList = list2;
        onSetTag();
    }

    public void setTags(String... strArr) {
        this.mTags = Arrays.asList(strArr);
        onSetTag();
    }

    public void addTag(String str) {
        addTag(str, this.mChildViews.size());
    }

    public void addTag(String str, int i) {
        onAddTag(str, i);
        postInvalidate();
    }

    public void removeTag(int i) {
        onRemoveTag(i);
        postInvalidate();
    }

    public void removeConsecutiveTags(List<Integer> list) {
        onRemoveConsecutiveTags(list);
        postInvalidate();
    }

    public void removeAllTags() {
        this.mChildViews.clear();
        removeAllViews();
        postInvalidate();
    }

    public void setOnTagClickListener(OnTagClickListener onTagClickListener) {
        this.mOnTagClickListener = onTagClickListener;
        invalidateTags();
    }

    public void toggleSelectTagView(int i) {
        if (this.isTagViewSelectable) {
            TagView tagView = (TagView) this.mChildViews.get(i);
            if (tagView.getIsViewSelected()) {
                tagView.deselectView();
            } else {
                tagView.selectView();
            }
        }
    }

    public void selectTagView(int i) {
        if (this.isTagViewSelectable) {
            ((TagView) this.mChildViews.get(i)).selectView();
        }
    }

    public void deselectTagView(int i) {
        if (this.isTagViewSelectable) {
            ((TagView) this.mChildViews.get(i)).deselectView();
        }
    }

    public List<Integer> getSelectedTagViewPositions() {
        List<Integer> arrayList = new ArrayList();
        for (int i = 0; i < this.mChildViews.size(); i++) {
            if (((TagView) this.mChildViews.get(i)).getIsViewSelected()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public List<String> getSelectedTagViewText() {
        List<String> arrayList = new ArrayList();
        for (int i = 0; i < this.mChildViews.size(); i++) {
            TagView tagView = (TagView) this.mChildViews.get(i);
            if (tagView.getIsViewSelected()) {
                arrayList.add(tagView.getText());
            }
        }
        return arrayList;
    }

    public int size() {
        return this.mChildViews.size();
    }

    public String getTagText(int i) {
        return ((TagView) this.mChildViews.get(i)).getText();
    }

    public List<String> getTags() {
        List<String> arrayList = new ArrayList();
        for (View view : this.mChildViews) {
            if (view instanceof TagView) {
                arrayList.add(((TagView) view).getText());
            }
        }
        return arrayList;
    }

    public void setDragEnable(boolean z) {
        this.mDragEnable = z;
    }

    public boolean getDragEnable() {
        return this.mDragEnable;
    }

    public void setVerticalInterval(float f) {
        this.mVerticalInterval = (int) Utils.dp2px(getContext(), f);
        postInvalidate();
    }

    public int getVerticalInterval() {
        return this.mVerticalInterval;
    }

    public void setHorizontalInterval(float f) {
        this.mHorizontalInterval = (int) Utils.dp2px(getContext(), f);
        postInvalidate();
    }

    public int getHorizontalInterval() {
        return this.mHorizontalInterval;
    }

    public float getBorderWidth() {
        return this.mBorderWidth;
    }

    public void setBorderWidth(float f) {
        this.mBorderWidth = f;
    }

    public float getBorderRadius() {
        return this.mBorderRadius;
    }

    public void setBorderRadius(float f) {
        this.mBorderRadius = f;
    }

    public int getBorderColor() {
        return this.mBorderColor;
    }

    public void setBorderColor(int i) {
        this.mBorderColor = i;
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public void setBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public float getSensitivity() {
        return this.mSensitivity;
    }

    public void setSensitivity(float f) {
        this.mSensitivity = f;
    }

    public int getDefaultImageDrawableID() {
        return this.mDefaultImageDrawableID;
    }

    public void setDefaultImageDrawableID(int i) {
        this.mDefaultImageDrawableID = i;
    }

    public void setMaxLines(int i) {
        this.mMaxLines = i;
        postInvalidate();
    }

    public int getMaxLines() {
        return this.mMaxLines;
    }

    public void setTagMaxLength(int i) {
        if (i < 3) {
            i = 3;
        }
        this.mTagMaxLength = i;
    }

    public int getTagMaxLength() {
        return this.mTagMaxLength;
    }

    public void setTheme(int i) {
        this.mTheme = i;
    }

    public int getTheme() {
        return this.mTheme;
    }

    public boolean getIsTagViewClickable() {
        return this.isTagViewClickable;
    }

    public void setIsTagViewClickable(boolean z) {
        this.isTagViewClickable = z;
    }

    public boolean getIsTagViewSelectable() {
        return this.isTagViewSelectable;
    }

    public void setIsTagViewSelectable(boolean z) {
        this.isTagViewSelectable = z;
    }

    public float getTagBorderWidth() {
        return this.mTagBorderWidth;
    }

    public void setTagBorderWidth(float f) {
        this.mTagBorderWidth = f;
    }

    public float getTagBorderRadius() {
        return this.mTagBorderRadius;
    }

    public void setTagBorderRadius(float f) {
        this.mTagBorderRadius = f;
    }

    public float getTagTextSize() {
        return this.mTagTextSize;
    }

    public void setTagTextSize(float f) {
        this.mTagTextSize = f;
    }

    public int getTagHorizontalPadding() {
        return this.mTagHorizontalPadding;
    }

    public void setTagHorizontalPadding(int i) {
        int ceilTagBorderWidth = ceilTagBorderWidth();
        if (i < ceilTagBorderWidth) {
            i = ceilTagBorderWidth;
        }
        this.mTagHorizontalPadding = i;
    }

    public int getTagVerticalPadding() {
        return this.mTagVerticalPadding;
    }

    public void setTagVerticalPadding(int i) {
        int ceilTagBorderWidth = ceilTagBorderWidth();
        if (i < ceilTagBorderWidth) {
            i = ceilTagBorderWidth;
        }
        this.mTagVerticalPadding = i;
    }

    public int getTagBorderColor() {
        return this.mTagBorderColor;
    }

    public void setTagBorderColor(int i) {
        this.mTagBorderColor = i;
    }

    public int getTagBackgroundColor() {
        return this.mTagBackgroundColor;
    }

    public void setTagBackgroundColor(int i) {
        this.mTagBackgroundColor = i;
    }

    public int getTagTextColor() {
        return this.mTagTextColor;
    }

    public void setTagTextDirection(int i) {
        this.mTagTextDirection = i;
    }

    public Typeface getTagTypeface() {
        return this.mTagTypeface;
    }

    public void setTagTypeface(Typeface typeface) {
        this.mTagTypeface = typeface;
    }

    public int getTagTextDirection() {
        return this.mTagTextDirection;
    }

    public void setTagTextColor(int i) {
        this.mTagTextColor = i;
    }

    public int getRippleAlpha() {
        return this.mRippleAlpha;
    }

    public void setRippleAlpha(int i) {
        this.mRippleAlpha = i;
    }

    public int getRippleColor() {
        return this.mRippleColor;
    }

    public void setRippleColor(int i) {
        this.mRippleColor = i;
    }

    public int getRippleDuration() {
        return this.mRippleDuration;
    }

    public void setRippleDuration(int i) {
        this.mRippleDuration = i;
    }

    public int getCrossColor() {
        return this.mCrossColor;
    }

    public void setCrossColor(int i) {
        this.mCrossColor = i;
    }

    public float getCrossAreaPadding() {
        return this.mCrossAreaPadding;
    }

    public void setCrossAreaPadding(float f) {
        this.mCrossAreaPadding = f;
    }

    public boolean isEnableCross() {
        return this.mEnableCross;
    }

    public void setEnableCross(boolean z) {
        this.mEnableCross = z;
    }

    public float getCrossAreaWidth() {
        return this.mCrossAreaWidth;
    }

    public void setCrossAreaWidth(float f) {
        this.mCrossAreaWidth = f;
    }

    public float getCrossLineWidth() {
        return this.mCrossLineWidth;
    }

    public void setCrossLineWidth(float f) {
        this.mCrossLineWidth = f;
    }

    public boolean isTagSupportLettersRTL() {
        return this.mTagSupportLettersRTL;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.mTagSupportLettersRTL = z;
    }

    public TagView getTagView(int i) {
        if (i >= 0 && i < this.mChildViews.size()) {
            return (TagView) this.mChildViews.get(i);
        }
        throw new RuntimeException("Illegal position!");
    }

    public int getTagBackgroundResource() {
        return this.mTagBackgroundResource;
    }

    public void setTagBackgroundResource(@DrawableRes int i) {
        this.mTagBackgroundResource = i;
    }
}
