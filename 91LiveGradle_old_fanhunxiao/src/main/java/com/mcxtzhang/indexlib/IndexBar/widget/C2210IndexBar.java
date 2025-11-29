package com.mcxtzhang.indexlib.IndexBar.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.media.ExifInterface;
import android.support.p005v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.mcxtzhang.indexlib.IndexBar.bean.BaseIndexPinyinBean;
import com.mcxtzhang.indexlib.IndexBar.helper.IIndexBarDataHelper;
import com.mcxtzhang.indexlib.IndexBar.helper.IndexBarDataHelperImpl;
import com.mcxtzhang.indexlib.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.mcxtzhang.indexlib.IndexBar.widget.IndexBar */
public class C2210IndexBar extends View {
    public static String[] INDEX_STRING = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "#"};
    private boolean isNeedRealIndex;
    private boolean isSourceDatasAlreadySorted;
    private IIndexBarDataHelper mDataHelper;
    private int mGapHeight;
    private int mHeaderViewCount;
    private int mHeight;
    private List<String> mIndexDatas;
    private LinearLayoutManager mLayoutManager;
    private onIndexPressedListener mOnIndexPressedListener;
    private Paint mPaint;
    private int mPressedBackground;
    private TextView mPressedShowTextView;
    private List<? extends BaseIndexPinyinBean> mSourceDatas;
    private int mWidth;

    /* renamed from: com.mcxtzhang.indexlib.IndexBar.widget.IndexBar$onIndexPressedListener */
    public interface onIndexPressedListener {
        void onIndexPressed(int i, String str);

        void onMotionEventEnd();
    }

    public C2210IndexBar(Context context) {
        this(context, null);
    }

    public C2210IndexBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2210IndexBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHeaderViewCount = 0;
        init(context, attributeSet, i);
    }

    public int getHeaderViewCount() {
        return this.mHeaderViewCount;
    }

    public IIndexBarDataHelper getDataHelper() {
        return this.mDataHelper;
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        this.mPressedBackground = -16777216;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.IndexBar, i, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == R$styleable.IndexBar_indexBarTextSize) {
                applyDimension = obtainStyledAttributes.getDimensionPixelSize(index, applyDimension);
            } else if (index == R$styleable.IndexBar_indexBarPressBackground) {
                this.mPressedBackground = obtainStyledAttributes.getColor(index, this.mPressedBackground);
            }
        }
        obtainStyledAttributes.recycle();
        initIndexDatas();
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setTextSize((float) applyDimension);
        this.mPaint.setColor(-16777216);
        setmOnIndexPressedListener(new onIndexPressedListener() {
            /* class com.mcxtzhang.indexlib.IndexBar.widget.C2210IndexBar.C22111 */

            @Override // com.mcxtzhang.indexlib.IndexBar.widget.C2210IndexBar.onIndexPressedListener
            public void onIndexPressed(int i, String str) {
                int posByTag;
                if (C2210IndexBar.this.mPressedShowTextView != null) {
                    C2210IndexBar.this.mPressedShowTextView.setVisibility(0);
                    C2210IndexBar.this.mPressedShowTextView.setText(str);
                }
                if (C2210IndexBar.this.mLayoutManager != null && (posByTag = C2210IndexBar.this.getPosByTag(str)) != -1) {
                    C2210IndexBar.this.mLayoutManager.scrollToPositionWithOffset(posByTag, 0);
                }
            }

            @Override // com.mcxtzhang.indexlib.IndexBar.widget.C2210IndexBar.onIndexPressedListener
            public void onMotionEventEnd() {
                if (C2210IndexBar.this.mPressedShowTextView != null) {
                    C2210IndexBar.this.mPressedShowTextView.setVisibility(8);
                }
            }
        });
        this.mDataHelper = new IndexBarDataHelperImpl();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Rect rect = new Rect();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < this.mIndexDatas.size(); i5++) {
            String str = this.mIndexDatas.get(i5);
            this.mPaint.getTextBounds(str, 0, str.length(), rect);
            i4 = Math.max(rect.width(), i4);
            i3 = Math.max(rect.height(), i3);
        }
        int size3 = this.mIndexDatas.size() * i3;
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(i4, size);
        } else if (mode != 1073741824) {
            size = i4;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size3, size2);
        } else if (mode2 != 1073741824) {
            size2 = size3;
        }
        setMeasuredDimension(size, size2);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        int paddingTop = getPaddingTop();
        for (int i = 0; i < this.mIndexDatas.size(); i++) {
            String str = this.mIndexDatas.get(i);
            Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
            canvas.drawText(str, ((float) (this.mWidth / 2)) - (this.mPaint.measureText(str) / 2.0f), (float) ((this.mGapHeight * i) + paddingTop + ((int) (((((float) this.mGapHeight) - fontMetrics.bottom) - fontMetrics.top) / 2.0f))), this.mPaint);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(this.mPressedBackground);
        } else if (action != 2) {
            setBackgroundResource(17170445);
            onIndexPressedListener onindexpressedlistener = this.mOnIndexPressedListener;
            if (onindexpressedlistener != null) {
                onindexpressedlistener.onMotionEventEnd();
            }
            return true;
        }
        int y = (int) ((motionEvent.getY() - ((float) getPaddingTop())) / ((float) this.mGapHeight));
        if (y < 0) {
            y = 0;
        } else if (y >= this.mIndexDatas.size()) {
            y = this.mIndexDatas.size() - 1;
        }
        if (this.mOnIndexPressedListener != null && y > -1 && y < this.mIndexDatas.size()) {
            this.mOnIndexPressedListener.onIndexPressed(y, this.mIndexDatas.get(y));
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
        List<String> list = this.mIndexDatas;
        if (list != null && !list.isEmpty()) {
            computeGapHeight();
        }
    }

    public onIndexPressedListener getmOnIndexPressedListener() {
        return this.mOnIndexPressedListener;
    }

    public void setmOnIndexPressedListener(onIndexPressedListener onindexpressedlistener) {
        this.mOnIndexPressedListener = onindexpressedlistener;
    }

    public C2210IndexBar setmPressedShowTextView(TextView textView) {
        this.mPressedShowTextView = textView;
        return this;
    }

    public C2210IndexBar setmLayoutManager(LinearLayoutManager linearLayoutManager) {
        this.mLayoutManager = linearLayoutManager;
        return this;
    }

    public C2210IndexBar setNeedRealIndex(boolean z) {
        this.isNeedRealIndex = z;
        initIndexDatas();
        return this;
    }

    private void initIndexDatas() {
        if (this.isNeedRealIndex) {
            this.mIndexDatas = new ArrayList();
        } else {
            this.mIndexDatas = Arrays.asList(INDEX_STRING);
        }
    }

    public C2210IndexBar setmSourceDatas(List<? extends BaseIndexPinyinBean> list) {
        this.mSourceDatas = list;
        initSourceDatas();
        return this;
    }

    private void initSourceDatas() {
        List<? extends BaseIndexPinyinBean> list = this.mSourceDatas;
        if (list != null && !list.isEmpty()) {
            if (!this.isSourceDatasAlreadySorted) {
                this.mDataHelper.sortSourceDatas(this.mSourceDatas);
            } else {
                this.mDataHelper.convert(this.mSourceDatas);
                this.mDataHelper.fillInexTag(this.mSourceDatas);
            }
            if (this.isNeedRealIndex) {
                this.mDataHelper.getSortedIndexDatas(this.mSourceDatas, this.mIndexDatas);
                computeGapHeight();
            }
        }
    }

    private void computeGapHeight() {
        this.mGapHeight = ((this.mHeight - getPaddingTop()) - getPaddingBottom()) / this.mIndexDatas.size();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getPosByTag(String str) {
        List<? extends BaseIndexPinyinBean> list = this.mSourceDatas;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return -1;
        }
        for (int i = 0; i < this.mSourceDatas.size(); i++) {
            if (str.equals(((BaseIndexPinyinBean) this.mSourceDatas.get(i)).getBaseIndexTag())) {
                return i + getHeaderViewCount();
            }
        }
        return -1;
    }
}
