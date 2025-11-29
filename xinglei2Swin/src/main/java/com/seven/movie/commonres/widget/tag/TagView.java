package com.seven.movie.commonres.widget.tag;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.TextView;
import com.common.use.util.ArrayUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$styleable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TagView extends ViewGroup implements OnClickListener {
    private static final String KEY_BG_RES_ID_STATE = "key_bg_res_id_state";
    private static final String KEY_COMPULSORY_LABELS_STATE = "key_select_compulsory_state";
    private static final int KEY_DATA = R$id.tag_key_data;
    private static final String KEY_LABELS_STATE = "key_labels_state";
    private static final String KEY_LINE_MARGIN_STATE = "key_line_margin_state";
    private static final String KEY_MAX_SELECT_STATE = "key_max_select_state";
    private static final String KEY_PADDING_STATE = "key_padding_state";
    private static final int KEY_POSITION = R$id.tag_key_position;
    private static final String KEY_SELECT_LABELS_STATE = "key_select_labels_state";
    private static final String KEY_SELECT_TYPE_STATE = "key_select_type_state";
    private static final String KEY_SUPER_STATE = "key_super_state";
    private static final String KEY_TEXT_COLOR_STATE = "key_text_color_state";
    private static final String KEY_TEXT_SIZE_STATE = "key_text_size_state";
    private static final String KEY_WORD_MARGIN_STATE = "key_word_margin_state";
    private ArrayList<Integer> mCompulsorys = new ArrayList();
    private Context mContext;
    private Drawable mLabelBg;
    private OnLabelClickListener mLabelClickListener;
    private OnLabelSelectChangeListener mLabelSelectChangeListener;
    private ArrayList<Object> mLabels = new ArrayList();
    private int mLineMargin;
    private int mMaxSelect;
    private ArrayList<Integer> mSelectLabels = new ArrayList();
    private SelectType mSelectType;
    private ColorStateList mTextColor;
    private int mTextPaddingBottom;
    private int mTextPaddingLeft;
    private int mTextPaddingRight;
    private int mTextPaddingTop;
    private float mTextSize;
    private int mWordMargin;
    private int maxLine = 2;
    private LinesCallBack onLinesCallBack;

    public interface OnLabelClickListener<T> {
        void onLabelClick(TextView textView, T t, int i);
    }

    public interface LabelTextProvider<T> {
        CharSequence getLabelText(TextView textView, int i, T t);
    }

    public interface LinesCallBack {
        void hasNextMaxLine(boolean z);
    }

    public interface OnLabelSelectChangeListener {
        void onLabelSelectChange(TextView textView, Object obj, boolean z, int i);
    }

    public enum SelectType {
        NONE(1),
        SINGLE(2),
        SINGLE_IRREVOCABLY(3),
        MULTI(4);
        
        int value;

        private SelectType(int i) {
            this.value = i;
        }

        static SelectType get(int i) {
            if (i == 1) {
                return NONE;
            }
            if (i == 2) {
                return SINGLE;
            }
            if (i == 3) {
                return SINGLE_IRREVOCABLY;
            }
            if (i != 4) {
                return NONE;
            }
            return MULTI;
        }
    }

    public void setOnLinesCallBack(LinesCallBack linesCallBack) {
        this.onLinesCallBack = linesCallBack;
    }

    public void setMaxLine(int i) {
        this.maxLine = i;
    }

    public TagView(Context context) {
        super(context);
        this.mContext = context;
    }

    public TagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        getAttrs(context, attributeSet);
    }

    public TagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        getAttrs(context, attributeSet);
    }

    private void getAttrs(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.TagView);
            this.mSelectType = SelectType.get(attributeSet.getInt(R$styleable.TagView_selectType, 1));
            this.mMaxSelect = attributeSet.getInteger(R$styleable.TagView_maxSelect, 0);
            this.mTextColor = attributeSet.getColorStateList(R$styleable.TagView_labelTextColor);
            this.mTextSize = attributeSet.getDimension(R$styleable.TagView_labelTextSize, (float) sp2px(context, 14.0f));
            this.mTextPaddingLeft = attributeSet.getDimensionPixelOffset(R$styleable.TagView_labelTextPaddingLeft, 0);
            this.mTextPaddingTop = attributeSet.getDimensionPixelOffset(R$styleable.TagView_labelTextPaddingTop, 0);
            this.mTextPaddingRight = attributeSet.getDimensionPixelOffset(R$styleable.TagView_labelTextPaddingRight, 0);
            this.mTextPaddingBottom = attributeSet.getDimensionPixelOffset(R$styleable.TagView_labelTextPaddingBottom, 0);
            this.mLineMargin = attributeSet.getDimensionPixelOffset(R$styleable.TagView_lineMargin, 0);
            this.mWordMargin = attributeSet.getDimensionPixelOffset(R$styleable.TagView_wordMargin, 0);
            context = attributeSet.getResourceId(R$styleable.TagView_labelBackground, 0);
            if (context != null) {
                this.mLabelBg = getResources().getDrawable(context);
            } else {
                this.mLabelBg = new ColorDrawable(attributeSet.getColor(R$styleable.TagView_labelBackground, 0));
            }
            attributeSet.recycle();
        }
    }

    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int size = (MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        Object obj = 1;
        int i8 = 1;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            measureChild(childAt, i, i2);
            if (obj == null) {
                i7 += this.mWordMargin;
            } else {
                obj = null;
            }
            if (size <= childAt.getMeasuredWidth() + i7) {
                i8++;
                if (i8 <= this.maxLine) {
                    i4 += this.mLineMargin;
                }
                i4 += i5;
                i6 = Math.max(i6, i7);
                i5 = 0;
                i7 = 0;
                obj = 1;
            }
            if (i8 <= this.maxLine) {
                i5 = Math.max(i5, childAt.getMeasuredHeight());
                i7 += childAt.getMeasuredWidth();
                i3++;
            } else {
                setMeasuredDimension(measureWidth(i, Math.max(i6, i7)), measureHeight(i2, i4));
                return;
            }
        }
        setMeasuredDimension(measureWidth(i, Math.max(i6, i7)), measureHeight(i2, i4 + i5));
    }

    private int measureWidth(int i, int i2) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            i2 = (i2 + getPaddingLeft()) + getPaddingRight();
            i = mode == Integer.MIN_VALUE ? Math.min(i2, i) : i2;
        }
        return Math.max(i, getSuggestedMinimumWidth());
    }

    private int measureHeight(int i, int i2) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            i2 = (i2 + getPaddingTop()) + getPaddingBottom();
            i = mode == Integer.MIN_VALUE ? Math.min(i2, i) : i2;
        }
        return Math.max(i, getSuggestedMinimumHeight());
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getPaddingLeft();
        i2 = getPaddingTop();
        i3 -= i;
        boolean childCount = getChildCount();
        int i5 = i2;
        int i6 = 0;
        int i7 = 1;
        i2 = z;
        for (z = false; z < childCount; z++) {
            View childAt = getChildAt(z);
            if (i3 < (childAt.getMeasuredWidth() + i2) + getPaddingRight()) {
                i2 = getPaddingLeft();
                i5 = (i5 + this.mLineMargin) + i6;
                i7++;
                i6 = 0;
            }
            if (i7 > this.maxLine) {
                childAt.setVisibility(true);
                z = this.onLinesCallBack;
                if (z) {
                    z.hasNextMaxLine(true);
                }
                return;
            }
            childAt.layout(i2, i5, childAt.getMeasuredWidth() + i2, childAt.getMeasuredHeight() + i5);
            i2 = (i2 + childAt.getMeasuredWidth()) + this.mWordMargin;
            i6 = Math.max(i6, childAt.getMeasuredHeight());
        }
    }

    protected Parcelable onSaveInstanceState() {
        Parcelable bundle = new Bundle();
        bundle.putParcelable(KEY_SUPER_STATE, super.onSaveInstanceState());
        Parcelable parcelable = this.mTextColor;
        if (parcelable != null) {
            bundle.putParcelable(KEY_TEXT_COLOR_STATE, parcelable);
        }
        bundle.putFloat(KEY_TEXT_SIZE_STATE, this.mTextSize);
        bundle.putIntArray(KEY_PADDING_STATE, new int[]{this.mTextPaddingLeft, this.mTextPaddingTop, this.mTextPaddingRight, this.mTextPaddingBottom});
        bundle.putInt(KEY_WORD_MARGIN_STATE, this.mWordMargin);
        bundle.putInt(KEY_LINE_MARGIN_STATE, this.mLineMargin);
        bundle.putInt(KEY_SELECT_TYPE_STATE, this.mSelectType.value);
        bundle.putInt(KEY_MAX_SELECT_STATE, this.mMaxSelect);
        if (!this.mSelectLabels.isEmpty()) {
            bundle.putIntegerArrayList(KEY_SELECT_LABELS_STATE, this.mSelectLabels);
        }
        if (!this.mCompulsorys.isEmpty()) {
            bundle.putIntegerArrayList(KEY_COMPULSORY_LABELS_STATE, this.mCompulsorys);
        }
        return bundle;
    }

    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable(KEY_SUPER_STATE));
            ColorStateList colorStateList = (ColorStateList) bundle.getParcelable(KEY_TEXT_COLOR_STATE);
            if (colorStateList != null) {
                setLabelTextColor(colorStateList);
            }
            setLabelTextSize(bundle.getFloat(KEY_TEXT_SIZE_STATE, this.mTextSize));
            int[] intArray = bundle.getIntArray(KEY_PADDING_STATE);
            int i = 0;
            if (intArray != null && intArray.length == 4) {
                setLabelTextPadding(intArray[0], intArray[1], intArray[2], intArray[3]);
            }
            setWordMargin(bundle.getInt(KEY_WORD_MARGIN_STATE, this.mWordMargin));
            setLineMargin(bundle.getInt(KEY_LINE_MARGIN_STATE, this.mLineMargin));
            setSelectType(SelectType.get(bundle.getInt(KEY_SELECT_TYPE_STATE, this.mSelectType.value)));
            setMaxSelect(bundle.getInt(KEY_MAX_SELECT_STATE, this.mMaxSelect));
            List integerArrayList = bundle.getIntegerArrayList(KEY_COMPULSORY_LABELS_STATE);
            if (!(integerArrayList == null || integerArrayList.isEmpty())) {
                setCompulsorys(integerArrayList);
            }
            parcelable = bundle.getIntegerArrayList(KEY_SELECT_LABELS_STATE);
            if (!(parcelable == null || parcelable.isEmpty())) {
                int size = parcelable.size();
                int[] iArr = new int[size];
                while (i < size) {
                    iArr[i] = ((Integer) parcelable.get(i)).intValue();
                    i++;
                }
                setSelects(iArr);
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setLabels(List<String> list) {
        if (!ArrayUtils.isEmpty(list)) {
            setLabels(list, new LabelTextProvider<String>() {
                public CharSequence getLabelText(TextView textView, int i, String str) {
                    return str.trim();
                }
            });
        }
    }

    public <T> void setLabels(List<T> list, LabelTextProvider<T> labelTextProvider) {
        innerClearAllSelect();
        removeAllViews();
        this.mLabels.clear();
        if (list != null) {
            this.mLabels.addAll(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                addLabel(list.get(i), i, labelTextProvider);
            }
            ensureLabelClickable();
        }
        if (this.mSelectType == SelectType.SINGLE_IRREVOCABLY) {
            setSelects(0);
        }
    }

    public <T> List<T> getLabels() {
        return this.mLabels;
    }

    private <T> void addLabel(T t, int i, LabelTextProvider<T> labelTextProvider) {
        View textView = new TextView(this.mContext);
        textView.setPadding(this.mTextPaddingLeft, this.mTextPaddingTop, this.mTextPaddingRight, this.mTextPaddingBottom);
        textView.setTextSize(0, this.mTextSize);
        ColorStateList colorStateList = this.mTextColor;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        textView.setTextColor(colorStateList);
        textView.setBackgroundDrawable(this.mLabelBg.getConstantState().newDrawable());
        textView.setTag(KEY_DATA, t);
        textView.setTag(KEY_POSITION, Integer.valueOf(i));
        textView.setOnClickListener(this);
        addView(textView);
        textView.setText(labelTextProvider.getLabelText(textView, i, t));
    }

    private void ensureLabelClickable() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            boolean z;
            TextView textView = (TextView) getChildAt(i);
            if (this.mLabelClickListener == null) {
                if (this.mSelectType == SelectType.NONE) {
                    z = false;
                    textView.setClickable(z);
                }
            }
            z = true;
            textView.setClickable(z);
        }
    }

    public void onClick(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (this.mSelectType != SelectType.NONE) {
                if (!textView.isSelected()) {
                    SelectType selectType = this.mSelectType;
                    if (selectType != SelectType.SINGLE) {
                        if (selectType != SelectType.SINGLE_IRREVOCABLY) {
                            if (selectType == SelectType.MULTI) {
                                int i = this.mMaxSelect;
                                if (i <= 0 || i > this.mSelectLabels.size()) {
                                    setLabelSelect(textView, true);
                                }
                            }
                        }
                    }
                    innerClearAllSelect();
                    setLabelSelect(textView, true);
                } else if (!(this.mSelectType == SelectType.SINGLE_IRREVOCABLY || this.mCompulsorys.contains((Integer) textView.getTag(KEY_POSITION)))) {
                    setLabelSelect(textView, false);
                }
            }
            OnLabelClickListener onLabelClickListener = this.mLabelClickListener;
            if (onLabelClickListener != null) {
                onLabelClickListener.onLabelClick(textView, textView.getTag(KEY_DATA), ((Integer) textView.getTag(KEY_POSITION)).intValue());
            }
        }
    }

    private void setLabelSelect(TextView textView, boolean z) {
        if (textView.isSelected() != z) {
            textView.setSelected(z);
            if (z) {
                this.mSelectLabels.add((Integer) textView.getTag(KEY_POSITION));
            } else {
                this.mSelectLabels.remove((Integer) textView.getTag(KEY_POSITION));
            }
            OnLabelSelectChangeListener onLabelSelectChangeListener = this.mLabelSelectChangeListener;
            if (onLabelSelectChangeListener != null) {
                onLabelSelectChangeListener.onLabelSelectChange(textView, textView.getTag(KEY_DATA), z, ((Integer) textView.getTag(KEY_POSITION)).intValue());
            }
        }
    }

    public void clearAllSelect() {
        SelectType selectType = this.mSelectType;
        if (selectType == SelectType.SINGLE_IRREVOCABLY) {
            return;
        }
        if (selectType != SelectType.MULTI || this.mCompulsorys.isEmpty()) {
            innerClearAllSelect();
        } else {
            clearNotCompulsorySelect();
        }
    }

    private void innerClearAllSelect() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            setLabelSelect((TextView) getChildAt(i), false);
        }
        this.mSelectLabels.clear();
    }

    private void clearNotCompulsorySelect() {
        int childCount = getChildCount();
        Collection arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            if (!this.mCompulsorys.contains(Integer.valueOf(i))) {
                setLabelSelect((TextView) getChildAt(i), false);
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.mSelectLabels.removeAll(arrayList);
    }

    public void setSelects(List<Integer> list) {
        if (list != null) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = ((Integer) list.get(i)).intValue();
            }
            setSelects(iArr);
        }
    }

    public void setSelects(int... iArr) {
        if (this.mSelectType != SelectType.NONE) {
            int i;
            TextView textView;
            TextView textView2;
            ArrayList arrayList = new ArrayList();
            int childCount = getChildCount();
            SelectType selectType = this.mSelectType;
            if (selectType != SelectType.SINGLE) {
                if (selectType != SelectType.SINGLE_IRREVOCABLY) {
                    i = this.mMaxSelect;
                    for (int i2 : iArr) {
                        if (i2 < childCount) {
                            textView = (TextView) getChildAt(i2);
                            if (!arrayList.contains(textView)) {
                                setLabelSelect(textView, true);
                                arrayList.add(textView);
                            }
                            if (i > 0 && arrayList.size() == i) {
                                break;
                            }
                        }
                    }
                    for (iArr = null; iArr < childCount; iArr++) {
                        textView2 = (TextView) getChildAt(iArr);
                        if (!arrayList.contains(textView2)) {
                            setLabelSelect(textView2, false);
                        }
                    }
                }
            }
            i = 1;
            for (int i22 : iArr) {
                if (i22 < childCount) {
                    textView = (TextView) getChildAt(i22);
                    if (arrayList.contains(textView)) {
                        setLabelSelect(textView, true);
                        arrayList.add(textView);
                    }
                    break;
                }
            }
            for (iArr = null; iArr < childCount; iArr++) {
                textView2 = (TextView) getChildAt(iArr);
                if (!arrayList.contains(textView2)) {
                    setLabelSelect(textView2, false);
                }
            }
        }
    }

    public void setCompulsorys(List<Integer> list) {
        if (this.mSelectType == SelectType.MULTI && list != null) {
            this.mCompulsorys.clear();
            this.mCompulsorys.addAll(list);
            innerClearAllSelect();
            setSelects((List) list);
        }
    }

    public void setCompulsorys(int... iArr) {
        if (this.mSelectType == SelectType.MULTI && iArr != null) {
            List arrayList = new ArrayList(iArr.length);
            for (int valueOf : iArr) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            setCompulsorys(arrayList);
        }
    }

    public List<Integer> getCompulsorys() {
        return this.mCompulsorys;
    }

    public void clearCompulsorys() {
        if (this.mSelectType == SelectType.MULTI && !this.mCompulsorys.isEmpty()) {
            this.mCompulsorys.clear();
            innerClearAllSelect();
        }
    }

    public List<Integer> getSelectLabels() {
        return this.mSelectLabels;
    }

    public <T> List<T> getSelectLabelDatas() {
        List<T> arrayList = new ArrayList();
        int size = this.mSelectLabels.size();
        for (int i = 0; i < size; i++) {
            Object tag = getChildAt(((Integer) this.mSelectLabels.get(i)).intValue()).getTag(KEY_DATA);
            if (tag != null) {
                arrayList.add(tag);
            }
        }
        return arrayList;
    }

    public void setLabelBackgroundResource(int i) {
        setLabelBackgroundDrawable(getResources().getDrawable(i));
    }

    public void setLabelBackgroundColor(int i) {
        setLabelBackgroundDrawable(new ColorDrawable(i));
    }

    public void setLabelBackgroundDrawable(Drawable drawable) {
        this.mLabelBg = drawable;
        drawable = getChildCount();
        for (int i = 0; i < drawable; i++) {
            ((TextView) getChildAt(i)).setBackgroundDrawable(this.mLabelBg.getConstantState().newDrawable());
        }
    }

    public void setLabelTextPadding(int i, int i2, int i3, int i4) {
        if (this.mTextPaddingLeft != i || this.mTextPaddingTop != i2 || this.mTextPaddingRight != i3 || this.mTextPaddingBottom != i4) {
            this.mTextPaddingLeft = i;
            this.mTextPaddingTop = i2;
            this.mTextPaddingRight = i3;
            this.mTextPaddingBottom = i4;
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                ((TextView) getChildAt(i5)).setPadding(i, i2, i3, i4);
            }
        }
    }

    public int getTextPaddingLeft() {
        return this.mTextPaddingLeft;
    }

    public int getTextPaddingTop() {
        return this.mTextPaddingTop;
    }

    public int getTextPaddingRight() {
        return this.mTextPaddingRight;
    }

    public int getTextPaddingBottom() {
        return this.mTextPaddingBottom;
    }

    public void setLabelTextSize(float f) {
        if (this.mTextSize != f) {
            this.mTextSize = f;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ((TextView) getChildAt(i)).setTextSize(0, f);
            }
        }
    }

    public float getLabelTextSize() {
        return this.mTextSize;
    }

    public void setLabelTextColor(int i) {
        setLabelTextColor(ColorStateList.valueOf(i));
    }

    public void setLabelTextColor(ColorStateList colorStateList) {
        this.mTextColor = colorStateList;
        colorStateList = getChildCount();
        for (int i = 0; i < colorStateList; i++) {
            TextView textView = (TextView) getChildAt(i);
            ColorStateList colorStateList2 = this.mTextColor;
            if (colorStateList2 == null) {
                colorStateList2 = ColorStateList.valueOf(-16777216);
            }
            textView.setTextColor(colorStateList2);
        }
    }

    public ColorStateList getLabelTextColor() {
        return this.mTextColor;
    }

    public void setLineMargin(int i) {
        if (this.mLineMargin != i) {
            this.mLineMargin = i;
            requestLayout();
        }
    }

    public int getLineMargin() {
        return this.mLineMargin;
    }

    public void setWordMargin(int i) {
        if (this.mWordMargin != i) {
            this.mWordMargin = i;
            requestLayout();
        }
    }

    public int getWordMargin() {
        return this.mWordMargin;
    }

    public void setSelectType(SelectType selectType) {
        if (this.mSelectType != selectType) {
            this.mSelectType = selectType;
            innerClearAllSelect();
            if (this.mSelectType == SelectType.SINGLE_IRREVOCABLY) {
                setSelects(0);
            }
            if (this.mSelectType != SelectType.MULTI) {
                this.mCompulsorys.clear();
            }
            ensureLabelClickable();
        }
    }

    public SelectType getSelectType() {
        return this.mSelectType;
    }

    public void setMaxSelect(int i) {
        if (this.mMaxSelect != i) {
            this.mMaxSelect = i;
            if (this.mSelectType == SelectType.MULTI) {
                innerClearAllSelect();
            }
        }
    }

    public int getMaxSelect() {
        return this.mMaxSelect;
    }

    public void setOnLabelClickListener(OnLabelClickListener onLabelClickListener) {
        this.mLabelClickListener = onLabelClickListener;
        ensureLabelClickable();
    }

    public void setOnLabelSelectChangeListener(OnLabelSelectChangeListener onLabelSelectChangeListener) {
        this.mLabelSelectChangeListener = onLabelSelectChangeListener;
    }

    public static int sp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
