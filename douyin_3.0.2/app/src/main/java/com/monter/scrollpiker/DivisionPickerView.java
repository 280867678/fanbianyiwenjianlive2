package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.monter.scrollpiker.PickerView;
import java.util.List;

/* loaded from: classes2.dex */
public class DivisionPickerView extends PickerViewGroup {

    /* renamed from: a */
    public static final int f26316a = 0;

    /* renamed from: b */
    public static final int f26317b = 1;

    /* renamed from: c */
    private final DivisionAdapter f26318c;

    /* renamed from: d */
    private final DivisionAdapter f26319d;

    /* renamed from: e */
    private final DivisionAdapter f26320e;

    /* renamed from: f */
    private PickerView f26321f;

    /* renamed from: g */
    private PickerView f26322g;

    /* renamed from: h */
    private PickerView f26323h;

    /* renamed from: i */
    private int f26324i;

    /* renamed from: j */
    private AbstractC4688a f26325j;

    /* renamed from: com.monter.scrollpiker.DivisionPickerView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4688a {
        /* renamed from: a */
        void m9990a(Division cVar);
    }

    public DivisionPickerView(Context context) {
        this(context, null);
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DivisionPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26318c = new DivisionAdapter();
        this.f26319d = new DivisionAdapter();
        this.f26320e = new DivisionAdapter();
        this.f26324i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4698R.styleable.DivisionPickerView);
        this.f26324i = obtainStyledAttributes.getInt(C4698R.styleable.DivisionPickerView_divisionPickerType, 0);
        obtainStyledAttributes.recycle();
        this.f26321f = new PickerView(context);
        settlePickerView(this.f26321f);
        this.f26322g = new PickerView(context);
        settlePickerView(this.f26322g);
        this.f26323h = new PickerView(context);
        settlePickerView(this.f26323h);
        m9997a();
    }

    public void setType(int i) {
        this.f26324i = i;
        m9997a();
    }

    /* renamed from: a */
    private void m9997a() {
        if (this.f26324i == 1) {
            this.f26323h.setVisibility(8);
        } else {
            this.f26323h.setVisibility(0);
        }
    }

    public void setOnSelectedDateChangedListener(AbstractC4688a aVar) {
        this.f26325j = aVar;
    }

    public void setDivisions(List<? extends Division> list) {
        this.f26318c.m9942a(list);
        this.f26321f.setAdapter(this.f26318c);
        this.f26319d.m9942a(this.f26318c.mo9941b(this.f26321f.getSelectedItemPosition()).m9947c());
        this.f26322g.setAdapter(this.f26319d);
        this.f26320e.m9942a(this.f26319d.mo9941b(this.f26322g.getSelectedItemPosition()).m9947c());
        this.f26323h.setAdapter(this.f26320e);
        PickerView.AbstractC4696c cVar = new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DivisionPickerView.1
            @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
            /* renamed from: a */
            public void mo9953a(PickerView pickerView, int i, int i2) {
                if (pickerView == DivisionPickerView.this.f26321f) {
                    DivisionPickerView.this.f26319d.m9942a(DivisionPickerView.this.f26318c.mo9941b(DivisionPickerView.this.f26321f.getSelectedItemPosition()).m9947c());
                    DivisionPickerView.this.f26320e.m9942a(DivisionPickerView.this.f26319d.mo9941b(DivisionPickerView.this.f26322g.getSelectedItemPosition()).m9947c());
                } else if (pickerView == DivisionPickerView.this.f26322g) {
                    DivisionPickerView.this.f26320e.m9942a(DivisionPickerView.this.f26319d.mo9941b(DivisionPickerView.this.f26322g.getSelectedItemPosition()).m9947c());
                }
                if (DivisionPickerView.this.f26325j != null) {
                    DivisionPickerView.this.f26325j.m9990a(DivisionPickerView.this.getSelectedDivision());
                }
            }
        };
        this.f26321f.setOnSelectedItemChangedListener(cVar);
        this.f26322g.setOnSelectedItemChangedListener(cVar);
        this.f26323h.setOnSelectedItemChangedListener(cVar);
    }

    public PickerView getProvincePicker() {
        return this.f26321f;
    }

    public PickerView getCityPicker() {
        return this.f26322g;
    }

    public PickerView getDivisionPicker() {
        return this.f26323h;
    }

    public Division getSelectedDivision() {
        Division cVar = this.f26324i == 0 ? (Division) this.f26323h.m9980a(Division.class) : null;
        if (cVar == null) {
            cVar = (Division) this.f26322g.m9980a(Division.class);
        }
        return cVar == null ? (Division) this.f26321f.m9980a(Division.class) : cVar;
    }
}
