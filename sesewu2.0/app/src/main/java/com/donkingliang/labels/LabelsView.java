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
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p430n3.C3385a;

/* loaded from: classes.dex */
public class LabelsView extends ViewGroup implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: A */
    public AbstractC0285e f1394A;

    /* renamed from: B */
    public AbstractC0286f f1395B;

    /* renamed from: a */
    public Context f1396a;

    /* renamed from: b */
    public ColorStateList f1397b;

    /* renamed from: c */
    public float f1398c;

    /* renamed from: d */
    public Drawable f1399d;

    /* renamed from: h */
    public int f1403h;

    /* renamed from: i */
    public int f1404i;

    /* renamed from: j */
    public int f1405j;

    /* renamed from: k */
    public int f1406k;

    /* renamed from: l */
    public int f1407l;

    /* renamed from: m */
    public int f1408m;

    /* renamed from: n */
    public EnumC0287g f1409n;

    /* renamed from: o */
    public int f1410o;

    /* renamed from: p */
    public int f1411p;

    /* renamed from: q */
    public int f1412q;

    /* renamed from: t */
    public boolean f1415t;

    /* renamed from: x */
    public int f1419x;

    /* renamed from: y */
    public AbstractC0283c f1420y;

    /* renamed from: z */
    public AbstractC0284d f1421z;

    /* renamed from: e */
    public int f1400e = -2;

    /* renamed from: f */
    public int f1401f = -2;

    /* renamed from: g */
    public int f1402g = 17;

    /* renamed from: r */
    public boolean f1413r = false;

    /* renamed from: s */
    public boolean f1414s = false;

    /* renamed from: u */
    public ArrayList<Object> f1416u = new ArrayList<>();

    /* renamed from: v */
    public ArrayList<Integer> f1417v = new ArrayList<>();

    /* renamed from: w */
    public ArrayList<Integer> f1418w = new ArrayList<>();

    /* renamed from: com.donkingliang.labels.LabelsView$a */
    /* loaded from: classes.dex */
    public class C0281a implements AbstractC0282b<String> {
        public C0281a(LabelsView labelsView) {
        }

        @Override // com.donkingliang.labels.LabelsView.AbstractC0282b
        /* renamed from: a */
        public CharSequence mo513a(TextView textView, int i, String str) {
            return str.trim();
        }
    }

    /* renamed from: com.donkingliang.labels.LabelsView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0282b<T> {
        /* renamed from: a */
        CharSequence mo513a(TextView textView, int i, T t);
    }

    /* renamed from: com.donkingliang.labels.LabelsView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0283c {
        /* renamed from: a */
        void mo514a(TextView textView, Object obj, int i);
    }

    /* renamed from: com.donkingliang.labels.LabelsView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0284d {
        /* renamed from: a */
        boolean m12038a(TextView textView, Object obj, int i);
    }

    /* renamed from: com.donkingliang.labels.LabelsView$e */
    /* loaded from: classes.dex */
    public interface AbstractC0285e {
        /* renamed from: a */
        void m12037a(TextView textView, Object obj, boolean z, int i);
    }

    /* renamed from: com.donkingliang.labels.LabelsView$f */
    /* loaded from: classes.dex */
    public interface AbstractC0286f {
        /* renamed from: a */
        boolean m12036a(TextView textView, Object obj, boolean z, boolean z2, int i);
    }

    /* renamed from: com.donkingliang.labels.LabelsView$g */
    /* loaded from: classes.dex */
    public enum EnumC0287g {
        NONE(1),
        SINGLE(2),
        SINGLE_IRREVOCABLY(3),
        MULTI(4);
        
        public int value;

        EnumC0287g(int i) {
            this.value = i;
        }

        /* renamed from: a */
        public static EnumC0287g m12035a(int i) {
            EnumC0287g gVar = NONE;
            if (i == 1) {
                return gVar;
            }
            if (i == 2) {
                return SINGLE;
            }
            if (i != 3) {
                return i != 4 ? gVar : MULTI;
            }
            return SINGLE_IRREVOCABLY;
        }
    }

    public LabelsView(Context context) {
        super(context);
        this.f1396a = context;
        m12039i();
    }

    /* renamed from: a */
    public final int m12047a(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public final void m12046b() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setClickable((this.f1420y == null && this.f1421z == null && this.f1409n == EnumC0287g.NONE) ? false : true);
        }
    }

    /* renamed from: c */
    public final void m12045c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3385a.f14265a);
            this.f1409n = EnumC0287g.m12035a(obtainStyledAttributes.getInt(17, 1));
            this.f1410o = obtainStyledAttributes.getInteger(15, 0);
            this.f1411p = obtainStyledAttributes.getInteger(16, 0);
            this.f1412q = obtainStyledAttributes.getInteger(14, 0);
            this.f1415t = obtainStyledAttributes.getBoolean(0, false);
            this.f1402g = obtainStyledAttributes.getInt(3, this.f1402g);
            this.f1400e = obtainStyledAttributes.getLayoutDimension(12, this.f1400e);
            this.f1401f = obtainStyledAttributes.getLayoutDimension(5, this.f1401f);
            if (obtainStyledAttributes.hasValue(4)) {
                this.f1397b = obtainStyledAttributes.getColorStateList(4);
            } else {
                this.f1397b = ColorStateList.valueOf(-16777216);
            }
            this.f1398c = obtainStyledAttributes.getDimension(11, (int) TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
            if (obtainStyledAttributes.hasValue(6)) {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(6, 0);
                this.f1406k = dimensionPixelOffset;
                this.f1405j = dimensionPixelOffset;
                this.f1404i = dimensionPixelOffset;
                this.f1403h = dimensionPixelOffset;
            } else {
                this.f1403h = obtainStyledAttributes.getDimensionPixelOffset(8, m12047a(10.0f));
                this.f1404i = obtainStyledAttributes.getDimensionPixelOffset(10, m12047a(5.0f));
                this.f1405j = obtainStyledAttributes.getDimensionPixelOffset(9, m12047a(10.0f));
                this.f1406k = obtainStyledAttributes.getDimensionPixelOffset(7, m12047a(5.0f));
            }
            this.f1408m = obtainStyledAttributes.getDimensionPixelOffset(13, m12047a(5.0f));
            this.f1407l = obtainStyledAttributes.getDimensionPixelOffset(19, m12047a(5.0f));
            if (obtainStyledAttributes.hasValue(2)) {
                int resourceId = obtainStyledAttributes.getResourceId(2, 0);
                if (resourceId != 0) {
                    this.f1399d = getResources().getDrawable(resourceId);
                } else {
                    this.f1399d = new ColorDrawable(obtainStyledAttributes.getColor(2, 0));
                }
            } else {
                this.f1399d = getResources().getDrawable(R.drawable.default_label_bg);
            }
            this.f1413r = obtainStyledAttributes.getBoolean(18, false);
            this.f1414s = obtainStyledAttributes.getBoolean(1, false);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public final void m12044d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            m12041g((TextView) getChildAt(i), false);
        }
        this.f1417v.clear();
    }

    /* renamed from: e */
    public final int m12043e(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            i2 = size;
        } else if (mode == Integer.MIN_VALUE) {
            i2 = Math.min(i2, size);
        }
        return ViewGroup.resolveSizeAndState(Math.max(i2, getSuggestedMinimumWidth()), i, 0);
    }

    /* renamed from: f */
    public final boolean m12042f(TextView textView) {
        AbstractC0286f fVar = this.f1395B;
        return fVar != null && fVar.m12036a(textView, textView.getTag(R.id.tag_key_data), textView.isSelected(), textView.isSelected() ^ true, ((Integer) textView.getTag(R.id.tag_key_position)).intValue());
    }

    /* renamed from: g */
    public final void m12041g(TextView textView, boolean z) {
        if (textView.isSelected() != z) {
            textView.setSelected(z);
            if (z) {
                this.f1417v.add((Integer) textView.getTag(R.id.tag_key_position));
            } else {
                this.f1417v.remove((Integer) textView.getTag(R.id.tag_key_position));
            }
            AbstractC0285e eVar = this.f1394A;
            if (eVar != null) {
                eVar.m12037a(textView, textView.getTag(R.id.tag_key_data), z, ((Integer) textView.getTag(R.id.tag_key_position)).intValue());
            }
        }
    }

    public List<Integer> getCompulsorys() {
        return this.f1418w;
    }

    public int getLabelGravity() {
        return this.f1402g;
    }

    public ColorStateList getLabelTextColor() {
        return this.f1397b;
    }

    public float getLabelTextSize() {
        return this.f1398c;
    }

    public <T> List<T> getLabels() {
        return this.f1416u;
    }

    public int getLineMargin() {
        return this.f1408m;
    }

    public int getLines() {
        return this.f1419x;
    }

    public int getMaxLines() {
        return this.f1412q;
    }

    public int getMaxSelect() {
        return this.f1410o;
    }

    public int getMinSelect() {
        return this.f1411p;
    }

    public <T> List<T> getSelectLabelDatas() {
        ArrayList arrayList = new ArrayList();
        int size = this.f1417v.size();
        for (int i = 0; i < size; i++) {
            Object tag = getChildAt(this.f1417v.get(i).intValue()).getTag(R.id.tag_key_data);
            if (tag != null) {
                arrayList.add(tag);
            }
        }
        return arrayList;
    }

    public List<Integer> getSelectLabels() {
        return this.f1417v;
    }

    public EnumC0287g getSelectType() {
        return this.f1409n;
    }

    public int getTextPaddingBottom() {
        return this.f1406k;
    }

    public int getTextPaddingLeft() {
        return this.f1403h;
    }

    public int getTextPaddingRight() {
        return this.f1405j;
    }

    public int getTextPaddingTop() {
        return this.f1404i;
    }

    public int getWordMargin() {
        return this.f1407l;
    }

    /* renamed from: h */
    public <T> void m12040h(List<T> list, AbstractC0282b<T> bVar) {
        m12044d();
        removeAllViews();
        this.f1416u.clear();
        if (list != null) {
            this.f1416u.addAll(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                T t = list.get(i);
                TextView textView = new TextView(this.f1396a);
                textView.setPadding(this.f1403h, this.f1404i, this.f1405j, this.f1406k);
                textView.setTextSize(0, this.f1398c);
                textView.setGravity(this.f1402g);
                textView.setTextColor(this.f1397b);
                textView.setBackgroundDrawable(this.f1399d.getConstantState().newDrawable());
                textView.setTag(R.id.tag_key_data, t);
                textView.setTag(R.id.tag_key_position, Integer.valueOf(i));
                textView.setOnClickListener(this);
                textView.setOnLongClickListener(this);
                textView.getPaint().setFakeBoldText(this.f1414s);
                addView(textView, this.f1400e, this.f1401f);
                textView.setText(bVar.mo513a(textView, i, t));
            }
            m12046b();
        }
        if (this.f1409n == EnumC0287g.SINGLE_IRREVOCABLY) {
            setSelects(0);
        }
    }

    /* renamed from: i */
    public final void m12039i() {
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        EnumC0287g gVar = EnumC0287g.SINGLE_IRREVOCABLY;
        EnumC0287g gVar2 = EnumC0287g.MULTI;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f1415t && this.f1409n != EnumC0287g.NONE) {
                boolean z = true;
                if (textView.isSelected()) {
                    if (!((this.f1409n == gVar2 && this.f1418w.contains((Integer) textView.getTag(R.id.tag_key_position))) || (this.f1409n == gVar2 && this.f1417v.size() <= this.f1411p)) && this.f1409n != gVar) {
                        z = false;
                    }
                    if (!z && !m12042f(textView)) {
                        m12041g(textView, false);
                    }
                } else {
                    EnumC0287g gVar3 = this.f1409n;
                    if (gVar3 == EnumC0287g.SINGLE || gVar3 == gVar) {
                        if (!m12042f(textView)) {
                            m12044d();
                            m12041g(textView, true);
                        }
                    } else if (gVar3 == gVar2 && (((i = this.f1410o) <= 0 || i > this.f1417v.size()) && !m12042f(textView))) {
                        m12041g(textView, true);
                    }
                }
            }
            AbstractC0283c cVar = this.f1420y;
            if (cVar != null) {
                cVar.mo514a(textView, textView.getTag(R.id.tag_key_data), ((Integer) textView.getTag(R.id.tag_key_position)).intValue());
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
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!this.f1413r) {
                if (i5 < getPaddingRight() + childAt.getMeasuredWidth() + paddingLeft) {
                    i6++;
                    int i9 = this.f1412q;
                    if (i9 <= 0 || i6 <= i9) {
                        paddingLeft = getPaddingLeft();
                        paddingTop = paddingTop + this.f1408m + i7;
                        i7 = 0;
                    } else {
                        return;
                    }
                } else {
                    continue;
                }
            }
            childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
            paddingLeft = this.f1407l + childAt.getMeasuredWidth() + paddingLeft;
            i7 = Math.max(i7, childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!(view instanceof TextView)) {
            return false;
        }
        TextView textView = (TextView) view;
        AbstractC0284d dVar = this.f1421z;
        if (dVar != null) {
            return dVar.m12038a(textView, textView.getTag(R.id.tag_key_data), ((Integer) textView.getTag(R.id.tag_key_position)).intValue());
        }
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = 1;
        if (this.f1413r) {
            int childCount = getChildCount();
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                measureChild(childAt, i, i2);
                int measuredWidth = childAt.getMeasuredWidth() + i5;
                if (i7 != childCount - 1) {
                    measuredWidth += this.f1407l;
                }
                i5 = measuredWidth;
                i6 = Math.max(i6, childAt.getMeasuredHeight());
            }
            setMeasuredDimension(m12043e(i, getPaddingRight() + getPaddingLeft() + i5), m12043e(i2, getPaddingBottom() + getPaddingTop() + i6));
            if (childCount > 0) {
                i3 = 1;
            }
            this.f1419x = i3;
            return;
        }
        int childCount2 = getChildCount();
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            measureChild(childAt2, i, i2);
            if (childAt2.getMeasuredWidth() + i8 > size) {
                i4++;
                int i13 = this.f1412q;
                if (i13 > 0 && i4 > i13) {
                    i4--;
                    break;
                }
                i10 = i10 + this.f1408m + i9;
                i11 = Math.max(i11, i8);
                i8 = 0;
                i9 = 0;
            }
            int measuredWidth2 = childAt2.getMeasuredWidth() + i8;
            int max = Math.max(i9, childAt2.getMeasuredHeight());
            if (i12 != childCount2 - 1) {
                int i14 = this.f1407l + measuredWidth2;
                if (i14 > size) {
                    i4++;
                    int i15 = this.f1412q;
                    if (i15 > 0 && i4 > i15) {
                        i9 = max;
                        i8 = measuredWidth2;
                        i4--;
                        break;
                    }
                    i10 = i10 + this.f1408m + max;
                    i9 = 0;
                    i11 = Math.max(i11, measuredWidth2);
                    i8 = 0;
                } else {
                    i9 = max;
                    i8 = i14;
                }
            } else {
                i9 = max;
                i8 = measuredWidth2;
            }
        }
        setMeasuredDimension(m12043e(i, getPaddingRight() + getPaddingLeft() + Math.max(i11, i8)), m12043e(i2, getPaddingBottom() + getPaddingTop() + i10 + i9));
        if (childCount2 > 0) {
            i3 = i4;
        }
        this.f1419x = i3;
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
            setLabelTextSize(bundle.getFloat("key_text_size_state", this.f1398c));
            this.f1400e = bundle.getInt("key_label_width_state", this.f1400e);
            this.f1401f = bundle.getInt("key_label_height_state", this.f1401f);
            setLabelGravity(bundle.getInt("key_label_gravity_state", this.f1402g));
            int[] intArray = bundle.getIntArray("key_padding_state");
            if (intArray != null && intArray.length == 4) {
                int i = intArray[0];
                int i2 = intArray[1];
                int i3 = intArray[2];
                int i4 = intArray[3];
                if (!(this.f1403h == i && this.f1404i == i2 && this.f1405j == i3 && this.f1406k == i4)) {
                    this.f1403h = i;
                    this.f1404i = i2;
                    this.f1405j = i3;
                    this.f1406k = i4;
                    int childCount = getChildCount();
                    for (int i5 = 0; i5 < childCount; i5++) {
                        ((TextView) getChildAt(i5)).setPadding(i, i2, i3, i4);
                    }
                }
            }
            setWordMargin(bundle.getInt("key_word_margin_state", this.f1407l));
            setLineMargin(bundle.getInt("key_line_margin_state", this.f1408m));
            setSelectType(EnumC0287g.m12035a(bundle.getInt("key_select_type_state", this.f1409n.value)));
            setMaxSelect(bundle.getInt("key_max_select_state", this.f1410o));
            setMinSelect(bundle.getInt("key_min_select_state", this.f1411p));
            setMaxLines(bundle.getInt("key_max_lines_state", this.f1412q));
            setIndicator(bundle.getBoolean("key_indicator_state", this.f1415t));
            setSingleLine(bundle.getBoolean("key_single_line_state", this.f1413r));
            setTextBold(bundle.getBoolean("key_text_style_state", this.f1414s));
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("key_select_compulsory_state");
            if (integerArrayList != null && !integerArrayList.isEmpty()) {
                setCompulsorys(integerArrayList);
            }
            ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("key_select_labels_state");
            if (!(integerArrayList2 == null || integerArrayList2.isEmpty())) {
                int size = integerArrayList2.size();
                int[] iArr = new int[size];
                for (int i6 = 0; i6 < size; i6++) {
                    iArr[i6] = integerArrayList2.get(i6).intValue();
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
        ColorStateList colorStateList = this.f1397b;
        if (colorStateList != null) {
            bundle.putParcelable("key_text_color_state", colorStateList);
        }
        bundle.putFloat("key_text_size_state", this.f1398c);
        bundle.putInt("key_label_width_state", this.f1400e);
        bundle.putInt("key_label_height_state", this.f1401f);
        bundle.putInt("key_label_gravity_state", this.f1402g);
        bundle.putIntArray("key_padding_state", new int[]{this.f1403h, this.f1404i, this.f1405j, this.f1406k});
        bundle.putInt("key_word_margin_state", this.f1407l);
        bundle.putInt("key_line_margin_state", this.f1408m);
        bundle.putInt("key_select_type_state", this.f1409n.value);
        bundle.putInt("key_max_select_state", this.f1410o);
        bundle.putInt("key_min_select_state", this.f1411p);
        bundle.putInt("key_max_lines_state", this.f1412q);
        bundle.putBoolean("key_indicator_state", this.f1415t);
        if (!this.f1417v.isEmpty()) {
            bundle.putIntegerArrayList("key_select_labels_state", this.f1417v);
        }
        if (!this.f1418w.isEmpty()) {
            bundle.putIntegerArrayList("key_select_compulsory_state", this.f1418w);
        }
        bundle.putBoolean("key_single_line_state", this.f1413r);
        bundle.putBoolean("key_text_style_state", this.f1414s);
        return bundle;
    }

    public void setCompulsorys(List<Integer> list) {
        if (this.f1409n == EnumC0287g.MULTI && list != null) {
            this.f1418w.clear();
            this.f1418w.addAll(list);
            m12044d();
            setSelects(list);
        }
    }

    public void setIndicator(boolean z) {
        this.f1415t = z;
    }

    public void setLabelBackgroundColor(int i) {
        setLabelBackgroundDrawable(new ColorDrawable(i));
    }

    public void setLabelBackgroundDrawable(Drawable drawable) {
        this.f1399d = drawable;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setBackgroundDrawable(this.f1399d.getConstantState().newDrawable());
        }
    }

    public void setLabelBackgroundResource(int i) {
        setLabelBackgroundDrawable(getResources().getDrawable(i));
    }

    public void setLabelGravity(int i) {
        if (this.f1402g != i) {
            this.f1402g = i;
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
        if (this.f1398c != f) {
            this.f1398c = f;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ((TextView) getChildAt(i)).setTextSize(0, f);
            }
        }
    }

    public void setLabels(List<String> list) {
        m12040h(list, new C0281a(this));
    }

    public void setLineMargin(int i) {
        if (this.f1408m != i) {
            this.f1408m = i;
            requestLayout();
        }
    }

    public void setMaxLines(int i) {
        if (this.f1412q != i) {
            this.f1412q = i;
            requestLayout();
        }
    }

    public void setMaxSelect(int i) {
        if (this.f1410o != i) {
            this.f1410o = i;
            if (this.f1409n == EnumC0287g.MULTI) {
                m12044d();
            }
        }
    }

    public void setMinSelect(int i) {
        this.f1411p = i;
    }

    public void setOnLabelClickListener(AbstractC0283c cVar) {
        this.f1420y = cVar;
        m12046b();
    }

    public void setOnLabelLongClickListener(AbstractC0284d dVar) {
        this.f1421z = dVar;
        m12046b();
    }

    public void setOnLabelSelectChangeListener(AbstractC0285e eVar) {
        this.f1394A = eVar;
    }

    public void setOnSelectChangeIntercept(AbstractC0286f fVar) {
        this.f1395B = fVar;
    }

    public void setSelectType(EnumC0287g gVar) {
        if (this.f1409n != gVar) {
            this.f1409n = gVar;
            m12044d();
            if (this.f1409n == EnumC0287g.SINGLE_IRREVOCABLY) {
                setSelects(0);
            }
            if (this.f1409n != EnumC0287g.MULTI) {
                this.f1418w.clear();
            }
            m12046b();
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
        if (this.f1413r != z) {
            this.f1413r = z;
            requestLayout();
        }
    }

    public void setTextBold(boolean z) {
        if (this.f1414s != z) {
            this.f1414s = z;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView = (TextView) getChildAt(i);
                textView.getPaint().setFakeBoldText(this.f1414s);
                textView.invalidate();
            }
        }
    }

    public void setWordMargin(int i) {
        if (this.f1407l != i) {
            this.f1407l = i;
            requestLayout();
        }
    }

    public void setLabelTextColor(ColorStateList colorStateList) {
        this.f1397b = colorStateList;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((TextView) getChildAt(i)).setTextColor(this.f1397b);
        }
    }

    public void setSelects(int... iArr) {
        if (this.f1409n != EnumC0287g.NONE) {
            ArrayList arrayList = new ArrayList();
            int childCount = getChildCount();
            EnumC0287g gVar = this.f1409n;
            int i = (gVar == EnumC0287g.SINGLE || gVar == EnumC0287g.SINGLE_IRREVOCABLY) ? 1 : this.f1410o;
            for (int i2 : iArr) {
                if (i2 < childCount) {
                    TextView textView = (TextView) getChildAt(i2);
                    if (!arrayList.contains(textView)) {
                        m12041g(textView, true);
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
                    m12041g(textView2, false);
                }
            }
        }
    }

    public void setCompulsorys(int... iArr) {
        if (this.f1409n == EnumC0287g.MULTI && iArr != null) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                arrayList.add(Integer.valueOf(i));
            }
            setCompulsorys(arrayList);
        }
    }

    public LabelsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1396a = context;
        m12045c(context, attributeSet);
        m12039i();
    }

    public LabelsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1396a = context;
        m12045c(context, attributeSet);
        m12039i();
    }
}
