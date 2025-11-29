package com.donkingliang.labels;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class LabelsView extends ViewGroup implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: a */
    public static final int f12615a = C2902R.C2904id.tag_key_data;

    /* renamed from: b */
    public static final int f12616b = C2902R.C2904id.tag_key_position;

    /* renamed from: A */
    public OnLabelClickListener f12617A;

    /* renamed from: B */
    public OnLabelLongClickListener f12618B;

    /* renamed from: C */
    public OnLabelSelectChangeListener f12619C;

    /* renamed from: D */
    public OnSelectChangeIntercept f12620D;

    /* renamed from: c */
    public Context f12621c;

    /* renamed from: d */
    public ColorStateList f12622d;

    /* renamed from: e */
    public float f12623e;

    /* renamed from: f */
    public Drawable f12624f;

    /* renamed from: j */
    public int f12628j;

    /* renamed from: k */
    public int f12629k;

    /* renamed from: l */
    public int f12630l;

    /* renamed from: m */
    public int f12631m;

    /* renamed from: n */
    public int f12632n;

    /* renamed from: o */
    public int f12633o;

    /* renamed from: p */
    public SelectType f12634p;

    /* renamed from: q */
    public int f12635q;

    /* renamed from: r */
    public int f12636r;

    /* renamed from: s */
    public int f12637s;

    /* renamed from: v */
    public boolean f12640v;

    /* renamed from: z */
    public int f12644z;

    /* renamed from: g */
    public int f12625g = -2;

    /* renamed from: h */
    public int f12626h = -2;

    /* renamed from: i */
    public int f12627i = 17;

    /* renamed from: t */
    public boolean f12638t = false;

    /* renamed from: u */
    public boolean f12639u = false;

    /* renamed from: w */
    public ArrayList<Object> f12641w = new ArrayList<>();

    /* renamed from: x */
    public ArrayList<Integer> f12642x = new ArrayList<>();

    /* renamed from: y */
    public ArrayList<Integer> f12643y = new ArrayList<>();

    /* loaded from: classes.dex */
    public interface LabelTextProvider<T> {
        /* renamed from: a */
        CharSequence mo31642a(TextView textView, int i, T t);
    }

    /* loaded from: classes.dex */
    public interface OnLabelClickListener {
        /* renamed from: a */
        void mo31641a(TextView textView, Object obj, int i);
    }

    /* loaded from: classes.dex */
    public interface OnLabelLongClickListener {
        /* renamed from: a */
        boolean m31640a(TextView textView, Object obj, int i);
    }

    /* loaded from: classes.dex */
    public interface OnLabelSelectChangeListener {
        /* renamed from: a */
        void m31639a(TextView textView, Object obj, boolean z, int i);
    }

    /* loaded from: classes.dex */
    public interface OnSelectChangeIntercept {
        /* renamed from: a */
        boolean m31638a(TextView textView, Object obj, boolean z, boolean z2, int i);
    }

    /* loaded from: classes.dex */
    public enum SelectType {
        NONE(1),
        SINGLE(2),
        SINGLE_IRREVOCABLY(3),
        MULTI(4);
        

        /* renamed from: f */
        public int f12650f;

        SelectType(int i) {
            this.f12650f = i;
        }

        /* renamed from: a */
        public static SelectType m31637a(int i) {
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

    public LabelsView(Context context) {
        super(context);
        this.f12621c = context;
        m31645c();
    }

    /* renamed from: a */
    public final void m31653a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2902R.styleable.LabelsView);
            this.f12634p = SelectType.m31637a(obtainStyledAttributes.getInt(C2902R.styleable.LabelsView_selectType, 1));
            this.f12635q = obtainStyledAttributes.getInteger(C2902R.styleable.LabelsView_maxSelect, 0);
            this.f12636r = obtainStyledAttributes.getInteger(C2902R.styleable.LabelsView_minSelect, 0);
            this.f12637s = obtainStyledAttributes.getInteger(C2902R.styleable.LabelsView_maxLines, 0);
            this.f12640v = obtainStyledAttributes.getBoolean(C2902R.styleable.LabelsView_isIndicator, false);
            this.f12627i = obtainStyledAttributes.getInt(C2902R.styleable.LabelsView_labelGravity, this.f12627i);
            this.f12625g = obtainStyledAttributes.getLayoutDimension(C2902R.styleable.LabelsView_labelTextWidth, this.f12625g);
            this.f12626h = obtainStyledAttributes.getLayoutDimension(C2902R.styleable.LabelsView_labelTextHeight, this.f12626h);
            if (obtainStyledAttributes.hasValue(C2902R.styleable.LabelsView_labelTextColor)) {
                this.f12622d = obtainStyledAttributes.getColorStateList(C2902R.styleable.LabelsView_labelTextColor);
            } else {
                this.f12622d = ColorStateList.valueOf(WebView.NIGHT_MODE_COLOR);
            }
            this.f12623e = obtainStyledAttributes.getDimension(C2902R.styleable.LabelsView_labelTextSize, m31647b(14.0f));
            if (obtainStyledAttributes.hasValue(C2902R.styleable.LabelsView_labelTextPadding)) {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_labelTextPadding, 0);
                this.f12631m = dimensionPixelOffset;
                this.f12630l = dimensionPixelOffset;
                this.f12629k = dimensionPixelOffset;
                this.f12628j = dimensionPixelOffset;
            } else {
                this.f12628j = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_labelTextPaddingLeft, m31656a(10.0f));
                this.f12629k = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_labelTextPaddingTop, m31656a(5.0f));
                this.f12630l = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_labelTextPaddingRight, m31656a(10.0f));
                this.f12631m = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_labelTextPaddingBottom, m31656a(5.0f));
            }
            this.f12633o = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_lineMargin, m31656a(5.0f));
            this.f12632n = obtainStyledAttributes.getDimensionPixelOffset(C2902R.styleable.LabelsView_wordMargin, m31656a(5.0f));
            if (obtainStyledAttributes.hasValue(C2902R.styleable.LabelsView_labelBackground)) {
                int resourceId = obtainStyledAttributes.getResourceId(C2902R.styleable.LabelsView_labelBackground, 0);
                if (resourceId != 0) {
                    this.f12624f = getResources().getDrawable(resourceId);
                } else {
                    this.f12624f = new ColorDrawable(obtainStyledAttributes.getColor(C2902R.styleable.LabelsView_labelBackground, 0));
                }
            } else {
                this.f12624f = getResources().getDrawable(C2902R.C2903drawable.default_label_bg);
            }
            this.f12638t = obtainStyledAttributes.getBoolean(C2902R.styleable.LabelsView_singleLine, false);
            this.f12639u = obtainStyledAttributes.getBoolean(C2902R.styleable.LabelsView_isTextBold, false);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public final void m31646b(int i, int i2) {
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            measureChild(childAt, i, i2);
            i4 += childAt.getMeasuredWidth();
            if (i6 != childCount - 1) {
                i4 += this.f12632n;
            }
            i5 = Math.max(i5, childAt.getMeasuredHeight());
        }
        setMeasuredDimension(m31644c(i, i4 + getPaddingLeft() + getPaddingRight()), m31644c(i2, i5 + getPaddingTop() + getPaddingBottom()));
        if (childCount > 0) {
            i3 = 1;
        }
        this.f12644z = i3;
    }

    /* renamed from: c */
    public final void m31645c() {
        if (isInEditMode()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Label 1");
            arrayList.add("Label 2");
            arrayList.add("Label 3");
            arrayList.add("Label 4");
            arrayList.add("Label 5");
            arrayList.add("Label 6");
            arrayList.add("Label 7");
            setLabels(arrayList);
        }
    }

    public List<Integer> getCompulsorys() {
        return this.f12643y;
    }

    public int getLabelGravity() {
        return this.f12627i;
    }

    public ColorStateList getLabelTextColor() {
        return this.f12622d;
    }

    public float getLabelTextSize() {
        return this.f12623e;
    }

    public <T> List<T> getLabels() {
        return this.f12641w;
    }

    public int getLineMargin() {
        return this.f12633o;
    }

    public int getLines() {
        return this.f12644z;
    }

    public int getMaxLines() {
        return this.f12637s;
    }

    public int getMaxSelect() {
        return this.f12635q;
    }

    public int getMinSelect() {
        return this.f12636r;
    }

    public <T> List<T> getSelectLabelDatas() {
        ArrayList arrayList = new ArrayList();
        int size = this.f12642x.size();
        for (int i = 0; i < size; i++) {
            Object tag = getChildAt(this.f12642x.get(i).intValue()).getTag(f12615a);
            if (tag != null) {
                arrayList.add(tag);
            }
        }
        return arrayList;
    }

    public List<Integer> getSelectLabels() {
        return this.f12642x;
    }

    public SelectType getSelectType() {
        return this.f12634p;
    }

    public int getTextPaddingBottom() {
        return this.f12631m;
    }

    public int getTextPaddingLeft() {
        return this.f12628j;
    }

    public int getTextPaddingRight() {
        return this.f12630l;
    }

    public int getTextPaddingTop() {
        return this.f12629k;
    }

    public int getWordMargin() {
        return this.f12632n;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f12640v && this.f12634p != SelectType.NONE) {
                boolean z = true;
                if (textView.isSelected()) {
                    if (!((this.f12634p == SelectType.MULTI && this.f12643y.contains((Integer) textView.getTag(f12616b))) || (this.f12634p == SelectType.MULTI && this.f12642x.size() <= this.f12636r)) && this.f12634p != SelectType.SINGLE_IRREVOCABLY) {
                        z = false;
                    }
                    if (!z && !m31652a(textView)) {
                        m31651a(textView, false);
                    }
                } else {
                    SelectType selectType = this.f12634p;
                    if (selectType == SelectType.SINGLE || selectType == SelectType.SINGLE_IRREVOCABLY) {
                        if (!m31652a(textView)) {
                            m31648b();
                            m31651a(textView, true);
                        }
                    } else if (selectType == SelectType.MULTI && (((i = this.f12635q) <= 0 || i > this.f12642x.size()) && !m31652a(textView))) {
                        m31651a(textView, true);
                    }
                }
            }
            OnLabelClickListener onLabelClickListener = this.f12617A;
            if (onLabelClickListener != null) {
                onLabelClickListener.mo31641a(textView, textView.getTag(f12615a), ((Integer) textView.getTag(f12616b)).intValue());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i5 = i3 - i;
        int childCount = getChildCount();
        int i6 = 1;
        int i7 = paddingTop;
        int i8 = 0;
        int i9 = paddingLeft;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (!this.f12638t && i5 < childAt.getMeasuredWidth() + i9 + getPaddingRight()) {
                i6++;
                int i11 = this.f12637s;
                if (i11 <= 0 || i6 <= i11) {
                    i9 = getPaddingLeft();
                    i7 = i7 + this.f12633o + i8;
                    i8 = 0;
                } else {
                    return;
                }
            }
            childAt.layout(i9, i7, childAt.getMeasuredWidth() + i9, childAt.getMeasuredHeight() + i7);
            i9 = i9 + childAt.getMeasuredWidth() + this.f12632n;
            i8 = Math.max(i8, childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!(view instanceof TextView)) {
            return false;
        }
        TextView textView = (TextView) view;
        OnLabelLongClickListener onLabelLongClickListener = this.f12618B;
        if (onLabelLongClickListener != null) {
            return onLabelLongClickListener.m31640a(textView, textView.getTag(f12615a), ((Integer) textView.getTag(f12616b)).intValue());
        }
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f12638t) {
            m31646b(i, i2);
        } else {
            m31655a(i, i2);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("key_super_state"));
            ColorStateList colorStateList = (ColorStateList) bundle.getParcelable("key_text_color_state");
            if (colorStateList != null) {
                setLabelTextColor(colorStateList);
            }
            setLabelTextSize(bundle.getFloat("key_text_size_state", this.f12623e));
            this.f12625g = bundle.getInt("key_label_width_state", this.f12625g);
            this.f12626h = bundle.getInt("key_label_height_state", this.f12626h);
            setLabelGravity(bundle.getInt("key_label_gravity_state", this.f12627i));
            int[] intArray = bundle.getIntArray("key_padding_state");
            if (intArray != null && intArray.length == 4) {
                m31654a(intArray[0], intArray[1], intArray[2], intArray[3]);
            }
            setWordMargin(bundle.getInt("key_word_margin_state", this.f12632n));
            setLineMargin(bundle.getInt("key_line_margin_state", this.f12633o));
            setSelectType(SelectType.m31637a(bundle.getInt("key_select_type_state", this.f12634p.f12650f)));
            setMaxSelect(bundle.getInt("key_max_select_state", this.f12635q));
            setMinSelect(bundle.getInt("key_min_select_state", this.f12636r));
            setMaxLines(bundle.getInt("key_max_lines_state", this.f12637s));
            setIndicator(bundle.getBoolean("key_indicator_state", this.f12640v));
            setSingleLine(bundle.getBoolean("key_single_line_state", this.f12638t));
            setTextBold(bundle.getBoolean("key_text_style_state", this.f12639u));
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("key_select_compulsory_state");
            if (integerArrayList != null && !integerArrayList.isEmpty()) {
                setCompulsorys(integerArrayList);
            }
            ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("key_select_labels_state");
            if (!(integerArrayList2 == null || integerArrayList2.isEmpty())) {
                int size = integerArrayList2.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = integerArrayList2.get(i).intValue();
                }
                setSelects(iArr);
                return;
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_super_state", super.onSaveInstanceState());
        ColorStateList colorStateList = this.f12622d;
        if (colorStateList != null) {
            bundle.putParcelable("key_text_color_state", colorStateList);
        }
        bundle.putFloat("key_text_size_state", this.f12623e);
        bundle.putInt("key_label_width_state", this.f12625g);
        bundle.putInt("key_label_height_state", this.f12626h);
        bundle.putInt("key_label_gravity_state", this.f12627i);
        bundle.putIntArray("key_padding_state", new int[]{this.f12628j, this.f12629k, this.f12630l, this.f12631m});
        bundle.putInt("key_word_margin_state", this.f12632n);
        bundle.putInt("key_line_margin_state", this.f12633o);
        bundle.putInt("key_select_type_state", this.f12634p.f12650f);
        bundle.putInt("key_max_select_state", this.f12635q);
        bundle.putInt("key_min_select_state", this.f12636r);
        bundle.putInt("key_max_lines_state", this.f12637s);
        bundle.putBoolean("key_indicator_state", this.f12640v);
        if (!this.f12642x.isEmpty()) {
            bundle.putIntegerArrayList("key_select_labels_state", this.f12642x);
        }
        if (!this.f12643y.isEmpty()) {
            bundle.putIntegerArrayList("key_select_compulsory_state", this.f12643y);
        }
        bundle.putBoolean("key_single_line_state", this.f12638t);
        bundle.putBoolean("key_text_style_state", this.f12639u);
        return bundle;
    }

    public void setCompulsorys(List<Integer> list) {
        if (this.f12634p == SelectType.MULTI && list != null) {
            this.f12643y.clear();
            this.f12643y.addAll(list);
            m31648b();
            setSelects(list);
        }
    }

    public void setIndicator(boolean z) {
        this.f12640v = z;
    }

    public void setLabelBackgroundColor(int i) {
        setLabelBackgroundDrawable(new ColorDrawable(i));
    }

    public void setLabelBackgroundDrawable(Drawable drawable) {
        this.f12624f = drawable;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setBackgroundDrawable(this.f12624f.getConstantState().newDrawable());
        }
    }

    public void setLabelBackgroundResource(int i) {
        setLabelBackgroundDrawable(getResources().getDrawable(i));
    }

    public void setLabelGravity(int i) {
        if (this.f12627i != i) {
            this.f12627i = i;
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ((TextView) getChildAt(i2)).setGravity(i);
            }
        }
    }

    public void setLabelTextColor(int i) {
        setLabelTextColor(ColorStateList.valueOf(i));
    }

    public void setLabelTextSize(float f) {
        if (this.f12623e != f) {
            this.f12623e = f;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ((TextView) getChildAt(i)).setTextSize(0, f);
            }
        }
    }

    public void setLabels(List<String> list) {
        m31649a(list, new LabelTextProvider<String>() { // from class: com.donkingliang.labels.LabelsView.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public CharSequence mo31642a(TextView textView, int i, String str) {
                return str.trim();
            }
        });
    }

    public void setLineMargin(int i) {
        if (this.f12633o != i) {
            this.f12633o = i;
            requestLayout();
        }
    }

    public void setMaxLines(int i) {
        if (this.f12637s != i) {
            this.f12637s = i;
            requestLayout();
        }
    }

    public void setMaxSelect(int i) {
        if (this.f12635q != i) {
            this.f12635q = i;
            if (this.f12634p == SelectType.MULTI) {
                m31648b();
            }
        }
    }

    public void setMinSelect(int i) {
        this.f12636r = i;
    }

    public void setOnLabelClickListener(OnLabelClickListener onLabelClickListener) {
        this.f12617A = onLabelClickListener;
        m31657a();
    }

    public void setOnLabelLongClickListener(OnLabelLongClickListener onLabelLongClickListener) {
        this.f12618B = onLabelLongClickListener;
        m31657a();
    }

    public void setOnLabelSelectChangeListener(OnLabelSelectChangeListener onLabelSelectChangeListener) {
        this.f12619C = onLabelSelectChangeListener;
    }

    public void setOnSelectChangeIntercept(OnSelectChangeIntercept onSelectChangeIntercept) {
        this.f12620D = onSelectChangeIntercept;
    }

    public void setSelectType(SelectType selectType) {
        if (this.f12634p != selectType) {
            this.f12634p = selectType;
            m31648b();
            if (this.f12634p == SelectType.SINGLE_IRREVOCABLY) {
                setSelects(0);
            }
            if (this.f12634p != SelectType.MULTI) {
                this.f12643y.clear();
            }
            m31657a();
        }
    }

    public void setSelects(List<Integer> list) {
        if (list != null) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = list.get(i).intValue();
            }
            setSelects(iArr);
        }
    }

    public void setSingleLine(boolean z) {
        if (this.f12638t != z) {
            this.f12638t = z;
            requestLayout();
        }
    }

    public void setTextBold(boolean z) {
        if (this.f12639u != z) {
            this.f12639u = z;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView = (TextView) getChildAt(i);
                textView.getPaint().setFakeBoldText(this.f12639u);
                textView.invalidate();
            }
        }
    }

    public void setWordMargin(int i) {
        if (this.f12632n != i) {
            this.f12632n = i;
            requestLayout();
        }
    }

    public void setLabelTextColor(ColorStateList colorStateList) {
        this.f12622d = colorStateList;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setTextColor(this.f12622d);
        }
    }

    public void setSelects(int... iArr) {
        if (this.f12634p != SelectType.NONE) {
            ArrayList arrayList = new ArrayList();
            int childCount = getChildCount();
            SelectType selectType = this.f12634p;
            int i = (selectType == SelectType.SINGLE || selectType == SelectType.SINGLE_IRREVOCABLY) ? 1 : this.f12635q;
            for (int i2 : iArr) {
                if (i2 < childCount) {
                    TextView textView = (TextView) getChildAt(i2);
                    if (!arrayList.contains(textView)) {
                        m31651a(textView, true);
                        arrayList.add(textView);
                    }
                    if (i > 0 && arrayList.size() == i) {
                        break;
                    }
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                TextView textView2 = (TextView) getChildAt(i3);
                if (!arrayList.contains(textView2)) {
                    m31651a(textView2, false);
                }
            }
        }
    }

    public void setCompulsorys(int... iArr) {
        if (this.f12634p == SelectType.MULTI && iArr != null) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                arrayList.add(Integer.valueOf(i));
            }
            setCompulsorys(arrayList);
        }
    }

    /* renamed from: b */
    public final void m31648b() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            m31651a((TextView) getChildAt(i), false);
        }
        this.f12642x.clear();
    }

    /* renamed from: c */
    public final int m31644c(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            i2 = size;
        } else if (mode == Integer.MIN_VALUE) {
            i2 = Math.min(i2, size);
        }
        return ViewGroup.resolveSizeAndState(Math.max(i2, getSuggestedMinimumWidth()), i, 0);
    }

    public LabelsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12621c = context;
        m31653a(context, attributeSet);
        m31645c();
    }

    /* renamed from: b */
    public final int m31647b(float f) {
        return (int) TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    public LabelsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12621c = context;
        m31653a(context, attributeSet);
        m31645c();
    }

    /* renamed from: a */
    public final void m31655a(int i, int i2) {
        int childCount = getChildCount();
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            measureChild(childAt, i, i2);
            if (childAt.getMeasuredWidth() + i4 > size) {
                i5++;
                int i10 = this.f12637s;
                if (i10 > 0 && i5 > i10) {
                    i5--;
                    break;
                }
                i7 = i7 + this.f12633o + i6;
                i8 = Math.max(i8, i4);
                i4 = 0;
                i6 = 0;
            }
            i4 += childAt.getMeasuredWidth();
            i6 = Math.max(i6, childAt.getMeasuredHeight());
            if (i9 != childCount - 1) {
                int i11 = this.f12632n;
                if (i4 + i11 > size) {
                    i5++;
                    int i12 = this.f12637s;
                    if (i12 > 0 && i5 > i12) {
                        i5--;
                        break;
                    }
                    i7 = i7 + this.f12633o + i6;
                    i8 = Math.max(i8, i4);
                    i4 = 0;
                    i6 = 0;
                } else {
                    i4 += i11;
                }
            }
        }
        setMeasuredDimension(m31644c(i, Math.max(i8, i4) + getPaddingLeft() + getPaddingRight()), m31644c(i2, i7 + i6 + getPaddingTop() + getPaddingBottom()));
        if (childCount > 0) {
            i3 = i5;
        }
        this.f12644z = i3;
    }

    /* renamed from: a */
    public <T> void m31649a(List<T> list, LabelTextProvider<T> labelTextProvider) {
        m31648b();
        removeAllViews();
        this.f12641w.clear();
        if (list != null) {
            this.f12641w.addAll(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                m31650a(list.get(i), i, labelTextProvider);
            }
            m31657a();
        }
        if (this.f12634p == SelectType.SINGLE_IRREVOCABLY) {
            setSelects(0);
        }
    }

    /* renamed from: a */
    public final <T> void m31650a(T t, int i, LabelTextProvider<T> labelTextProvider) {
        TextView textView = new TextView(this.f12621c);
        textView.setPadding(this.f12628j, this.f12629k, this.f12630l, this.f12631m);
        textView.setTextSize(0, this.f12623e);
        textView.setGravity(this.f12627i);
        textView.setTextColor(this.f12622d);
        textView.setBackgroundDrawable(this.f12624f.getConstantState().newDrawable());
        textView.setTag(f12615a, t);
        textView.setTag(f12616b, Integer.valueOf(i));
        textView.setOnClickListener(this);
        textView.setOnLongClickListener(this);
        textView.getPaint().setFakeBoldText(this.f12639u);
        addView(textView, this.f12625g, this.f12626h);
        textView.setText(labelTextProvider.mo31642a(textView, i, t));
    }

    /* renamed from: a */
    public final void m31657a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setClickable((this.f12617A == null && this.f12618B == null && this.f12634p == SelectType.NONE) ? false : true);
        }
    }

    /* renamed from: a */
    public final void m31651a(TextView textView, boolean z) {
        if (textView.isSelected() != z) {
            textView.setSelected(z);
            if (z) {
                this.f12642x.add((Integer) textView.getTag(f12616b));
            } else {
                this.f12642x.remove((Integer) textView.getTag(f12616b));
            }
            OnLabelSelectChangeListener onLabelSelectChangeListener = this.f12619C;
            if (onLabelSelectChangeListener != null) {
                onLabelSelectChangeListener.m31639a(textView, textView.getTag(f12615a), z, ((Integer) textView.getTag(f12616b)).intValue());
            }
        }
    }

    /* renamed from: a */
    public final boolean m31652a(TextView textView) {
        OnSelectChangeIntercept onSelectChangeIntercept = this.f12620D;
        return onSelectChangeIntercept != null && onSelectChangeIntercept.m31638a(textView, textView.getTag(f12615a), textView.isSelected(), textView.isSelected() ^ true, ((Integer) textView.getTag(f12616b)).intValue());
    }

    /* renamed from: a */
    public void m31654a(int i, int i2, int i3, int i4) {
        if (!(this.f12628j == i && this.f12629k == i2 && this.f12630l == i3 && this.f12631m == i4)) {
            this.f12628j = i;
            this.f12629k = i2;
            this.f12630l = i3;
            this.f12631m = i4;
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                ((TextView) getChildAt(i5)).setPadding(i, i2, i3, i4);
            }
        }
    }

    /* renamed from: a */
    public final int m31656a(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }
}
