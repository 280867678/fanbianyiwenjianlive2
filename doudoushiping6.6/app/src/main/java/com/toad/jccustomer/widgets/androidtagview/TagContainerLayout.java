package com.toad.jccustomer.widgets.androidtagview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.constants.C8890b;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.widgets.androidtagview.ColorFactory;
import com.toad.jccustomer.widgets.androidtagview.TagView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class TagContainerLayout extends ViewGroup {
    public static final float DEFAULT_INTERVAL = 5.0f;
    public static final int TAG_MIN_LENGTH = 3;
    public int[] color1;
    public boolean isTagViewClickable;
    public boolean isTagViewSelectable;
    public int mBackgroundColor;
    public int mBorderColor;
    public float mBorderRadius;
    public float mBorderWidth;
    public int mChildHeight;
    public List<View> mChildViews;
    public List<int[]> mColorArrayList;
    public float mCrossAreaPadding;
    public float mCrossAreaWidth;
    public int mCrossColor;
    public float mCrossLineWidth;
    public int mDefaultImageDrawableID;
    public boolean mDragEnable;
    public boolean mEnableCross;
    public int mGravity;
    public int mHorizontalInterval;
    public int mMaxLines;
    public TagView.OnTagClickListener mOnTagClickListener;
    public Paint mPaint;
    public RectF mRectF;
    public int mRippleAlpha;
    public int mRippleColor;
    public int mRippleDuration;
    public int mSelectedTagBackgroundColor;
    public float mSensitivity;
    public int mTagBackgroundColor;
    public int mTagBackgroundResource;
    public float mTagBdDistance;
    public int mTagBorderColor;
    public float mTagBorderRadius;
    public float mTagBorderWidth;
    public int mTagHorizontalPadding;
    public int mTagMaxLength;
    public boolean mTagSupportLettersRTL;
    public int mTagTextColor;
    public int mTagTextDirection;
    public float mTagTextSize;
    public Typeface mTagTypeface;
    public int mTagVerticalPadding;
    public int mTagViewState;
    public List<String> mTags;
    public int mTheme;
    public int mVerticalInterval;
    public ViewDragHelper mViewDragHelper;
    public int[] mViewPos;
    public int tagViewWidth;

    /* loaded from: classes5.dex */
    public class DragHelperCallBack extends ViewDragHelper.Callback {
        public DragHelperCallBack() {
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            int paddingLeft = TagContainerLayout.this.getPaddingLeft();
            return Math.min(Math.max(i, paddingLeft), (TagContainerLayout.this.getWidth() - view.getWidth()) - TagContainerLayout.this.getPaddingRight());
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            int paddingTop = TagContainerLayout.this.getPaddingTop();
            return Math.min(Math.max(i, paddingTop), (TagContainerLayout.this.getHeight() - view.getHeight()) - TagContainerLayout.this.getPaddingBottom());
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredWidth() - view.getMeasuredWidth();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredHeight() - view.getMeasuredHeight();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            super.onViewDragStateChanged(i);
            TagContainerLayout.this.mTagViewState = i;
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(false);
            int[] onGetNewPosition = TagContainerLayout.this.onGetNewPosition(view);
            TagContainerLayout.this.onChangeView(view, TagContainerLayout.this.onGetCoordinateReferPos(onGetNewPosition[0], onGetNewPosition[1]), ((Integer) view.getTag()).intValue());
            TagContainerLayout.this.mViewDragHelper.settleCapturedViewAt(onGetNewPosition[0], onGetNewPosition[1]);
            TagContainerLayout.this.invalidate();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(true);
            return TagContainerLayout.this.mDragEnable;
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
        this.color1 = new int[]{Color.parseColor("#ffffff"), Color.parseColor("#cccccc"), Color.parseColor("#999999"), Color.parseColor("#FFAC48"), Color.parseColor("#FFAC48"), Color.parseColor(C8890b.f28920r)};
        this.tagViewWidth = 0;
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

    private int ceilTagBorderWidth() {
        return (int) Math.ceil(this.mTagBorderWidth);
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
        int i5 = this.mMaxLines;
        return i5 <= 0 ? i2 : i5;
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14030R.styleable.jccustomer_AndroidTagView, i, 0);
        this.mVerticalInterval = (int) obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_vertical_interval, Utils.dp2px(context, 5.0f));
        this.mHorizontalInterval = (int) obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_horizontal_interval, Utils.dp2px(context, 5.0f));
        this.mBorderWidth = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_container_border_width, Utils.dp2px(context, this.mBorderWidth));
        this.mBorderRadius = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_container_border_radius, Utils.dp2px(context, this.mBorderRadius));
        this.mTagBdDistance = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_bd_distance, Utils.dp2px(context, this.mTagBdDistance));
        this.mBorderColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_container_border_color, this.mBorderColor);
        this.mBackgroundColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_container_background_color, this.mBackgroundColor);
        this.mDragEnable = obtainStyledAttributes.getBoolean(C14030R.styleable.jccustomer_AndroidTagView_container_enable_drag, false);
        this.mSensitivity = obtainStyledAttributes.getFloat(C14030R.styleable.jccustomer_AndroidTagView_container_drag_sensitivity, this.mSensitivity);
        this.mGravity = obtainStyledAttributes.getInt(C14030R.styleable.jccustomer_AndroidTagView_jccustomer_container_gravity, this.mGravity);
        this.mMaxLines = obtainStyledAttributes.getInt(C14030R.styleable.jccustomer_AndroidTagView_container_max_lines, this.mMaxLines);
        this.mTagMaxLength = obtainStyledAttributes.getInt(C14030R.styleable.jccustomer_AndroidTagView_tag_max_length, this.mTagMaxLength);
        this.mTheme = obtainStyledAttributes.getInt(C14030R.styleable.jccustomer_AndroidTagView_jccustomer_tag_theme, this.mTheme);
        this.mTagBorderWidth = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_border_width, Utils.dp2px(context, this.mTagBorderWidth));
        this.mTagBorderRadius = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_corner_radius, Utils.dp2px(context, this.mTagBorderRadius));
        this.mTagHorizontalPadding = (int) obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_horizontal_padding, Utils.dp2px(context, this.mTagHorizontalPadding));
        this.mTagVerticalPadding = (int) obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_vertical_padding, Utils.dp2px(context, this.mTagVerticalPadding));
        this.mTagTextSize = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_text_size, Utils.sp2px(context, this.mTagTextSize));
        this.mTagBorderColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_tag_border_color, this.mTagBorderColor);
        this.mTagBackgroundColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_tag_background_color, this.mTagBackgroundColor);
        this.mTagTextColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_tag_text_color, this.mTagTextColor);
        this.mTagTextDirection = obtainStyledAttributes.getInt(C14030R.styleable.jccustomer_AndroidTagView_jccustomer_tag_text_direction, this.mTagTextDirection);
        this.isTagViewClickable = obtainStyledAttributes.getBoolean(C14030R.styleable.jccustomer_AndroidTagView_tag_clickable, false);
        this.isTagViewSelectable = obtainStyledAttributes.getBoolean(C14030R.styleable.jccustomer_AndroidTagView_tag_selectable, false);
        this.mRippleColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_tag_ripple_color, Color.parseColor("#EEEEEE"));
        this.mRippleAlpha = obtainStyledAttributes.getInteger(C14030R.styleable.jccustomer_AndroidTagView_tag_ripple_alpha, this.mRippleAlpha);
        this.mRippleDuration = obtainStyledAttributes.getInteger(C14030R.styleable.jccustomer_AndroidTagView_tag_ripple_duration, this.mRippleDuration);
        this.mEnableCross = obtainStyledAttributes.getBoolean(C14030R.styleable.jccustomer_AndroidTagView_tag_enable_cross, this.mEnableCross);
        this.mCrossAreaWidth = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_cross_width, Utils.dp2px(context, this.mCrossAreaWidth));
        this.mCrossAreaPadding = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_cross_area_padding, Utils.dp2px(context, this.mCrossAreaPadding));
        this.mCrossColor = obtainStyledAttributes.getColor(C14030R.styleable.jccustomer_AndroidTagView_tag_cross_color, this.mCrossColor);
        this.mCrossLineWidth = obtainStyledAttributes.getDimension(C14030R.styleable.jccustomer_AndroidTagView_tag_cross_line_width, Utils.dp2px(context, this.mCrossLineWidth));
        this.mTagSupportLettersRTL = obtainStyledAttributes.getBoolean(C14030R.styleable.jccustomer_AndroidTagView_tag_support_letters_rlt, this.mTagSupportLettersRTL);
        this.mTagBackgroundResource = obtainStyledAttributes.getResourceId(C14030R.styleable.jccustomer_AndroidTagView_tag_background, this.mTagBackgroundResource);
        obtainStyledAttributes.recycle();
        this.mPaint = new Paint(1);
        this.mRectF = new RectF();
        this.mChildViews = new ArrayList();
        this.mViewDragHelper = ViewDragHelper.create(this, this.mSensitivity, new DragHelperCallBack());
        setWillNotDraw(false);
        setTagMaxLength(this.mTagMaxLength);
        setTagHorizontalPadding(this.mTagHorizontalPadding);
        setTagVerticalPadding(this.mTagVerticalPadding);
        if (isInEditMode()) {
            addTag("sample tag");
        }
    }

    private void initTagView(TagView tagView, int i) {
        int[] iArr;
        List<int[]> list = this.mColorArrayList;
        if (list == null || list.size() <= 0) {
            iArr = onUpdateColorFactory();
        } else if (this.mColorArrayList.size() != this.mTags.size() || this.mColorArrayList.get(i).length < 6) {
            throw new RuntimeException("Illegal color list!");
        } else {
            iArr = this.mColorArrayList.get(i);
        }
        tagView.setTagBackgroundColor(iArr[0]);
        tagView.setTagBorderColor(iArr[1]);
        tagView.setTagTextColor(iArr[2]);
        tagView.setTagSelectedBackgroundColor(iArr[3]);
        if (iArr.length >= 6) {
            tagView.setmSelectedBorderColor(iArr[4]);
            tagView.setmSelectedTextColor(iArr[5]);
        }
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
        int i2 = this.tagViewWidth;
        if (i2 > 0) {
            tagView.setWidth3(i2);
        }
    }

    private void invalidateTags() {
        Iterator<View> it2 = this.mChildViews.iterator();
        while (it2.hasNext()) {
            ((TagView) it2.next()).setOnTagClickListener(this.mOnTagClickListener);
        }
    }

    private void onAddTag(String str, int i) {
        if (i < 0 || i > this.mChildViews.size()) {
            throw new RuntimeException("Illegal position!");
        }
        TagView tagView = this.mDefaultImageDrawableID != -1 ? new TagView(getContext(), str, this.mDefaultImageDrawableID) : new TagView(getContext(), str);
        initTagView(tagView, i);
        this.mChildViews.add(i, tagView);
        if (i < this.mChildViews.size()) {
            for (int i2 = i; i2 < this.mChildViews.size(); i2++) {
                this.mChildViews.get(i2).setTag(Integer.valueOf(i2));
            }
        } else {
            tagView.setTag(Integer.valueOf(i));
        }
        addView(tagView, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangeView(View view, int i, int i2) {
        this.mChildViews.remove(i2);
        this.mChildViews.add(i, view);
        for (View view2 : this.mChildViews) {
            view2.setTag(Integer.valueOf(this.mChildViews.indexOf(view2)));
        }
        removeViewAt(i2);
        addView(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int onGetCoordinateReferPos(int i, int i2) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public int[] onGetNewPosition(View view) {
        int left = view.getLeft();
        int top2 = view.getTop();
        int i = this.mViewPos[((Integer) view.getTag()).intValue() * 2];
        int i2 = this.mViewPos[(((Integer) view.getTag()).intValue() * 2) + 1];
        int abs = Math.abs(top2 - i2);
        int i3 = i2;
        int i4 = 0;
        while (true) {
            int[] iArr = this.mViewPos;
            if (i4 >= iArr.length / 2) {
                break;
            }
            int i5 = (i4 * 2) + 1;
            if (Math.abs(top2 - iArr[i5]) < abs) {
                int[] iArr2 = this.mViewPos;
                i3 = iArr2[i5];
                abs = Math.abs(top2 - iArr2[i5]);
            }
            i4++;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int[] iArr3 = this.mViewPos;
            if (i6 >= iArr3.length / 2) {
                return new int[]{i, i3};
            }
            int i9 = i6 * 2;
            if (iArr3[i9 + 1] == i3) {
                if (i7 == 0) {
                    i = iArr3[i9];
                } else {
                    if (Math.abs(left - iArr3[i9]) < i8) {
                        i = this.mViewPos[i9];
                    }
                    i7++;
                }
                i8 = Math.abs(left - i);
                i7++;
            }
            i6++;
        }
    }

    private void onRemoveConsecutiveTags(List<Integer> list) {
        int intValue = ((Integer) Collections.min(list)).intValue();
        for (Integer num : list) {
            int intValue2 = num.intValue();
            if (intValue2 < 0 || intValue2 >= this.mChildViews.size()) {
                throw new RuntimeException("Illegal position!");
            }
            this.mChildViews.remove(intValue);
            removeViewAt(intValue);
        }
        while (intValue < this.mChildViews.size()) {
            this.mChildViews.get(intValue).setTag(Integer.valueOf(intValue));
            intValue++;
        }
    }

    private void onRemoveTag(int i) {
        if (i < 0 || i >= this.mChildViews.size()) {
            throw new RuntimeException("Illegal position!");
        }
        this.mChildViews.remove(i);
        removeViewAt(i);
        while (i < this.mChildViews.size()) {
            this.mChildViews.get(i).setTag(Integer.valueOf(i));
            i++;
        }
    }

    private void onSetTag() {
        if (this.mTags != null) {
            removeAllTags();
            if (this.mTags.size() != 0) {
                for (int i = 0; i < this.mTags.size(); i++) {
                    onAddTag(this.mTags.get(i), this.mChildViews.size());
                }
                postInvalidate();
                return;
            }
            return;
        }
        throw new RuntimeException("NullPointer exception!");
    }

    private int[] onUpdateColorFactory() {
        ColorFactory.PURE_COLOR pure_color;
        int i = this.mTheme;
        if (i == 0) {
            return ColorFactory.onRandomBuild();
        }
        if (i == 2) {
            pure_color = ColorFactory.PURE_COLOR.TEAL;
        } else if (i != 1) {
            return new int[]{this.mTagBackgroundColor, this.mTagBorderColor, this.mTagTextColor, this.mSelectedTagBackgroundColor};
        } else {
            pure_color = ColorFactory.PURE_COLOR.CYAN;
        }
        return ColorFactory.onPureBuild(pure_color);
    }

    public void addTag(String str) {
        addTag(str, this.mChildViews.size());
    }

    public void addTag(String str, int i) {
        onAddTag(str, i);
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mViewDragHelper.continueSettling(true)) {
            requestLayout();
        }
    }

    public void deselectTagView(int i) {
        if (this.isTagViewSelectable) {
            ((TagView) this.mChildViews.get(i)).deselectView();
        }
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public int getBorderColor() {
        return this.mBorderColor;
    }

    public float getBorderRadius() {
        return this.mBorderRadius;
    }

    public float getBorderWidth() {
        return this.mBorderWidth;
    }

    public float getCrossAreaPadding() {
        return this.mCrossAreaPadding;
    }

    public float getCrossAreaWidth() {
        return this.mCrossAreaWidth;
    }

    public int getCrossColor() {
        return this.mCrossColor;
    }

    public float getCrossLineWidth() {
        return this.mCrossLineWidth;
    }

    public int getDefaultImageDrawableID() {
        return this.mDefaultImageDrawableID;
    }

    public boolean getDragEnable() {
        return this.mDragEnable;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public int getHorizontalInterval() {
        return this.mHorizontalInterval;
    }

    public boolean getIsTagViewClickable() {
        return this.isTagViewClickable;
    }

    public boolean getIsTagViewSelectable() {
        return this.isTagViewSelectable;
    }

    public int getMaxLines() {
        return this.mMaxLines;
    }

    public int getRippleAlpha() {
        return this.mRippleAlpha;
    }

    public int getRippleColor() {
        return this.mRippleColor;
    }

    public int getRippleDuration() {
        return this.mRippleDuration;
    }

    public List<Integer> getSelectedTagViewPositions() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mChildViews.size(); i++) {
            if (((TagView) this.mChildViews.get(i)).getIsViewSelected()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public List<String> getSelectedTagViewText() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mChildViews.size(); i++) {
            TagView tagView = (TagView) this.mChildViews.get(i);
            if (tagView.getIsViewSelected()) {
                arrayList.add(tagView.getText());
            }
        }
        return arrayList;
    }

    public float getSensitivity() {
        return this.mSensitivity;
    }

    public int getTagBackgroundColor() {
        return this.mTagBackgroundColor;
    }

    public int getTagBackgroundResource() {
        return this.mTagBackgroundResource;
    }

    public float getTagBdDistance() {
        return this.mTagBdDistance;
    }

    public int getTagBorderColor() {
        return this.mTagBorderColor;
    }

    public float getTagBorderRadius() {
        return this.mTagBorderRadius;
    }

    public float getTagBorderWidth() {
        return this.mTagBorderWidth;
    }

    public int getTagHorizontalPadding() {
        return this.mTagHorizontalPadding;
    }

    public int getTagMaxLength() {
        return this.mTagMaxLength;
    }

    public String getTagText(int i) {
        return ((TagView) this.mChildViews.get(i)).getText();
    }

    public int getTagTextColor() {
        return this.mTagTextColor;
    }

    public int getTagTextDirection() {
        return this.mTagTextDirection;
    }

    public float getTagTextSize() {
        return this.mTagTextSize;
    }

    public Typeface getTagTypeface() {
        return this.mTagTypeface;
    }

    public int getTagVerticalPadding() {
        return this.mTagVerticalPadding;
    }

    public TagView getTagView(int i) {
        if (i >= 0 && i < this.mChildViews.size()) {
            return (TagView) this.mChildViews.get(i);
        }
        throw new RuntimeException("Illegal position!");
    }

    public int getTagViewState() {
        return this.mTagViewState;
    }

    public int getTagViewWidth() {
        return this.tagViewWidth;
    }

    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.mChildViews) {
            if (view instanceof TagView) {
                arrayList.add(((TagView) view).getText());
            }
        }
        return arrayList;
    }

    public int getTheme() {
        return this.mTheme;
    }

    public int getVerticalInterval() {
        return this.mVerticalInterval;
    }

    public boolean isEnableCross() {
        return this.mEnableCross;
    }

    public boolean isTagSupportLettersRTL() {
        return this.mTagSupportLettersRTL;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(this.mBackgroundColor);
        RectF rectF = this.mRectF;
        float f = this.mBorderRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mBorderWidth);
        this.mPaint.setColor(this.mBorderColor);
        RectF rectF2 = this.mRectF;
        float f2 = this.mBorderRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.mPaint);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mViewDragHelper.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredWidth2 = getMeasuredWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingLeft = getPaddingLeft();
            this.mViewPos = new int[childCount * 2];
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int i7 = this.mGravity;
                    if (i7 == 5) {
                        if (measuredWidth2 - measuredWidth3 < getPaddingLeft()) {
                            measuredWidth2 = getMeasuredWidth() - getPaddingRight();
                            paddingTop += this.mChildHeight + this.mVerticalInterval;
                        }
                        int[] iArr = this.mViewPos;
                        int i8 = i6 * 2;
                        iArr[i8] = measuredWidth2 - measuredWidth3;
                        iArr[i8 + 1] = paddingTop;
                        measuredWidth2 -= measuredWidth3 + this.mHorizontalInterval;
                    } else if (i7 == 17) {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            int i9 = i6 - 1;
                            int measuredWidth4 = ((getMeasuredWidth() - this.mViewPos[i9 * 2]) - getChildAt(i9).getMeasuredWidth()) - getPaddingRight();
                            while (i5 < i6) {
                                int[] iArr2 = this.mViewPos;
                                int i10 = i5 * 2;
                                iArr2[i10] = iArr2[i10] + (measuredWidth4 / 2);
                                i5++;
                            }
                            paddingLeft = getPaddingLeft();
                            paddingTop += this.mChildHeight + this.mVerticalInterval;
                            i5 = i6;
                        }
                        int[] iArr3 = this.mViewPos;
                        int i11 = i6 * 2;
                        iArr3[i11] = paddingLeft;
                        iArr3[i11 + 1] = paddingTop;
                        paddingLeft += measuredWidth3 + this.mHorizontalInterval;
                        if (i6 == childCount - 1) {
                            int measuredWidth5 = ((getMeasuredWidth() - this.mViewPos[i11]) - childAt.getMeasuredWidth()) - getPaddingRight();
                            for (int i12 = i5; i12 < childCount; i12++) {
                                int[] iArr4 = this.mViewPos;
                                int i13 = i12 * 2;
                                iArr4[i13] = iArr4[i13] + (measuredWidth5 / 2);
                            }
                        }
                    } else {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            paddingLeft = getPaddingLeft();
                            paddingTop += this.mChildHeight + this.mVerticalInterval;
                        }
                        int[] iArr5 = this.mViewPos;
                        int i14 = i6 * 2;
                        iArr5[i14] = paddingLeft;
                        iArr5[i14 + 1] = paddingTop;
                        paddingLeft += measuredWidth3 + this.mHorizontalInterval;
                    }
                }
            }
            for (int i15 = 0; i15 < this.mViewPos.length / 2; i15++) {
                View childAt2 = getChildAt(i15);
                int[] iArr6 = this.mViewPos;
                int i16 = i15 * 2;
                int i17 = i16 + 1;
                childAt2.layout(iArr6[i16], iArr6[i17], iArr6[i16] + childAt2.getMeasuredWidth(), this.mViewPos[i17] + this.mChildHeight);
            }
            if (this.mChildViews != null && getTagViewWidth() <= 0) {
                setTagViewWidth((getWidth() / 3) - getHorizontalInterval());
                Iterator<View> it2 = this.mChildViews.iterator();
                while (it2.hasNext()) {
                    TagView tagView = (TagView) it2.next();
                    tagView.setWidth3(getTagViewWidth());
                    tagView.requestLayout();
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        int childCount = getChildCount();
        int childLines = childCount == 0 ? 0 : getChildLines(childCount);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (childCount == 0) {
            setMeasuredDimension(0, 0);
        } else if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.mVerticalInterval;
            setMeasuredDimension(size, (((this.mChildHeight + i3) * childLines) - i3) + getPaddingTop() + getPaddingBottom());
        } else {
            setMeasuredDimension(size, size2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mRectF.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mViewDragHelper.processTouchEvent(motionEvent);
        return true;
    }

    public void removeAllTags() {
        this.mChildViews.clear();
        removeAllViews();
        postInvalidate();
    }

    public void removeConsecutiveTags(List<Integer> list) {
        onRemoveConsecutiveTags(list);
        postInvalidate();
    }

    public void removeTag(int i) {
        onRemoveTag(i);
        postInvalidate();
    }

    public void selectTagView(int i) {
        if (this.isTagViewSelectable) {
            ((TagView) this.mChildViews.get(i)).selectView();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public void setBorderColor(int i) {
        this.mBorderColor = i;
    }

    public void setBorderRadius(float f) {
        this.mBorderRadius = f;
    }

    public void setBorderWidth(float f) {
        this.mBorderWidth = f;
    }

    public void setCrossAreaPadding(float f) {
        this.mCrossAreaPadding = f;
    }

    public void setCrossAreaWidth(float f) {
        this.mCrossAreaWidth = f;
    }

    public void setCrossColor(int i) {
        this.mCrossColor = i;
    }

    public void setCrossLineWidth(float f) {
        this.mCrossLineWidth = f;
    }

    public void setDefaultImageDrawableID(int i) {
        this.mDefaultImageDrawableID = i;
    }

    public void setDragEnable(boolean z) {
        this.mDragEnable = z;
    }

    public void setEnableCross(boolean z) {
        this.mEnableCross = z;
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public void setHorizontalInterval(float f) {
        this.mHorizontalInterval = (int) Utils.dp2px(getContext(), f);
        postInvalidate();
    }

    public void setIsTagViewClickable(boolean z) {
        this.isTagViewClickable = z;
    }

    public void setIsTagViewSelectable(boolean z) {
        this.isTagViewSelectable = z;
    }

    public void setMaxLines(int i) {
        this.mMaxLines = i;
        postInvalidate();
    }

    public void setOnTagClickListener(TagView.OnTagClickListener onTagClickListener) {
        this.mOnTagClickListener = onTagClickListener;
        invalidateTags();
    }

    public void setRippleAlpha(int i) {
        this.mRippleAlpha = i;
    }

    public void setRippleColor(int i) {
        this.mRippleColor = i;
    }

    public void setRippleDuration(int i) {
        this.mRippleDuration = i;
    }

    public void setSensitivity(float f) {
        this.mSensitivity = f;
    }

    public void setTagBackgroundColor(int i) {
        this.mTagBackgroundColor = i;
    }

    public void setTagBackgroundResource(@AbstractC0242p int i) {
        this.mTagBackgroundResource = i;
    }

    public void setTagBdDistance(float f) {
        this.mTagBdDistance = Utils.dp2px(getContext(), f);
    }

    public void setTagBorderColor(int i) {
        this.mTagBorderColor = i;
    }

    public void setTagBorderRadius(float f) {
        this.mTagBorderRadius = f;
    }

    public void setTagBorderWidth(float f) {
        this.mTagBorderWidth = f;
    }

    public void setTagHorizontalPadding(int i) {
        int ceilTagBorderWidth = ceilTagBorderWidth();
        if (i < ceilTagBorderWidth) {
            i = ceilTagBorderWidth;
        }
        this.mTagHorizontalPadding = i;
    }

    public void setTagMaxLength(int i) {
        if (i < 3) {
            i = 3;
        }
        this.mTagMaxLength = i;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.mTagSupportLettersRTL = z;
    }

    public void setTagTextColor(int i) {
        this.mTagTextColor = i;
    }

    public void setTagTextDirection(int i) {
        this.mTagTextDirection = i;
    }

    public void setTagTextSize(float f) {
        this.mTagTextSize = f;
    }

    public void setTagTypeface(Typeface typeface) {
        this.mTagTypeface = typeface;
    }

    public void setTagVerticalPadding(int i) {
        int ceilTagBorderWidth = ceilTagBorderWidth();
        if (i < ceilTagBorderWidth) {
            i = ceilTagBorderWidth;
        }
        this.mTagVerticalPadding = i;
    }

    public void setTagViewWidth(int i) {
        this.tagViewWidth = i;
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

    public void setTagsEvaluation(List<String> list) {
        this.mTags = list;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.color1);
        }
        this.mColorArrayList = arrayList;
        onSetTag();
    }

    public void setTheme(int i) {
        this.mTheme = i;
    }

    public void setVerticalInterval(float f) {
        this.mVerticalInterval = (int) Utils.dp2px(getContext(), f);
        postInvalidate();
    }

    public int size() {
        return this.mChildViews.size();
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
}
