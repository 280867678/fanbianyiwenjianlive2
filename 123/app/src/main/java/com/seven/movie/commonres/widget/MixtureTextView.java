package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class MixtureTextView extends RelativeLayout {
    private static int[] ATTRS = {16842901, 16842904, 16843087, 16843091, 16842923};
    private static final int INDEX_ATTR_TEXT = 2;
    private static final int INDEX_ATTR_TEXT_COLOR = 1;
    private static final int INDEX_ATTR_TEXT_SIZE = 0;
    private int mHeightMeasureSpec;
    private int mHeightReMeasureSpec;
    private int mLineHeight;
    private int mLineSpace;
    private int mMaxHeight;
    private int mMinHeight;
    private boolean mNeedReMeasure;
    private boolean mNeedRenderText;
    private int mOriginHeightMeasureMode;
    private String mText;
    private TextPaint mTextPaint;
    private Layout layout = null;
    private int mTextColor = -16777216;
    private int mTextSize = sp2px(14);
    private List<List<Rect>> mDestRects = new ArrayList();
    private List<Integer> mCorYs = null;
    private HashSet<Integer> mCorYHashes = new HashSet<>();
    private Map<Integer, Point> mViewBounds = new HashMap();
    private boolean mFirstInLayout = true;

    public MixtureTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        readAttrs(context, attributeSet);
        if (this.mText == null) {
            this.mText = "";
        }
        if (!TextUtils.isEmpty(this.mText)) {
            this.mNeedRenderText = true;
        }
        if (this.mNeedRenderText) {
            this.mTextPaint = new TextPaint();
            this.mTextPaint.setDither(true);
            this.mTextPaint.setAntiAlias(true);
            this.mTextPaint.setColor(this.mTextColor);
        }
    }

    private void readAttrs(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
        this.mTextSize = obtainStyledAttributes.getDimensionPixelSize(0, this.mTextSize);
        this.mTextColor = obtainStyledAttributes.getColor(1, this.mTextColor);
        this.mText = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!this.mNeedRenderText) {
            super.onMeasure(i, i2);
            return;
        }
        this.mHeightMeasureSpec = i2;
        this.mTextPaint.setTextSize(this.mTextSize);
        cacuLineHeight();
        if (this.mNeedReMeasure) {
            super.onMeasure(i, this.mHeightReMeasureSpec);
        } else {
            super.onMeasure(i, i2);
        }
    }

    private void cacuLineHeight() {
        this.layout = new StaticLayout("爱我中华", this.mTextPaint, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.mLineHeight = this.layout.getLineBottom(0) - this.layout.getLineTop(0);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mFirstInLayout) {
            this.mOriginHeightMeasureMode = View.MeasureSpec.getMode(this.mHeightMeasureSpec);
            this.mFirstInLayout = false;
            this.mMinHeight = getMeasuredHeight();
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.mNeedRenderText) {
            getAllYCors();
        }
    }

    private boolean tryDraw(Canvas canvas) {
        boolean z = canvas == null;
        int i = this.mLineHeight;
        List<List<Rect>> list = this.mDestRects;
        int length = this.mText.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Rect rect = list.get(i4).get(0);
            int width = rect.width();
            int height = rect.height();
            this.layout = generateLayout(this.mText.substring(i2), width);
            int i5 = height / i;
            if (this.layout.getLineCount() < i5) {
                i5 = this.layout.getLineCount();
            }
            if (!z) {
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.clipRect(0, 0, rect.width(), this.layout.getLineBottom(i5 - 1) - this.layout.getLineTop(0));
                this.layout.draw(canvas);
                canvas.restore();
            }
            i2 += this.layout.getLineEnd(i5 - 1);
            i3 += i5;
            if (i2 >= length) {
                break;
            }
        }
        if (z) {
            this.mMaxHeight += i3 * i;
            if (this.mMaxHeight > this.mMinHeight) {
                int height2 = getHeight();
                int i6 = this.mMaxHeight;
                if (!(height2 == i6 || this.mOriginHeightMeasureMode == 1073741824)) {
                    this.mHeightReMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                    this.mNeedReMeasure = true;
                    requestLayout();
                    return true;
                }
            }
        }
        return false;
    }

    private void getAllYCors() {
        int i = this.mLineHeight;
        HashSet<Integer> hashSet = this.mCorYHashes;
        hashSet.clear();
        this.mViewBounds.clear();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                childAt.getTop();
                int top2 = (((childAt.getTop() - getPaddingTop()) / i) * i) + getPaddingTop();
                hashSet.add(Integer.valueOf(top2));
                int bottom = childAt.getBottom() - getPaddingTop();
                if (bottom % i != 0) {
                    bottom = ((bottom / i) + 1) * i;
                }
                int paddingTop = bottom + getPaddingTop();
                hashSet.add(Integer.valueOf(paddingTop));
                this.mViewBounds.put(Integer.valueOf(i2), new Point(top2, paddingTop));
            }
        }
        hashSet.add(Integer.valueOf(getPaddingTop()));
        if (this.mOriginHeightMeasureMode == 1073741824) {
            hashSet.add(Integer.valueOf(getHeight()));
        } else {
            hashSet.add(Integer.MAX_VALUE);
        }
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        this.mCorYs = arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.mMaxHeight = getPaddingBottom() + getPaddingTop();
        initAllNeedRenderRect();
        if (!tryDraw(null)) {
            tryDraw(canvas);
            super.dispatchDraw(canvas);
        }
    }

    private void initAllNeedRenderRect() {
        int i;
        ArrayList arrayList;
        int i2 = this.mLineHeight;
        List<List<Rect>> list = this.mDestRects;
        List<Integer> list2 = this.mCorYs;
        list.clear();
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= list2.size() - 1) {
                break;
            }
            int intValue = list2.get(i4).intValue();
            int i5 = i4 + 1;
            int intValue2 = list2.get(i5).intValue();
            ArrayList arrayList2 = new ArrayList();
            List<Rect> caculateViewYBetween = caculateViewYBetween(intValue, intValue2);
            int size = caculateViewYBetween.size();
            if (size == 0) {
                arrayList = arrayList2;
                arrayList.add(new Rect(paddingLeft, intValue, width, intValue2));
            } else if (size != 1) {
                List<Rect> list3 = caculateViewYBetween;
                arrayList = arrayList2;
                int i6 = intValue2;
                tryAddFirst(caculateViewYBetween.get(i3), arrayList2, intValue, intValue2, paddingLeft);
                int i7 = 0;
                while (i7 < list3.size() - 1) {
                    i7++;
                    int i8 = list3.get(i7).right;
                    int i9 = list3.get(i7).left;
                    if (i8 < i9) {
                        i6 = i6;
                        arrayList.add(new Rect(i8, intValue, i9, i6));
                    } else {
                        i6 = i6;
                    }
                    list3 = list3;
                }
                tryAddLast(list3.get(list3.size() - 1), arrayList, intValue, i6, width);
            } else {
                arrayList = arrayList2;
                Rect rect = caculateViewYBetween.get(0);
                tryAddFirst(rect, arrayList, intValue, intValue2, paddingLeft);
                tryAddLast(rect, arrayList, intValue, intValue2, width);
            }
            list.add(arrayList);
            i4 = i5;
            i3 = 0;
        }
        ArrayList arrayList3 = new ArrayList(list);
        int size2 = list.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            List<Rect> list4 = list.get(i10);
            if (list4.size() > i) {
                int i12 = i11 + i10;
                arrayList3.remove(list4);
                int i13 = i11 - 1;
                Rect rect2 = list4.get(0);
                int height = rect2.height() / i2;
                this.mMaxHeight -= ((list4.size() - i) * height) * i2;
                int i14 = 0;
                while (i14 < height) {
                    int i15 = i13;
                    int i16 = 0;
                    while (i16 < list4.size()) {
                        i15++;
                        i12++;
                        Rect[] rectArr = new Rect[i];
                        int i17 = i2 * i14;
                        rectArr[0] = new Rect(list4.get(i16).left, rect2.top + i17, list4.get(i16).right, rect2.top + i17 + i2);
                        arrayList3.add(i12, Arrays.asList(rectArr));
                        i16++;
                        list = list;
                        size2 = size2;
                        height = height;
                        list4 = list4;
                        i = 1;
                    }
                    i14++;
                    i13 = i15;
                    i12 = i12;
                    size2 = size2;
                    i = 1;
                }
                size2 = size2;
                list = list;
                i11 = i13;
            } else {
                size2 = size2;
                list = list;
            }
            i10++;
            i = 1;
        }
        this.mDestRects = arrayList3;
    }

    private void tryAddLast(Rect rect, List<Rect> list, int i, int i2, int i3) {
        int i4 = rect.right;
        if (i4 < i3) {
            list.add(new Rect(i4, i, i3, i2));
        }
    }

    private void tryAddFirst(Rect rect, List<Rect> list, int i, int i2, int i3) {
        int i4 = rect.left;
        if (i4 > i3) {
            list.add(new Rect(i3, i, i4, i2));
        }
    }

    private StaticLayout generateLayout(String str, int i) {
        return new StaticLayout(str, this.mTextPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mNeedRenderText = false;
            requestLayout();
            return;
        }
        this.mNeedRenderText = true;
        this.mText = str;
        requestLayout();
        invalidate();
    }

    public void setTextColor(int i) {
        this.mTextPaint.setColor(i);
        this.mTextColor = i;
        invalidate();
    }

    public void setTextSize(int i, int i2) {
        if (i == 0) {
            this.mTextSize = i2;
        } else if (i == 1) {
            this.mTextSize = dp2px(i2);
        } else if (i == 2) {
            this.mTextSize = sp2px(i2);
        }
        this.mTextPaint.setTextSize(this.mTextSize);
        requestLayout();
        invalidate();
    }

    public void setTextSize(int i) {
        setTextSize(0, i);
    }

    private List<Rect> caculateViewYBetween(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Point point = this.mViewBounds.get(Integer.valueOf(i3));
            if (point != null) {
                int i4 = point.x;
                int i5 = point.y;
                if (i4 <= i && i5 >= i2) {
                    arrayList.add(new Rect(childAt.getLeft(), i, childAt.getRight(), i2));
                }
            }
        }
        Collections.sort(arrayList, new Comparator<Rect>() { // from class: com.seven.movie.commonres.widget.MixtureTextView.1
            public int compare(Rect rect, Rect rect2) {
                return rect.left > rect2.left ? 1 : -1;
            }
        });
        if (arrayList.size() < 2) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        Rect rect = (Rect) arrayList.get(0);
        Rect rect2 = (Rect) arrayList.get(1);
        for (int i6 = 1; i6 < arrayList.size(); i6++) {
            if (!Rect.intersects(rect, rect2)) {
                if (arrayList2.size() - i6 < 2) {
                    break;
                }
                rect2 = (Rect) arrayList.get(i6 + 1);
                rect = rect2;
            } else {
                int min = Math.min(rect.left, rect2.left);
                int max = Math.max(rect.right, rect2.right);
                arrayList2.remove(rect);
                arrayList2.remove(rect2);
                arrayList2.add(new Rect(min, i, max, i2));
                if (arrayList2.size() < 2) {
                    break;
                }
                rect = (Rect) arrayList.get(0);
                rect2 = (Rect) arrayList.get(1);
            }
        }
        return arrayList2;
    }

    public int sp2px(int i) {
        return (int) TypedValue.applyDimension(2, i, getResources().getDisplayMetrics());
    }

    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public String getText() {
        return this.mText;
    }
}
