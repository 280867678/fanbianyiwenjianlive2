package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Layout.Alignment;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class MixtureTextView extends RelativeLayout {
    private static int[] ATTRS = new int[]{16842901, 16842904, 16843087, 16843091, 16842923};
    private static final int INDEX_ATTR_TEXT = 2;
    private static final int INDEX_ATTR_TEXT_COLOR = 1;
    private static final int INDEX_ATTR_TEXT_SIZE = 0;
    private Layout layout = null;
    private HashSet<Integer> mCorYHashes = new HashSet();
    private List<Integer> mCorYs = null;
    private List<List<Rect>> mDestRects = new ArrayList();
    private boolean mFirstInLayout = true;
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
    private int mTextColor = -16777216;
    private TextPaint mTextPaint;
    private int mTextSize = sp2px(14);
    private Map<Integer, Point> mViewBounds = new HashMap();

    public MixtureTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        readAttrs(context, attributeSet);
        if (this.mText == null) {
            this.mText = "";
        }
        if (TextUtils.isEmpty(this.mText) == null) {
            this.mNeedRenderText = true;
        }
        if (this.mNeedRenderText != null) {
            this.mTextPaint = new TextPaint();
            this.mTextPaint.setDither(true);
            this.mTextPaint.setAntiAlias(true);
            this.mTextPaint.setColor(this.mTextColor);
        }
    }

    private void readAttrs(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, ATTRS);
        this.mTextSize = context.getDimensionPixelSize(0, this.mTextSize);
        this.mTextColor = context.getColor(1, this.mTextColor);
        this.mText = context.getString(2);
        context.recycle();
    }

    protected void onMeasure(int i, int i2) {
        if (this.mNeedRenderText) {
            this.mHeightMeasureSpec = i2;
            this.mTextPaint.setTextSize((float) this.mTextSize);
            cacuLineHeight();
            if (this.mNeedReMeasure) {
                super.onMeasure(i, this.mHeightReMeasureSpec);
            } else {
                super.onMeasure(i, i2);
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    private void cacuLineHeight() {
        this.layout = new StaticLayout("爱我中华", this.mTextPaint, 0, Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.mLineHeight = this.layout.getLineBottom(0) - this.layout.getLineTop(0);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mFirstInLayout) {
            this.mOriginHeightMeasureMode = MeasureSpec.getMode(this.mHeightMeasureSpec);
            this.mFirstInLayout = false;
            this.mMinHeight = getMeasuredHeight();
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.mNeedRenderText) {
            getAllYCors();
        }
    }

    private boolean tryDraw(Canvas canvas) {
        Object obj = canvas == null ? 1 : null;
        int i = this.mLineHeight;
        List list = this.mDestRects;
        int length = this.mText.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Rect rect = (Rect) ((List) list.get(i4)).get(0);
            int width = rect.width();
            int height = rect.height();
            this.layout = generateLayout(this.mText.substring(i2), width);
            height /= i;
            if (this.layout.getLineCount() < height) {
                height = this.layout.getLineCount();
            }
            if (obj == null) {
                canvas.save();
                canvas.translate((float) rect.left, (float) rect.top);
                canvas.clipRect(0, 0, rect.width(), this.layout.getLineBottom(height - 1) - this.layout.getLineTop(0));
                this.layout.draw(canvas);
                canvas.restore();
            }
            i2 += this.layout.getLineEnd(height - 1);
            i3 += height;
            if (i2 >= length) {
                break;
            }
        }
        if (obj != null) {
            this.mMaxHeight += i3 * i;
            if (this.mMaxHeight > this.mMinHeight) {
                canvas = getHeight();
                int i5 = this.mMaxHeight;
                if (!(canvas == i5 || this.mOriginHeightMeasureMode == 1073741824)) {
                    this.mHeightReMeasureSpec = MeasureSpec.makeMeasureSpec(i5, 1073741824);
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
        Collection collection = this.mCorYHashes;
        collection.clear();
        this.mViewBounds.clear();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                childAt.getTop();
                int top = (((childAt.getTop() - getPaddingTop()) / i) * i) + getPaddingTop();
                collection.add(Integer.valueOf(top));
                int bottom = childAt.getBottom() - getPaddingTop();
                if (bottom % i != 0) {
                    bottom = ((bottom / i) + 1) * i;
                }
                bottom += getPaddingTop();
                collection.add(Integer.valueOf(bottom));
                this.mViewBounds.put(Integer.valueOf(i2), new Point(top, bottom));
            }
        }
        collection.add(Integer.valueOf(getPaddingTop()));
        if (this.mOriginHeightMeasureMode == 1073741824) {
            collection.add(Integer.valueOf(getHeight()));
        } else {
            collection.add(Integer.valueOf(Integer.MAX_VALUE));
        }
        List arrayList = new ArrayList(collection);
        Collections.sort(arrayList);
        this.mCorYs = arrayList;
    }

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
        int i2;
        int i3 = this.mLineHeight;
        List list = this.mDestRects;
        List list2 = this.mCorYs;
        list.clear();
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i5 >= list2.size() - 1) {
                break;
            }
            Object obj;
            int intValue = ((Integer) list2.get(i5)).intValue();
            int i7 = i5 + 1;
            int intValue2 = ((Integer) list2.get(i7)).intValue();
            ArrayList arrayList = new ArrayList();
            List caculateViewYBetween = caculateViewYBetween(intValue, intValue2);
            i5 = caculateViewYBetween.size();
            if (i5 == 0) {
                obj = arrayList;
                obj.add(new Rect(paddingLeft, intValue, width, intValue2));
            } else if (i5 != 1) {
                List list3;
                List list4 = caculateViewYBetween;
                obj = arrayList;
                r17 = intValue2;
                tryAddFirst((Rect) caculateViewYBetween.get(i4), arrayList, intValue, intValue2, paddingLeft);
                i5 = 0;
                while (i5 < list4.size() - 1) {
                    list3 = list4;
                    Rect rect = (Rect) list3.get(i5);
                    i5++;
                    Rect rect2 = (Rect) list3.get(i5);
                    i = rect.right;
                    i2 = rect2.left;
                    if (i < i2) {
                        intValue2 = r17;
                        obj.add(new Rect(i, intValue, i2, intValue2));
                    } else {
                        intValue2 = r17;
                    }
                    list4 = list3;
                    r17 = intValue2;
                }
                list3 = list4;
                tryAddLast((Rect) list3.get(list3.size() - 1), obj, intValue, r17, width);
            } else {
                obj = arrayList;
                Rect rect3 = (Rect) caculateViewYBetween.get(0);
                ArrayList arrayList2 = obj;
                i2 = intValue;
                r17 = intValue2;
                tryAddFirst(rect3, arrayList2, i2, intValue2, paddingLeft);
                tryAddLast(rect3, arrayList2, i2, r17, width);
            }
            list.add(obj);
            i5 = i7;
            i4 = 0;
        }
        List arrayList3 = new ArrayList(list);
        int size = list.size();
        i = 0;
        i2 = 0;
        while (i < size) {
            int i8;
            List list5;
            List list6 = (List) list.get(i);
            if (list6.size() > i6) {
                intValue2 = i2 + i;
                arrayList3.remove(list6);
                i2--;
                Rect rect4 = (Rect) list6.get(0);
                int height = rect4.height() / i3;
                r6.mMaxHeight -= ((list6.size() - i6) * height) * i3;
                width = intValue2;
                intValue2 = i2;
                i2 = 0;
                while (i2 < height) {
                    List list7;
                    int i9;
                    i4 = width;
                    width = intValue2;
                    intValue2 = 0;
                    while (intValue2 < list6.size()) {
                        width++;
                        intValue = i4 + 1;
                        Rect[] rectArr = new Rect[i6];
                        i8 = size;
                        list5 = list;
                        int i10 = i3 * i2;
                        list7 = list6;
                        i9 = height;
                        rectArr[0] = new Rect(((Rect) list6.get(intValue2)).left, rect4.top + i10, ((Rect) list6.get(intValue2)).right, (rect4.top + i10) + i3);
                        arrayList3.add(i4, Arrays.asList(rectArr));
                        intValue2++;
                        i4 = intValue;
                        list = list5;
                        size = i8;
                        height = i9;
                        list6 = list7;
                        i6 = 1;
                    }
                    list7 = list6;
                    list5 = list;
                    i9 = height;
                    i2++;
                    intValue2 = width;
                    width = i4;
                    size = size;
                    i6 = 1;
                }
                i8 = size;
                list5 = list;
                i2 = intValue2;
            } else {
                i8 = size;
                list5 = list;
            }
            i++;
            list = list5;
            size = i8;
            i6 = 1;
        }
        r6.mDestRects = arrayList3;
    }

    private void tryAddLast(Rect rect, List<Rect> list, int i, int i2, int i3) {
        rect = rect.right;
        if (rect < i3) {
            list.add(new Rect(rect, i, i3, i2));
        }
    }

    private void tryAddFirst(Rect rect, List<Rect> list, int i, int i2, int i3) {
        rect = rect.left;
        if (rect > i3) {
            list.add(new Rect(i3, i, rect, i2));
        }
    }

    private StaticLayout generateLayout(String str, int i) {
        return new StaticLayout(str, this.mTextPaint, i, Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mNeedRenderText = null;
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
        this.mTextPaint.setTextSize((float) this.mTextSize);
        requestLayout();
        invalidate();
    }

    public void setTextSize(int i) {
        setTextSize(0, i);
    }

    private List<Rect> caculateViewYBetween(int i, int i2) {
        List<Rect> arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Point point = (Point) this.mViewBounds.get(Integer.valueOf(i3));
            if (point != null) {
                int i4 = point.x;
                int i5 = point.y;
                if (i4 <= i && i5 >= i2) {
                    arrayList.add(new Rect(childAt.getLeft(), i, childAt.getRight(), i2));
                }
            }
        }
        Collections.sort(arrayList, new Comparator<Rect>() {
            public int compare(Rect rect, Rect rect2) {
                return rect.left > rect2.left ? 1 : -1;
            }
        });
        if (arrayList.size() < 2) {
            return arrayList;
        }
        List<Rect> arrayList2 = new ArrayList(arrayList);
        Rect rect = (Rect) arrayList.get(1);
        Rect rect2 = (Rect) arrayList.get(0);
        for (int i6 = 1; i6 < arrayList.size(); i6++) {
            if (!Rect.intersects(rect2, rect)) {
                if (arrayList2.size() - i6 < 2) {
                    break;
                }
                Rect rect3 = rect;
                rect = (Rect) arrayList.get(i6 + 1);
                rect2 = rect3;
            } else {
                int min = Math.min(rect2.left, rect.left);
                int max = Math.max(rect2.right, rect.right);
                arrayList2.remove(rect2);
                arrayList2.remove(rect);
                arrayList2.add(new Rect(min, i, max, i2));
                if (arrayList2.size() < 2) {
                    break;
                }
                rect2 = (Rect) arrayList.get(0);
                rect = (Rect) arrayList.get(1);
            }
        }
        return arrayList2;
    }

    public int sp2px(int i) {
        return (int) TypedValue.applyDimension(2, (float) i, getResources().getDisplayMetrics());
    }

    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, getResources().getDisplayMetrics());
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
