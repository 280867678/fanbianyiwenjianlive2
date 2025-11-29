package com.slzhibo.library.ui.view.widget.indexablerv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.View.MeasureSpec;
import com.slzhibo.library.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

class IndexBar extends View {
    private ArrayList<EntityWrapper> mDatas;
    private Paint mFocusPaint = new Paint(1);
    private float mIndexHeight;
    private List<String> mIndexList = new ArrayList();
    private HashMap<String, Integer> mMapping = new HashMap();
    private Paint mPaint = new Paint(1);
    private int mSelectionPosition;
    private float mTextSpace;
    private int mTotalHeight;

    public IndexBar(Context context) {
        super(context);
    }

    void init(Drawable drawable, int i, int i2, float f, float f2) {
        if (VERSION.SDK_INT >= 16) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
        this.mTextSpace = f2;
        this.mPaint.setColor(i);
        this.mPaint.setTextAlign(Align.CENTER);
        this.mPaint.setTextSize(f);
        this.mFocusPaint.setTextAlign(Align.CENTER);
        this.mFocusPaint.setTextSize(f + ((float) ((int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()))));
        this.mFocusPaint.setColor(i2);
    }

    protected void onMeasure(int i, int i2) {
        MeasureSpec.getMode(i);
        i2 = MeasureSpec.getSize(i2);
        if (this.mIndexList.size() > 0) {
            this.mTotalHeight = (int) (((((float) (this.mIndexList.size() - 1)) * this.mPaint.getTextSize()) + this.mFocusPaint.getTextSize()) + (((float) (this.mIndexList.size() + 1)) * this.mTextSpace));
        }
        if (this.mTotalHeight > i2) {
            this.mTotalHeight = i2;
        }
        super.onMeasure(i, MeasureSpec.makeMeasureSpec(this.mTotalHeight, 1073741824));
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mIndexList.size() != 0) {
            this.mIndexHeight = ((float) getHeight()) / ((float) this.mIndexList.size());
            for (int i = 0; i < this.mIndexList.size(); i++) {
                String str;
                float width;
                float f;
                if (this.mSelectionPosition == i) {
                    str = (String) this.mIndexList.get(i);
                    width = (float) (getWidth() / 2);
                    f = this.mIndexHeight;
                    canvas.drawText(str, width, (0.85f * f) + (f * ((float) i)), this.mFocusPaint);
                } else {
                    str = (String) this.mIndexList.get(i);
                    width = (float) (getWidth() / 2);
                    f = this.mIndexHeight;
                    canvas.drawText(str, width, (0.85f * f) + (f * ((float) i)), this.mPaint);
                }
            }
        }
    }

    int getPositionForPointY(float f) {
        if (this.mIndexList.size() <= 0) {
            return -1;
        }
        f = (int) (f / this.mIndexHeight);
        if (f < null) {
            f = 0.0f;
        } else if (f > this.mIndexList.size() - 1) {
            f = this.mIndexList.size() - 1;
        }
        return f;
    }

    int getSelectionPosition() {
        return this.mSelectionPosition;
    }

    void setSelectionPosition(int i) {
        this.mSelectionPosition = i;
        invalidate();
    }

    int getFirstRecyclerViewPositionBySelection() {
        String str = (String) this.mIndexList.get(this.mSelectionPosition);
        return this.mMapping.containsKey(str) ? ((Integer) this.mMapping.get(str)).intValue() : -1;
    }

    List<String> getIndexList() {
        return this.mIndexList;
    }

    void setDatas(boolean z, ArrayList<EntityWrapper> arrayList) {
        Collection arrayList2;
        this.mDatas = arrayList;
        this.mIndexList.clear();
        this.mMapping.clear();
        if (z) {
            this.mIndexList = Arrays.asList(getResources().getStringArray(R.array.fq_indexable_rv_letter));
            this.mIndexList = new ArrayList(this.mIndexList);
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            EntityWrapper entityWrapper = (EntityWrapper) arrayList.get(i);
            if (entityWrapper.getItemType() == 2147483646 || entityWrapper.getIndexTitle() == null) {
                CharSequence index = entityWrapper.getIndex();
                if (!TextUtils.isEmpty(index)) {
                    if (z) {
                        String str = "#";
                        if (str.equals(index)) {
                            this.mIndexList.add(str);
                        } else if (this.mIndexList.indexOf(index) < 0) {
                            if (entityWrapper.getHeaderFooterType() == 1 && arrayList2.indexOf(index) < 0) {
                                arrayList2.add(index);
                            } else if (entityWrapper.getHeaderFooterType() == 2) {
                                this.mIndexList.add(index);
                            }
                        }
                    } else {
                        this.mIndexList.add(index);
                    }
                    if (!this.mMapping.containsKey(index)) {
                        this.mMapping.put(index, Integer.valueOf(i));
                    }
                }
            }
        }
        if (z) {
            this.mIndexList.addAll(0, arrayList2);
        }
        requestLayout();
    }

    void setSelection(int i) {
        ArrayList arrayList = this.mDatas;
        if (arrayList != null && arrayList.size() > i) {
            if (i >= 0) {
                i = this.mIndexList.indexOf(((EntityWrapper) this.mDatas.get(i)).getIndex());
                if (this.mSelectionPosition != i && i >= 0) {
                    this.mSelectionPosition = i;
                    invalidate();
                }
            }
        }
    }
}
